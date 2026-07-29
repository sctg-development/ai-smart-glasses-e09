package cn.watchfun.stylefilter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.util.Log;
import cn.watchfun.stylefilter.WQStyleFilter;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.blankj.utilcode.util.f;
import defpackage.j43;
import defpackage.j9h;
import defpackage.pi5;
import defpackage.rc4;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class WQStyleFilter {
    private static final String TAG = "WQStyleFilter";
    private static final AtomicLong TEMP_FILE_COUNTER = new AtomicLong(0);
    private Map<String, File> allLutFilesCache;
    private boolean allLutsLoaded;
    private List<String> cachedFilterNames;
    private int cachedImageHeight;
    private int cachedImageWidth;
    private String cachedInputImagePath;
    private File cachedJpegInputFile;
    private String cachedLutAssetPath;
    private File cachedLutFile;
    private final Context context;
    private boolean isAuthorized;
    private boolean isDebugMode;
    private String lutAssetFolder;
    private Set<String> whitelistPatterns;

    /* JADX INFO: renamed from: cn.watchfun.stylefilter.WQStyleFilter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition;

        static {
            int[] iArr = new int[WatermarkPosition.values().length];
            $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition = iArr;
            try {
                iArr[WatermarkPosition.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[WatermarkPosition.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[WatermarkPosition.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[WatermarkPosition.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[WatermarkPosition.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[WatermarkPosition.BOTTOM_CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static class FilterResult {
        private final String errorMessage;
        private final Bitmap outputBitmap;
        private final long processingTime;
        private final boolean success;

        public FilterResult(boolean z, Bitmap bitmap, String str, long j) {
            this.success = z;
            this.outputBitmap = bitmap;
            this.errorMessage = str;
            this.processingTime = j;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public Bitmap getOutputBitmap() {
            return this.outputBitmap;
        }

        public long getProcessingTime() {
            return this.processingTime;
        }

        public boolean getSuccess() {
            return this.success;
        }
    }

    public enum WatermarkPosition {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        CENTER,
        BOTTOM_CENTER
    }

    public static class WatermarkResult {
        private final String errorMessage;
        private final Bitmap outputBitmap;
        private final long processingTime;
        private final boolean success;

        public WatermarkResult(boolean z, Bitmap bitmap, String str, long j) {
            this.success = z;
            this.outputBitmap = bitmap;
            this.errorMessage = str;
            this.processingTime = j;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public Bitmap getOutputBitmap() {
            return this.outputBitmap;
        }

        public long getProcessingTime() {
            return this.processingTime;
        }

        public boolean getSuccess() {
            return this.success;
        }
    }

    public WQStyleFilter(Context context) {
        this(context, "lut/formated-luts", false);
    }

    private String buildOverlayFilter(WatermarkPosition watermarkPosition, int i) {
        int i2 = AnonymousClass1.$SwitchMap$cn$watchfun$stylefilter$WQStyleFilter$WatermarkPosition[watermarkPosition.ordinal()];
        if (i2 == 1) {
            return "overlay=" + i + j9h.c + i;
        }
        if (i2 == 2) {
            return "overlay=W-w-" + i + j9h.c + i;
        }
        if (i2 == 3) {
            return "overlay=" + i + ":H-h-" + i;
        }
        if (i2 != 4) {
            if (i2 == 5) {
                return "overlay=(W-w)/2:(H-h)/2";
            }
            return "overlay=(W-w)/2:H-h-" + i;
        }
        return "overlay=W-w-" + i + ":H-h-" + i;
    }

    private void checkAuthorization() {
        String packageName = this.context.getPackageName();
        for (String str : this.whitelistPatterns) {
            if (str.endsWith(".*")) {
                if (packageName.startsWith(str.substring(0, str.length() - 2))) {
                    this.isAuthorized = true;
                    Log.i(TAG, "SDK授权成功 (通配符匹配): " + packageName);
                    return;
                }
            } else if (str.equals(packageName)) {
                this.isAuthorized = true;
                Log.i(TAG, "SDK授权成功 (精确匹配): " + packageName);
                return;
            }
        }
        this.isAuthorized = false;
        Log.e(TAG, "SDK授权失败: " + packageName + " 不在白名单中");
    }

    private void clearAllLutCache(boolean z) {
        if (this.allLutFilesCache.isEmpty()) {
            return;
        }
        for (File file : this.allLutFilesCache.values()) {
            if (file != null && file.exists()) {
                file.delete();
            }
        }
        this.allLutFilesCache.clear();
        this.allLutsLoaded = false;
    }

    private void clearCache(boolean z) {
        File file = this.cachedLutFile;
        if (file != null && file.exists()) {
            boolean zDelete = this.cachedLutFile.delete();
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append("清理缓存LUT文件: ");
                sb.append(zDelete);
            }
        }
        this.cachedLutFile = null;
        this.cachedLutAssetPath = null;
        File file2 = this.cachedJpegInputFile;
        if (file2 != null && file2.exists()) {
            boolean zDelete2 = this.cachedJpegInputFile.delete();
            if (z) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("清理缓存JPEG文件: ");
                sb2.append(zDelete2);
            }
        }
        this.cachedJpegInputFile = null;
        this.cachedInputImagePath = null;
        this.cachedImageWidth = 0;
        this.cachedImageHeight = 0;
    }

    private File copyAssetToTemp(String str, boolean z) {
        if (z) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("尝试打开asset: ");
                sb.append(str);
            } catch (IOException e) {
                if (!z) {
                    return null;
                }
                Log.e(TAG, "复制asset文件失败: " + str + ", 错误: " + e.getMessage());
                return null;
            }
        }
        InputStream inputStreamOpen = this.context.getAssets().open(str);
        String name = new File(str).getName();
        File file = new File(this.context.getCacheDir(), "temp_lut_" + uniqueSuffix() + j43.m + name);
        if (z) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("临时文件路径: ");
            sb2.append(file.getAbsolutePath());
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int i = inputStreamOpen.read(bArr);
            if (i == -1) {
                break;
            }
            fileOutputStream.write(bArr, 0, i);
            j += (long) i;
        }
        fileOutputStream.close();
        inputStreamOpen.close();
        if (z) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("复制完成, 总字节数: ");
            sb3.append(j);
        }
        return file;
    }

    private void copyFile(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        byte[] bArr = new byte[8192];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                fileOutputStream.close();
                fileInputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    private Bitmap decodeBitmapDefensive(String str, boolean z) {
        FileInputStream fileInputStream;
        String str2;
        if (str == null) {
            return null;
        }
        FileNotFoundException th = null;
        int i = 1;
        while (true) {
            if (i <= 5) {
                try {
                    fileInputStream = new FileInputStream(str);
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
                        if (bitmapDecodeStream != null) {
                            if (z && i > 1) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("decodeBitmapDefensive: 第 ");
                                sb.append(i);
                                sb.append(" 次尝试成功 path=");
                                sb.append(str);
                            }
                            try {
                                fileInputStream.close();
                            } catch (Throwable unused) {
                            }
                            return bitmapDecodeStream;
                        }
                    } catch (FileNotFoundException e) {
                        th = e;
                        if (z) {
                            Log.w(TAG, "decodeBitmapDefensive: FileNotFound (attempt " + i + rc4.b + "5) path=" + str);
                        }
                        if (fileInputStream != null) {
                        }
                        long j = i;
                        Thread.sleep(5 * j * j);
                        i++;
                    } catch (Throwable th2) {
                        th = th2;
                        if (z) {
                            try {
                                Log.w(TAG, "decodeBitmapDefensive: 解码异常 (attempt " + i + ") " + th.getClass().getSimpleName() + ": " + th.getMessage());
                            } catch (Throwable th3) {
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable unused2) {
                                    }
                                }
                                throw th3;
                            }
                        }
                        if (fileInputStream != null) {
                        }
                        long j2 = i;
                        Thread.sleep(5 * j2 * j2);
                        i++;
                    }
                } catch (FileNotFoundException e2) {
                    th = e2;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileInputStream = null;
                }
                try {
                    fileInputStream.close();
                } catch (Throwable unused3) {
                }
                long j3 = i;
                try {
                    Thread.sleep(5 * j3 * j3);
                    i++;
                } catch (InterruptedException unused4) {
                    Thread.currentThread().interrupt();
                }
            }
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                if (bitmapDecodeFile != null) {
                    return bitmapDecodeFile;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            if (z) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("decodeBitmapDefensive: 全部尝试失败 path=");
                sb2.append(str);
                if (th != null) {
                    str2 = " lastErr=" + th.getClass().getSimpleName() + j9h.c + th.getMessage();
                } else {
                    str2 = "";
                }
                sb2.append(str2);
                Log.e(TAG, sb2.toString());
            }
            return null;
        }
    }

    private List<String> getLutFilterNamesInternal(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] list = this.context.getAssets().list(str);
            if (list != null) {
                for (String str2 : list) {
                    if (str2.endsWith(".cube")) {
                        arrayList.add(str2.replace(".cube", ""));
                    }
                }
                Collections.sort(arrayList);
            }
        } catch (IOException e) {
            Log.e(TAG, "WQStyleFilter: 获取LUT滤镜列表失败: " + e.getMessage());
        }
        return arrayList;
    }

    private File getLutFromCache(String str) {
        return this.allLutFilesCache.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$preInitializeFFmpeg$0(boolean z) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FFmpegKit.execute("-version");
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append("WQStyleFilter: FFmpeg引擎预初始化完成 (");
                sb.append(jCurrentTimeMillis2);
                sb.append("ms)");
            }
        } catch (Exception e) {
            if (z) {
                Log.w(TAG, "WQStyleFilter: FFmpeg预初始化异常: " + e.getMessage());
            }
        }
    }

    private void loadWhitelist() {
        try {
            try {
                InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(this.context.getResources().getIdentifier("package_whitelist", "raw", this.context.getPackageName()));
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        inputStreamOpenRawResource.close();
                        return;
                    }
                    String strTrim = line.trim();
                    int iIndexOf = strTrim.indexOf(35);
                    if (iIndexOf >= 0) {
                        strTrim = strTrim.substring(0, iIndexOf).trim();
                    }
                    if (!strTrim.isEmpty()) {
                        this.whitelistPatterns.add(strTrim);
                    }
                    Log.w(TAG, "无法加载白名单: " + e.getMessage());
                }
            } catch (Exception e) {
                Log.w(TAG, "无法加载白名单: " + e.getMessage());
            }
        } catch (Exception unused) {
            InputStream resourceAsStream = getClass().getClassLoader().getResourceAsStream("res/raw/package_whitelist.txt");
            if (resourceAsStream == null) {
                return;
            }
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream));
            while (true) {
                String line2 = bufferedReader2.readLine();
                if (line2 == null) {
                    bufferedReader2.close();
                    resourceAsStream.close();
                    return;
                }
                String strTrim2 = line2.trim();
                int iIndexOf2 = strTrim2.indexOf(35);
                if (iIndexOf2 >= 0) {
                    strTrim2 = strTrim2.substring(0, iIndexOf2).trim();
                }
                if (!strTrim2.isEmpty()) {
                    this.whitelistPatterns.add(strTrim2);
                }
            }
        }
    }

    private void preInitializeFFmpeg(final boolean z) {
        new Thread(new Runnable() { // from class: ynh
            @Override // java.lang.Runnable
            public final void run() {
                WQStyleFilter.lambda$preInitializeFFmpeg$0(z);
            }
        }).start();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    private int preloadAllLutFilesInternal(String str, boolean z) {
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        clearAllLutCache(z);
        int i = 0;
        boolean z2 = false;
        try {
            String[] list = this.context.getAssets().list(str);
            if (list != null) {
                try {
                    if (list.length != 0) {
                        if (z) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("WQStyleFilter: 发现 ");
                            sb.append(list.length);
                            sb.append(" 个LUT文件");
                        }
                        int length = list.length;
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 < length) {
                            try {
                                String str2 = list[i2];
                                if (str2.endsWith(".cube")) {
                                    String str3 = str + rc4.b + str2;
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    File fileCopyAssetToTemp = copyAssetToTemp(str3, z2);
                                    if (fileCopyAssetToTemp != null) {
                                        this.allLutFilesCache.put(str3, fileCopyAssetToTemp);
                                        i3++;
                                        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                        if (z) {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("WQStyleFilter: 加载LUT [");
                                            sb2.append(i3);
                                            sb2.append("] ");
                                            sb2.append(str2);
                                            sb2.append(" (");
                                            sb2.append(jCurrentTimeMillis4);
                                            sb2.append("ms)");
                                        }
                                    }
                                }
                                i2++;
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                i = i3;
                                if (z) {
                                    Log.e(TAG, "WQStyleFilter: 预加载LUT文件失败: " + e.getMessage());
                                }
                                i3 = i;
                                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                                if (z) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append("WQStyleFilter: 预加载完成，共加载 ");
                                    sb3.append(i3);
                                    sb3.append(" 个LUT文件，总耗时: ");
                                    sb3.append(jCurrentTimeMillis);
                                    sb3.append("ms");
                                }
                                return i3;
                            }
                        }
                        this.allLutsLoaded = i3 > 0;
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (z) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("WQStyleFilter: 预加载完成，共加载 ");
                            sb4.append(i3);
                            sb4.append(" 个LUT文件，总耗时: ");
                            sb4.append(jCurrentTimeMillis);
                            sb4.append("ms");
                        }
                        return i3;
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = 0;
                }
            }
            if (!z) {
                return 0;
            }
            Log.e(TAG, "WQStyleFilter: LUT文件夹为空或不存在: " + str);
            return 0;
        } catch (Exception e3) {
            e = e3;
        }
    }

    private static String uniqueSuffix() {
        return System.currentTimeMillis() + j43.m + System.nanoTime() + j43.m + TEMP_FILE_COUNTER.incrementAndGet() + "_t" + Thread.currentThread().getId() + j43.m + UUID.randomUUID().toString().substring(0, 8);
    }

    public WatermarkResult addWatermarkBlocking(String str, String str2, String str3) {
        return addWatermarkBlocking(str, str2, str3, WatermarkPosition.BOTTOM_CENTER, 100, false);
    }

    public WatermarkResult addWatermarkFromAssets(String str, String str2, WatermarkPosition watermarkPosition, int i, boolean z) {
        File file = null;
        try {
            File fileCopyAssetToTemp = copyAssetToTemp(str, z);
            try {
                if (fileCopyAssetToTemp == null) {
                    return new WatermarkResult(false, null, "无法复制输入图像: " + str, 0L);
                }
                File fileCopyAssetToTemp2 = copyAssetToTemp(str2, z);
                if (fileCopyAssetToTemp2 != null) {
                    WatermarkResult watermarkResultAddWatermarkBlocking = addWatermarkBlocking(fileCopyAssetToTemp.getAbsolutePath(), fileCopyAssetToTemp2.getAbsolutePath(), null, watermarkPosition, i, z);
                    fileCopyAssetToTemp.delete();
                    fileCopyAssetToTemp2.delete();
                    return watermarkResultAddWatermarkBlocking;
                }
                fileCopyAssetToTemp.delete();
                return new WatermarkResult(false, null, "无法复制水印图像: " + str2, 0L);
            } catch (Exception e) {
                e = e;
                file = fileCopyAssetToTemp;
                if (file != null) {
                    file.delete();
                }
                if (file != 0) {
                    file.delete();
                }
                return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public WatermarkResult addWatermarkFromAssetsBlocking(String str, String str2, String str3, WatermarkPosition watermarkPosition, int i, boolean z) {
        File fileCopyAssetToTemp;
        try {
            fileCopyAssetToTemp = copyAssetToTemp(str2, z);
            try {
                if (fileCopyAssetToTemp != null) {
                    WatermarkResult watermarkResultAddWatermarkBlocking = addWatermarkBlocking(str, fileCopyAssetToTemp.getAbsolutePath(), str3, watermarkPosition, i, z);
                    fileCopyAssetToTemp.delete();
                    return watermarkResultAddWatermarkBlocking;
                }
                return new WatermarkResult(false, null, "无法复制水印文件: " + str2, 0L);
            } catch (Exception e) {
                e = e;
                if (fileCopyAssetToTemp != null) {
                    fileCopyAssetToTemp.delete();
                }
                return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
            }
        } catch (Exception e2) {
            e = e2;
            fileCopyAssetToTemp = null;
        }
    }

    public WatermarkResult addWatermarkFromAssetsWithScale(String str, String str2, WatermarkPosition watermarkPosition, int i, float f, boolean z) {
        File fileCopyAssetToTemp;
        File file = null;
        try {
            File fileCopyAssetToTemp2 = copyAssetToTemp(str, z);
            try {
                if (fileCopyAssetToTemp2 == null) {
                    return new WatermarkResult(false, null, "无法复制输入图像: " + str, 0L);
                }
                fileCopyAssetToTemp = copyAssetToTemp(str2, z);
                try {
                    if (fileCopyAssetToTemp != null) {
                        WatermarkResult watermarkResultAddWatermarkWithScaleBlocking = addWatermarkWithScaleBlocking(fileCopyAssetToTemp2.getAbsolutePath(), fileCopyAssetToTemp.getAbsolutePath(), null, watermarkPosition, i, f, z);
                        fileCopyAssetToTemp2.delete();
                        fileCopyAssetToTemp.delete();
                        return watermarkResultAddWatermarkWithScaleBlocking;
                    }
                    fileCopyAssetToTemp2.delete();
                    return new WatermarkResult(false, null, "无法复制水印图像: " + str2, 0L);
                } catch (Exception e) {
                    e = e;
                    file = fileCopyAssetToTemp2;
                    if (file != null) {
                        file.delete();
                    }
                    if (fileCopyAssetToTemp != null) {
                        fileCopyAssetToTemp.delete();
                    }
                    return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
                }
            } catch (Exception e2) {
                e = e2;
                fileCopyAssetToTemp = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileCopyAssetToTemp = null;
        }
    }

    public WatermarkResult addWatermarkFromFileWithScale(String str, String str2, WatermarkPosition watermarkPosition, int i, float f, boolean z) {
        return addWatermarkFromFileWithScale(str, str2, null, watermarkPosition, i, f, z);
    }

    public WatermarkResult addWatermarkToBitmap(Bitmap bitmap, String str, WatermarkPosition watermarkPosition, int i, boolean z) {
        if (bitmap == null) {
            return new WatermarkResult(false, null, "输入位图为空", 0L);
        }
        File file = null;
        try {
            try {
                File file2 = new File(this.context.getCacheDir(), "temp_bitmap_input_" + uniqueSuffix() + pi5.c0);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                    fileOutputStream.close();
                    WatermarkResult watermarkResultAddWatermarkBlocking = addWatermarkBlocking(file2.getAbsolutePath(), str, null, watermarkPosition, i, z);
                    file2.delete();
                    return watermarkResultAddWatermarkBlocking;
                } catch (Exception e) {
                    e = e;
                    file = file2;
                    if (file != null) {
                        file.delete();
                    }
                    return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public WatermarkResult addWatermarkWithScaleBlocking(String str, String str2, String str3, WatermarkPosition watermarkPosition, int i, float f, boolean z) {
        boolean z2;
        File file;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("watermarkScale: ");
            sb.append(f);
        }
        if (!this.isAuthorized) {
            return new WatermarkResult(false, null, "SDK未授权", 0L);
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            return new WatermarkResult(false, null, "输入文件不存在: " + str, 0L);
        }
        if (!new File(str2).exists()) {
            return new WatermarkResult(false, null, "水印文件不存在: " + str2, 0L);
        }
        try {
            String lowerCase = str.toLowerCase();
            if (lowerCase.endsWith(pi5.c0) || lowerCase.endsWith(pi5.d0)) {
                z2 = false;
            } else {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                if (bitmapDecodeFile == null) {
                    return new WatermarkResult(false, null, "无法解码输入图像", 0L);
                }
                file2 = new File(this.context.getCacheDir(), "temp_watermark_input_" + uniqueSuffix() + pi5.c0);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                fileOutputStream.close();
                bitmapDecodeFile.recycle();
                z2 = true;
            }
            if (str3 != null) {
                file = new File(str3);
            } else {
                file = new File(this.context.getCacheDir(), "watermark_output_" + uniqueSuffix() + pi5.c0);
            }
            String str4 = ("[1:v]scale=iw*" + f + ":ih*" + f + "[wm]; [0:v][wm]") + buildOverlayFilter(watermarkPosition, i);
            if (z) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Filter complex: ");
                sb2.append(str4);
            }
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            String str5 = "-y -threads " + iAvailableProcessors + " -i " + file2.getAbsolutePath() + " -i " + str2 + " -filter_complex \"" + str4 + "\" -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file.getAbsolutePath();
            if (z) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("FFmpeg命令: ");
                sb3.append(str5);
            }
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str5);
            if (z2) {
                file2.delete();
            }
            if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                return new WatermarkResult(false, null, "FFmpeg执行失败: " + fFmpegSessionExecute.getFailStackTrace(), 0L);
            }
            if (!file.exists()) {
                return new WatermarkResult(false, null, "输出文件不存在", 0L);
            }
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile2 == null) {
                return new WatermarkResult(false, null, "无法加载输出图像", 0L);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("水印添加成功 (带缩放), 处理时间: ");
                sb4.append(jCurrentTimeMillis2);
                sb4.append("ms");
            }
            if (str3 == null) {
                file.delete();
            }
            return new WatermarkResult(true, bitmapDecodeFile2, null, jCurrentTimeMillis2);
        } catch (Exception e) {
            if (z) {
                Log.e(TAG, "添加水印时出错: " + e.getMessage());
            }
            return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
        }
    }

    public FilterResult applyStyleFilterBlocking(String str, String str2, String str3) {
        return applyStyleFilterBlocking(str, str2, str3, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026d A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x027d A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0285 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02c9 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02da A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02e7 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02ed A[Catch: Exception -> 0x0165, TRY_LEAVE, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0306  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0181 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ae A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0202 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x021e A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0241 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0246 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0257 A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x025d A[Catch: Exception -> 0x0165, TryCatch #2 {Exception -> 0x0165, blocks: (B:79:0x017b, B:81:0x01a4, B:83:0x01ae, B:84:0x01bb, B:86:0x0202, B:87:0x020f, B:89:0x021e, B:91:0x0241, B:93:0x0246, B:94:0x0249, B:96:0x0257, B:98:0x025d, B:100:0x026d, B:102:0x027d, B:104:0x0285, B:106:0x02c9, B:107:0x02cc, B:109:0x02da, B:111:0x02e7, B:113:0x02ed, B:80:0x0181, B:69:0x011d, B:71:0x0154, B:77:0x0171), top: B:128:0x00d3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x02ed, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0181, please report this as an issue */
    public FilterResult applyStyleFilterFast(String str, String str2, String str3, boolean z) {
        String str4;
        boolean z2;
        File file;
        boolean z3;
        File file2;
        int iAvailableProcessors;
        String str5;
        FFmpegSession fFmpegSessionExecute;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2;
        String failStackTrace;
        Bitmap bitmapDecodeFile;
        long jCurrentTimeMillis3;
        long jCurrentTimeMillis4;
        String str6;
        String str7 = "ms";
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("lutAssetPath: ");
            sb.append(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("inputImagePath: ");
            sb2.append(str2);
        }
        boolean z4 = this.isAuthorized;
        String str8 = TAG;
        if (!z4) {
            if (z) {
                Log.e(TAG, "SDK未授权");
            }
            return new FilterResult(false, null, "SDK未授权", 0L);
        }
        try {
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            File lutFromCache = getLutFromCache(str);
            if (lutFromCache == null || !lutFromCache.exists()) {
                File file3 = this.cachedLutFile;
                if (file3 == null || !file3.exists() || str == null || !str.equals(this.cachedLutAssetPath)) {
                    lutFromCache = copyAssetToTemp(str, z);
                    if (lutFromCache == null) {
                        return new FilterResult(false, null, "无法复制LUT文件", 0L);
                    }
                    long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
                    if (z) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("WQStyleFilter: [步骤1] LUT文件复制完成 (");
                        sb3.append(jCurrentTimeMillis7);
                        sb3.append("ms)");
                    }
                    z2 = false;
                } else {
                    lutFromCache = this.cachedLutFile;
                    z2 = true;
                }
            } else {
                z2 = true;
            }
            File file4 = this.cachedJpegInputFile;
            boolean z5 = file4 != null && file4.exists() && str2 != null && (str2.equals(this.cachedInputImagePath) || str2.contains("preloaded_input") || ((str6 = this.cachedInputImagePath) != null && str6.contains("preloaded_input")));
            long jCurrentTimeMillis8 = System.currentTimeMillis();
            try {
                if (z5) {
                    file = this.cachedJpegInputFile;
                } else {
                    String lowerCase = str2.toLowerCase();
                    if (!lowerCase.endsWith(pi5.c0)) {
                        try {
                            if (!lowerCase.endsWith(pi5.d0)) {
                                Bitmap bitmapDecodeBitmapDefensive = decodeBitmapDefensive(str2, z);
                                if (bitmapDecodeBitmapDefensive == null) {
                                    if (!z2 && lutFromCache != null) {
                                        lutFromCache.delete();
                                    }
                                    return new FilterResult(false, null, "无法解码输入图像", 0L);
                                }
                                File cacheDir = this.context.getCacheDir();
                                str8 = TAG;
                                StringBuilder sb4 = new StringBuilder();
                                str7 = "ms";
                                sb4.append("temp_input_");
                                sb4.append(uniqueSuffix());
                                sb4.append(pi5.c0);
                                File file5 = new File(cacheDir, sb4.toString());
                                FileOutputStream fileOutputStream = new FileOutputStream(file5);
                                bitmapDecodeBitmapDefensive.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                                fileOutputStream.close();
                                bitmapDecodeBitmapDefensive.recycle();
                                long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis8;
                                if (z) {
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append("WQStyleFilter: [步骤2] JPEG转换完成 (");
                                    sb5.append(jCurrentTimeMillis9);
                                    sb5.append("ms)");
                                }
                                file = file5;
                                z3 = false;
                                if (z) {
                                    Log.e(str4, "应用滤镜时出错: " + e.getMessage());
                                }
                                return new FilterResult(false, null, "异常: " + e.getMessage(), 0L);
                            }
                            if (str3 != null) {
                                file2 = new File(str3);
                            } else {
                                file2 = new File(this.context.getCacheDir(), "style_filter_output_" + uniqueSuffix() + pi5.c0);
                            }
                            iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                            if (z) {
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append("WQStyleFilter: [步骤3] 开始FFmpeg处理，CPU核心数: ");
                                sb6.append(iAvailableProcessors);
                            }
                            str5 = "-y -threads " + iAvailableProcessors + " -filter_threads " + iAvailableProcessors + " -i " + file.getAbsolutePath() + " -vf lut3d=" + lutFromCache.getAbsolutePath() + " -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file2.getAbsolutePath();
                            if (z) {
                                StringBuilder sb7 = new StringBuilder();
                                sb7.append("WQStyleFilter: FFmpeg命令: ");
                                sb7.append(str5);
                            }
                            long jCurrentTimeMillis10 = System.currentTimeMillis();
                            fFmpegSessionExecute = FFmpegKit.execute(str5);
                            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis10;
                            if (z) {
                                StringBuilder sb8 = new StringBuilder();
                                sb8.append("WQStyleFilter: [步骤3] FFmpeg执行完成 (");
                                sb8.append(jCurrentTimeMillis);
                                sb8.append("ms)");
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append("WQStyleFilter: ReturnCode: ");
                                sb9.append(fFmpegSessionExecute.getReturnCode());
                            }
                            if (!z2) {
                                lutFromCache.delete();
                            }
                            if (!z3) {
                                file.delete();
                            }
                            jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                                failStackTrace = fFmpegSessionExecute.getFailStackTrace();
                                if (z) {
                                    str4 = str8;
                                    try {
                                        Log.e(str4, "WQStyleFilter: FFmpeg执行失败: " + failStackTrace);
                                    } catch (Exception e) {
                                        e = e;
                                    }
                                } else {
                                    str4 = str8;
                                }
                                return new FilterResult(false, null, "FFmpeg执行失败: " + failStackTrace, 0L);
                            }
                            if (!file2.exists()) {
                                return new FilterResult(false, null, "输出文件不存在", 0L);
                            }
                            bitmapDecodeFile = BitmapFactory.decodeFile(file2.getAbsolutePath());
                            jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (bitmapDecodeFile != null) {
                                return new FilterResult(false, null, "无法解码输出图像", 0L);
                            }
                            jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis5;
                            if (z) {
                                StringBuilder sb10 = new StringBuilder();
                                sb10.append("WQStyleFilter: [步骤4] 输出图像解码完成 (");
                                sb10.append(jCurrentTimeMillis3);
                                sb10.append("ms)");
                                StringBuilder sb11 = new StringBuilder();
                                sb11.append("WQStyleFilter: 总耗时: ");
                                sb11.append(jCurrentTimeMillis4);
                                String str9 = str7;
                                sb11.append(str9);
                                StringBuilder sb12 = new StringBuilder();
                                sb12.append("WQStyleFilter: - FFmpeg处理: ");
                                sb12.append(jCurrentTimeMillis);
                                sb12.append(str9);
                                StringBuilder sb13 = new StringBuilder();
                                sb13.append("WQStyleFilter: - 图像解码: ");
                                sb13.append(jCurrentTimeMillis3);
                                sb13.append(str9);
                            }
                            if (str3 == null) {
                                file2.delete();
                            }
                            return new FilterResult(true, bitmapDecodeFile, null, jCurrentTimeMillis4);
                        } catch (Exception e2) {
                            e = e2;
                            str4 = TAG;
                        }
                    }
                    file = new File(str2);
                }
                z3 = true;
                if (str3 != null) {
                    file2 = new File(str3);
                } else {
                    file2 = new File(this.context.getCacheDir(), "style_filter_output_" + uniqueSuffix() + pi5.c0);
                }
                iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                if (z) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append("WQStyleFilter: [步骤3] 开始FFmpeg处理，CPU核心数: ");
                    sb14.append(iAvailableProcessors);
                }
                str5 = "-y -threads " + iAvailableProcessors + " -filter_threads " + iAvailableProcessors + " -i " + file.getAbsolutePath() + " -vf lut3d=" + lutFromCache.getAbsolutePath() + " -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file2.getAbsolutePath();
                if (z) {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append("WQStyleFilter: FFmpeg命令: ");
                    sb15.append(str5);
                }
                long jCurrentTimeMillis11 = System.currentTimeMillis();
                fFmpegSessionExecute = FFmpegKit.execute(str5);
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis11;
                if (z) {
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append("WQStyleFilter: [步骤3] FFmpeg执行完成 (");
                    sb16.append(jCurrentTimeMillis);
                    sb16.append("ms)");
                    StringBuilder sb17 = new StringBuilder();
                    sb17.append("WQStyleFilter: ReturnCode: ");
                    sb17.append(fFmpegSessionExecute.getReturnCode());
                }
                if (!z2) {
                    lutFromCache.delete();
                }
                if (!z3) {
                    file.delete();
                }
                jCurrentTimeMillis2 = System.currentTimeMillis();
                if (ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                    failStackTrace = fFmpegSessionExecute.getFailStackTrace();
                    if (z) {
                        str4 = str8;
                        Log.e(str4, "WQStyleFilter: FFmpeg执行失败: " + failStackTrace);
                    } else {
                        str4 = str8;
                    }
                    return new FilterResult(false, null, "FFmpeg执行失败: " + failStackTrace, 0L);
                }
                if (!file2.exists()) {
                    return new FilterResult(false, null, "输出文件不存在", 0L);
                }
                bitmapDecodeFile = BitmapFactory.decodeFile(file2.getAbsolutePath());
                jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (bitmapDecodeFile != null) {
                    return new FilterResult(false, null, "无法解码输出图像", 0L);
                }
                jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis5;
                if (z) {
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append("WQStyleFilter: [步骤4] 输出图像解码完成 (");
                    sb18.append(jCurrentTimeMillis3);
                    sb18.append("ms)");
                    StringBuilder sb19 = new StringBuilder();
                    sb19.append("WQStyleFilter: 总耗时: ");
                    sb19.append(jCurrentTimeMillis4);
                    String str10 = str7;
                    sb19.append(str10);
                    StringBuilder sb110 = new StringBuilder();
                    sb110.append("WQStyleFilter: - FFmpeg处理: ");
                    sb110.append(jCurrentTimeMillis);
                    sb110.append(str10);
                    StringBuilder sb111 = new StringBuilder();
                    sb111.append("WQStyleFilter: - 图像解码: ");
                    sb111.append(jCurrentTimeMillis3);
                    sb111.append(str10);
                }
                if (str3 == null) {
                    file2.delete();
                }
                return new FilterResult(true, bitmapDecodeFile, null, jCurrentTimeMillis4);
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            str4 = TAG;
        }
    }

    public FilterResult applyStyleFilterFromBitmap(Bitmap bitmap, String str, String str2, boolean z) {
        Throwable th;
        File fileCopyAssetToTemp;
        File file;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("lutAssetPath=");
            sb.append(str);
            sb.append(", outputPath=");
            sb.append(str2);
        }
        if (!this.isAuthorized) {
            if (z) {
                Log.e(TAG, "SDK未授权");
            }
            return new FilterResult(false, null, "SDK未授权", 0L);
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return new FilterResult(false, null, "输入位图为空或已回收", 0L);
        }
        if (str == null || str.isEmpty()) {
            return new FilterResult(false, null, "lutAssetPath 不能为空", 0L);
        }
        File file2 = null;
        boolean z2 = false;
        try {
            File file3 = new File(this.context.getCacheDir(), "wqsf_input_" + uniqueSuffix() + pi5.c0);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    if (z) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("wqsf_input 写入: ");
                        sb2.append(file3.getAbsolutePath());
                        sb2.append(" size=");
                        sb2.append(file3.length());
                    }
                    File lutFromCache = getLutFromCache(str);
                    if (lutFromCache == null || !lutFromCache.exists()) {
                        fileCopyAssetToTemp = copyAssetToTemp(str, z);
                        if (fileCopyAssetToTemp == null) {
                            if (file3.exists()) {
                                file3.delete();
                            }
                            return new FilterResult(false, null, "无法复制LUT文件: " + str, 0L);
                        }
                    } else {
                        z2 = true;
                        fileCopyAssetToTemp = lutFromCache;
                    }
                    if (str2 != null) {
                        file = new File(str2);
                    } else {
                        file = new File(this.context.getCacheDir(), "wqsf_output_" + uniqueSuffix() + pi5.c0);
                    }
                    int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                    String str3 = "-y -threads " + iAvailableProcessors + " -filter_threads " + iAvailableProcessors + " -i " + file3.getAbsolutePath() + " -vf lut3d=" + fileCopyAssetToTemp.getAbsolutePath() + " -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file.getAbsolutePath();
                    if (z) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("FFmpeg cmd: ");
                        sb3.append(str3);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str3);
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    if (z) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("FFmpeg done in ");
                        sb4.append(jCurrentTimeMillis3);
                        sb4.append("ms, rc=");
                        sb4.append(fFmpegSessionExecute.getReturnCode());
                    }
                    try {
                        if (file3.exists()) {
                            file3.delete();
                        }
                    } catch (Throwable unused2) {
                    }
                    if (!z2) {
                        try {
                            fileCopyAssetToTemp.delete();
                        } catch (Throwable unused3) {
                        }
                    }
                    if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                        return new FilterResult(false, null, "FFmpeg执行失败: " + fFmpegSessionExecute.getFailStackTrace(), 0L);
                    }
                    if (!file.exists()) {
                        return new FilterResult(false, null, "输出文件不存在", 0L);
                    }
                    Bitmap bitmapDecodeBitmapDefensive = decodeBitmapDefensive(file.getAbsolutePath(), z);
                    if (bitmapDecodeBitmapDefensive == null) {
                        if (str2 == null && file.exists()) {
                            file.delete();
                        }
                        return new FilterResult(false, null, "无法解码输出图像", 0L);
                    }
                    if (str2 == null) {
                        try {
                            file.delete();
                        } catch (Throwable unused4) {
                        }
                    }
                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (z) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("applyStyleFilterFromBitmap 总耗时 ");
                        sb5.append(jCurrentTimeMillis4);
                        sb5.append("ms");
                    }
                    return new FilterResult(true, bitmapDecodeBitmapDefensive, null, jCurrentTimeMillis4);
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused5) {
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                file2 = file3;
                if (z) {
                    Log.e(TAG, "applyStyleFilterFromBitmap 异常: " + th.getMessage(), th);
                }
                if (file2 != null && file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused6) {
                    }
                }
                if (0 == 0 && file2 != 0 && file2.exists()) {
                    try {
                        file2.delete();
                    } catch (Throwable unused7) {
                    }
                }
                return new FilterResult(false, null, "异常: " + th.getMessage(), 0L);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public String copyAssetImageToCache(String str) {
        String str2 = pi5.c0;
        try {
            String lowerCase = str.toLowerCase();
            if (!lowerCase.endsWith(pi5.c0) && !lowerCase.endsWith(pi5.d0)) {
                str2 = ".png";
            }
            File file = new File(this.context.getCacheDir(), "temp_input_" + uniqueSuffix() + str2);
            InputStream inputStreamOpen = this.context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    inputStreamOpen.close();
                    return file.getAbsolutePath();
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            Log.e(TAG, "WQStyleFilter: 复制图像到缓存失败: " + str + ", " + e.getMessage());
            return null;
        }
    }

    public boolean deleteTempFile(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    public int getLoadedLutCount() {
        return this.allLutFilesCache.size();
    }

    public List<String> getLutFilterNames() {
        return !this.cachedFilterNames.isEmpty() ? new ArrayList(this.cachedFilterNames) : getLutFilterNamesInternal(this.lutAssetFolder);
    }

    public boolean isAllLutsLoaded() {
        return this.allLutsLoaded && !this.allLutFilesCache.isEmpty();
    }

    public boolean isAuthorized() {
        return this.isAuthorized;
    }

    public Bitmap loadBitmapFromAssets(String str) {
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(str);
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (IOException e) {
            Log.e(TAG, "WQStyleFilter: 加载图像失败: " + str + ", " + e.getMessage());
            return null;
        }
    }

    public String saveBitmapToDocuments(Bitmap bitmap, String str) {
        try {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory.mkdirs();
            }
            File file = new File(externalStoragePublicDirectory, "style_filter_" + str + j43.m + String.valueOf(System.currentTimeMillis()) + pi5.c0);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Log.i(TAG, "WQStyleFilter: 已保存到: " + file.getAbsolutePath());
            return file.getAbsolutePath();
        } catch (Exception e) {
            Log.e(TAG, "WQStyleFilter: 保存图像失败: " + e.getMessage());
            return null;
        }
    }

    public WQStyleFilter(Context context, String str, boolean z) {
        this.isAuthorized = false;
        this.whitelistPatterns = new HashSet();
        this.cachedLutFile = null;
        this.cachedLutAssetPath = null;
        this.cachedJpegInputFile = null;
        this.cachedInputImagePath = null;
        this.cachedImageWidth = 0;
        this.cachedImageHeight = 0;
        this.allLutFilesCache = new HashMap();
        this.allLutsLoaded = false;
        this.lutAssetFolder = "lut/formated-luts";
        this.cachedFilterNames = new ArrayList();
        this.isDebugMode = false;
        this.context = context.getApplicationContext();
        this.lutAssetFolder = str;
        this.isDebugMode = z;
        loadWhitelist();
        checkAuthorization();
        if (this.isAuthorized) {
            int iPreloadAllLutFilesInternal = preloadAllLutFilesInternal(str, z);
            this.cachedFilterNames = getLutFilterNamesInternal(str);
            if (z) {
                StringBuilder sb = new StringBuilder();
                sb.append("WQStyleFilter: 初始化完成，已加载 ");
                sb.append(iPreloadAllLutFilesInternal);
                sb.append(" 个LUT文件, ");
                sb.append(this.cachedFilterNames.size());
                sb.append(" 个滤镜名称");
            }
            preInitializeFFmpeg(z);
        }
    }

    public WatermarkResult addWatermarkBlocking(String str, String str2, String str3, WatermarkPosition watermarkPosition, int i, boolean z) {
        boolean z2;
        File file;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("inputImagePath: ");
            sb.append(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("watermarkImagePath: ");
            sb2.append(str2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("outputPath: ");
            sb3.append(str3);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("position: ");
            sb4.append(watermarkPosition);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("margin: ");
            sb5.append(i);
        }
        if (!this.isAuthorized) {
            if (z) {
                Log.e(TAG, "SDK未授权");
            }
            return new WatermarkResult(false, null, "SDK未授权: 应用包名不在白名单中", 0L);
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            if (z) {
                Log.e(TAG, "输入文件不存在: " + str);
            }
            return new WatermarkResult(false, null, "输入文件不存在: " + str, 0L);
        }
        if (!new File(str2).exists()) {
            if (z) {
                Log.e(TAG, "水印文件不存在: " + str2);
            }
            return new WatermarkResult(false, null, "水印文件不存在: " + str2, 0L);
        }
        try {
            String lowerCase = str.toLowerCase();
            if (lowerCase.endsWith(pi5.c0) || lowerCase.endsWith(pi5.d0)) {
                z2 = false;
            } else {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
                if (bitmapDecodeFile == null) {
                    return new WatermarkResult(false, null, "无法解码输入图像: " + str, 0L);
                }
                File file3 = new File(this.context.getCacheDir(), "temp_watermark_input_" + uniqueSuffix() + pi5.c0);
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                fileOutputStream.close();
                bitmapDecodeFile.recycle();
                if (z) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("JPEG输入文件: ");
                    sb6.append(file3.getAbsolutePath());
                }
                file2 = file3;
                z2 = true;
            }
            if (str3 != null) {
                file = new File(str3);
            } else {
                file = new File(this.context.getCacheDir(), "watermark_output_" + uniqueSuffix() + pi5.c0);
            }
            String strBuildOverlayFilter = buildOverlayFilter(watermarkPosition, i);
            if (z) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append("Overlay滤镜: ");
                sb7.append(strBuildOverlayFilter);
            }
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            String str4 = "-y -threads " + iAvailableProcessors + " -i " + file2.getAbsolutePath() + " -i " + str2 + " -filter_complex \"" + strBuildOverlayFilter + "\" -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file.getAbsolutePath();
            if (z) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("FFmpeg命令: ");
                sb8.append(str4);
            }
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str4);
            if (z) {
                StringBuilder sb9 = new StringBuilder();
                sb9.append("FFmpeg执行完成, ReturnCode: ");
                sb9.append(fFmpegSessionExecute.getReturnCode());
                StringBuilder sb10 = new StringBuilder();
                sb10.append("Duration: ");
                sb10.append(fFmpegSessionExecute.getDuration());
                sb10.append("ms");
            }
            if (z2) {
                file2.delete();
            }
            if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                String failStackTrace = fFmpegSessionExecute.getFailStackTrace();
                if (z) {
                    Log.e(TAG, "FFmpeg执行失败: " + failStackTrace);
                }
                return new WatermarkResult(false, null, "FFmpeg执行失败: " + failStackTrace, 0L);
            }
            if (!file.exists()) {
                return new WatermarkResult(false, null, "输出文件不存在", 0L);
            }
            Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile2 == null) {
                return new WatermarkResult(false, null, "无法加载输出图像", 0L);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append("水印添加成功, 处理时间: ");
                sb11.append(jCurrentTimeMillis2);
                sb11.append("ms");
            }
            if (str3 == null) {
                file.delete();
            }
            return new WatermarkResult(true, bitmapDecodeFile2, null, jCurrentTimeMillis2);
        } catch (Exception e) {
            if (z) {
                Log.e(TAG, "添加水印时出错: " + e.getMessage());
            }
            return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
        }
    }

    public WatermarkResult addWatermarkFromFileWithScale(String str, String str2, String str3, WatermarkPosition watermarkPosition, int i, float f, boolean z) {
        File file = null;
        try {
            if (!new File(str).exists()) {
                return new WatermarkResult(false, null, "输入文件不存在: " + str, 0L);
            }
            try {
                File fileCopyAssetToTemp = copyAssetToTemp(str2, z);
                try {
                    if (fileCopyAssetToTemp != null) {
                        WatermarkResult watermarkResultAddWatermarkWithScaleBlocking = addWatermarkWithScaleBlocking(str, fileCopyAssetToTemp.getAbsolutePath(), str3, watermarkPosition, i, f, z);
                        fileCopyAssetToTemp.delete();
                        return watermarkResultAddWatermarkWithScaleBlocking;
                    }
                    return new WatermarkResult(false, null, "无法复制水印图像: " + str2, 0L);
                } catch (Exception e) {
                    e = e;
                    file = fileCopyAssetToTemp;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (file != null) {
            file.delete();
        }
        return new WatermarkResult(false, null, "异常: " + e.getMessage(), 0L);
    }

    public FilterResult applyStyleFilterBlocking(String str, String str2, String str3, boolean z) {
        File file;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("lutAssetPath: ");
            sb.append(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("inputImagePath: ");
            sb2.append(str2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("outputPath: ");
            sb3.append(str3);
        }
        if (!this.isAuthorized) {
            if (z) {
                Log.e(TAG, "SDK未授权");
            }
            return new FilterResult(false, null, "SDK未授权: 应用包名不在白名单中", 0L);
        }
        File file2 = new File(str2);
        if (z) {
            if (file2.exists()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("输入文件存在, 大小: ");
                sb4.append(file2.length());
                sb4.append(" bytes");
            } else {
                Log.w(TAG, "输入文件路径暂不存在(将由防御式解码重试): " + str2);
            }
        }
        try {
            Bitmap bitmapDecodeBitmapDefensive = decodeBitmapDefensive(str2, z);
            if (bitmapDecodeBitmapDefensive == null) {
                if (z) {
                    Log.e(TAG, "无法解码输入图像: " + str2);
                }
                return new FilterResult(false, null, "无法解码输入图像: " + str2, 0L);
            }
            if (z) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append("输入图像尺寸: ");
                sb5.append(bitmapDecodeBitmapDefensive.getWidth());
                sb5.append("x");
                sb5.append(bitmapDecodeBitmapDefensive.getHeight());
            }
            File file3 = new File(this.context.getCacheDir(), "temp_input_" + uniqueSuffix() + pi5.c0);
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            bitmapDecodeBitmapDefensive.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
            fileOutputStream.close();
            bitmapDecodeBitmapDefensive.recycle();
            if (z) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("JPEG输入文件: ");
                sb6.append(file3.getAbsolutePath());
                sb6.append(", 大小: ");
                sb6.append(file3.length());
                sb6.append(" bytes");
            }
            File fileCopyAssetToTemp = copyAssetToTemp(str, z);
            if (fileCopyAssetToTemp == null) {
                if (z) {
                    Log.e(TAG, "无法复制LUT文件: " + str);
                }
                return new FilterResult(false, null, "无法复制LUT文件: " + str, 0L);
            }
            if (z) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append("LUT文件已复制到: ");
                sb7.append(fileCopyAssetToTemp.getAbsolutePath());
                sb7.append(", 大小: ");
                sb7.append(fileCopyAssetToTemp.length());
                sb7.append(" bytes");
            }
            if (str3 != null) {
                file = new File(str3);
            } else {
                file = new File(this.context.getCacheDir(), "style_filter_output_" + uniqueSuffix() + pi5.c0);
            }
            if (z) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("输出文件路径: ");
                sb8.append(file.getAbsolutePath());
            }
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            if (z) {
                StringBuilder sb9 = new StringBuilder();
                sb9.append("可用CPU核心数: ");
                sb9.append(iAvailableProcessors);
            }
            String str4 = "-y -threads " + iAvailableProcessors + " -filter_threads " + iAvailableProcessors + " -i " + file3.getAbsolutePath() + " -vf lut3d=" + fileCopyAssetToTemp.getAbsolutePath() + " -c:v mjpeg -q:v 2 -threads " + iAvailableProcessors + f.z + file.getAbsolutePath();
            if (z) {
                StringBuilder sb10 = new StringBuilder();
                sb10.append("FFmpeg命令: ");
                sb10.append(str4);
            }
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str4);
            if (z) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append("ReturnCode: ");
                sb11.append(fFmpegSessionExecute.getReturnCode());
                StringBuilder sb12 = new StringBuilder();
                sb12.append("Duration: ");
                sb12.append(fFmpegSessionExecute.getDuration());
                sb12.append("ms");
                String output = fFmpegSessionExecute.getOutput();
                if (output != null && output.length() > 0) {
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append("FFmpeg Output: ");
                    if (output.length() > 500) {
                        output = output.substring(0, 500) + "...";
                    }
                    sb13.append(output);
                }
                String failStackTrace = fFmpegSessionExecute.getFailStackTrace();
                if (failStackTrace != null && failStackTrace.length() > 0) {
                    Log.e(TAG, "FFmpeg FailStackTrace: " + failStackTrace);
                }
            }
            boolean zDelete = fileCopyAssetToTemp.delete();
            if (z) {
                StringBuilder sb14 = new StringBuilder();
                sb14.append("临时LUT文件删除: ");
                sb14.append(zDelete);
            }
            boolean zDelete2 = file3.delete();
            if (z) {
                StringBuilder sb15 = new StringBuilder();
                sb15.append("临时JPEG输入文件删除: ");
                sb15.append(zDelete2);
            }
            if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                String failStackTrace2 = fFmpegSessionExecute.getFailStackTrace();
                if (z) {
                    Log.e(TAG, "FFmpeg执行失败: " + failStackTrace2);
                }
                return new FilterResult(false, null, "FFmpeg执行失败: " + failStackTrace2, 0L);
            }
            if (!file.exists()) {
                if (z) {
                    Log.e(TAG, "输出文件不存在: " + file.getAbsolutePath());
                }
                return new FilterResult(false, null, "输出文件不存在", 0L);
            }
            if (z) {
                StringBuilder sb16 = new StringBuilder();
                sb16.append("输出文件存在, 大小: ");
                sb16.append(file.length());
                sb16.append(" bytes");
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
            if (bitmapDecodeFile == null) {
                if (z) {
                    Log.e(TAG, "无法解码输出图像");
                }
                return new FilterResult(false, null, "无法加载输出图像", 0L);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (z) {
                StringBuilder sb17 = new StringBuilder();
                sb17.append("输出图像加载成功: ");
                sb17.append(bitmapDecodeFile.getWidth());
                sb17.append("x");
                sb17.append(bitmapDecodeFile.getHeight());
                StringBuilder sb18 = new StringBuilder();
                sb18.append("总处理时间: ");
                sb18.append(jCurrentTimeMillis2);
                sb18.append("ms");
            }
            if (str3 == null) {
                boolean zDelete3 = file.delete();
                if (z) {
                    StringBuilder sb19 = new StringBuilder();
                    sb19.append("临时输出文件删除: ");
                    sb19.append(zDelete3);
                }
            }
            return new FilterResult(true, bitmapDecodeFile, null, jCurrentTimeMillis2);
        } catch (Exception e) {
            if (z) {
                Log.e(TAG, "应用滤镜时出错: " + e.getMessage());
                e.printStackTrace();
            }
            return new FilterResult(false, null, "异常: " + e.getMessage(), 0L);
        }
    }

    public List<String> getLutFilterNames(String str) {
        if (str.equals(this.lutAssetFolder) && !this.cachedFilterNames.isEmpty()) {
            return new ArrayList(this.cachedFilterNames);
        }
        return getLutFilterNamesInternal(str);
    }

    private File copyAssetToTemp(String str) {
        return copyAssetToTemp(str, false);
    }

    public WatermarkResult addWatermarkFromAssets(String str, String str2) {
        return addWatermarkFromAssets(str, str2, WatermarkPosition.BOTTOM_CENTER, 100, false);
    }

    public FilterResult applyStyleFilterFromBitmap(Bitmap bitmap, String str) {
        return applyStyleFilterFromBitmap(bitmap, str, null, false);
    }
}
