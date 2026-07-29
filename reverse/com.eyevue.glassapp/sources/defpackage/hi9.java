package defpackage;

import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class hi9 extends tyh {
    public final boolean N;
    public final gcg.d Q;
    public final gcg.b X;
    public a Y;

    @l1b
    public gi9 Z;
    public boolean g1;
    public boolean h1;
    public boolean i1;

    public static final class a extends zh6 {
        public static final Object h = new Object();

        @l1b
        public final Object f;

        @l1b
        public final Object g;

        private a(gcg gcgVar, @l1b Object obj, @l1b Object obj2) {
            super(gcgVar);
            this.f = obj;
            this.g = obj2;
        }

        public static a createWithPlaceholderTimeline(h1a h1aVar) {
            return new a(new b(h1aVar), gcg.d.q, h);
        }

        public static a createWithRealTimeline(gcg gcgVar, @l1b Object obj, @l1b Object obj2) {
            return new a(gcgVar, obj, obj2);
        }

        public a cloneWithUpdatedTimeline(gcg gcgVar) {
            return new a(gcgVar, this.f, this.g);
        }

        @Override // defpackage.zh6, defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            Object obj2;
            gcg gcgVar = this.e;
            if (h.equals(obj) && (obj2 = this.g) != null) {
                obj = obj2;
            }
            return gcgVar.getIndexOfPeriod(obj);
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            this.e.getPeriod(i, bVar, z);
            if (Objects.equals(bVar.b, this.g) && z) {
                bVar.b = h;
            }
            return bVar;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public Object getUidOfPeriod(int i) {
            Object uidOfPeriod = this.e.getUidOfPeriod(i);
            return Objects.equals(uidOfPeriod, this.g) ? h : uidOfPeriod;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            this.e.getWindow(i, dVar, j);
            if (Objects.equals(dVar.a, this.f)) {
                dVar.a = gcg.d.q;
            }
            return dVar;
        }
    }

    @mkh
    public static final class b extends gcg {
        public final h1a e;

        public b(h1a h1aVar) {
            this.e = h1aVar;
        }

        @Override // defpackage.gcg
        public int getIndexOfPeriod(Object obj) {
            return obj == a.h ? 0 : -1;
        }

        @Override // defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            bVar.set(z ? 0 : null, z ? a.h : null, 0, ij1.b, 0L, mf.l, true);
            return bVar;
        }

        @Override // defpackage.gcg
        public int getPeriodCount() {
            return 1;
        }

        @Override // defpackage.gcg
        public Object getUidOfPeriod(int i) {
            return a.h;
        }

        @Override // defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            dVar.set(gcg.d.q, this.e, null, ij1.b, ij1.b, ij1.b, false, true, null, 0L, ij1.b, 0, 0, 0L);
            dVar.k = true;
            return dVar;
        }

        @Override // defpackage.gcg
        public int getWindowCount() {
            return 1;
        }
    }

    public hi9(q8a q8aVar, boolean z) {
        super(q8aVar);
        this.N = z && q8aVar.isSingleWindow();
        this.Q = new gcg.d();
        this.X = new gcg.b();
        gcg initialTimeline = q8aVar.getInitialTimeline();
        if (initialTimeline == null) {
            this.Y = a.createWithPlaceholderTimeline(q8aVar.getMediaItem());
        } else {
            this.Y = a.createWithRealTimeline(initialTimeline, null, null);
            this.i1 = true;
        }
    }

    private Object getExternalPeriodUid(Object obj) {
        return (this.Y.g == null || !this.Y.g.equals(obj)) ? obj : a.h;
    }

    private Object getInternalPeriodUid(Object obj) {
        return (this.Y.g == null || !obj.equals(a.h)) ? obj : this.Y.g;
    }

    @wmd({"unpreparedMaskingMediaPeriod"})
    private boolean setPreparePositionOverrideToUnpreparedMaskingPeriod(long j) {
        gi9 gi9Var = this.Z;
        int indexOfPeriod = this.Y.getIndexOfPeriod(gi9Var.a.a);
        if (indexOfPeriod == -1) {
            return false;
        }
        long j2 = this.Y.getPeriod(indexOfPeriod, this.X).d;
        if (j2 != ij1.b && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        gi9Var.overridePreparePositionUs(j);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.tyh
    public void F(gcg gcgVar) {
        long j;
        q8a.b bVarCopyWithPeriodUid;
        if (this.h1) {
            this.Y = this.Y.cloneWithUpdatedTimeline(gcgVar);
            gi9 gi9Var = this.Z;
            if (gi9Var != null) {
                setPreparePositionOverrideToUnpreparedMaskingPeriod(gi9Var.getPreparePositionOverrideUs());
            }
        } else {
            if (!gcgVar.isEmpty()) {
                gcgVar.getWindow(0, this.Q);
                long defaultPositionUs = this.Q.getDefaultPositionUs();
                Object obj = this.Q.a;
                gi9 gi9Var2 = this.Z;
                if (gi9Var2 != null) {
                    long preparePositionUs = gi9Var2.getPreparePositionUs();
                    this.Y.getPeriodByUid(this.Z.a.a, this.X);
                    long positionInWindowUs = this.X.getPositionInWindowUs() + preparePositionUs;
                    if (positionInWindowUs != this.Y.getWindow(0, this.Q).getDefaultPositionUs()) {
                        j = positionInWindowUs;
                    } else {
                        j = defaultPositionUs;
                    }
                } else {
                    j = defaultPositionUs;
                }
                Pair<Object, Long> periodPositionUs = gcgVar.getPeriodPositionUs(this.Q, this.X, 0, j);
                Object obj2 = periodPositionUs.first;
                long jLongValue = ((Long) periodPositionUs.second).longValue();
                this.Y = this.i1 ? this.Y.cloneWithUpdatedTimeline(gcgVar) : a.createWithRealTimeline(gcgVar, obj, obj2);
                gi9 gi9Var3 = this.Z;
                if (gi9Var3 != null && setPreparePositionOverrideToUnpreparedMaskingPeriod(jLongValue)) {
                    q8a.b bVar = gi9Var3.a;
                    bVarCopyWithPeriodUid = bVar.copyWithPeriodUid(getInternalPeriodUid(bVar.a));
                }
                this.i1 = true;
                this.h1 = true;
                m(this.Y);
                if (bVarCopyWithPeriodUid != null) {
                    ((gi9) r80.checkNotNull(this.Z)).createPeriod(bVarCopyWithPeriodUid);
                }
            }
            this.Y = this.i1 ? this.Y.cloneWithUpdatedTimeline(gcgVar) : a.createWithRealTimeline(gcgVar, gcg.d.q, a.h);
        }
        bVarCopyWithPeriodUid = null;
        this.i1 = true;
        this.h1 = true;
        m(this.Y);
        if (bVarCopyWithPeriodUid != null) {
            ((gi9) r80.checkNotNull(this.Z)).createPeriod(bVarCopyWithPeriodUid);
        }
    }

    @Override // defpackage.tyh, defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return this.L.canUpdateMediaItem(h1aVar);
    }

    public gcg getTimeline() {
        return this.Y;
    }

    @Override // defpackage.tyh
    public void prepareSourceInternal() {
        if (this.N) {
            return;
        }
        this.g1 = true;
        H();
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        ((gi9) o4aVar).releasePeriod();
        if (o4aVar == this.Z) {
            this.Z = null;
        }
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        this.h1 = false;
        this.g1 = false;
        super.releaseSourceInternal();
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void updateMediaItem(h1a h1aVar) {
        if (this.i1) {
            this.Y = this.Y.cloneWithUpdatedTimeline(new hcg(this.Y.e, h1aVar));
        } else {
            this.Y = a.createWithPlaceholderTimeline(h1aVar);
        }
        this.L.updateMediaItem(h1aVar);
    }

    @Override // defpackage.tyh
    @l1b
    public q8a.b z(q8a.b bVar) {
        return bVar.copyWithPeriodUid(getExternalPeriodUid(bVar.a));
    }

    @Override // defpackage.tyh, defpackage.q8a
    public gi9 createPeriod(q8a.b bVar, gn gnVar, long j) {
        gi9 gi9Var = new gi9(bVar, gnVar, j);
        gi9Var.setMediaSource(this.L);
        if (this.h1) {
            gi9Var.createPeriod(bVar.copyWithPeriodUid(getInternalPeriodUid(bVar.a)));
        } else {
            this.Z = gi9Var;
            if (!this.g1) {
                this.g1 = true;
                H();
            }
        }
        return gi9Var;
    }
}
