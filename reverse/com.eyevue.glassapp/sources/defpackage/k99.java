package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public final class k99 extends tyh {
    public final int N;
    public final Map<q8a.b, q8a.b> Q;
    public final Map<o4a, q8a.b> X;

    public static final class a extends zh6 {
        public a(gcg gcgVar) {
            super(gcgVar);
        }

        @Override // defpackage.zh6, defpackage.gcg
        public int getNextWindowIndex(int i, int i2, boolean z) {
            int nextWindowIndex = this.e.getNextWindowIndex(i, i2, z);
            return nextWindowIndex == -1 ? getFirstWindowIndex(z) : nextWindowIndex;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public int getPreviousWindowIndex(int i, int i2, boolean z) {
            int previousWindowIndex = this.e.getPreviousWindowIndex(i, i2, z);
            return previousWindowIndex == -1 ? getLastWindowIndex(z) : previousWindowIndex;
        }
    }

    public static final class b extends v0 {
        public final gcg h;
        public final int i;
        public final int j;
        public final int k;

        public b(gcg gcgVar, int i) {
            super(false, new use.b(i));
            this.h = gcgVar;
            int periodCount = gcgVar.getPeriodCount();
            this.i = periodCount;
            this.j = gcgVar.getWindowCount();
            this.k = i;
            if (periodCount > 0) {
                r80.checkState(i <= Integer.MAX_VALUE / periodCount, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // defpackage.v0
        public int a(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // defpackage.v0
        public int b(int i) {
            return i / this.j;
        }

        @Override // defpackage.v0
        public Object c(int i) {
            return Integer.valueOf(i);
        }

        @Override // defpackage.v0
        public int d(int i) {
            return i * this.i;
        }

        @Override // defpackage.v0
        public int e(int i) {
            return i * this.j;
        }

        @Override // defpackage.v0
        public gcg f(int i) {
            return this.h;
        }

        @Override // defpackage.v0
        public int getChildIndexByPeriodIndex(int i) {
            return i / this.i;
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return this.i * this.k;
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return this.j * this.k;
        }
    }

    public k99(q8a q8aVar) {
        this(q8aVar, Integer.MAX_VALUE);
    }

    @Override // defpackage.tyh
    public void F(gcg gcgVar) {
        m(this.N != Integer.MAX_VALUE ? new b(gcgVar, this.N) : new a(gcgVar));
    }

    @Override // defpackage.tyh, defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        if (this.N == Integer.MAX_VALUE) {
            return this.L.createPeriod(bVar, gnVar, j);
        }
        q8a.b bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(v0.getChildPeriodUidFromConcatenatedUid(bVar.a));
        this.Q.put(bVarCopyWithPeriodUid, bVar);
        o4a o4aVarCreatePeriod = this.L.createPeriod(bVarCopyWithPeriodUid, gnVar, j);
        this.X.put(o4aVarCreatePeriod, bVarCopyWithPeriodUid);
        return o4aVarCreatePeriod;
    }

    @Override // defpackage.tyh, defpackage.q8a
    @l1b
    public gcg getInitialTimeline() {
        hi9 hi9Var = (hi9) this.L;
        return this.N != Integer.MAX_VALUE ? new b(hi9Var.getTimeline(), this.N) : new a(hi9Var.getTimeline());
    }

    @Override // defpackage.tyh, defpackage.q8a
    public boolean isSingleWindow() {
        return false;
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        this.L.releasePeriod(o4aVar);
        q8a.b bVarRemove = this.X.remove(o4aVar);
        if (bVarRemove != null) {
            this.Q.remove(bVarRemove);
        }
    }

    @Override // defpackage.tyh
    @l1b
    public q8a.b z(q8a.b bVar) {
        return this.N != Integer.MAX_VALUE ? this.Q.get(bVar) : bVar;
    }

    public k99(q8a q8aVar, int i) {
        super(new hi9(q8aVar, false));
        r80.checkArgument(i > 0);
        this.N = i;
        this.Q = new HashMap();
        this.X = new HashMap();
    }
}
