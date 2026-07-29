package com.zego.ve;

import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.nrf;
import defpackage.pxf;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
@nrf({"NewApi"})
public class MediaCodecVideoEncoder extends MediaCodec.Callback {
    private static final double BITRATE_CORRECTION_MAX_SCALE = 2.0d;
    private static final double BITRATE_CORRECTION_SEC = 3.0d;
    private static final int BITRATE_CORRECTION_STEPS = 10;
    private static final int COLOR_FormatYUV420Flexible = 2135033992;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final String[] H264_HW_EXCEPTION_MODELS;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String[] H265_HW_EXCEPTION_MODELS;
    private static final String HEVC_MIME_TYPE = "video/hevc";
    private static final String[] HW_BLACKLISTS;
    private static final int MAXIMUM_INITIAL_FPS = 60;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "MediaCodecVideoEncoder";
    private static final int VIDEO_ControlRateCQ = 0;
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static final MediaCodecProperties amlogicH264HwProperties;
    private static int codecErrors;
    private static boolean enableWhitelist;
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private static final MediaCodecProperties exynosC2H264HwProperties;
    private static final MediaCodecProperties exynosC2HEVCHwProperties;
    private static final MediaCodecProperties exynosH264HwProperties;
    private static final MediaCodecProperties exynosHEVCHwProperties;
    private static final MediaCodecProperties exynosVp8HwProperties;
    private static final MediaCodecProperties freescaleH264HwProperties;
    private static final MediaCodecProperties[] h264HwList;
    private static final MediaCodecProperties[] hevcHwList;
    private static Set<String> hwEncoderDisabledTypes = new HashSet();
    private static final MediaCodecProperties intelH264HwProperties;
    private static final MediaCodecProperties intelVp8HwProperties;
    private static final MediaCodecProperties kirin960H264HwProperties;
    private static final MediaCodecProperties kirin960HEVCHwProperties;
    private static final MediaCodecProperties kirinH264HwProperties;
    private static final MediaCodecProperties kirinHEVCHwProperties;
    private static final MediaCodecProperties mstarH264HwProperties;
    private static final MediaCodecProperties mtkC2H264HwProperties;
    private static final MediaCodecProperties mtkC2HEVCHwProperties;
    private static final MediaCodecProperties mtkH264HwProperties;
    private static final MediaCodecProperties mtkHEVCHwProperties;
    private static final MediaCodecProperties nvidiaH264HwProperties;
    private static final MediaCodecProperties qcomC2H264HwProperties;
    private static final MediaCodecProperties qcomC2HEVCHwProperties;
    private static final MediaCodecProperties qcomH264HwProperties;
    private static final MediaCodecProperties qcomHEVCHwProperties;
    private static final MediaCodecProperties qcomVp8HwProperties;
    private static final MediaCodecProperties rkC2H264HwProperties;
    private static final MediaCodecProperties rkC2HEVCHwProperties;
    private static final MediaCodecProperties rkH264HwProperties;
    private static MediaCodecVideoEncoder runningInstance;
    private static final MediaCodecProperties sprdH264HwProperties;
    private static final int[] supportedColorList;
    private static final int[] supportedSurfaceColorList;
    private static final MediaCodecProperties tiH264HwProperties;
    private static final MediaCodecProperties[] vp8HwList;
    private static final MediaCodecProperties winnerH264HwProperties;
    private double bitrateAccumulator;
    private double bitrateAccumulatorMax;
    private int bitrateAdjustmentScaleExp;
    private double bitrateObservationTimeMs;
    private int colorFormat;
    private long forcedKeyFrameMs;
    private int height;
    private ByteBuffer[] inputBuffers;
    private Surface inputSurface;
    private long lastKeyFrameMs;
    private MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    private int originFps;
    private ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;
    private int targetBitrateBps;
    private int targetFps;
    private VideoCodecType type;
    private int width;
    private BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
    private ByteBuffer configData = null;
    private VImage cacheImage = new VImage();
    private boolean isRunning = false;
    private long pthis = 0;

    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    public static class EncoderProperties {
        public final BitrateAdjustmentType bitrateAdjustmentType;
        public final String codecName;
        public final int colorFormat;
        public final int rcMode;
        public final boolean supportedHighProfile;
        public final boolean supportedProfile;

        public EncoderProperties(String str, int i, BitrateAdjustmentType bitrateAdjustmentType, int i2, boolean z, boolean z2) {
            this.codecName = str;
            this.colorFormat = i;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
            this.rcMode = i2;
            this.supportedProfile = z;
            this.supportedHighProfile = z2;
        }
    }

    public static class MediaCodecProperties {
        public final BitrateAdjustmentType bitrateAdjustmentType;
        public final String codecPrefix;
        public final int minSdk;

