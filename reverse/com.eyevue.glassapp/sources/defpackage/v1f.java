package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class v1f extends gcg {
    public static final Object r = new Object();
    public static final h1a s = new h1a.c().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final boolean n;

    @l1b
    public final Object o;

    @l1b
    public final h1a p;

    @l1b
    public final h1a.g q;

    @Deprecated
    public v1f(long j, boolean z, boolean z2, boolean z3, @l1b Object obj, @l1b Object obj2) {
        this(j, j, 0L, 0L, z, z2, z3, obj, obj2);
    }

    @Override // defpackage.gcg
    public int getIndexOfPeriod(Object obj) {
        return r.equals(obj) ? 0 : -1;
    }

    @Override // defpackage.gcg
    public gcg.b getPeriod(int i, gcg.b bVar, boolean z) {
        r80.checkIndex(i, 0, 1);
        return bVar.set(null, z ? r : null, 0, this.h, -this.j);
    }

    @Override // defpackage.gcg
    public int getPeriodCount() {
        return 1;
    }

    @Override // defpackage.gcg
    public Object getUidOfPeriod(int i) {
        r80.checkIndex(i, 0, 1);
        return r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.gcg
    public gcg.d getWindow(int i, gcg.d dVar, long j) {
        long j2;
        r80.checkIndex(i, 0, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (!z || this.n || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.i;
            if (j4 != ij1.b) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        return dVar.set(gcg.d.q, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
    }

    @Override // defpackage.gcg
    public int getWindowCount() {
        return 1;
    }

    public v1f(long j, boolean z, boolean z2, boolean z3, @l1b Object obj, h1a h1aVar) {
        this(j, j, 0L, 0L, z, z2, z3, obj, h1aVar);
    }

    @Deprecated
    public v1f(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @l1b Object obj, @l1b Object obj2) {
        this(ij1.b, ij1.b, ij1.b, j, j2, j3, j4, z, z2, z3, obj, obj2);
    }

    public v1f(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, @l1b Object obj, h1a h1aVar) {
        this(ij1.b, ij1.b, ij1.b, j, j2, j3, j4, z, z2, false, obj, h1aVar, z3 ? h1aVar.d : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public v1f(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, @l1b Object obj, @l1b Object obj2) {
        h1a h1aVar = s;
        this(j, j2, j3, j4, j5, j6, j7, z, z2, false, obj, h1aVar.buildUpon().setTag(obj2).build(), z3 ? h1aVar.d : null);
    }

    @Deprecated
    public v1f(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, @l1b Object obj, h1a h1aVar, @l1b h1a.g gVar) {
        this(j, j2, j3, j4, j5, j6, j7, z, z2, false, obj, h1aVar, gVar);
    }

    public v1f(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, @l1b Object obj, h1a h1aVar, @l1b h1a.g gVar) {
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j6;
        this.k = j7;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = obj;
        this.p = (h1a) r80.checkNotNull(h1aVar);
        this.q = gVar;
    }
}
