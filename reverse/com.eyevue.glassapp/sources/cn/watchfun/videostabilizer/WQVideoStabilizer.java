package cn.watchfun.videostabilizer;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegKitConfig;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.dn4;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class WQVideoStabilizer {
    public final Context a;
    public ProgressCallback d;
    public boolean b = false;
    public final HashSet c = new HashSet();
    public String e = "";

    public static class DeviceCapability {
        public boolean supported = false;
        public int suggestedMaxBorder = 0;
        public int cpuCores = 0;
        public long availableMemoryMB = 0;
        public boolean hardwareEncoderAvailable = false;
        public String performanceLevel = "unsupported";
        public String description = "";

        public String toString() {
            return String.format("支持: %s, 建议尺寸: %d, CPU: %d核, 内存: %dMB, 硬件编码: %s, 等级: %s", this.supported ? "是" : "否", Integer.valueOf(this.suggestedMaxBorder), Integer.valueOf(this.cpuCores), Long.valueOf(this.availableMemoryMB), this.hardwareEncoderAvailable ? "是" : "否", this.performanceLevel);
        }
    }

    public interface ProgressCallback {
        void onProgress(int i, int i2, int i3, float f, String str);
    }

    public static class VideoInfo {
        public boolean valid = false;
        public int width = 0;
        public int height = 0;
        public float fps = 0.0f;
        public int bitrate = 0;
        public long durationMs = 0;
        public boolean hasAudio = false;

        public String toString() {
            return String.format("%dx%d, %.2f fps, %d kbps, %d ms, 音频: %s", Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.fps), Integer.valueOf(this.bitrate), Long.valueOf(this.durationMs), this.hasAudio ? "有" : "无");
        }
    }

    public WQVideoStabilizer(Context context) {
        this.a = context.getApplicationContext();
        b();
        a();
        if (this.b) {
            Log.i("WQVideoStabilization", "WQVideoStabilizer 初始化成功");
        }
    }

    public final void a() {
        String packageName = this.a.getPackageName();
        for (String str : this.c) {
            if (str.endsWith(".*")) {
                if (packageName.startsWith(str.substring(0, str.length() - 2))) {
                    this.b = true;
                    Log.i("WQVideoStabilization", "SDK授权成功 (通配符匹配): ".concat(packageName));
                    return;
                }
            } else if (str.equals(packageName)) {
                this.b = true;
                Log.i("WQVideoStabilization", "SDK授权成功 (精确匹配): " + packageName);
                return;
            }
        }
        Log.e("WQVideoStabilization", "SDK授权失败: " + packageName + " 不在白名单中");
        this.b = false;
    }

    public final void b() {
        try {
            int identifier = this.a.getResources().getIdentifier("package_whitelist", "raw", "cn.watchfun.videostabilizer");
            if (identifier != 0) {
                InputStream inputStreamOpenRawResource = this.a.getResources().openRawResource(identifier);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        inputStreamOpenRawResource.close();
                        this.c.size();
                        return;
                    } else {
                        String strTrim = line.trim();
                        if (!strTrim.isEmpty() && !strTrim.startsWith("#")) {
                            this.c.add(strTrim);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Log.w("WQVideoStabilization", "从AAR资源加载白名单失败: " + e.getMessage());
        }
        try {
            int identifier2 = this.a.getResources().getIdentifier("package_whitelist", "raw", this.a.getPackageName());
            if (identifier2 != 0) {
                InputStream inputStreamOpenRawResource2 = this.a.getResources().openRawResource(identifier2);
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource2));
                while (true) {
                    String line2 = bufferedReader2.readLine();
                    if (line2 == null) {
                        bufferedReader2.close();
                        inputStreamOpenRawResource2.close();
                        this.c.size();
                        return;
                    } else {
                        String strTrim2 = line2.trim();
                        if (!strTrim2.isEmpty() && !strTrim2.startsWith("#")) {
                            this.c.add(strTrim2);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            Log.w("WQVideoStabilization", "从应用资源加载白名单失败: " + e2.getMessage());
        }
        Log.w("WQVideoStabilization", "无法加载白名单文件，使用默认白名单");
        this.c.add("cn.watchfun.*");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0103  */
    /* JADX WARN: Code duplicated, block: B:27:0x0106  */
    /* JADX WARN: Code duplicated, block: B:30:0x0119  */
    /* JADX WARN: Code duplicated, block: B:31:0x011c  */
    /* JADX WARN: Code duplicated, block: B:33:0x011f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0121  */
    /* JADX WARN: Code duplicated, block: B:36:0x0124  */
    /* JADX WARN: Code duplicated, block: B:37:0x0127  */
    /* JADX WARN: Code duplicated, block: B:39:0x012a  */
    /* JADX WARN: Code duplicated, block: B:40:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0134  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x013d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:49:0x0146  */
    /* JADX WARN: Code duplicated, block: B:52:0x014c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0177  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:59:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x018c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0199  */
    public DeviceCapability checkDeviceCapability() {
        boolean z;
        String str;
        int i;
        int i2;
        DeviceCapability deviceCapability = new DeviceCapability();
        for (String str2 : Build.SUPPORTED_ABIS) {
            if ("arm64-v8a".equals(str2)) {
                Log.i("WQVideoStabilization", "设备支持arm64-v8a架构");
                deviceCapability.cpuCores = Runtime.getRuntime().availableProcessors();
                Log.i("WQVideoStabilization", "CPU核心数: " + deviceCapability.cpuCores);
                long jMaxMemory = Runtime.getRuntime().maxMemory() / 1048576;
                deviceCapability.availableMemoryMB = jMaxMemory;
                Log.i("WQVideoStabilization", "可用内存: " + jMaxMemory + " MB");
                try {
                    File file = new File(this.a.getCacheDir(), "hw_test_" + System.currentTimeMillis() + ".mp4");
                    String str3 = String.format("-f lavfi -i testsrc=duration=0.1:size=320x240:rate=30 -vf format=nv12 -c:v h264_mediacodec -b:v 1M -y %s", file.getAbsolutePath());
                    Log.i("WQVideoStabilization", "测试硬件编码器...");
                    boolean zIsSuccess = ReturnCode.isSuccess(FFmpegKit.execute(str3).getReturnCode());
                    if (file.exists()) {
                        file.delete();
                    }
                    if (zIsSuccess) {
                        Log.i("WQVideoStabilization", "h264_mediacodec 硬件编码器可用");
                    } else {
                        boolean zIsSuccess2 = ReturnCode.isSuccess(FFmpegKit.execute(String.format("-f lavfi -i testsrc=duration=0.1:size=320x240:rate=30 -vf format=nv12 -c:v hevc_mediacodec -b:v 1M -y %s", file.getAbsolutePath())).getReturnCode());
                        if (file.exists()) {
                            file.delete();
                        }
                        if (!zIsSuccess2) {
                            Log.w("WQVideoStabilization", "硬件编码器不可用");
                            z = false;
                            deviceCapability.hardwareEncoderAvailable = z;
                            if (z) {
                                str = "可用";
                            } else {
                                str = "不可用";
                            }
                            Log.i("WQVideoStabilization", "硬件编码器: ".concat(str));
                            i = deviceCapability.cpuCores;
                            if (i >= 8) {
                                i2 = 40;
                            } else if (i >= 6) {
                                i2 = 30;
                            } else if (i >= 4) {
                                i2 = 20;
                            } else if (i >= 2) {
                                i2 = 10;
                            } else {
                                i2 = 0;
                            }
                            if (jMaxMemory >= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                                i2 += 30;
                            } else if (jMaxMemory >= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                                i2 += 20;
                            } else if (jMaxMemory >= 1024) {
                                i2 += 10;
                            }
                            if (deviceCapability.hardwareEncoderAvailable) {
                                i2 += 30;
                            }
                            Log.i("WQVideoStabilization", "设备性能评分: " + i2 + "/100");
                            if (i2 >= 70) {
                                deviceCapability.supported = true;
                                deviceCapability.suggestedMaxBorder = 1080;
                                deviceCapability.performanceLevel = "high";
                                deviceCapability.description = "高性能设备，支持1080p视频稳定处理";
                            } else if (i2 >= 50) {
                                deviceCapability.supported = true;
                                deviceCapability.suggestedMaxBorder = 720;
                                deviceCapability.performanceLevel = FirebaseAnalytics.d.N;
                                deviceCapability.description = "中等性能设备，建议使用720p以获得更好的处理速度";
                            } else if (i2 >= 30) {
                                deviceCapability.supported = true;
                                deviceCapability.suggestedMaxBorder = 720;
                                deviceCapability.performanceLevel = "low";
                                deviceCapability.description = "低性能设备，处理速度较慢，建议使用720p";
                            } else {
                                deviceCapability.supported = false;
                                deviceCapability.suggestedMaxBorder = 0;
                                deviceCapability.performanceLevel = "unsupported";
                                deviceCapability.description = "设备性能不足，不建议进行视频稳定处理";
                            }
                            Log.i("WQVideoStabilization", "设备能力检测结果: " + deviceCapability.toString());
                            return deviceCapability;
                        }
                        Log.i("WQVideoStabilization", "hevc_mediacodec 硬件编码器可用");
                    }
                    z = true;
                } catch (Exception e) {
                    Log.e("WQVideoStabilization", "检测硬件编码器异常: " + e.getMessage());
                }
                deviceCapability.hardwareEncoderAvailable = z;
                if (z) {
                    str = "可用";
                } else {
                    str = "不可用";
                }
                Log.i("WQVideoStabilization", "硬件编码器: ".concat(str));
                i = deviceCapability.cpuCores;
                if (i >= 8) {
                    i2 = 40;
                } else if (i >= 6) {
                    i2 = 30;
                } else if (i >= 4) {
                    i2 = 20;
                } else if (i >= 2) {
                    i2 = 10;
                } else {
                    i2 = 0;
                }
                if (jMaxMemory >= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                    i2 += 30;
                } else if (jMaxMemory >= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                    i2 += 20;
                } else if (jMaxMemory >= 1024) {
                    i2 += 10;
                }
                if (deviceCapability.hardwareEncoderAvailable) {
                    i2 += 30;
                }
                Log.i("WQVideoStabilization", "设备性能评分: " + i2 + "/100");
                if (i2 >= 70) {
                    deviceCapability.supported = true;
                    deviceCapability.suggestedMaxBorder = 1080;
                    deviceCapability.performanceLevel = "high";
                    deviceCapability.description = "高性能设备，支持1080p视频稳定处理";
                } else if (i2 >= 50) {
                    deviceCapability.supported = true;
                    deviceCapability.suggestedMaxBorder = 720;
                    deviceCapability.performanceLevel = FirebaseAnalytics.d.N;
                    deviceCapability.description = "中等性能设备，建议使用720p以获得更好的处理速度";
                } else if (i2 >= 30) {
                    deviceCapability.supported = true;
                    deviceCapability.suggestedMaxBorder = 720;
                    deviceCapability.performanceLevel = "low";
                    deviceCapability.description = "低性能设备，处理速度较慢，建议使用720p";
                } else {
                    deviceCapability.supported = false;
                    deviceCapability.suggestedMaxBorder = 0;
                    deviceCapability.performanceLevel = "unsupported";
                    deviceCapability.description = "设备性能不足，不建议进行视频稳定处理";
                }
                Log.i("WQVideoStabilization", "设备能力检测结果: " + deviceCapability.toString());
                return deviceCapability;
            }
        }
        deviceCapability.supported = false;
        deviceCapability.suggestedMaxBorder = 0;
        deviceCapability.performanceLevel = "unsupported";
        deviceCapability.description = "设备CPU架构不支持视频稳定功能（需要arm64-v8a）";
        Log.w("WQVideoStabilization", "设备不支持arm64-v8a架构，视频稳定功能不可用");
        return deviceCapability;
    }

    public boolean convertToMp4(String str, String str2) {
        if (!this.b) {
            this.e = "SDK未授权";
            return false;
        }
        String str3 = String.format("-i %s -c:v libx264 -preset medium -crf 23 -c:a aac -b:a 128k %s", str, str2);
        Log.i("WQVideoStabilization", "转换命令: " + str3);
        FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str3);
        boolean zIsSuccess = ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode());
        if (!zIsSuccess) {
            String str4 = "转换失败: " + fFmpegSessionExecute.getLogsAsString();
            this.e = str4;
            Log.e("WQVideoStabilization", str4);
        }
        return zIsSuccess;
    }

    public boolean createComparisonVideo(String str, String str2, String str3) {
        if (!this.b) {
            this.e = "SDK未授权";
            return false;
        }
        Log.i("WQVideoStabilization", "创建对比视频...");
        String str4 = String.format("-i %s -i %s -filter_complex \"[0:v]scale=640:480:force_original_aspect_ratio=decrease,setsar=1,pad=640:480:(ow-iw)/2:(oh-ih)/2:black[left];[1:v]scale=640:480:force_original_aspect_ratio=decrease,setsar=1,pad=640:480:(ow-iw)/2:(oh-ih)/2:black[right];[left][right]hstack=inputs=2\" -c:v libx264 -preset fast -c:a aac -y %s", str, str2, str3);
        Log.i("WQVideoStabilization", "对比视频命令: " + str4);
        FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str4);
        boolean zIsSuccess = ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode());
        if (!zIsSuccess) {
            String str5 = "创建对比视频失败: " + fFmpegSessionExecute.getLogsAsString();
            this.e = str5;
            Log.e("WQVideoStabilization", str5);
        }
        return zIsSuccess;
    }

    public void destroy() {
        Log.i("WQVideoStabilization", "WQVideoStabilizer 已销毁");
    }

    public String getLastError() {
        return this.e;
    }

    public VideoInfo getVideoInfo(String str) {
        VideoInfo videoInfo = new VideoInfo();
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(20);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(16);
            if (strExtractMetadata != null) {
                videoInfo.width = Integer.parseInt(strExtractMetadata);
            }
            if (strExtractMetadata2 != null) {
                videoInfo.height = Integer.parseInt(strExtractMetadata2);
            }
            if (strExtractMetadata3 != null) {
                videoInfo.durationMs = Long.parseLong(strExtractMetadata3);
            }
            if (strExtractMetadata4 != null) {
                videoInfo.bitrate = Integer.parseInt(strExtractMetadata4) / 1000;
            }
            videoInfo.hasAudio = "yes".equals(strExtractMetadata5);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(25);
            if (strExtractMetadata6 != null) {
                videoInfo.fps = Float.parseFloat(strExtractMetadata6);
            } else {
                videoInfo.fps = 30.0f;
            }
            videoInfo.valid = videoInfo.width > 0 && videoInfo.height > 0;
            mediaMetadataRetriever.release();
            Log.i("WQVideoStabilization", "视频信息: " + videoInfo.toString());
        } catch (Exception e) {
            Log.e("WQVideoStabilization", "获取视频信息失败: " + e.getMessage());
            videoInfo.valid = false;
        }
        return videoInfo;
    }

    public boolean isAuthorized() {
        return this.b;
    }

    public void setProgressCallback(ProgressCallback progressCallback) {
        this.d = progressCallback;
    }

    public boolean stabilizeVideo(String str, String str2, StabilizationMode stabilizationMode) {
        int i;
        String str3;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        float f2;
        int i6;
        int i7 = c.a[stabilizationMode.ordinal()];
        if (i7 == 1) {
            i = 5;
            str3 = "bilinear";
            i2 = 6;
            i3 = 10;
            i4 = 1;
            f = 0.25f;
            i5 = 9;
            f2 = 0.5f;
            i6 = 720;
        } else if (i7 != 2) {
            f2 = 0.1f;
            str3 = dn4.l;
            i2 = 32;
            i = 10;
            i3 = 10;
            i6 = 1080;
            f = 0.3f;
            i5 = 15;
            i4 = 2;
        } else {
            i5 = 12;
            str3 = "bilinear";
            i2 = 6;
            i = 8;
            i6 = 1080;
            f = 0.3f;
            i3 = 15;
            i4 = 2;
            f2 = 0.8f;
        }
        return stabilizeVideoWithParams(str, str2, i, i5, i3, i2, i4, f, f2, 0.0f, str3, "keep", i6, 8);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x012b A[Catch: Exception -> 0x00f7, TryCatch #3 {Exception -> 0x00f7, blocks: (B:23:0x00f3, B:34:0x011f, B:36:0x012b, B:38:0x0131, B:40:0x0137, B:43:0x0142), top: B:91:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0131 A[Catch: Exception -> 0x00f7, TryCatch #3 {Exception -> 0x00f7, blocks: (B:23:0x00f3, B:34:0x011f, B:36:0x012b, B:38:0x0131, B:40:0x0137, B:43:0x0142), top: B:91:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0137 A[Catch: Exception -> 0x00f7, TryCatch #3 {Exception -> 0x00f7, blocks: (B:23:0x00f3, B:34:0x011f, B:36:0x012b, B:38:0x0131, B:40:0x0137, B:43:0x0142), top: B:91:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x013f  */
    /* JADX WARN: Code duplicated, block: B:47:0x01bf A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01e1 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0234 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0239  */
    /* JADX WARN: Code duplicated, block: B:66:0x025f  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ab A[Catch: Exception -> 0x01de, TRY_ENTER, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02db A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x02e4 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02f7 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0356 A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:80:0x036e A[Catch: Exception -> 0x01de, TryCatch #0 {Exception -> 0x01de, blocks: (B:45:0x019c, B:47:0x01bf, B:51:0x01e1, B:53:0x01e9, B:56:0x01f3, B:58:0x0218, B:60:0x021d, B:67:0x0263, B:70:0x02ab, B:72:0x02db, B:74:0x02e4, B:76:0x0321, B:78:0x0356, B:80:0x036e, B:75:0x02f7, B:61:0x0234, B:65:0x023f, B:82:0x0392), top: B:86:0x019c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x01bf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x02ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0356, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x036e, please report this as an issue */
    public boolean stabilizeVideoWithParams(String str, String str2, int i, int i2, int i3, int i4, int i5, float f, float f2, float f3, String str3, String str4, int i6, int i7) {
        String str5;
        String str6;
        File file;
        VideoInfo videoInfo;
        float f4;
        int i8;
        int i9;
        File file2;
        int[] iArr;
        FFmpegSession fFmpegSessionExecute;
        double d;
        int i10;
        StringBuilder sb;
        VideoInfo videoInfo2;
        String str7;
        FFmpegSession fFmpegSessionExecute2;
        long j;
        float f5;
        String absolutePath = str;
        String str8 = "变换命令: ";
        if (!this.b) {
            this.e = "SDK未授权";
            return false;
        }
        Log.i("WQVideoStabilization", "开始稳定视频: " + absolutePath);
        String str9 = "transforms_";
        Log.i("WQVideoStabilization", String.format("参数: shakiness=%d, accuracy=%d, smoothing=%d, stepsize=%d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
        Log.i("WQVideoStabilization", String.format("参数: optzoom=%d, zoomspeed=%.2f, maxzoom=%.2f, zoom=%.2f", Integer.valueOf(i5), Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)));
        Log.i("WQVideoStabilization", String.format("参数: interpol=%s, crop=%s, maxBorder=%d, bitrate=%dMbps", str3, str4, Integer.valueOf(i6), Integer.valueOf(i7)));
        try {
            VideoInfo videoInfo3 = getVideoInfo(str);
            if (!videoInfo3.valid) {
                this.e = "无法获取视频信息";
                return false;
            }
            try {
                if (i6 > 0) {
                    try {
                        try {
                            if (Math.max(videoInfo3.width, videoInfo3.height) > i6) {
                                File cacheDir = this.a.getCacheDir();
                                StringBuilder sb2 = new StringBuilder("temp_resized_");
                                str8 = "变换命令: ";
                                sb2.append(System.currentTimeMillis());
                                sb2.append(".mp4");
                                File file3 = new File(cacheDir, sb2.toString());
                                if (a(absolutePath, file3.getAbsolutePath(), i6, videoInfo3)) {
                                    absolutePath = file3.getAbsolutePath();
                                    videoInfo3 = videoInfo3;
                                    file = file3;
                                    str6 = "WQVideoStabilization";
                                    str9 = str9;
                                    try {
                                        a(0, 0, 100, 100.0f, "视频缩放完成");
                                    } catch (Exception e) {
                                        e = e;
                                        str5 = str6;
                                    }
                                } else {
                                    videoInfo3 = videoInfo3;
                                    file = file3;
                                    str9 = str9;
                                    str6 = "WQVideoStabilization";
                                }
                                videoInfo = getVideoInfo(absolutePath);
                                f4 = 0.0f;
                                if (videoInfo.valid) {
                                    j = videoInfo.durationMs;
                                    if (j > 0) {
                                        f5 = videoInfo.fps;
                                        if (f5 > 0.0f) {
                                            i8 = (int) ((j / 1000.0f) * f5);
                                        } else {
                                            i8 = 1000;
                                        }
                                    } else {
                                        i8 = 1000;
                                    }
                                } else {
                                    i8 = 1000;
                                }
                                i9 = i8;
                                file2 = new File(this.a.getCacheDir(), str9 + System.currentTimeMillis() + ".trf");
                                a(1, 0, i9, 0.0f, "开始检测视频抖动...");
                                String str10 = String.format("-i %s -vf vidstabdetect=shakiness=%d:accuracy=%d:stepsize=%d:mincontrast=0.25:result=%s -f null -", absolutePath, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i4), file2.getAbsolutePath());
                                str5 = str6;
                                Log.i(str5, "检测命令: " + str10);
                                iArr = new int[]{-1};
                                FFmpegKitConfig.enableStatisticsCallback(new a(this, iArr, i9));
                                fFmpegSessionExecute = FFmpegKit.execute(str10);
                                FFmpegKitConfig.enableStatisticsCallback(null);
                                if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                                    String str11 = "检测阶段失败: " + fFmpegSessionExecute.getLogsAsString();
                                    this.e = str11;
                                    Log.e(str5, str11);
                                    a(file, file2);
                                    return false;
                                }
                                if (file2.exists() && file2.length() != 0) {
                                    a(1, i9, i9, 50.0f, "检测完成");
                                    a(2, 0, i9, 50.0f, "正在应用稳定效果...");
                                    if (f2 >= 0.0f || f2 > 0.1d) {
                                        d = f2;
                                        if (d > 0.1d || d >= 5.0d) {
                                            i10 = i5;
                                            f4 = f;
                                        } else {
                                            float f6 = 0.1f * f2;
                                            Log.i(str5, "maxzoom=" + f2 + " 转换为 zoomspeed=" + f6);
                                            f4 = f6;
                                            i10 = i5;
                                        }
                                    } else {
                                        Log.i(str5, "最小裁切模式: maxzoom=" + f2 + ", 强制 optzoom=0, zoomspeed=0");
                                        i10 = 0;
                                    }
                                    sb = new StringBuilder();
                                    sb.append(String.format("input=%s:smoothing=%d:interpol=%s:optzoom=%d:zoomspeed=%.2f:crop=%s:zoom=%.2f", file2.getAbsolutePath(), Integer.valueOf(i3), str3, Integer.valueOf(i10), Float.valueOf(f4), str4, Float.valueOf(f3)));
                                    videoInfo2 = videoInfo3;
                                    if (a(absolutePath, sb.toString(), i7, videoInfo2.hasAudio, str2)) {
                                        Log.i(str5, "硬件编码变换成功");
                                        a(3, i9, i9, 100.0f, "视频稳定完成！");
                                        Log.i(str5, "视频稳定成功: " + str2);
                                        a(file, file2);
                                        return true;
                                    }
                                    Log.i(str5, "使用软件编码进行变换...");
                                    if (videoInfo2.hasAudio) {
                                        str7 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2 -c:v libx264 -preset ultrafast -tune fastdecode -b:v %dM -c:a aac -b:a %dk -ar %d -y %s", absolutePath, sb.toString(), Integer.valueOf(i7), 64, 16000, str2);
                                    } else {
                                        str7 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2 -c:v libx264 -preset ultrafast -tune fastdecode -b:v %dM -an -y %s", absolutePath, sb.toString(), Integer.valueOf(i7), str2);
                                    }
                                    Log.i(str5, str8 + str7);
                                    iArr[0] = -1;
                                    FFmpegKitConfig.enableStatisticsCallback(new b(this, iArr, i9));
                                    fFmpegSessionExecute2 = FFmpegKit.execute(str7);
                                    FFmpegKitConfig.enableStatisticsCallback(null);
                                    a(file, file2);
                                    if (!ReturnCode.isSuccess(fFmpegSessionExecute2.getReturnCode())) {
                                        a(3, i9, i9, 100.0f, "视频稳定完成！");
                                        Log.i(str5, "视频稳定成功: " + str2);
                                        return true;
                                    }
                                    String str12 = "变换阶段失败: " + fFmpegSessionExecute2.getLogsAsString();
                                    this.e = str12;
                                    Log.e(str5, str12);
                                    return false;
                                }
                                this.e = "变换文件创建失败";
                                Log.e(str5, "变换文件创建失败");
                                a(file, file2);
                                return false;
                            }
                            str6 = "WQVideoStabilization";
                        } catch (Exception e2) {
                            e = e2;
                            str6 = "WQVideoStabilization";
                            str5 = str6;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        str6 = "WQVideoStabilization";
                    }
                } else {
                    str6 = "WQVideoStabilization";
                }
                Log.i(str5, "检测命令: " + str10);
                iArr = new int[]{-1};
                FFmpegKitConfig.enableStatisticsCallback(new a(this, iArr, i9));
                fFmpegSessionExecute = FFmpegKit.execute(str10);
                FFmpegKitConfig.enableStatisticsCallback(null);
                if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                    String str13 = "检测阶段失败: " + fFmpegSessionExecute.getLogsAsString();
                    this.e = str13;
                    Log.e(str5, str13);
                    a(file, file2);
                    return false;
                }
                if (file2.exists()) {
                    a(1, i9, i9, 50.0f, "检测完成");
                    a(2, 0, i9, 50.0f, "正在应用稳定效果...");
                    if (f2 >= 0.0f) {
                        d = f2;
                        if (d > 0.1d) {
                            i10 = i5;
                            f4 = f;
                        } else {
                            i10 = i5;
                            f4 = f;
                        }
                    } else {
                        d = f2;
                        if (d > 0.1d) {
                            i10 = i5;
                            f4 = f;
                        } else {
                            i10 = i5;
                            f4 = f;
                        }
                    }
                    sb = new StringBuilder();
                    sb.append(String.format("input=%s:smoothing=%d:interpol=%s:optzoom=%d:zoomspeed=%.2f:crop=%s:zoom=%.2f", file2.getAbsolutePath(), Integer.valueOf(i3), str3, Integer.valueOf(i10), Float.valueOf(f4), str4, Float.valueOf(f3)));
                    videoInfo2 = videoInfo3;
                    if (a(absolutePath, sb.toString(), i7, videoInfo2.hasAudio, str2)) {
                        Log.i(str5, "硬件编码变换成功");
                        a(3, i9, i9, 100.0f, "视频稳定完成！");
                        Log.i(str5, "视频稳定成功: " + str2);
                        a(file, file2);
                        return true;
                    }
                    Log.i(str5, "使用软件编码进行变换...");
                    if (videoInfo2.hasAudio) {
                        str7 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2 -c:v libx264 -preset ultrafast -tune fastdecode -b:v %dM -an -y %s", absolutePath, sb.toString(), Integer.valueOf(i7), str2);
                    } else {
                        str7 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2 -c:v libx264 -preset ultrafast -tune fastdecode -b:v %dM -c:a aac -b:a %dk -ar %d -y %s", absolutePath, sb.toString(), Integer.valueOf(i7), 64, 16000, str2);
                    }
                    Log.i(str5, str8 + str7);
                    iArr[0] = -1;
                    FFmpegKitConfig.enableStatisticsCallback(new b(this, iArr, i9));
                    fFmpegSessionExecute2 = FFmpegKit.execute(str7);
                    FFmpegKitConfig.enableStatisticsCallback(null);
                    a(file, file2);
                    if (!ReturnCode.isSuccess(fFmpegSessionExecute2.getReturnCode())) {
                        a(3, i9, i9, 100.0f, "视频稳定完成！");
                        Log.i(str5, "视频稳定成功: " + str2);
                        return true;
                    }
                    String str14 = "变换阶段失败: " + fFmpegSessionExecute2.getLogsAsString();
                    this.e = str14;
                    Log.e(str5, str14);
                    return false;
                }
                this.e = "变换文件创建失败";
                Log.e(str5, "变换文件创建失败");
                a(file, file2);
                return false;
            } catch (Exception e4) {
                e = e4;
            }
            file = null;
            videoInfo = getVideoInfo(absolutePath);
            f4 = 0.0f;
            if (videoInfo.valid) {
                j = videoInfo.durationMs;
                if (j > 0) {
                    f5 = videoInfo.fps;
                    if (f5 > 0.0f) {
                        i8 = (int) ((j / 1000.0f) * f5);
                    } else {
                        i8 = 1000;
                    }
                } else {
                    i8 = 1000;
                }
            } else {
                i8 = 1000;
            }
            i9 = i8;
            file2 = new File(this.a.getCacheDir(), str9 + System.currentTimeMillis() + ".trf");
            a(1, 0, i9, 0.0f, "开始检测视频抖动...");
            String str15 = String.format("-i %s -vf vidstabdetect=shakiness=%d:accuracy=%d:stepsize=%d:mincontrast=0.25:result=%s -f null -", absolutePath, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i4), file2.getAbsolutePath());
            str5 = str6;
        } catch (Exception e5) {
            e = e5;
            str5 = "WQVideoStabilization";
        }
        String str16 = "稳定处理异常: " + e.getMessage();
        this.e = str16;
        Log.e(str5, str16, e);
        return false;
    }

    public static boolean a(String str, String str2, int i, boolean z, String str3) {
        String str4;
        String str5;
        if (!z) {
            str4 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2,format=nv12 -c:v h264_mediacodec -b:v %dM -an -y %s", str, str2, Integer.valueOf(i), str3);
        } else {
            str4 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2,format=nv12 -c:v h264_mediacodec -b:v %dM -c:a aac -b:a %dk -ar %d -y %s", str, str2, Integer.valueOf(i), 64, 16000, str3);
        }
        Log.i("WQVideoStabilization", "尝试硬件编码变换: " + str4);
        if (ReturnCode.isSuccess(FFmpegKit.execute(str4).getReturnCode())) {
            return true;
        }
        Log.w("WQVideoStabilization", "h264_mediacodec失败，尝试hevc_mediacodec...");
        if (!z) {
            str5 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2,format=nv12 -c:v hevc_mediacodec -b:v %dM -an -y %s", str, str2, Integer.valueOf(i), str3);
        } else {
            str5 = String.format("-threads 0 -i %s -vf vidstabtransform=%s,unsharp=3:3:0.3:3:3:0.2,format=nv12 -c:v hevc_mediacodec -b:v %dM -c:a aac -b:a %dk -ar %d -y %s", str, str2, Integer.valueOf(i), 64, 16000, str3);
        }
        Log.i("WQVideoStabilization", "尝试HEVC硬件编码变换: " + str5);
        return ReturnCode.isSuccess(FFmpegKit.execute(str5).getReturnCode());
    }

    public final boolean a(String str, String str2, int i, VideoInfo videoInfo) {
        float fMax = i / Math.max(videoInfo.width, videoInfo.height);
        int i2 = videoInfo.width;
        int i3 = (((int) (i2 * fMax)) / 2) * 2;
        int i4 = (((int) (videoInfo.height * fMax)) / 2) * 2;
        Log.i("WQVideoStabilization", String.format("缩放视频: %dx%d -> %dx%d", Integer.valueOf(i2), Integer.valueOf(videoInfo.height), Integer.valueOf(i3), Integer.valueOf(i4)));
        a(0, 0, 100, 0.0f, String.format("缩放视频: %dx%d -> %dx%d", Integer.valueOf(videoInfo.width), Integer.valueOf(videoInfo.height), Integer.valueOf(i3), Integer.valueOf(i4)));
        String str3 = String.format("-threads 0 -i %s -vf scale=%d:%d:flags=bilinear,format=nv12 -c:v h264_mediacodec -b:v 10M -c:a copy -y %s", str, Integer.valueOf(i3), Integer.valueOf(i4), str2);
        Log.i("WQVideoStabilization", "尝试h264_mediacodec硬件编码缩放...");
        FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(str3);
        if (ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
            Log.i("WQVideoStabilization", "h264_mediacodec硬件编码缩放成功");
            return true;
        }
        Log.w("WQVideoStabilization", "h264_mediacodec失败: " + fFmpegSessionExecute.getLogsAsString());
        String str4 = String.format("-threads 0 -i %s -vf scale=%d:%d:flags=bilinear,format=nv12 -c:v hevc_mediacodec -b:v 10M -c:a copy -y %s", str, Integer.valueOf(i3), Integer.valueOf(i4), str2);
        Log.i("WQVideoStabilization", "尝试hevc_mediacodec硬件编码缩放...");
        FFmpegSession fFmpegSessionExecute2 = FFmpegKit.execute(str4);
        if (ReturnCode.isSuccess(fFmpegSessionExecute2.getReturnCode())) {
            Log.i("WQVideoStabilization", "hevc_mediacodec硬件编码缩放成功");
            return true;
        }
        Log.w("WQVideoStabilization", "hevc_mediacodec失败: " + fFmpegSessionExecute2.getLogsAsString());
        Log.i("WQVideoStabilization", "硬件编码不可用，使用软件编码ultrafast...");
        return ReturnCode.isSuccess(FFmpegKit.execute(String.format("-threads 0 -i %s -vf scale=%d:%d:flags=bilinear -c:v libx264 -preset ultrafast -crf 18 -c:a copy -y %s", str, Integer.valueOf(i3), Integer.valueOf(i4), str2)).getReturnCode());
    }

    public final void a(int i, int i2, int i3, float f, String str) {
        ProgressCallback progressCallback = this.d;
        if (progressCallback != null) {
            progressCallback.onProgress(i, i2, i3, f, str);
        }
    }

    public static void a(File... fileArr) {
        for (File file : fileArr) {
            if (file != null && file.exists()) {
                file.delete();
            }
        }
    }
}
