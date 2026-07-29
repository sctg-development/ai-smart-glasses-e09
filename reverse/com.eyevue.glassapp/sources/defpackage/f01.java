package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class f01 {
    public static final long e = 262144;
    public final a a;
    public final f b;

    @l1b
    public c c;
    public final int d;

    public static class a implements lbe {
        public final d d;
        public final long e;
        public final long f;
        public final long g;
        public final long h;
        public final long i;
        public final long j;

        public a(d dVar, long j, long j2, long j3, long j4, long j5, long j6) {
            this.d = dVar;
            this.e = j;
            this.f = j2;
            this.g = j3;
            this.h = j4;
            this.i = j5;
            this.j = j6;
        }

        @Override // defpackage.lbe
        public long getDurationUs() {
            return this.e;
        }

        @Override // defpackage.lbe
        public lbe.a getSeekPoints(long j) {
            return new lbe.a(new nbe(j, c.h(this.d.timeUsToTargetTime(j), this.f, this.g, this.h, this.i, this.j)));
        }

        @Override // defpackage.lbe
        public boolean isSeekable() {
            return true;
        }

        public long timeUsToTargetTime(long j) {
            return this.d.timeUsToTargetTime(j);
        }
    }

    public static final class b implements d {
        @Override // f01.d
        public long timeUsToTargetTime(long j) {
            return j;
        }
    }

    public static class c {
        public final long a;
        public final long b;
        public final long c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;

        public c(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
            this.a = j;
            this.b = j2;
            this.d = j3;
            this.e = j4;
            this.f = j5;
            this.g = j6;
            this.c = j7;
            this.h = h(j2, j3, j4, j5, j6, j7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getCeilingBytePosition() {
            return this.g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getFloorBytePosition() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getNextSearchBytePosition() {
            return this.h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getSeekTimeUs() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long getTargetTimePosition() {
            return this.b;
        }

        public static long h(long j, long j2, long j3, long j4, long j5, long j6) {
            if (j4 + 1 >= j5 || j2 + 1 >= j3) {
                return j4;
            }
            long j7 = (long) ((j - j2) * ((j5 - j4) / (j3 - j2)));
            return x8h.constrainValue(((j7 + j4) - j6) - (j7 / 20), j4, j5 - 1);
        }

        private void updateNextSearchBytePosition() {
            this.h = h(this.b, this.d, this.e, this.f, this.g, this.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateSeekCeiling(long j, long j2) {
            this.e = j;
            this.g = j2;
            updateNextSearchBytePosition();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateSeekFloor(long j, long j2) {
            this.d = j;
            this.f = j2;
            updateNextSearchBytePosition();
        }
    }

    public interface d {
        long timeUsToTargetTime(long j);
    }

    public static final class e {
        public static final int d = 0;
        public static final int e = -1;
        public static final int f = -2;
        public static final int g = -3;
        public static final e h = new e(-3, ij1.b, -1);
        public final int a;
        public final long b;
        public final long c;

        private e(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static e overestimatedResult(long j, long j2) {
            return new e(-1, j, j2);
        }

        public static e targetFoundResult(long j) {
            return new e(0, ij1.b, j);
        }

        public static e underestimatedResult(long j, long j2) {
            return new e(-2, j, j2);
        }
    }

    public interface f {
        default void onSeekFinished() {
        }

        e searchForTimestamp(q85 q85Var, long j) throws IOException;
    }

    public f01(d dVar, f fVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.b = fVar;
        this.d = i;
        this.a = new a(dVar, j, j2, j3, j4, j5, j6);
    }

    public c a(long j) {
        return new c(j, this.a.timeUsToTargetTime(j), this.a.f, this.a.g, this.a.h, this.a.i, this.a.j);
    }

    public final void b(boolean z, long j) {
        this.c = null;
        this.b.onSeekFinished();
        c(z, j);
    }

    public void c(boolean z, long j) {
    }

    public final int d(q85 q85Var, long j, jnc jncVar) {
        if (j == q85Var.getPosition()) {
            return 0;
        }
        jncVar.a = j;
        return 1;
    }

    public final boolean e(q85 q85Var, long j) throws IOException {
        long position = j - q85Var.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        q85Var.skipFully((int) position);
        return true;
    }

    public final lbe getSeekMap() {
        return this.a;
    }

    public int handlePendingSeek(q85 q85Var, jnc jncVar) throws IOException {
        while (true) {
            c cVar = (c) r80.checkStateNotNull(this.c);
            long floorBytePosition = cVar.getFloorBytePosition();
            long ceilingBytePosition = cVar.getCeilingBytePosition();
            long nextSearchBytePosition = cVar.getNextSearchBytePosition();
            if (ceilingBytePosition - floorBytePosition <= this.d) {
                b(false, floorBytePosition);
                return d(q85Var, floorBytePosition, jncVar);
            }
            if (!e(q85Var, nextSearchBytePosition)) {
                return d(q85Var, nextSearchBytePosition, jncVar);
            }
            q85Var.resetPeekPosition();
            e eVarSearchForTimestamp = this.b.searchForTimestamp(q85Var, cVar.getTargetTimePosition());
            int i = eVarSearchForTimestamp.a;
            if (i == -3) {
                b(false, nextSearchBytePosition);
                return d(q85Var, nextSearchBytePosition, jncVar);
            }
            if (i == -2) {
                cVar.updateSeekFloor(eVarSearchForTimestamp.b, eVarSearchForTimestamp.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    e(q85Var, eVarSearchForTimestamp.c);
                    b(true, eVarSearchForTimestamp.c);
                    return d(q85Var, eVarSearchForTimestamp.c, jncVar);
                }
                cVar.updateSeekCeiling(eVarSearchForTimestamp.b, eVarSearchForTimestamp.c);
            }
        }
    }

    public final boolean isSeeking() {
        return this.c != null;
    }

    public final void setSeekTargetUs(long j) {
        c cVar = this.c;
        if (cVar == null || cVar.getSeekTimeUs() != j) {
            this.c = a(j);
        }
    }
}
