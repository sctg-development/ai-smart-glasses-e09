package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class s22 extends tyh {
    public final long N;
    public final long Q;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final boolean g1;
    public final ArrayList<r22> h1;
    public final gcg.d i1;

    @l1b
    public c j1;

    @l1b
    public d k1;
    public long l1;
    public long m1;

    public static final class b {
        public final q8a a;
        public long b;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean d = true;
        public long c = Long.MIN_VALUE;

        public b(q8a q8aVar) {
            this.a = (q8a) r80.checkNotNull(q8aVar);
        }

        public s22 build() {
            this.h = true;
            return new s22(this);
        }

        @vn1
        public b setAllowDynamicClippingUpdates(boolean z) {
            r80.checkState(!this.h);
            this.e = z;
            return this;
        }

        @vn1
        public b setAllowUnseekableMedia(boolean z) {
            r80.checkState(!this.h);
            this.g = z;
            return this;
        }

        @vn1
        public b setEnableInitialDiscontinuity(boolean z) {
            r80.checkState(!this.h);
            this.d = z;
            return this;
        }

        @vn1
        public b setEndPositionMs(long j) {
            return setEndPositionUs(x8h.msToUs(j));
        }

        @vn1
        public b setEndPositionUs(long j) {
            r80.checkState(!this.h);
            this.c = j;
            return this;
        }

        @vn1
        public b setRelativeToDefaultPosition(boolean z) {
            r80.checkState(!this.h);
            this.f = z;
            return this;
        }

        @vn1
        public b setStartPositionMs(long j) {
            return setStartPositionUs(x8h.msToUs(j));
        }

        @vn1
        public b setStartPositionUs(long j) {
            r80.checkArgument(j >= 0);
            r80.checkState(!this.h);
            this.b = j;
            return this;
        }
    }

    public static final class c extends zh6 {
        public final long f;
        public final long g;
        public final long h;
        public final boolean i;

        public c(gcg gcgVar, long j, long j2, boolean z) throws d {
            super(gcgVar);
            if (j2 != Long.MIN_VALUE && j2 < j) {
                throw new d(2, j, j2);
            }
            boolean z2 = false;
            if (gcgVar.getPeriodCount() != 1) {
                throw new d(0);
            }
            gcg.d window = gcgVar.getWindow(0, new gcg.d());
            long jMax = Math.max(0L, j);
            if (!z && !window.k && jMax != 0 && !window.h) {
                throw new d(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? window.m : Math.max(0L, j2);
            long j3 = window.m;
            if (j3 != ij1.b) {
                jMax2 = jMax2 > j3 ? j3 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f = jMax;
            this.g = jMax2;
            this.h = jMax2 == ij1.b ? -9223372036854775807L : jMax2 - jMax;
            if (window.i && (jMax2 == ij1.b || (j3 != ij1.b && jMax2 == j3))) {
                z2 = true;
            }
            this.i = z2;
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
            this.e.getPeriod(0, bVar, z);
            long positionInWindowUs = bVar.getPositionInWindowUs() - this.f;
            long j = this.h;
            return bVar.set(bVar.a, bVar.b, 0, j == ij1.b ? -9223372036854775807L : j - positionInWindowUs, positionInWindowUs);
        }

        @Override // defpackage.zh6, defpackage.gcg
        public gcg.d getWindow(int i, gcg.d dVar, long j) {
            this.e.getWindow(0, dVar, 0L);
            long j2 = dVar.p;
            long j3 = this.f;
            dVar.p = j2 + j3;
            dVar.m = this.h;
            dVar.i = this.i;
            long j4 = dVar.l;
            if (j4 != ij1.b) {
                long jMax = Math.max(j4, j3);
                dVar.l = jMax;
                long j5 = this.g;
                if (j5 != ij1.b) {
                    jMax = Math.min(jMax, j5);
                }
                dVar.l = jMax - this.f;
            }
            long jUsToMs = x8h.usToMs(this.f);
            long j6 = dVar.e;
            if (j6 != ij1.b) {
                dVar.e = j6 + jUsToMs;
            }
            long j7 = dVar.f;
            if (j7 != ij1.b) {
                dVar.f = j7 + jUsToMs;
            }
            return dVar;
        }
    }

    public static final class d extends IOException {
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;
        public final int a;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public d(int i) {
            this(i, ij1.b, ij1.b);
        }

        private static String getReasonDescription(int i, long j, long j2) {
            if (i == 0) {
                return "invalid period count";
            }
            if (i == 1) {
                return "not seekable to start";
            }
            if (i != 2) {
                return "unknown";
            }
            r80.checkState((j == ij1.b || j2 == ij1.b) ? false : true);
            return "start exceeds end. Start time: " + j + ", End time: " + j2;
        }

        public d(int i, long j, long j2) {
            super("Illegal clipping: " + getReasonDescription(i, j, j2));
            this.a = i;
        }
    }

    private void refreshClippedTimeline(gcg gcgVar) {
        long j;
        long j2;
        gcgVar.getWindow(0, this.i1);
        long positionInFirstPeriodUs = this.i1.getPositionInFirstPeriodUs();
        if (this.j1 == null || this.h1.isEmpty() || this.Y) {
            long j3 = this.N;
            long j4 = this.Q;
            if (this.Z) {
                long defaultPositionUs = this.i1.getDefaultPositionUs();
                j3 += defaultPositionUs;
                j4 += defaultPositionUs;
            }
            this.l1 = positionInFirstPeriodUs + j3;
            this.m1 = this.Q != Long.MIN_VALUE ? positionInFirstPeriodUs + j4 : Long.MIN_VALUE;
            int size = this.h1.size();
            for (int i = 0; i < size; i++) {
                this.h1.get(i).updateClipping(this.l1, this.m1);
            }
            j = j3;
            j2 = j4;
        } else {
            long j5 = this.l1 - positionInFirstPeriodUs;
            j2 = this.Q != Long.MIN_VALUE ? this.m1 - positionInFirstPeriodUs : Long.MIN_VALUE;
            j = j5;
        }
        try {
            c cVar = new c(gcgVar, j, j2, this.g1);
            this.j1 = cVar;
            m(cVar);
        } catch (d e) {
            this.k1 = e;
            for (int i2 = 0; i2 < this.h1.size(); i2++) {
                this.h1.get(i2).setClippingError(this.k1);
            }
        }
    }

    @Override // defpackage.tyh
    public void F(gcg gcgVar) {
        if (this.k1 != null) {
            return;
        }
        refreshClippedTimeline(gcgVar);
    }

    @Override // defpackage.tyh, defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return getMediaItem().f.equals(h1aVar.f) && this.L.canUpdateMediaItem(h1aVar);
    }

    @Override // defpackage.tyh, defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        r22 r22Var = new r22(this.L.createPeriod(bVar, gnVar, j), this.X, this.l1, this.m1);
        this.h1.add(r22Var);
        return r22Var;
    }

    @Override // defpackage.dn2, defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        d dVar = this.k1;
        if (dVar != null) {
            throw dVar;
        }
        super.maybeThrowSourceInfoRefreshError();
    }

    @Override // defpackage.tyh, defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
        r80.checkState(this.h1.remove(o4aVar));
        this.L.releasePeriod(((r22) o4aVar).a);
        if (!this.h1.isEmpty() || this.Y) {
            return;
        }
        refreshClippedTimeline(((c) r80.checkNotNull(this.j1)).e);
    }

    @Override // defpackage.dn2, defpackage.dq0
    public void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.k1 = null;
        this.j1 = null;
    }

    @Deprecated
    public s22(q8a q8aVar, long j, long j2) {
        this(new b(q8aVar).setStartPositionUs(j).setEndPositionUs(j2));
    }

    @Deprecated
    public s22(q8a q8aVar, long j) {
        this(new b(q8aVar).setEndPositionUs(j).setRelativeToDefaultPosition(true));
    }

    @Deprecated
    public s22(q8a q8aVar, long j, long j2, boolean z, boolean z2, boolean z3) {
        this(new b(q8aVar).setStartPositionUs(j).setEndPositionUs(j2).setEnableInitialDiscontinuity(z).setAllowDynamicClippingUpdates(z2).setRelativeToDefaultPosition(z3));
    }

    private s22(b bVar) {
        super(bVar.a);
        this.N = bVar.b;
        this.Q = bVar.c;
        this.X = bVar.d;
        this.Y = bVar.e;
        this.Z = bVar.f;
        this.g1 = bVar.g;
        this.h1 = new ArrayList<>();
        this.i1 = new gcg.d();
    }
}
