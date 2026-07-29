package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class jr3 implements zib {
    public static final int m = 72000;
    public static final int n = 100000;
    public static final int o = 30000;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 3;
    public static final int t = 4;
    public final yib a;
    public final long b;
    public final long c;
    public final uif d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    public final class b implements lbe {
        private b() {
        }

        @Override // defpackage.lbe
        public long getDurationUs() {
            return jr3.this.d.a(jr3.this.f);
        }

        @Override // defpackage.lbe
        public lbe.a getSeekPoints(long j) {
            return new lbe.a(new nbe(j, x8h.constrainValue((jr3.this.b + BigInteger.valueOf(jr3.this.d.b(j)).multiply(BigInteger.valueOf(jr3.this.c - jr3.this.b)).divide(BigInteger.valueOf(jr3.this.f)).longValue()) - 30000, jr3.this.b, jr3.this.c - 1)));
        }

        @Override // defpackage.lbe
        public boolean isSeekable() {
            return true;
        }
    }

    public jr3(uif uifVar, long j, long j2, long j3, long j4, boolean z) {
        r80.checkArgument(j >= 0 && j2 > j);
        this.d = uifVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
        this.a = new yib();
    }

    private long getNextSeekPosition(q85 q85Var) throws IOException {
        if (this.i == this.j) {
            return -1L;
        }
        long position = q85Var.getPosition();
        if (!this.a.skipToNextPage(q85Var, this.j)) {
            long j = this.i;
            if (j != position) {
                return j;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.a.populate(q85Var, false);
        q85Var.resetPeekPosition();
        long j2 = this.h;
        yib yibVar = this.a;
        long j3 = yibVar.c;
        long j4 = j2 - j3;
        int i = yibVar.h + yibVar.i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.j = position;
            this.l = j3;
        } else {
            this.i = q85Var.getPosition() + ((long) i);
            this.k = this.a.c;
        }
        long j5 = this.j;
        long j6 = this.i;
        if (j5 - j6 < 100000) {
            this.j = j6;
            return j6;
        }
        long position2 = q85Var.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j7 = this.j;
        long j8 = this.i;
        return x8h.constrainValue(position2 + ((j4 * (j7 - j8)) / (this.l - this.k)), j8, j7 - 1);
    }

    private void skipToPageOfTargetGranule(q85 q85Var) throws IOException {
        while (true) {
            this.a.skipToNextPage(q85Var);
            this.a.populate(q85Var, false);
            yib yibVar = this.a;
            if (yibVar.c > this.h) {
                q85Var.resetPeekPosition();
                return;
            } else {
                q85Var.skipFully(yibVar.h + yibVar.i);
                this.i = q85Var.getPosition();
                this.k = this.a.c;
            }
        }
    }

    @mkh
    public long e(q85 q85Var) throws IOException {
        this.a.reset();
        if (!this.a.skipToNextPage(q85Var)) {
            throw new EOFException();
        }
        this.a.populate(q85Var, false);
        yib yibVar = this.a;
        q85Var.skipFully(yibVar.h + yibVar.i);
        long j = this.a.c;
        while (true) {
            yib yibVar2 = this.a;
            if ((yibVar2.b & 4) == 4 || !yibVar2.skipToNextPage(q85Var) || q85Var.getPosition() >= this.c || !this.a.populate(q85Var, true)) {
                break;
            }
            yib yibVar3 = this.a;
            if (!s85.skipFullyQuietly(q85Var, yibVar3.h + yibVar3.i)) {
                break;
            }
            j = this.a.c;
        }
        return j;
    }

    @Override // defpackage.zib
    public long read(q85 q85Var) throws IOException {
        int i = this.e;
        if (i == 0) {
            long position = q85Var.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long nextSeekPosition = getNextSeekPosition(q85Var);
                if (nextSeekPosition != -1) {
                    return nextSeekPosition;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            skipToPageOfTargetGranule(q85Var);
            this.e = 4;
            return -(this.k + 2);
        }
        this.f = e(q85Var);
        this.e = 4;
        return this.g;
    }

    @Override // defpackage.zib
    public void startSeek(long j) {
        this.h = x8h.constrainValue(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }

    @Override // defpackage.zib
    @l1b
    public b createSeekMap() {
        if (this.f != 0) {
            return new b();
        }
        return null;
    }
}
