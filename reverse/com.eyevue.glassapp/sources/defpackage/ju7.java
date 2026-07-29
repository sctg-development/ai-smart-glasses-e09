package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class ju7 implements Iterable<Integer>, cc8 {

    @dza
    public static final a d = new a(null);
    public final int a;
    public final int b;
    public final int c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final ju7 fromClosedRange(int i, int i2, int i3) {
            return new ju7(i, i2, i3);
        }

        private a() {
        }
    }

    public ju7(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = i;
        this.b = vwc.getProgressionLastElement(i, i2, i3);
        this.c = i3;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof ju7) {
            if (!isEmpty() || !((ju7) obj).isEmpty()) {
                ju7 ju7Var = (ju7) obj;
                if (this.a != ju7Var.a || this.b != ju7Var.b || this.c != ju7Var.c) {
                }
            }
            return true;
        }
        return false;
    }

    public final int getFirst() {
        return this.a;
    }

    public final int getLast() {
        return this.b;
    }

    public final int getStep() {
        return this.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        if (this.c > 0) {
            if (this.a <= this.b) {
                return false;
            }
        } else if (this.a >= this.b) {
            return false;
        }
        return true;
    }

    @dza
    public String toString() {
        StringBuilder sb;
        int i;
        if (this.c > 0) {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append("..");
            sb.append(this.b);
            sb.append(" step ");
            i = this.c;
        } else {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append(" downTo ");
            sb.append(this.b);
            sb.append(" step ");
            i = -this.c;
        }
        sb.append(i);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<Integer> iterator() {
        return new ku7(this.a, this.b, this.c);
    }
}
