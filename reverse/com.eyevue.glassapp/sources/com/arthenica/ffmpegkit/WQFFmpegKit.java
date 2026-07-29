package com.arthenica.ffmpegkit;

import android.content.Context;
import android.os.Environment;
import com.arthenica.ffmpegkit.WQFFmpegKit;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class WQFFmpegKit {
    private static final String TAG = "WQFFmpegKit";

    public static class AudioConversionResult {
        private final String errorMessage;
        private final String outputPath;
        private final long processingTime;
        private final boolean success;

        public AudioConversionResult(boolean z, String str, String str2, long j) {
            this.success = z;
            this.outputPath = str;
            this.errorMessage = str2;
            this.processingTime = j;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }

        public String getOutputPath() {
            return this.outputPath;
        }

        public long getProcessingTime() {
            return this.processingTime;
        }

        public boolean isSuccess() {
            return this.success;
        }
    }

    public static AudioConversionResult convertPcmToMp3(String str, String str2, int i) {
        return convertPcmToMp3(str, str2, i, 64, 2);
    }

    public static AudioConversionResult convertToPcm(String str, String str2, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = String.format(Locale.US, "-y -i \"%s\" -f s16le -ar %d -ac 1 \"%s\"", str, Integer.valueOf(i), str2);
            StringBuilder sb = new StringBuilder();
            sb.append("convertToPcm命令: ");
            sb.append(str3);
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str3);
            boolean zIsSuccess = ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode());
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (zIsSuccess) {
                File file = new File(str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("convertToPcm成功, 输出文件大小: ");
                sb2.append(file.length());
                sb2.append(" bytes");
                return new AudioConversionResult(true, str2, null, jCurrentTimeMillis2);
            }
            String output = fFmpegSessionExecute.getOutput();
            android.util.Log.e(TAG, "convertToPcm失败: " + output);
            return new AudioConversionResult(false, null, output, jCurrentTimeMillis2);
        } catch (Exception e) {
            android.util.Log.e(TAG, "convertToPcm异常: " + e.getMessage());
            return new AudioConversionResult(false, null, e.getMessage(), System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }

    public static boolean copyAssetToFile(Context context, String str, File file) {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    fileOutputStream.close();
                    inputStreamOpen.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            android.util.Log.e(TAG, "copyAssetToFile失败: " + e.getMessage());
            return false;
        }
    }

    public static File getDocumentsDir() {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
        if (!externalStoragePublicDirectory.exists()) {
            externalStoragePublicDirectory.mkdirs();
        }
        return externalStoragePublicDirectory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$preInitialize$0() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            FFmpegKit.execute("-version");
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = new StringBuilder();
            sb.append("FFmpeg引擎预初始化完成 (");
            sb.append(jCurrentTimeMillis2);
            sb.append("ms)");
        } catch (Exception e) {
            android.util.Log.w(TAG, "FFmpeg预初始化异常: " + e.getMessage());
        }
    }

    public static void preInitialize() {
        new Thread(new Runnable() { // from class: xnh
            @Override // java.lang.Runnable
            public final void run() {
                WQFFmpegKit.lambda$preInitialize$0();
            }
        }).start();
    }

    public static AudioConversionResult convertPcmToMp3(String str, String str2, int i, int i2, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = String.format(Locale.US, "-y -f s16le -ar %d -ac 1 -i \"%s\" -codec:a libmp3lame -b:a %dk -q:a %d \"%s\"", Integer.valueOf(i), str, Integer.valueOf(i2), Integer.valueOf(i3), str2);
            StringBuilder sb = new StringBuilder();
            sb.append("convertPcmToMp3命令: ");
            sb.append(str3);
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str3);
            boolean zIsSuccess = ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode());
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (zIsSuccess) {
                File file = new File(str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("convertPcmToMp3成功, 输出文件大小: ");
                sb2.append(file.length());
                sb2.append(" bytes");
                return new AudioConversionResult(true, str2, null, jCurrentTimeMillis2);
            }
            String output = fFmpegSessionExecute.getOutput();
            android.util.Log.e(TAG, "convertPcmToMp3失败: " + output);
            return new AudioConversionResult(false, null, output, jCurrentTimeMillis2);
        } catch (Exception e) {
            android.util.Log.e(TAG, "convertPcmToMp3异常: " + e.getMessage());
            return new AudioConversionResult(false, null, e.getMessage(), System.currentTimeMillis() - jCurrentTimeMillis);
        }
    }
}
