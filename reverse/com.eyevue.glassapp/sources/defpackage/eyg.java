package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public class eyg implements Iterable<qxg>, cc8 {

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
        /* JADX INFO: renamed from: fromClosedRange-Nkh28Cs, reason: not valid java name */
        public final eyg m1752fromClosedRangeNkh28Cs(int i, int i2, int i3) {
            return new eyg(i, i2, i3, null);
        }

        private a() {
        }
    }

    public /* synthetic */ eyg(int i, int i2, int i3, oo3 oo3Var) {
        this(i, i2, i3);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof eyg) {
            if (!isEmpty() || !((eyg) obj).isEmpty()) {
                eyg eygVar = (eyg) obj;
                if (this.a != eygVar.a || this.b != eygVar.b || this.c != eygVar.c) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: getFirst-pVg5ArA, reason: not valid java name */
    public final int m1750getFirstpVg5ArA() {
        return this.a;
    }

    /* JADX INFO: renamed from: getLast-pVg5ArA, reason: not valid java name */
    public final int m1751getLastpVg5ArA() {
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
            if (Integer.compareUnsigned(this.a, this.b) <= 0) {
                return false;
            }
        } else if (Integer.compareUnsigned(this.a, this.b) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @dza
    public final Iterator<qxg> iterator() {
        return new fyg(this.a, this.b, this.c, null);
    }

    @dza
    public String toString() {
        StringBuilder sb;
        int i;
        if (this.c > 0) {
            sb = new StringBuilder();
            sb.append((Object) qxg.m4075toStringimpl(this.a));
            sb.append("..");
            sb.append((Object) qxg.m4075toStringimpl(this.b));
            sb.append(" step ");
            i = this.c;
        } else {
            sb = new StringBuilder();
            sb.append((Object) qxg.m4075toStringimpl(this.a));
            sb.append(" downTo ");
            sb.append((Object) qxg.m4075toStringimpl(this.b));
            sb.append(" step ");
            i = -this.c;
        }
        sb.append(i);
        return sb.toString();
    }

    private eyg(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = i;
        this.b = vyg.m4986getProgressionLastElementNkh28Cs(i, i2, i3);
        this.c = i3;
    }
}
