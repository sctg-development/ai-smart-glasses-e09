package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class mh extends ns0 {
    public static final String A = "AdaptiveTrackSelection";
    public static final int B = 10000;
    public static final int C = 25000;
    public static final int D = 25000;
    public static final int E = 1279;
    public static final int F = 719;
    public static final float G = 0.7f;
    public static final float H = 0.75f;
    public static final long I = 1000;
    public final xn0 k;
    public final long l;
    public final long m;
    public final long n;
    public final int o;
    public final int p;
    public final float q;
    public final float r;
    public final qk7<a> s;
    public final v22 t;
    public float u;
    public int v;
    public int w;
    public long x;

    @l1b
    public lz9 y;
    public long z;

    public static final class a {
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public static class b implements l45.b {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final float f;
        public final float g;
        public final v22 h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        public mh a(lgg lggVar, int[] iArr, int i, xn0 xn0Var, qk7<a> qk7Var) {
            return new mh(lggVar, iArr, i, xn0Var, this.a, this.b, this.c, this.d, this.e, this.f, this.g, qk7Var, this.h);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // l45.b
        public final l45[] createTrackSelections(l45.a[] aVarArr, xn0 xn0Var, q8a.b bVar, gcg gcgVar) {
            qk7 adaptationCheckpoints = mh.getAdaptationCheckpoints(aVarArr);
            l45[] l45VarArr = new l45[aVarArr.length];
            for (int i = 0; i < aVarArr.length; i++) {
                l45.a aVar = aVarArr[i];
                if (aVar != null) {
                    int[] iArr = aVar.b;
                    if (iArr.length != 0) {
                        l45VarArr[i] = iArr.length == 1 ? new fr5(aVar.a, iArr[0], aVar.c) : a(aVar.a, iArr, aVar.c, xn0Var, (qk7) adaptationCheckpoints.get(i));
                    }
                }
            }
            return l45VarArr;
        }

        public b(int i, int i2, int i3, float f) {
            this(i, i2, i3, mh.E, mh.F, f, 0.75f, v22.a);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f) {
            this(i, i2, i3, i4, i5, f, 0.75f, v22.a);
        }

        public b(int i, int i2, int i3, float f, float f2, v22 v22Var) {
            this(i, i2, i3, mh.E, mh.F, f, f2, v22Var);
        }

        public b(int i, int i2, int i3, int i4, int i5, float f, float f2, v22 v22Var) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = f;
            this.g = f2;
            this.h = v22Var;
        }
    }

    public mh(lgg lggVar, int[] iArr, xn0 xn0Var) {
        this(lggVar, iArr, 0, xn0Var, 10000L, f71.N, f71.N, E, F, 0.7f, 0.75f, qk7.of(), v22.a);
    }

    private static void addCheckpoint(List<qk7.a<a>> list, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < list.size(); i++) {
            qk7.a<a> aVar = list.get(i);
            if (aVar != null) {
                aVar.add(new a(j, jArr[i]));
            }
        }
    }

    private int determineIdealSelectedIndex(long j, long j2) {
        long allocatedBandwidth = getAllocatedBandwidth(j2);
        int i = 0;
        for (int i2 = 0; i2 < this.d; i2++) {
            if (j == Long.MIN_VALUE || !isTrackExcluded(i2, j)) {
                androidx.media3.common.a format = getFormat(i2);
                if (d(format, format.j, allocatedBandwidth)) {
                    return i2;
                }
                i = i2;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static qk7<qk7<a>> getAdaptationCheckpoints(l45.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (l45.a aVar : aVarArr) {
            if (aVar == null || aVar.b.length <= 1) {
                arrayList.add(null);
            } else {
                qk7.a aVarBuilder = qk7.builder();
                aVarBuilder.add(new a(0L, 0L));
                arrayList.add(aVarBuilder);
            }
        }
        long[][] sortedTrackBitrates = getSortedTrackBitrates(aVarArr);
        int[] iArr = new int[sortedTrackBitrates.length];
        long[] jArr = new long[sortedTrackBitrates.length];
        for (int i = 0; i < sortedTrackBitrates.length; i++) {
            long[] jArr2 = sortedTrackBitrates[i];
            jArr[i] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        addCheckpoint(arrayList, jArr);
        qk7<Integer> switchOrder = getSwitchOrder(sortedTrackBitrates);
        for (int i2 = 0; i2 < switchOrder.size(); i2++) {
            int iIntValue = switchOrder.get(i2).intValue();
            int i3 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i3;
            jArr[iIntValue] = sortedTrackBitrates[iIntValue][i3];
            addCheckpoint(arrayList, jArr);
        }
        for (int i4 = 0; i4 < aVarArr.length; i4++) {
            if (arrayList.get(i4) != null) {
                jArr[i4] = jArr[i4] * 2;
            }
        }
        addCheckpoint(arrayList, jArr);
        qk7.a aVarBuilder2 = qk7.builder();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            qk7.a aVar2 = (qk7.a) arrayList.get(i5);
            aVarBuilder2.add(aVar2 == null ? qk7.of() : aVar2.build());
        }
        return aVarBuilder2.build();
    }

    private long getAllocatedBandwidth(long j) {
        long totalAllocatableBandwidth = getTotalAllocatableBandwidth(j);
        if (this.s.isEmpty()) {
            return totalAllocatableBandwidth;
        }
        int i = 1;
        while (i < this.s.size() - 1 && this.s.get(i).a < totalAllocatableBandwidth) {
            i++;
        }
        a aVar = this.s.get(i - 1);
        a aVar2 = this.s.get(i);
        long j2 = aVar.a;
        float f = (totalAllocatableBandwidth - j2) / (aVar2.a - j2);
        long j3 = aVar.b;
        return j3 + ((long) (f * (aVar2.b - j3)));
    }

    private long getLastChunkDurationUs(List<? extends lz9> list) {
        if (list.isEmpty()) {
            return ij1.b;
        }
        lz9 lz9Var = (lz9) e48.getLast(list);
        long j = lz9Var.g;
        if (j == ij1.b) {
            return ij1.b;
        }
        long j2 = lz9Var.h;
        return j2 != ij1.b ? j2 - j : ij1.b;
    }

    private long getNextChunkDurationUs(mz9[] mz9VarArr, List<? extends lz9> list) {
        int i = this.v;
        if (i < mz9VarArr.length && mz9VarArr[i].next()) {
            mz9 mz9Var = mz9VarArr[this.v];
            return mz9Var.getChunkEndTimeUs() - mz9Var.getChunkStartTimeUs();
        }
        for (mz9 mz9Var2 : mz9VarArr) {
            if (mz9Var2.next()) {
                return mz9Var2.getChunkEndTimeUs() - mz9Var2.getChunkStartTimeUs();
            }
        }
        return getLastChunkDurationUs(list);
    }

    private static long[][] getSortedTrackBitrates(l45.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i = 0; i < aVarArr.length; i++) {
            l45.a aVar = aVarArr[i];
            if (aVar == null) {
                jArr[i] = new long[0];
            } else {
                jArr[i] = new long[aVar.b.length];
                int i2 = 0;
                while (true) {
                    int[] iArr = aVar.b;
                    if (i2 >= iArr.length) {
                        break;
                    }
                    long j = aVar.a.getFormat(iArr[i2]).j;
                    long[] jArr2 = jArr[i];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i2] = j;
                    i2++;
                }
                Arrays.sort(jArr[i]);
            }
        }
        return jArr;
    }

    private static qk7<Integer> getSwitchOrder(long[][] jArr) {
        ena enaVarBuild = fna.treeKeys().arrayListValues().build();
        for (int i = 0; i < jArr.length; i++) {
            long[] jArr2 = jArr[i];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i2 = 0;
                while (true) {
                    long[] jArr3 = jArr[i];
                    double dLog = 0.0d;
                    if (i2 >= jArr3.length) {
                        break;
                    }
                    long j = jArr3[i2];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i2] = dLog;
                    i2++;
                }
                int i3 = length - 1;
                double d = dArr[i3] - dArr[0];
                int i4 = 0;
                while (i4 < i3) {
                    double d2 = dArr[i4];
                    i4++;
                    enaVarBuild.put(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i4]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i));
                }
            }
        }
        return qk7.copyOf(enaVarBuild.values());
    }

    private long getTotalAllocatableBandwidth(long j) {
        long bitrateEstimate = this.k.getBitrateEstimate();
        this.z = bitrateEstimate;
        long j2 = (long) (bitrateEstimate * this.q);
        long timeToFirstByteEstimateUs = this.k.getTimeToFirstByteEstimateUs();
        if (timeToFirstByteEstimateUs == ij1.b || j == ij1.b) {
            return (long) (j2 / this.u);
        }
        float f = j;
        return (long) ((j2 * Math.max((f / this.u) - timeToFirstByteEstimateUs, 0.0f)) / f);
    }

    private long minDurationForQualityIncreaseUs(long j, long j2) {
        if (j == ij1.b) {
            return this.l;
        }
        if (j2 != ij1.b) {
            j -= j2;
        }
        return Math.min((long) (j * this.r), this.l);
    }

    public boolean d(androidx.media3.common.a aVar, int i, long j) {
        return ((long) i) <= j;
    }

    @Override // defpackage.ns0, defpackage.l45
    @em1
    public void disable() {
        this.y = null;
    }

    public long e() {
        return this.n;
    }

    @Override // defpackage.ns0, defpackage.l45
    @em1
    public void enable() {
        this.x = ij1.b;
        this.y = null;
    }

    @Override // defpackage.ns0, defpackage.l45
    public int evaluateQueueSize(long j, List<? extends lz9> list) {
        int i;
        int i2;
        long jElapsedRealtime = this.t.elapsedRealtime();
        if (!f(jElapsedRealtime, list)) {
            return list.size();
        }
        this.x = jElapsedRealtime;
        this.y = list.isEmpty() ? null : (lz9) e48.getLast(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long playoutDurationForMediaDuration = x8h.getPlayoutDurationForMediaDuration(list.get(size - 1).g - j, this.u);
        long jE = e();
        if (playoutDurationForMediaDuration < jE) {
            return size;
        }
        androidx.media3.common.a format = getFormat(determineIdealSelectedIndex(jElapsedRealtime, getLastChunkDurationUs(list)));
        for (int i3 = 0; i3 < size; i3++) {
            lz9 lz9Var = list.get(i3);
            androidx.media3.common.a aVar = lz9Var.d;
            if (x8h.getPlayoutDurationForMediaDuration(lz9Var.g - j, this.u) >= jE && aVar.j < format.j && (i = aVar.w) != -1 && i <= this.p && (i2 = aVar.v) != -1 && i2 <= this.o && i < format.w) {
                return i3;
            }
        }
        return size;
    }

    public boolean f(long j, List<? extends lz9> list) {
        long j2 = this.x;
        return j2 == ij1.b || j - j2 >= 1000 || !(list.isEmpty() || ((lz9) e48.getLast(list)).equals(this.y));
    }

    @Override // defpackage.l45
    public long getLatestBitrateEstimate() {
        return this.z;
    }

    @Override // defpackage.l45
    public int getSelectedIndex() {
        return this.v;
    }

    @Override // defpackage.l45
    @l1b
    public Object getSelectionData() {
        return null;
    }

    @Override // defpackage.l45
    public int getSelectionReason() {
        return this.w;
    }

    @Override // defpackage.ns0, defpackage.l45
    public void onPlaybackSpeed(float f) {
        this.u = f;
    }

    @Override // defpackage.l45
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr) {
        long jElapsedRealtime = this.t.elapsedRealtime();
        long nextChunkDurationUs = getNextChunkDurationUs(mz9VarArr, list);
        int i = this.w;
        if (i == 0) {
            this.w = 1;
            this.v = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
            return;
        }
        int i2 = this.v;
        int iIndexOf = list.isEmpty() ? -1 : indexOf(((lz9) e48.getLast(list)).d);
        if (iIndexOf != -1) {
            i = ((lz9) e48.getLast(list)).e;
            i2 = iIndexOf;
        }
        int iDetermineIdealSelectedIndex = determineIdealSelectedIndex(jElapsedRealtime, nextChunkDurationUs);
        if (iDetermineIdealSelectedIndex != i2 && !isTrackExcluded(i2, jElapsedRealtime)) {
            androidx.media3.common.a format = getFormat(i2);
            androidx.media3.common.a format2 = getFormat(iDetermineIdealSelectedIndex);
            long jMinDurationForQualityIncreaseUs = minDurationForQualityIncreaseUs(j3, nextChunkDurationUs);
            int i3 = format2.j;
            int i4 = format.j;
            if ((i3 > i4 && j2 < jMinDurationForQualityIncreaseUs) || (i3 < i4 && j2 >= this.m)) {
                iDetermineIdealSelectedIndex = i2;
            }
        }
        if (iDetermineIdealSelectedIndex != i2) {
            i = 3;
        }
        this.w = i;
        this.v = iDetermineIdealSelectedIndex;
    }

    public mh(lgg lggVar, int[] iArr, int i, xn0 xn0Var, long j, long j2, long j3, int i2, int i3, float f, float f2, List<a> list, v22 v22Var) {
        long j4;
        super(lggVar, iArr, i);
        if (j3 < j) {
            q49.w(A, "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j4 = j;
        } else {
            j4 = j3;
        }
        this.k = xn0Var;
        this.l = j * 1000;
        this.m = j2 * 1000;
        this.n = j4 * 1000;
        this.o = i2;
        this.p = i3;
        this.q = f;
        this.r = f2;
        this.s = qk7.copyOf((Collection) list);
        this.t = v22Var;
        this.u = 1.0f;
        this.w = 0;
        this.x = ij1.b;
        this.z = -2147483647L;
    }
}
