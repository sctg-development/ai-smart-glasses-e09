package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.media3.common.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sz9 {
    public static final String p = "MediaCodecInfo";
    public static final int q = -1;
    public final String a;
    public final String b;
    public final String c;

    @l1b
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public float o = -3.4028235E38f;
    public int m = -1;
    public int n = -1;

    @mkh
    public sz9(String str, String str2, String str3, @l1b MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = (String) r80.checkNotNull(str);
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.k = z7;
        this.l = hfa.isVideo(str2);
    }

    private static int adjustMaxInputChannelCount(String str, String str2, int i) {
        int i2;
        if (i > 1 || i > 0 || hfa.K.equals(str2) || hfa.e0.equals(str2) || hfa.f0.equals(str2) || hfa.H.equals(str2) || hfa.b0.equals(str2) || hfa.c0.equals(str2) || hfa.P.equals(str2) || hfa.g0.equals(str2) || hfa.Q.equals(str2) || hfa.R.equals(str2) || hfa.i0.equals(str2)) {
            return i;
        }
        if (hfa.S.equals(str2)) {
            i2 = 6;
        } else {
            i2 = hfa.T.equals(str2) ? 16 : 30;
        }
        q49.w(p, "AssumedMaxChannelAdjustment: " + str + ", [" + i + " to " + i2 + "]");
        return i2;
    }

    private static Point alignVideoSize(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(x8h.ceilDivide(i, widthAlignment) * widthAlignment, x8h.ceilDivide(i2, heightAlignment) * heightAlignment);
    }

    private static boolean areSizeAndRateSupported(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointAlignVideoSize = alignVideoSize(videoCapabilities, i, i2);
        int i3 = pointAlignVideoSize.x;
        int i4 = pointAlignVideoSize.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    private float computeMaxSupportedFrameRate(int i, int i2) {
        float f = 1024.0f;
        if (isVideoSizeAndRateSupportedV21(i, i2, 1024.0f)) {
            return 1024.0f;
        }
        float f2 = 0.0f;
        while (true) {
            float f3 = f - f2;
            if (Math.abs(f3) <= 5.0f) {
                return f2;
            }
            float f4 = (f3 / 2.0f) + f2;
            if (isVideoSizeAndRateSupportedV21(i, i2, f4)) {
                f2 = f4;
            } else {
                f = f4;
            }
        }
    }

    private static MediaCodecInfo.CodecProfileLevel[] estimateLegacyVp9ProfileLevels(@l1b MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i = 1024;
        } else if (iIntValue >= 120000000) {
            i = 512;
        } else if (iIntValue >= 60000000) {
            i = 256;
        } else if (iIntValue >= 30000000) {
            i = 128;
        } else if (iIntValue >= 18000000) {
            i = 64;
        } else if (iIntValue >= 12000000) {
            i = 32;
        } else if (iIntValue >= 7200000) {
            i = 16;
        } else if (iIntValue >= 3600000) {
            i = 8;
        } else if (iIntValue >= 1800000) {
            i = 4;
        } else {
            i = iIntValue >= 800000 ? 2 : 1;
        }
        return new MediaCodecInfo.CodecProfileLevel[]{n0a.createCodecProfileLevel(1, i)};
    }

    @smd(23)
    private static int getMaxSupportedInstancesV23(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.getMaxSupportedInstances();
    }

    private static boolean isAdaptive(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    private boolean isCodecProfileAndLevelSupported(a aVar, boolean z) {
        int i = 2;
        Pair<Integer, Integer> codecProfileAndLevel = n0a.getCodecProfileAndLevel(aVar);
        String str = aVar.o;
        if (str != null && str.equals(hfa.D)) {
            String strNormalizeMimeType = hfa.normalizeMimeType(this.c);
            if (strNormalizeMimeType.equals(hfa.D)) {
                return true;
            }
            if (strNormalizeMimeType.equals(hfa.l)) {
                codecProfileAndLevel = n0a.getHevcBaseLayerCodecProfileAndLevel(aVar);
            }
        }
        if (codecProfileAndLevel == null) {
            return true;
        }
        int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
        int iIntValue2 = ((Integer) codecProfileAndLevel.second).intValue();
        if (hfa.x.equals(aVar.o)) {
            String str2 = this.b;
            str2.hashCode();
            switch (str2) {
                case "video/avc":
                    i = 8;
                case "video/av01":
                case "video/hevc":
                    iIntValue2 = 0;
                    break;
                default:
                    i = iIntValue;
                    break;
            }
        } else {
            i = iIntValue;
        }
        if (!this.l && i != 42) {
            return true;
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : getProfileLevels()) {
            if (codecProfileLevel.profile == i && ((codecProfileLevel.level >= iIntValue2 || !z) && !needsProfileExcludedWorkaround(this.b, i))) {
                return true;
            }
        }
        logNoSupport("codec.profileLevel, " + aVar.k + ", " + this.c);
        return false;
    }

    private boolean isCompressedAudioBitDepthSupported(a aVar) {
        return (Objects.equals(aVar.o, hfa.g0) && aVar.I == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
    }

    private static boolean isDetachedSurfaceSupported(@l1b MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface") && !needsDetachedSurfaceUnsupportedWorkaround();
    }

    private boolean isSampleMimeTypeSupported(a aVar) {
        return this.b.equals(aVar.o) || this.b.equals(n0a.getAlternativeCodecMimeType(aVar));
    }

    private static boolean isSecure(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean isTunneling(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void logAssumedSupport(String str) {
        q49.d(p, "AssumedSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + x8h.e + "]");
    }

    private void logNoSupport(String str) {
        q49.d(p, "NoSupport [" + str + "] [" + this.a + ", " + this.b + "] [" + x8h.e + "]");
    }

    private static boolean needsAdaptationFlushWorkaround(String str) {
        return hfa.c0.equals(str);
    }

    private static boolean needsAdaptationReconfigureWorkaround(String str) {
        return Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean needsDetachedSurfaceUnsupportedWorkaround() {
        String str = Build.MANUFACTURER;
        return str.equals("Xiaomi") || str.equals(bh9.a.c) || str.equals("realme") || str.equals("motorola") || str.equals("LENOVO");
    }

    private static boolean needsDisableAdaptationWorkaround(String str) {
        return false;
    }

    private static boolean needsProfileExcludedWorkaround(String str, int i) {
        if (hfa.l.equals(str) && 2 == i) {
            String str2 = Build.DEVICE;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean needsRotatedVerticalResolutionWorkaround(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Build.DEVICE)) ? false : true;
    }

    public static sz9 newInstance(String str, String str2, String str3, @l1b MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new sz9(str, str2, str3, codecCapabilities, z, z2, z3, (z4 || codecCapabilities == null || !isAdaptive(codecCapabilities) || needsDisableAdaptationWorkaround(str)) ? false : true, codecCapabilities != null && isTunneling(codecCapabilities), z5 || (codecCapabilities != null && isSecure(codecCapabilities)), isDetachedSurfaceSupported(codecCapabilities));
    }

    @l1b
    public Point alignVideoSizeV21(int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return alignVideoSize(videoCapabilities, i, i2);
    }

    public ck3 canReuseCodec(a aVar, a aVar2) {
        int i;
        int i2 = !Objects.equals(aVar.o, aVar2.o) ? 8 : 0;
        if (this.l) {
            if (aVar.A != aVar2.A) {
                i2 |= 1024;
            }
            boolean z = (aVar.v == aVar2.v && aVar.w == aVar2.w) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!l92.isEquivalentToAssumedSdrDefault(aVar.E) || !l92.isEquivalentToAssumedSdrDefault(aVar2.E)) && !Objects.equals(aVar.E, aVar2.E)) {
                i2 |= 2048;
            }
            if (needsAdaptationReconfigureWorkaround(this.a) && !aVar.initializationDataEquals(aVar2)) {
                i2 |= 2;
            }
            int i3 = aVar.x;
            if (i3 != -1 && (i = aVar.y) != -1 && i3 == aVar2.x && i == aVar2.y && z) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new ck3(this.a, aVar, aVar2, aVar.initializationDataEquals(aVar2) ? 3 : 2, 0);
            }
        } else {
            if (aVar.G != aVar2.G) {
                i2 |= 4096;
            }
            if (aVar.H != aVar2.H) {
                i2 |= 8192;
            }
            if (aVar.I != aVar2.I) {
                i2 |= 16384;
            }
            if (i2 == 0 && hfa.H.equals(this.b)) {
                Pair<Integer, Integer> codecProfileAndLevel = n0a.getCodecProfileAndLevel(aVar);
                Pair<Integer, Integer> codecProfileAndLevel2 = n0a.getCodecProfileAndLevel(aVar2);
                if (codecProfileAndLevel != null && codecProfileAndLevel2 != null) {
                    int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                    int iIntValue2 = ((Integer) codecProfileAndLevel2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new ck3(this.a, aVar, aVar2, 3, 0);
                    }
                }
            }
            if (!aVar.initializationDataEquals(aVar2)) {
                i2 |= 32;
            }
            if (needsAdaptationFlushWorkaround(this.b)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new ck3(this.a, aVar, aVar2, 1, 0);
            }
        }
        return new ck3(this.a, aVar, aVar2, 0, i2);
    }

    public float getMaxSupportedFrameRate(int i, int i2) {
        if (!this.l) {
            return -3.4028235E38f;
        }
        float f = this.o;
        if (f != -3.4028235E38f && this.m == i && this.n == i2) {
            return f;
        }
        float fComputeMaxSupportedFrameRate = computeMaxSupportedFrameRate(i, i2);
        this.o = fComputeMaxSupportedFrameRate;
        this.m = i;
        this.n = i2;
        return fComputeMaxSupportedFrameRate;
    }

    public int getMaxSupportedInstances() {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            return -1;
        }
        return getMaxSupportedInstancesV23(codecCapabilities);
    }

    public MediaCodecInfo.CodecProfileLevel[] getProfileLevels() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean isAudioChannelCountSupportedV21(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            logNoSupport("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            logNoSupport("channelCount.aCaps");
            return false;
        }
        if (adjustMaxInputChannelCount(this.a, this.b, audioCapabilities.getMaxInputChannelCount()) >= i) {
            return true;
        }
        logNoSupport("channelCount.support, " + i);
        return false;
    }

    public boolean isAudioSampleRateSupportedV21(int i) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            logNoSupport("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            logNoSupport("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i)) {
            return true;
        }
        logNoSupport("sampleRate.support, " + i);
        return false;
    }

    public boolean isFormatFunctionallySupported(a aVar) {
        return isSampleMimeTypeSupported(aVar) && isCodecProfileAndLevelSupported(aVar, false) && isCompressedAudioBitDepthSupported(aVar);
    }

    public boolean isFormatSupported(a aVar) throws n0a.c {
        int i;
        if (!isSampleMimeTypeSupported(aVar) || !isCodecProfileAndLevelSupported(aVar, true) || !isCompressedAudioBitDepthSupported(aVar)) {
            return false;
        }
        if (this.l) {
            int i2 = aVar.v;
            if (i2 <= 0 || (i = aVar.w) <= 0) {
                return true;
            }
            return isVideoSizeAndRateSupportedV21(i2, i, aVar.z);
        }
        int i3 = aVar.H;
        if (i3 != -1 && !isAudioSampleRateSupportedV21(i3)) {
            return false;
        }
        int i4 = aVar.G;
        return i4 == -1 || isAudioChannelCountSupportedV21(i4);
    }

    public boolean isHdr10PlusOutOfBandMetadataSupported() {
        if (Build.VERSION.SDK_INT >= 29 && hfa.n.equals(this.b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : getProfileLevels()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isSeamlessAdaptationSupported(a aVar) {
        if (this.l) {
            return this.e;
        }
        Pair<Integer, Integer> codecProfileAndLevel = n0a.getCodecProfileAndLevel(aVar);
        return codecProfileAndLevel != null && ((Integer) codecProfileAndLevel.first).intValue() == 42;
    }

    public boolean isVideoSizeAndRateSupportedV21(int i, int i2, double d) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            logNoSupport("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            logNoSupport("sizeAndRate.vCaps");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            int iAreResolutionAndFrameRateCovered = yz9.areResolutionAndFrameRateCovered(videoCapabilities, i, i2, d);
            if (iAreResolutionAndFrameRateCovered == 2) {
                return true;
            }
            if (iAreResolutionAndFrameRateCovered == 1) {
                logNoSupport("sizeAndRate.cover, " + i + "x" + i2 + "@" + d);
                return false;
            }
        }
        if (!areSizeAndRateSupported(videoCapabilities, i, i2, d)) {
            if (i >= i2 || !needsRotatedVerticalResolutionWorkaround(this.a) || !areSizeAndRateSupported(videoCapabilities, i2, i, d)) {
                logNoSupport("sizeAndRate.support, " + i + "x" + i2 + "@" + d);
                return false;
            }
            logAssumedSupport("sizeAndRate.rotated, " + i + "x" + i2 + "@" + d);
        }
        return true;
    }

    public String toString() {
        return this.a;
    }
}
