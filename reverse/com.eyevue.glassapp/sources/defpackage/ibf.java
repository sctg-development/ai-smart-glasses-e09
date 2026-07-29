package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ibf {
    private ibf() {
    }

    public static long getDurationAfterSpeedProviderApplied(hbf hbfVar, long j) {
        long j2 = 0;
        double dMin = 0.0d;
        while (j2 < j) {
            long nextSpeedChangeTimeUs = hbfVar.getNextSpeedChangeTimeUs(j2);
            if (nextSpeedChangeTimeUs == ij1.b) {
                nextSpeedChangeTimeUs = Long.MAX_VALUE;
            }
            dMin += (Math.min(nextSpeedChangeTimeUs, j) - j2) / ((double) hbfVar.getSpeed(j2));
            j2 = nextSpeedChangeTimeUs;
        }
        return (long) Math.floor(dMin);
    }

    public static long getNextSpeedChangeSamplePosition(hbf hbfVar, long j, int i) {
        r80.checkArgument(j >= 0);
        r80.checkArgument(i > 0);
        long nextSpeedChangeTimeUs = hbfVar.getNextSpeedChangeTimeUs(x8h.sampleCountToDurationUs(j, i));
        if (nextSpeedChangeTimeUs == ij1.b) {
            return -1L;
        }
        return x8h.durationUsToSampleCount(nextSpeedChangeTimeUs, i);
    }

    public static float getSampleAlignedSpeed(hbf hbfVar, long j, int i) {
        r80.checkArgument(j >= 0);
        r80.checkArgument(i > 0);
        return hbfVar.getSpeed(x8h.sampleCountToDurationUs(j, i));
    }
}
