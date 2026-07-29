package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ihc {
    public static final q8a.b u = new q8a.b(new Object());
    public final gcg a;
    public final q8a.b b;
    public final long c;
    public final long d;
    public final int e;

    @l1b
    public final p15 f;
    public final boolean g;
    public final pgg h;
    public final ehg i;
    public final List<ada> j;
    public final q8a.b k;
    public final boolean l;
    public final int m;
    public final int n;
    public final khc o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public ihc(gcg gcgVar, q8a.b bVar, long j, long j2, int i, @l1b p15 p15Var, boolean z, pgg pggVar, ehg ehgVar, List<ada> list, q8a.b bVar2, boolean z2, int i2, int i3, khc khcVar, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = gcgVar;
        this.b = bVar;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = p15Var;
        this.g = z;
        this.h = pggVar;
        this.i = ehgVar;
        this.j = list;
        this.k = bVar2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = khcVar;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static ihc createDummy(ehg ehgVar) {
        gcg gcgVar = gcg.a;
        q8a.b bVar = u;
        return new ihc(gcgVar, bVar, ij1.b, 0L, 1, null, false, pgg.e, ehgVar, qk7.of(), bVar, false, 1, 0, khc.d, 0L, 0L, 0L, 0L, false);
    }

    public static q8a.b getDummyPeriodForEmptyTimeline() {
        return u;
    }

    @vv1
    public ihc copyWithEstimatedPosition() {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, getEstimatedPositionUs(), SystemClock.elapsedRealtime(), this.p);
    }

    @vv1
    public ihc copyWithIsLoading(boolean z) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithLoadingMediaPeriodId(q8a.b bVar) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, bVar, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithNewPosition(q8a.b bVar, long j, long j2, long j3, long j4, pgg pggVar, ehg ehgVar, List<ada> list) {
        return new ihc(this.a, bVar, j2, j3, this.e, this.f, this.g, pggVar, ehgVar, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    @vv1
    public ihc copyWithPlayWhenReady(boolean z, int i, int i2) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithPlaybackError(@l1b p15 p15Var) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, p15Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithPlaybackParameters(khc khcVar) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, khcVar, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithPlaybackState(int i) {
        return new ihc(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    @vv1
    public ihc copyWithSleepingForOffload(boolean z) {
        return new ihc(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    @vv1
    public ihc copyWithTimeline(gcg gcgVar) {
        return new ihc(gcgVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public long getEstimatedPositionUs() {
        long j;
        long j2;
        if (!isPlaying()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return x8h.msToUs(x8h.usToMs(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public boolean isPlaying() {
        return this.e == 3 && this.l && this.n == 0;
    }

    public void updatePositionUs(long j) {
        this.s = j;
        this.t = SystemClock.elapsedRealtime();
    }
}
