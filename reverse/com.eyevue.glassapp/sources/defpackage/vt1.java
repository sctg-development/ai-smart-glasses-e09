package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class vt1 implements Iterable<Character>, cc8 {

    @dza
    public static final a d = new a(null);
    public final char a;
    public final char b;
    public final int c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final vt1 fromClosedRange(char c, char c2, int i) {
            return new vt1(c, c2, i);
        }

        private a() {
        }
    }

    public vt1(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = c;
        this.b = (char) vwc.getProgressionLastElement((int) c, (int) c2, i);
        this.c = i;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof vt1) {
            if (!isEmpty() || !((vt1) obj).isEmpty()) {
                vt1 vt1Var = (vt1) obj;
                if (this.a != vt1Var.a || this.b != vt1Var.b || this.c != vt1Var.c) {
                }
            }
            return true;
        }
        return false;
    }

    public final char getFirst() {
        return this.a;
    }

    public final char getLast() {
        return this.b;
    }

    public final int getStep() {
        return this.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * zzh.b) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        if (this.c > 0) {
            if (t08.compare((int) this.a, (int) this.b) <= 0) {
                return false;
            }
        } else if (t08.compare((int) this.a, (int) this.b) >= 0) {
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
    public Iterator<Character> iterator() {
        return new wt1(this.a, this.b, this.c);
    }
}
