package defpackage;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zp3 implements yp6.a {
    public static final c c = new c() { // from class: vp3
        @Override // zp3.c
        public final float getGainFactorAt(long j, long j2) {
            return zp3.lambda$static$0(j, j2);
        }
    };
    public static final c d = new c() { // from class: wp3
        @Override // zp3.c
        public final float getGainFactorAt(long j, long j2) {
            return zp3.lambda$static$1(j, j2);
        }
    };
    public static final c e = new c() { // from class: xp3
        @Override // zp3.c
        public final float getGainFactorAt(long j, long j2) {
            return zp3.lambda$static$2(j, j2);
        }
    };
    public static final c f = new c() { // from class: yp3
        @Override // zp3.c
        public final float getGainFactorAt(long j, long j2) {
            return zp3.lambda$static$3(j, j2);
        }
    };
    public static final float g = -3.4028235E38f;
    public final prg<Long, bn6<Pair<Long, Integer>, Float>> a;
    public final float b;

    public static final class b {
        public final prg<Long, bn6<Pair<Long, Integer>, Float>> a;
        public final float b;

        public b(float f) {
            prg<Long, bn6<Pair<Long, Integer>, Float>> prgVarCreate = prg.create();
            this.a = prgVarCreate;
            this.b = f;
            prgVarCreate.put(p6d.all(), new bn6() { // from class: aq3
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return zp3.b.lambda$new$0((Pair) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$addFadeAt$1(long j, c cVar, long j2, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(cVar.getGainFactorAt(((Long) pair.first).longValue() - x8h.durationUsToSampleCount(j, iIntValue), x8h.durationUsToSampleCount(j2, iIntValue)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$new$0(Pair pair) {
            return Float.valueOf(-3.4028235E38f);
        }

        @vn1
        public b addFadeAt(@nu7(from = 0) final long j, @nu7(from = 1) final long j2, final c cVar) {
            r80.checkArgument(j >= 0);
            r80.checkArgument(j2 > 1);
            this.a.put(p6d.closedOpen(Long.valueOf(j), Long.valueOf(j + j2)), new bn6() { // from class: bq3
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return zp3.b.lambda$addFadeAt$1(j, cVar, j2, (Pair) obj);
                }
            });
            return this;
        }

        public zp3 build() {
            return new zp3(this.a, this.b);
        }
    }

    public interface c {
        float getGainFactorAt(@nu7(from = 0) long j, @nu7(from = 1) long j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$0(long j, long j2) {
        return j / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$1(long j, long j2) {
        return (j2 - j) / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$2(long j, long j2) {
        return (float) Math.sin((j * 1.5707963267948966d) / j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$3(long j, long j2) {
        return (float) Math.cos((j * 1.5707963267948966d) / j2);
    }

    @Override // yp6.a
    public float getGainFactorAtSamplePosition(@nu7(from = 0) long j, @nu7(from = 1) int i) {
        r80.checkState(i > 0);
        r80.checkArgument(j >= 0);
        float fFloatValue = ((Float) ((bn6) r80.checkNotNull(this.a.get(Long.valueOf(x8h.sampleCountToDurationUs(j, i))))).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.b : fFloatValue;
    }

    @Override // yp6.a
    public long isUnityUntil(@nu7(from = 0) long j, @nu7(from = 1) int i) {
        r80.checkState(i > 0);
        r80.checkArgument(j >= 0);
        Map.Entry entry = (Map.Entry) r80.checkNotNull(this.a.getEntry(Long.valueOf(x8h.sampleCountToDurationUs(j, i))));
        float fFloatValue = ((Float) ((bn6) entry.getValue()).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j + 1;
        }
        if (this.b != 1.0f || fFloatValue != -3.4028235E38f) {
            return ij1.b;
        }
        if (((p6d) entry.getKey()).hasUpperBound()) {
            return x8h.durationUsToSampleCount(((Long) ((p6d) entry.getKey()).upperEndpoint()).longValue(), i);
        }
        return Long.MIN_VALUE;
    }

    private zp3(prg<Long, bn6<Pair<Long, Integer>, Float>> prgVar, float f2) {
        prg<Long, bn6<Pair<Long, Integer>, Float>> prgVarCreate = prg.create();
        this.a = prgVarCreate;
        prgVarCreate.putAll(prgVar);
        this.b = f2;
    }
}
