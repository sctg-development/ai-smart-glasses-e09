package defpackage;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes5.dex */
public class mhb {
    public static final String a = "OfflineFileUtils";

    public static void convertPCMToMP3(File file, File file2) {
        if (file == null || file2 == null) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        String absolutePath2 = file2.getAbsolutePath();
        if (!ReturnCode.isSuccess(FFmpegKit.execute(String.format("-y -f s16le -ar %d -ac 1 -i %s %s", Integer.valueOf(sf0.o), absolutePath, absolutePath2)).getReturnCode())) {
            Log.e(a, "PCM 转换为 MP3 失败");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("PCM 转换为 MP3 成功:");
        sb.append(absolutePath2);
    }

    public static File createMP3File(Context context) {
        File file = new File(context.getExternalFilesDir("offline").getAbsolutePath());
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, System.currentTimeMillis() + ".mp3");
    }

    public static void deleteAllFiles(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                StringBuilder sb = new StringBuilder();
                sb.append("deleteAllFiles: 进入子目录: ");
                sb.append(file2.getAbsolutePath());
                deleteAllFiles(file2);
            }
            file2.delete();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("deleteAllFiles success: ");
            sb2.append(file2.getAbsolutePath());
        }
        boolean zDelete = file.delete();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("deleteAllFiles: ");
        sb3.append(file.getAbsolutePath());
        sb3.append(" result: ");
        sb3.append(zDelete);
    }

    public static long getAvailableSpace(File file) {
        if (file == null || !file.exists()) {
            return -1L;
        }
        return new StatFs(file.getAbsolutePath()).getAvailableBytes();
    }

    public static String getLanguageFromZipFileName(String str) {
        if (str != null && !str.isEmpty()) {
            if (dpg.getLanguageSupport().contains(str.replace(bib.h, "")) && str.endsWith(bib.h)) {
                return str.replace(bib.h, "");
            }
        }
        return "";
    }

    public static String getSDPath() {
        return (Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : null).toString();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String getTextFromAssets(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        if (context == null || str == null) {
            return null;
        }
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str2 = new String(bArr, StandardCharsets.UTF_8);
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return str2;
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static boolean isBasicResourceZipFile(String str) {
        return str != null && !str.isEmpty() && str.startsWith("base") && str.endsWith(bib.h);
    }

    public static boolean isLanguageResourceZipFile(String str) {
        if (str != null && !str.isEmpty()) {
            if (dpg.getLanguageSupport().contains(str.replace(bib.h, "")) && str.endsWith(bib.h)) {
                return true;
            }
        }
        return false;
    }

    public static byte[] readStream(String str) throws Exception {
        FileInputStream fileInputStream = new FileInputStream(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (-1 == i) {
                byteArrayOutputStream.close();
                fileInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static void writeFile(String str, byte[] bArr) {
        boolean z;
        try {
            File file = new File(str);
            if (file.exists()) {
                z = true;
            } else {
                file.createNewFile();
                z = false;
            }
            FileChannel channel = new FileOutputStream(str, z).getChannel();
            channel.write(ByteBuffer.wrap(bArr));
            channel.force(true);
            channel.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void deleteAllFiles(String str) {
        deleteAllFiles(new File(str));
    }
}