        public MediaCodecProperties(String str, int i, BitrateAdjustmentType bitrateAdjustmentType) {
            this.codecPrefix = str;
            this.minSdk = i;
            this.bitrateAdjustmentType = bitrateAdjustmentType;
        }
    }

    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i);
    }

    public static class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;
        public final int size;

        public OutputBufferInfo(int i, ByteBuffer byteBuffer, int i2, boolean z, long j) {
            this.index = i;
            this.buffer = byteBuffer;
            this.size = i2;
            this.isKeyFrame = z;
            this.presentationTimestampUs = j;
        }
    }

    public static class VImage {
        private boolean isI420;
        private ByteBuffer uBuffer;
        private int uStride;
        private ByteBuffer vBuffer;
        private int vStride;
        private ByteBuffer yBuffer;
        private int yStride;

        private VImage() {
        }
    }

    public enum VideoCodecType {
        VIDEO_CODEC_H264_AVC,
        VIDEO_CODEC_H264_AVC_MULTILAYER,
        VIDEO_CODEC_H265,
        VIDEO_CODEC_VP8
    }

    static {
        BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
        MediaCodecProperties mediaCodecProperties = new MediaCodecProperties("OMX.qcom.", 19, bitrateAdjustmentType);
        qcomVp8HwProperties = mediaCodecProperties;
        MediaCodecProperties mediaCodecProperties2 = new MediaCodecProperties("OMX.Exynos.", 23, bitrateAdjustmentType);
        exynosVp8HwProperties = mediaCodecProperties2;
        MediaCodecProperties mediaCodecProperties3 = new MediaCodecProperties("OMX.Intel.", 21, bitrateAdjustmentType);
        intelVp8HwProperties = mediaCodecProperties3;
        vp8HwList = new MediaCodecProperties[]{mediaCodecProperties, mediaCodecProperties2, mediaCodecProperties3};
        MediaCodecProperties mediaCodecProperties4 = new MediaCodecProperties("OMX.qcom.", 19, bitrateAdjustmentType);
        qcomH264HwProperties = mediaCodecProperties4;
        MediaCodecProperties mediaCodecProperties5 = new MediaCodecProperties("c2.qti.", 29, bitrateAdjustmentType);
        qcomC2H264HwProperties = mediaCodecProperties5;
        MediaCodecProperties mediaCodecProperties6 = new MediaCodecProperties("OMX.Exynos.", 21, bitrateAdjustmentType);
        exynosH264HwProperties = mediaCodecProperties6;
        MediaCodecProperties mediaCodecProperties7 = new MediaCodecProperties("c2.exynos.", 29, bitrateAdjustmentType);
        exynosC2H264HwProperties = mediaCodecProperties7;
        MediaCodecProperties mediaCodecProperties8 = new MediaCodecProperties("OMX.MTK.", 19, bitrateAdjustmentType);
        mtkH264HwProperties = mediaCodecProperties8;
        MediaCodecProperties mediaCodecProperties9 = new MediaCodecProperties("c2.mtk.", 29, bitrateAdjustmentType);
        mtkC2H264HwProperties = mediaCodecProperties9;
        MediaCodecProperties mediaCodecProperties10 = new MediaCodecProperties("OMX.IMG.", 19, bitrateAdjustmentType);
        kirinH264HwProperties = mediaCodecProperties10;
        MediaCodecProperties mediaCodecProperties11 = new MediaCodecProperties("OMX.rk.", 19, bitrateAdjustmentType);
        rkH264HwProperties = mediaCodecProperties11;
        MediaCodecProperties mediaCodecProperties12 = new MediaCodecProperties("c2.rk.", 29, bitrateAdjustmentType);
        rkC2H264HwProperties = mediaCodecProperties12;
        MediaCodecProperties mediaCodecProperties13 = new MediaCodecProperties("OMX.hisi.", 19, bitrateAdjustmentType);
        kirin960H264HwProperties = mediaCodecProperties13;
        MediaCodecProperties mediaCodecProperties14 = new MediaCodecProperties("OMX.allwinner.", 19, bitrateAdjustmentType);
        winnerH264HwProperties = mediaCodecProperties14;
        MediaCodecProperties mediaCodecProperties15 = new MediaCodecProperties("OMX.TI.", 19, bitrateAdjustmentType);
        tiH264HwProperties = mediaCodecProperties15;
        MediaCodecProperties mediaCodecProperties16 = new MediaCodecProperties("OMX.MS.", 19, bitrateAdjustmentType);
        mstarH264HwProperties = mediaCodecProperties16;
        MediaCodecProperties mediaCodecProperties17 = new MediaCodecProperties("OMX.Freescale.", 19, bitrateAdjustmentType);
        freescaleH264HwProperties = mediaCodecProperties17;
        MediaCodecProperties mediaCodecProperties18 = new MediaCodecProperties("OMX.sprd.", 19, bitrateAdjustmentType);
        sprdH264HwProperties = mediaCodecProperties18;
        MediaCodecProperties mediaCodecProperties19 = new MediaCodecProperties("OMX.amlogic.", 19, bitrateAdjustmentType);
        amlogicH264HwProperties = mediaCodecProperties19;
        MediaCodecProperties mediaCodecProperties20 = new MediaCodecProperties("OMX.Intel.", 19, bitrateAdjustmentType);
        intelH264HwProperties = mediaCodecProperties20;
        MediaCodecProperties mediaCodecProperties21 = new MediaCodecProperties("OMX.Nvidia.", 19, bitrateAdjustmentType);
        nvidiaH264HwProperties = mediaCodecProperties21;
        h264HwList = new MediaCodecProperties[]{mediaCodecProperties4, mediaCodecProperties5, mediaCodecProperties6, mediaCodecProperties7, mediaCodecProperties8, mediaCodecProperties9, mediaCodecProperties10, mediaCodecProperties13, mediaCodecProperties15, mediaCodecProperties20, mediaCodecProperties21, mediaCodecProperties11, mediaCodecProperties12, mediaCodecProperties14, mediaCodecProperties16, mediaCodecProperties17, mediaCodecProperties18, mediaCodecProperties19};
        MediaCodecProperties mediaCodecProperties22 = new MediaCodecProperties("OMX.qcom.", 21, bitrateAdjustmentType);
        qcomHEVCHwProperties = mediaCodecProperties22;
        MediaCodecProperties mediaCodecProperties23 = new MediaCodecProperties("c2.qti.", 29, bitrateAdjustmentType);
        qcomC2HEVCHwProperties = mediaCodecProperties23;
        MediaCodecProperties mediaCodecProperties24 = new MediaCodecProperties("OMX.hisi.", 21, bitrateAdjustmentType);
        kirin960HEVCHwProperties = mediaCodecProperties24;
        MediaCodecProperties mediaCodecProperties25 = new MediaCodecProperties("OMX.IMG.", 21, bitrateAdjustmentType);
        kirinHEVCHwProperties = mediaCodecProperties25;
        MediaCodecProperties mediaCodecProperties26 = new MediaCodecProperties("OMX.MTK.", 21, bitrateAdjustmentType);
        mtkHEVCHwProperties = mediaCodecProperties26;
        MediaCodecProperties mediaCodecProperties27 = new MediaCodecProperties("c2.mtk.", 29, bitrateAdjustmentType);
        mtkC2HEVCHwProperties = mediaCodecProperties27;
        MediaCodecProperties mediaCodecProperties28 = new MediaCodecProperties("OMX.Exynos.", 21, bitrateAdjustmentType);
        exynosHEVCHwProperties = mediaCodecProperties28;
        MediaCodecProperties mediaCodecProperties29 = new MediaCodecProperties("c2.exynos.", 29, bitrateAdjustmentType);
        exynosC2HEVCHwProperties = mediaCodecProperties29;
        MediaCodecProperties mediaCodecProperties30 = new MediaCodecProperties("c2.rk.", 29, bitrateAdjustmentType);
        rkC2HEVCHwProperties = mediaCodecProperties30;
        hevcHwList = new MediaCodecProperties[]{mediaCodecProperties22, mediaCodecProperties23, mediaCodecProperties24, mediaCodecProperties25, mediaCodecProperties26, mediaCodecProperties27, mediaCodecProperties28, mediaCodecProperties29, mediaCodecProperties30};
        H264_HW_EXCEPTION_MODELS = new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "EML-AL00", "XT1079", "PACM00", "SM-G9250", "V1818CA"};
        H265_HW_EXCEPTION_MODELS = new String[]{"V1818CA", "X600", "MP1701"};
        enableWhitelist = true;
        HW_BLACKLISTS = new String[]{"omx.google.", "omx.ffmpeg.", "omx.pv", "omx.k3.ffmpeg.", "omx.avcodec.", "omx.ittiam.", "omx.sec.avc.sw.", "omx.marvell.video.h264encoder", "c2.android."};
        supportedColorList = new int[]{21, COLOR_FormatYUV420Flexible, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m, 19, 20, 2130706688, 2130708361};
        supportedSurfaceColorList = new int[]{2130708361};
    }

    private void checkOnMediaCodecThread() {
        if (this.mediaCodecThread.getId() == Thread.currentThread().getId()) {
            return;
        }
        throw new RuntimeException("MediaCodecVideoEncoder previously operated on " + this.mediaCodecThread + " but is now called on " + Thread.currentThread());
    }

    public static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void disableH264HwCodec() {
        android.util.Log.w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableHEVCHwCodec() {
        android.util.Log.w(TAG, "HEVC encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/hevc");
    }

    public static void disableVp8HwCodec() {
        android.util.Log.w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        android.util.Log.w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static EncoderProperties findHwEncoder(String str, MediaCodecProperties[] mediaCodecPropertiesArr, int[] iArr, int i) {
        MediaCodecInfo codecInfoAt;
        String name;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zIsFormatSupported;
        EncoderProperties encoderProperties = null;
        if (str.equals("video/avc")) {
            List listAsList = Arrays.asList(H264_HW_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2)) {
                android.util.Log.w(TAG, "Model: " + str2 + " has black listed H.264 encoder.");
                return null;
            }
        } else if (str.equals("video/hevc")) {
            List listAsList2 = Arrays.asList(H265_HW_EXCEPTION_MODELS);
            String str3 = Build.MODEL;
            if (listAsList2.contains(str3)) {
                android.util.Log.w(TAG, "Model: " + str3 + " has black listed H.265 encoder.");
                return null;
            }
        }
        int i2 = 0;
        while (i2 < MediaCodecList.getCodecCount()) {
            try {
                try {
                    codecInfoAt = MediaCodecList.getCodecInfoAt(i2);
                } catch (IllegalArgumentException e) {
                    android.util.Log.e(TAG, "Cannot retrieve encoder codec info", e);
                    codecInfoAt = encoderProperties;
                }
                if (codecInfoAt != 0 && codecInfoAt.isEncoder()) {
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            name = encoderProperties;
                            break;
                        }
                        if (supportedTypes[i3].equals(str)) {
                            name = codecInfoAt.getName();
                            break;
                        }
                        i3++;
                    }
                    if (name != 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Found candidate encoder ");
                        sb.append(name);
                        BitrateAdjustmentType bitrateAdjustmentType = BitrateAdjustmentType.NO_ADJUSTMENT;
                        if (enableWhitelist) {
                            int length2 = mediaCodecPropertiesArr.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length2) {
                                    z2 = false;
                                    break;
                                }
                                MediaCodecProperties mediaCodecProperties = mediaCodecPropertiesArr[i4];
                                if (name.startsWith(mediaCodecProperties.codecPrefix)) {
                                    int i5 = Build.VERSION.SDK_INT;
                                    if (i5 >= mediaCodecProperties.minSdk) {
                                        BitrateAdjustmentType bitrateAdjustmentType2 = mediaCodecProperties.bitrateAdjustmentType;
                                        if (bitrateAdjustmentType2 != BitrateAdjustmentType.NO_ADJUSTMENT) {
                                            android.util.Log.w(TAG, "Codec " + name + " requires bitrate adjustment: " + bitrateAdjustmentType2);
                                            bitrateAdjustmentType = bitrateAdjustmentType2;
                                        }
                                        z2 = true;
                                        break;
                                    }
                                    android.util.Log.w(TAG, "Codec " + name + " is disabled due to SDK version " + i5);
                                }
                                i4++;
                                mediaCodecPropertiesArr = mediaCodecPropertiesArr;
                            }
                        } else {
                            String lowerCase = name.toLowerCase();
                            String[] strArr = HW_BLACKLISTS;
                            int length3 = strArr.length;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= length3) {
                                    z = false;
                                    break;
                                }
                                if (lowerCase.startsWith(strArr[i6])) {
                                    z = true;
                                    break;
                                }
                                i6++;
                            }
                            z2 = !z;
                        }
                        if (z2) {
                            try {
                                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                                for (int i7 : capabilitiesForType.colorFormats) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append("Color: 0x");
                                    sb2.append(Integer.toHexString(i7));
                                }
                                int length4 = iArr.length;
                                int i8 = 0;
                                while (i8 < length4) {
                                    int i9 = iArr[i8];
                                    int[] iArr2 = capabilitiesForType.colorFormats;
                                    int length5 = iArr2.length;
                                    int i10 = 0;
                                    while (i10 < length5) {
                                        int i11 = length4;
                                        int i12 = iArr2[i10];
                                        if (i12 == i9) {
                                            StringBuilder sb3 = new StringBuilder();
                                            sb3.append("Found target encoder for mime ");
                                            sb3.append(str);
                                            sb3.append(" : ");
                                            sb3.append(name);
                                            sb3.append(". Color: 0x");
                                            sb3.append(Integer.toHexString(i12));
                                            sb3.append(". Bitrate adjustment: ");
                                            sb3.append(bitrateAdjustmentType);
                                            MediaCodecInfo.EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
                                            if (encoderCapabilities == null || i == -1 || !encoderCapabilities.isBitrateModeSupported(i)) {
                                                z3 = false;
                                            } else {
                                                StringBuilder sb4 = new StringBuilder();
                                                sb4.append(i);
                                                sb4.append("mode is supported");
                                                z3 = true;
                                            }
                                            if (str.equals("video/avc")) {
                                                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 640, 480);
                                                mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 1);
                                                boolean zIsFormatSupported2 = capabilitiesForType.isFormatSupported(mediaFormatCreateVideoFormat);
                                                mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, 8);
                                                zIsFormatSupported = capabilitiesForType.isFormatSupported(mediaFormatCreateVideoFormat);
                                                z4 = zIsFormatSupported2;
                                            } else {
                                                z4 = false;
                                                zIsFormatSupported = false;
                                            }
                                            return new EncoderProperties(name, i12, bitrateAdjustmentType, (z3 || i == -1) ? i : -1, z4, zIsFormatSupported);
                                        }
                                        i10++;
                                        length4 = i11;
                                    }
                                    i8++;
                                    length4 = length4;
                                }
                            } catch (IllegalArgumentException e2) {
                                android.util.Log.e(TAG, "Cannot retrieve encoder capabilities", e2);
                            }
                        } else {
                            continue;
                        }
                    }
                }
                i2++;
                encoderProperties = null;
            } catch (Exception unused) {
                printStackTrace();
                return null;
            }
        }
        return encoderProperties;
    }

    private double getBitrateScale(int i) {
        return Math.pow(2.0d, ((double) i) / 10.0d);
    }

    public static String getCodecName() {
        return findHwEncoder("video/avc", h264HwList, supportedColorList, -1).codecName;
    }

    private int getProfileType(String str, int i, int i2) {
        int i3 = 8;
        if (i != 0) {
            i2 = 8;
        }
        if (str.equals("main")) {
            i3 = 2;
        } else if (!str.equals("high")) {
            if (str.equals("high10")) {
                i3 = 16;
            } else if (str.equals("high422")) {
                i3 = 32;
            } else if (str.equals("high444")) {
                i3 = 64;
            } else {
                i3 = str.equals("extended") ? 4 : i2;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("profile: ");
        sb.append(str);
        sb.append(", ");
        sb.append(i3);
        return i3;
    }

    public static boolean isH264HwSupported(boolean z) {
        enableWhitelist = z;
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList, supportedColorList, -1) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        return (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", h264HwList, supportedSurfaceColorList, -1) == null) ? false : true;
    }

    public static boolean isHEVCHwSupported(boolean z) {
        enableWhitelist = z;
        return (hwEncoderDisabledTypes.contains("video/hevc") || findHwEncoder("video/hevc", hevcHwList, supportedColorList, -1) == null) ? false : true;
    }

    public static boolean isVp8HwSupported(boolean z) {
        return false;
    }

    private static native int on_error(long j, int i);

    private static native int on_input_buffer_available(long j, int i);

    private static native int on_output_buffer_available(long j, OutputBufferInfo outputBufferInfo);

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoEncoder mediaCodecVideoEncoder = runningInstance;
        if (mediaCodecVideoEncoder == null || (thread = mediaCodecVideoEncoder.mediaCodecThread) == null) {
            return;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stackTraceElement.toString();
            }
        }
    }

    private void reportEncodedFrame(int i) {
        int i2 = this.targetFps;
        if (i2 == 0 || this.bitrateAdjustmentType != BitrateAdjustmentType.DYNAMIC_ADJUSTMENT) {
            return;
        }
        double d = this.bitrateAccumulator + (((double) i) - (((double) this.targetBitrateBps) / (((double) i2) * 8.0d)));
        this.bitrateAccumulator = d;
        this.bitrateObservationTimeMs += 1000.0d / ((double) i2);
        double d2 = this.bitrateAccumulatorMax * 3.0d;
        double dMin = Math.min(d, d2);
        this.bitrateAccumulator = dMin;
        this.bitrateAccumulator = Math.max(dMin, -d2);
        if (this.bitrateObservationTimeMs > 3000.0d) {
            StringBuilder sb = new StringBuilder();
            sb.append("Acc: ");
            sb.append((int) this.bitrateAccumulator);
            sb.append(". Max: ");
            sb.append((int) this.bitrateAccumulatorMax);
            sb.append(". ExpScale: ");
            sb.append(this.bitrateAdjustmentScaleExp);
            double d3 = this.bitrateAccumulator;
            double d4 = this.bitrateAccumulatorMax;
            if (d3 <= d4) {
                if (d3 < (-d4)) {
                    this.bitrateAdjustmentScaleExp += (int) (((-d3) / d4) + 0.5d);
                    this.bitrateAccumulator = -d4;
                }
                this.bitrateObservationTimeMs = 0.0d;
            }
            this.bitrateAdjustmentScaleExp -= (int) ((d3 / d4) + 0.5d);
            this.bitrateAccumulator = d4;
            int iMin = Math.min(this.bitrateAdjustmentScaleExp, 10);
            this.bitrateAdjustmentScaleExp = iMin;
            this.bitrateAdjustmentScaleExp = Math.max(iMin, -10);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Adjusting bitrate scale to ");
            sb2.append(this.bitrateAdjustmentScaleExp);
            sb2.append(". Value: ");
            sb2.append(getBitrateScale(this.bitrateAdjustmentScaleExp));
            setRates(this.targetBitrateBps / 1000, this.targetFps);
            this.bitrateObservationTimeMs = 0.0d;
        }
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    private boolean setRates(int i, int i2) {
        checkOnMediaCodecThread();
        BitrateAdjustmentType bitrateAdjustmentType = this.bitrateAdjustmentType;
        BitrateAdjustmentType bitrateAdjustmentType2 = BitrateAdjustmentType.DYNAMIC_ADJUSTMENT;
        if (bitrateAdjustmentType == bitrateAdjustmentType2) {
            double d = i;
            this.bitrateAccumulatorMax = d / 8.0d;
            int i3 = this.targetBitrateBps;
            if (i3 > 0 && i < i3) {
                this.bitrateAccumulator = (this.bitrateAccumulator * d) / ((double) i3);
            }
        }
        this.targetBitrateBps = i;
        this.targetFps = i2;
        if (bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT && i2 > 0) {
            int i4 = (this.originFps * i) / i2;
            StringBuilder sb = new StringBuilder();
            sb.append("setRates: ");
            sb.append(i / 1000);
            sb.append(" -> ");
            sb.append(i4 / 1000);
            sb.append(" kbps. Fps: ");
            sb.append(this.targetFps);
            i = i4;
        } else if (bitrateAdjustmentType == bitrateAdjustmentType2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setRates: ");
            sb2.append(i / 1000);
            sb2.append(" kbps. Fps: ");
            sb2.append(this.targetFps);
            sb2.append(". ExpScale: ");
            sb2.append(this.bitrateAdjustmentScaleExp);
            int i5 = this.bitrateAdjustmentScaleExp;
            if (i5 != 0) {
                i = (int) (((double) i) * getBitrateScale(i5));
            }
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("setRates: ");
            sb3.append(i / 1000);
            sb3.append(" kbps. Fps: ");
            sb3.append(this.targetFps);
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", i);
            this.mediaCodec.setParameters(bundle);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "setRates failed", e);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public void checkKeyFrameRequired(boolean z, long j) {
        boolean z2;
        long j2 = (j + 500) / 1000;
        if (this.lastKeyFrameMs < 0) {
            this.lastKeyFrameMs = j2;
        }
        if (z) {
            z2 = false;
        } else {
            long j3 = this.forcedKeyFrameMs;
            if (j3 <= 0 || j2 <= this.lastKeyFrameMs + j3) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        if (z || z2) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.mediaCodec.setParameters(bundle);
            this.lastKeyFrameMs = j2;
        }
    }

    public int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(0L);
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "dequeueIntputBuffer failed" + e.getMessage());
            return -2;
        }
    }

    public OutputBufferInfo dequeueOutputBuffer() {
        checkOnMediaCodecThread();
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer >= 0 && (bufferInfo.flags & 2) != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("Config frame generated. Offset: ");
                sb.append(bufferInfo.offset);
                sb.append(". Size: ");
                sb.append(bufferInfo.size);
                this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                ByteBuffer byteBuffer = getByteBuffer(false, iDequeueOutputBuffer);
                byteBuffer.position(bufferInfo.offset);
                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                this.configData.put(byteBuffer);
                this.mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            }
            int i = iDequeueOutputBuffer;
            if (i >= 0) {
                ByteBuffer byteBufferDuplicate = getByteBuffer(false, i).duplicate();
                byteBufferDuplicate.position(bufferInfo.offset);
                byteBufferDuplicate.limit(bufferInfo.offset + bufferInfo.size);
                reportEncodedFrame(bufferInfo.size);
                boolean z = true;
                if ((bufferInfo.flags & 1) == 0) {
                    z = false;
                }
                return new OutputBufferInfo(i, byteBufferDuplicate.slice(), bufferInfo.size, z, bufferInfo.presentationTimeUs);
            }
            if (i != -3 && i != -2) {
                if (i == -1) {
                    return null;
                }
                throw new RuntimeException("dequeueOutputBuffer: " + i);
            }
            return dequeueOutputBuffer();
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "dequeueOutputBuffer failed", e);
            return new OutputBufferInfo(-1, null, -1, false, -1L);
        }
    }

    public boolean encodeBuffer(boolean z, int i, int i2, long j) {
        checkOnMediaCodecThread();
        try {
            checkKeyFrameRequired(z, j);
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (IllegalStateException e) {
            e.printStackTrace();
            android.util.Log.e(TAG, "encodeBuffer failed", e);
            return false;
        }
    }

    public boolean encodeTexture(boolean z, int i, float[] fArr, long j) {
        checkOnMediaCodecThread();
        try {
            checkKeyFrameRequired(z, j);
            return true;
        } catch (RuntimeException e) {
            android.util.Log.e(TAG, "encodeTexture failed", e);
            return false;
        }
    }

    @pxf(21)
    public ByteBuffer getByteBuffer(boolean z, int i) {
        return z ? this.mediaCodec.getInputBuffer(i) : this.mediaCodec.getOutputBuffer(i);
    }

    public String getCpuInfo() {
        return Build.HARDWARE;
    }

    @pxf(21)
    public VImage getImage(int i) {
        Image.Plane[] planes = this.mediaCodec.getInputImage(i).getPlanes();
        this.cacheImage.yBuffer = planes[0].getBuffer();
        this.cacheImage.yStride = planes[0].getRowStride();
        this.cacheImage.uBuffer = planes[1].getBuffer();
        this.cacheImage.uStride = planes[1].getRowStride();
        this.cacheImage.vBuffer = planes[2].getBuffer();
        this.cacheImage.vStride = planes[2].getRowStride();
        if (planes[1].getPixelStride() == 1 && planes[2].getPixelStride() == 1) {
            this.cacheImage.isI420 = true;
        } else {
            this.cacheImage.isI420 = false;
        }
        return this.cacheImage;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0187 A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b9 A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c2 A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ce A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01dd A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ef A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01fd A[Catch: Error -> 0x014e, Exception -> 0x0153, IllegalStateException -> 0x0159, TryCatch #2 {Error -> 0x014e, IllegalStateException -> 0x0159, Exception -> 0x0153, blocks: (B:45:0x0136, B:48:0x0148, B:55:0x015f, B:57:0x017b, B:59:0x0187, B:60:0x019e, B:62:0x01b9, B:65:0x01c2, B:66:0x01c5, B:68:0x01ce, B:69:0x01d6, B:71:0x01dd, B:73:0x01ef, B:74:0x01f5, B:76:0x01fd, B:77:0x0203, B:78:0x022c), top: B:92:0x0136 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0249  */
    public boolean initEncode(int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7, String str, int i8, boolean z2) {
        EncoderProperties encoderPropertiesFindHwEncoder;
        String str2;
        int profileType;
        int i9;
        int iMin;
        MediaFormat mediaFormatCreateVideoFormat;
        int i10;
        MediaCodec mediaCodecCreateByCodecName;
        MediaFormat inputFormat;
        StringBuilder sb = new StringBuilder();
        sb.append("Java initEncode: ");
        sb.append(i2);
        sb.append(" x ");
        sb.append(i3);
        sb.append(". @ ");
        sb.append(i4 / 1000);
        sb.append(" kbps. Fps: ");
        sb.append(i5);
        sb.append(" useSurface:");
        sb.append(z);
        this.width = i2;
        this.height = i3;
        this.forcedKeyFrameMs = 0L;
        this.lastKeyFrameMs = -1L;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("Forgot to release()?");
        }
        VideoCodecType videoCodecType = VideoCodecType.values()[i];
        if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264_AVC) {
            str2 = "video/avc";
            encoderPropertiesFindHwEncoder = findHwEncoder("video/avc", h264HwList, z ? supportedSurfaceColorList : supportedColorList, i8);
            if (encoderPropertiesFindHwEncoder.supportedProfile) {
                profileType = getProfileType(str, i7, encoderPropertiesFindHwEncoder.supportedHighProfile ? 8 : 1);
                i9 = (i2 * i3) / 256 <= 8192 ? 2048 : 32768;
            }
            if (encoderPropertiesFindHwEncoder != null) {
                throw new RuntimeException("Can not find HW encoder for h264");
            }
            runningInstance = this;
            this.colorFormat = encoderPropertiesFindHwEncoder.colorFormat;
            this.bitrateAdjustmentType = encoderPropertiesFindHwEncoder.bitrateAdjustmentType;
            iMin = Math.min(i5, 60);
            if (this.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
                this.originFps = iMin;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Color format: ");
            sb2.append(this.colorFormat);
            sb2.append(". Bitrate adjustment: ");
            sb2.append(this.bitrateAdjustmentType);
            sb2.append(". Initial fps: ");
            sb2.append(iMin);
            this.targetBitrateBps = i4;
            this.targetFps = iMin;
            this.bitrateAccumulatorMax = ((double) i4) / 8.0d;
            this.bitrateAccumulator = 0.0d;
            this.bitrateObservationTimeMs = 0.0d;
            this.bitrateAdjustmentScaleExp = 0;
            this.mediaCodecThread = Thread.currentThread();
            try {
                mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str2, i2, i3);
                mediaFormatCreateVideoFormat.setInteger("bitrate", this.targetBitrateBps);
                i10 = encoderPropertiesFindHwEncoder.rcMode;
                if (i10 != -1 && i7 == 0) {
                    mediaFormatCreateVideoFormat.setInteger("bitrate-mode", i10);
                }
                mediaFormatCreateVideoFormat.setInteger("color-format", encoderPropertiesFindHwEncoder.colorFormat);
                mediaFormatCreateVideoFormat.setInteger("frame-rate", this.targetFps);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i6);
                mediaFormatCreateVideoFormat.setInteger("color-standard", 4);
                if (profileType != -1) {
                    mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, profileType);
                    mediaFormatCreateVideoFormat.setInteger(FirebaseAnalytics.d.t, i9);
                    if (i7 != 0) {
                        mediaFormatCreateVideoFormat.setInteger("priority", 1);
                        mediaFormatCreateVideoFormat.setInteger("latency", 3);
                        mediaFormatCreateVideoFormat.setInteger("max-bframes", i7);
                        mediaFormatCreateVideoFormat.setInteger("android._prefer-b-frames", 1);
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("  Format: ");
                sb3.append(mediaFormatCreateVideoFormat);
                mediaCodecCreateByCodecName = createByCodecName(encoderPropertiesFindHwEncoder.codecName);
                this.mediaCodec = mediaCodecCreateByCodecName;
                this.type = this.type;
                if (mediaCodecCreateByCodecName == null) {
                    android.util.Log.e(TAG, "Can not create media encoder");
                    return false;
                }
                if (!z2) {
                    mediaCodecCreateByCodecName.setCallback(this);
                }
                this.mediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                if (z) {
                    this.inputSurface = this.mediaCodec.createInputSurface();
                }
                this.mediaCodec.start();
                if (!z) {
                    this.stride = 0;
                    this.sliceHeight = 0;
                    inputFormat = this.mediaCodec.getInputFormat();
                    if (inputFormat.containsKey("stride")) {
                        this.stride = inputFormat.getInteger("stride");
                    }
                    if (inputFormat.containsKey("slice-height")) {
                        this.sliceHeight = inputFormat.getInteger("slice-height");
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("Input frame stride and slice height: ");
                    sb4.append(this.stride);
                    sb4.append(" x ");
                    sb4.append(this.sliceHeight);
                    this.stride = Math.max(i2, this.stride);
                    this.sliceHeight = Math.max(i3, this.sliceHeight);
                }
                setRates(i4, iMin);
                this.isRunning = true;
                return true;
            } catch (Error e) {
                android.util.Log.e(TAG, "initEncode failed", e);
                return false;
            } catch (IllegalStateException e2) {
                android.util.Log.e(TAG, "initEncode failed", e2);
                printStackTrace();
                return false;
            } catch (Exception e3) {
                printStackTrace();
                android.util.Log.e(TAG, "initEncode failed", e3);
                printStackTrace();
                return false;
            }
        }
        if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
            encoderPropertiesFindHwEncoder = findHwEncoder("video/hevc", hevcHwList, z ? supportedSurfaceColorList : supportedColorList, i8);
            str2 = "video/hevc";
        } else {
            VideoCodecType videoCodecType2 = VideoCodecType.VIDEO_CODEC_VP8;
            if (videoCodecType != videoCodecType2) {
                android.util.Log.e(TAG, "not support this encoder: " + i);
                return false;
            }
            encoderPropertiesFindHwEncoder = findHwEncoder("video/x-vnd.on2.vp8", vp8HwList, z ? supportedSurfaceColorList : supportedColorList, i8);
            if (this.type == videoCodecType2 && encoderPropertiesFindHwEncoder.codecName.startsWith(qcomVp8HwProperties.codecPrefix)) {
                this.forcedKeyFrameMs = i6 * 1000;
            }
            str2 = "video/x-vnd.on2.vp8";
        }
        profileType = -1;
        i9 = -1;
        if (encoderPropertiesFindHwEncoder != null) {
            throw new RuntimeException("Can not find HW encoder for h264");
        }
        runningInstance = this;
        this.colorFormat = encoderPropertiesFindHwEncoder.colorFormat;
        this.bitrateAdjustmentType = encoderPropertiesFindHwEncoder.bitrateAdjustmentType;
        iMin = Math.min(i5, 60);
        if (this.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            this.originFps = iMin;
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("Color format: ");
        sb5.append(this.colorFormat);
        sb5.append(". Bitrate adjustment: ");
        sb5.append(this.bitrateAdjustmentType);
        sb5.append(". Initial fps: ");
        sb5.append(iMin);
        this.targetBitrateBps = i4;
        this.targetFps = iMin;
        this.bitrateAccumulatorMax = ((double) i4) / 8.0d;
        this.bitrateAccumulator = 0.0d;
        this.bitrateObservationTimeMs = 0.0d;
        this.bitrateAdjustmentScaleExp = 0;
        this.mediaCodecThread = Thread.currentThread();
        mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str2, i2, i3);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.targetBitrateBps);
        i10 = encoderPropertiesFindHwEncoder.rcMode;
        if (i10 != -1) {
            mediaFormatCreateVideoFormat.setInteger("bitrate-mode", i10);
        }
        mediaFormatCreateVideoFormat.setInteger("color-format", encoderPropertiesFindHwEncoder.colorFormat);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.targetFps);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", i6);
        mediaFormatCreateVideoFormat.setInteger("color-standard", 4);
        if (profileType != -1) {
            mediaFormatCreateVideoFormat.setInteger(Scopes.PROFILE, profileType);
            mediaFormatCreateVideoFormat.setInteger(FirebaseAnalytics.d.t, i9);
            if (i7 != 0) {
                mediaFormatCreateVideoFormat.setInteger("priority", 1);
                mediaFormatCreateVideoFormat.setInteger("latency", 3);
                mediaFormatCreateVideoFormat.setInteger("max-bframes", i7);
                mediaFormatCreateVideoFormat.setInteger("android._prefer-b-frames", 1);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("  Format: ");
        sb6.append(mediaFormatCreateVideoFormat);
        mediaCodecCreateByCodecName = createByCodecName(encoderPropertiesFindHwEncoder.codecName);
        this.mediaCodec = mediaCodecCreateByCodecName;
        this.type = this.type;
        if (mediaCodecCreateByCodecName == null) {
            android.util.Log.e(TAG, "Can not create media encoder");
            return false;
        }
        if (!z2) {
            mediaCodecCreateByCodecName.setCallback(this);
        }
        this.mediaCodec.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        if (z) {
            this.inputSurface = this.mediaCodec.createInputSurface();
        }
        this.mediaCodec.start();
        if (!z) {
            this.stride = 0;
            this.sliceHeight = 0;
            inputFormat = this.mediaCodec.getInputFormat();
            if (inputFormat.containsKey("stride")) {
                this.stride = inputFormat.getInteger("stride");
            }
            if (inputFormat.containsKey("slice-height")) {
                this.sliceHeight = inputFormat.getInteger("slice-height");
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Input frame stride and slice height: ");
            sb7.append(this.stride);
            sb7.append(" x ");
            sb7.append(this.sliceHeight);
            this.stride = Math.max(i2, this.stride);
            this.sliceHeight = Math.max(i3, this.sliceHeight);
        }
        setRates(i4, iMin);
        this.isRunning = true;
        return true;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        MediaCodec mediaCodec2;
        if (this.isRunning && (mediaCodec2 = this.mediaCodec) != null && mediaCodec.equals(mediaCodec2)) {
            printStackTrace();
            on_error(this.pthis, -1);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
        MediaCodec mediaCodec2;
        if (this.isRunning && (mediaCodec2 = this.mediaCodec) != null && mediaCodec.equals(mediaCodec2)) {
            on_input_buffer_available(this.pthis, i);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
        MediaCodec mediaCodec2;
        if (this.isRunning && (mediaCodec2 = this.mediaCodec) != null && mediaCodec.equals(mediaCodec2)) {
            if ((bufferInfo.flags & 2) == 0) {
                ByteBuffer byteBufferDuplicate = getByteBuffer(false, i).duplicate();
                byteBufferDuplicate.position(bufferInfo.offset);
                byteBufferDuplicate.limit(bufferInfo.offset + bufferInfo.size);
                reportEncodedFrame(bufferInfo.size);
                on_output_buffer_available(this.pthis, new OutputBufferInfo(i, byteBufferDuplicate.slice(), bufferInfo.size, (bufferInfo.flags & 1) != 0, bufferInfo.presentationTimeUs));
                return;
            }
            android.util.Log.i(TAG, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
            this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
            ByteBuffer byteBuffer = getByteBuffer(false, i);
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.configData.put(byteBuffer);
            this.mediaCodec.releaseOutputBuffer(i, false);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
    }

    public void release() {
        if (this.mediaCodecThread == null) {
            return;
        }
        checkOnMediaCodecThread();
        this.isRunning = false;
        if (this.mediaCodec != null) {
            Surface surface = this.inputSurface;
            if (surface != null) {
                surface.release();
                this.inputSurface = null;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final MediaCodec mediaCodec = this.mediaCodec;
            this.mediaCodec = null;
            new Thread(new Runnable() { // from class: com.zego.ve.MediaCodecVideoEncoder.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        mediaCodec.stop();
                        mediaCodec.release();
                    } catch (Exception e) {
                        android.util.Log.e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e);
                    }
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000L)) {
                android.util.Log.e(TAG, "Media encoder release timeout");
                codecErrors++;
                if (errorCallback != null) {
                    android.util.Log.e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                    errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
                }
            }
        }
        this.mediaCodecThread = null;
        runningInstance = null;
    }

    public boolean releaseOutputBuffer(int i) {
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    public int setThis(long j) {
        this.pthis = j;
        return 0;
    }

    public void signalEOS() {
        MediaCodec mediaCodec = this.mediaCodec;
        if (mediaCodec == null) {
            return;
        }
        if (this.inputSurface != null) {
            mediaCodec.signalEndOfInputStream();
            return;
        }
        int iDequeueInputBuffer = dequeueInputBuffer();
        while (iDequeueInputBuffer == -1) {
            try {
                Thread.sleep(100L);
                iDequeueInputBuffer = dequeueInputBuffer();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (iDequeueInputBuffer >= 0) {
            this.mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
    }
}
