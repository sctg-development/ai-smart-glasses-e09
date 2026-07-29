package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class yz9 {
    public static Boolean a = null;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;

    @smd(29)
    public static final class a {
        private a() {
        }

        public static int areResolutionAndFrameRateCovered(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            xz9.a();
            int iEvaluatePerformancePointCoverage = evaluatePerformancePointCoverage(supportedPerformancePoints, wz9.a(i, i2, (int) d));
            if (iEvaluatePerformancePointCoverage == 1 && yz9.a == null) {
                Boolean unused = yz9.a = Boolean.valueOf(shouldIgnorePerformancePoints());
                if (yz9.a.booleanValue()) {
                    return 0;
                }
            }
            return iEvaluatePerformancePointCoverage;
        }

        private static int evaluateH264RequiredSupport(boolean z) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List supportedPerformancePoints;
            try {
                androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setSampleMimeType(hfa.j).build();
                if (aVarBuild.o != null) {
                    List<sz9> decoderInfosSoftMatch = n0a.getDecoderInfosSoftMatch(d0a.a, aVarBuild, z, false);
                    for (int i = 0; i < decoderInfosSoftMatch.size(); i++) {
                        if (decoderInfosSoftMatch.get(i).d != null && (videoCapabilities = decoderInfosSoftMatch.get(i).d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            xz9.a();
                            return evaluatePerformancePointCoverage(supportedPerformancePoints, wz9.a(1280, 720, 60));
                        }
                    }
                }
            } catch (n0a.c unused) {
            }
            return 0;
        }

        private static int evaluatePerformancePointCoverage(List<MediaCodecInfo.VideoCapabilities.PerformancePoint> list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i = 0; i < list.size(); i++) {
                if (uz9.a(list.get(i)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean shouldIgnorePerformancePoints() {
            if (Build.VERSION.SDK_INT >= 35) {
                return false;
            }
            int iEvaluateH264RequiredSupport = evaluateH264RequiredSupport(false);
            int iEvaluateH264RequiredSupport2 = evaluateH264RequiredSupport(true);
            if (iEvaluateH264RequiredSupport == 0) {
                return true;
            }
            if (iEvaluateH264RequiredSupport2 == 0) {
                return iEvaluateH264RequiredSupport != 2;
            }
            return (iEvaluateH264RequiredSupport == 2 && iEvaluateH264RequiredSupport2 == 2) ? false : true;
        }
    }

    private yz9() {
    }

    public static int areResolutionAndFrameRateCovered(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d2) {
        if (Build.VERSION.SDK_INT < 29) {
            return 0;
        }
        Boolean bool = a;
        if (bool == null || !bool.booleanValue()) {
            return a.areResolutionAndFrameRateCovered(videoCapabilities, i, i2, d2);
        }
        return 0;
    }
}
