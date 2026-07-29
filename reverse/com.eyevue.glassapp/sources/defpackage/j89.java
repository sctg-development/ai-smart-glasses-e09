package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class j89 implements Iterable<Long>, cc8 {

    @dza
    public static final a d = new a(null);
    public final long a;
    public final long b;
    public final long c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final j89 fromClosedRange(long j, long j2, long j3) {
            return new j89(j, j2, j3);
        }

        private a() {
        }
    }

    public j89(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = j;
        this.b = vwc.getProgressionLastElement(j, j2, j3);
        this.c = j3;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof j89) {
            if (!isEmpty() || !((j89) obj).isEmpty()) {
                j89 j89Var = (j89) obj;
                if (this.a != j89Var.a || this.b != j89Var.b || this.c != j89Var.c) {
                }
            }
            return true;
        }
        return false;
    }

    public final long getFirst() {
        return this.a;
    }

    public final long getLast() {
        return this.b;
    }

    public final long getStep() {
        return this.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = 31;
        long j2 = this.a;
        long j3 = this.b;
        long j4 = j * (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32)));
        long j5 = this.c;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    public boolean isEmpty() {
        long j = this.c;
        long j2 = this.a;
        long j3 = this.b;
        if (j > 0) {
            if (j2 <= j3) {
                return false;
            }
        } else if (j2 >= j3) {
            return false;
        }
        return true;
    }

    @dza
    public String toString() {
        StringBuilder sb;
        long j;
        if (this.c > 0) {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append("..");
            sb.append(this.b);
            sb.append(" step ");
            j = this.c;
        } else {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append(" downTo ");
            sb.append(this.b);
            sb.append(" step ");
            j = -this.c;
        }
        sb.append(j);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<Long> iterator() {
        return new k89(this.a, this.b, this.c);
    }
}
