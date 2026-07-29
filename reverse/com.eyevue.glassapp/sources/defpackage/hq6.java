package defpackage;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class hq6<T> implements Serializable {

    @tv1
    @jm8
    public transient hq6<T> C;
    public final Comparator<? super T> a;
    public final boolean b;

    @tv1
    public final T c;
    public final oa1 d;
    public final boolean e;

    @tv1
    public final T f;
    public final oa1 m;

    private hq6(Comparator<? super T> comparator, boolean z, @tv1 T t, oa1 oa1Var, boolean z2, @tv1 T t2, oa1 oa1Var2) {
        this.a = (Comparator) bqc.checkNotNull(comparator);
        this.b = z;
        this.e = z2;
        this.c = t;
        this.d = (oa1) bqc.checkNotNull(oa1Var);
        this.f = t2;
        this.m = (oa1) bqc.checkNotNull(oa1Var2);
        if (z) {
            comparator.compare((Object) w1b.a(t), (Object) w1b.a(t));
        }
        if (z2) {
            comparator.compare((Object) w1b.a(t2), (Object) w1b.a(t2));
        }
        if (z && z2) {
            int iCompare = comparator.compare((Object) w1b.a(t), (Object) w1b.a(t2));
            bqc.checkArgument(iCompare <= 0, "lowerEndpoint (%s) > upperEndpoint (%s)", t, t2);
            if (iCompare == 0) {
                oa1 oa1Var3 = oa1.OPEN;
                bqc.checkArgument((oa1Var == oa1Var3 && oa1Var2 == oa1Var3) ? false : true);
            }
        }
    }

    public static <T> hq6<T> a(Comparator<? super T> comparator) {
        oa1 oa1Var = oa1.OPEN;
        return new hq6<>(comparator, false, null, oa1Var, false, null, oa1Var);
    }

    public static <T> hq6<T> d(Comparator<? super T> comparator, @kzb T endpoint, oa1 boundType) {
        return new hq6<>(comparator, true, endpoint, boundType, false, null, oa1.OPEN);
    }

    public static <T extends Comparable> hq6<T> e(p6d<T> range) {
        return new hq6<>(wqb.natural(), range.hasLowerBound(), range.hasLowerBound() ? range.lowerEndpoint() : null, range.hasLowerBound() ? range.lowerBoundType() : oa1.OPEN, range.hasUpperBound(), range.hasUpperBound() ? range.upperEndpoint() : null, range.hasUpperBound() ? range.upperBoundType() : oa1.OPEN);
    }

    public static <T> hq6<T> n(Comparator<? super T> comparator, @kzb T lower, oa1 lowerType, @kzb T upper, oa1 upperType) {
        return new hq6<>(comparator, true, lower, lowerType, true, upper, upperType);
    }

    public static <T> hq6<T> r(Comparator<? super T> comparator, @kzb T endpoint, oa1 boundType) {
        return new hq6<>(comparator, false, null, oa1.OPEN, true, endpoint, boundType);
    }

    public Comparator<? super T> b() {
        return this.a;
    }

    public boolean c(@kzb T t) {
        return (q(t) || p(t)) ? false : true;
    }

    public boolean equals(@tv1 Object obj) {
        if (!(obj instanceof hq6)) {
            return false;
        }
        hq6 hq6Var = (hq6) obj;
        return this.a.equals(hq6Var.a) && this.b == hq6Var.b && this.e == hq6Var.e && f().equals(hq6Var.f()) && h().equals(hq6Var.h()) && v3b.equal(g(), hq6Var.g()) && v3b.equal(i(), hq6Var.i());
    }

    public oa1 f() {
        return this.d;
    }

    @tv1
    public T g() {
        return this.c;
    }

    public oa1 h() {
        return this.m;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, g(), f(), i(), h());
    }

    @tv1
    public T i() {
        return this.f;
    }

    public boolean j() {
        return this.b;
    }

    public boolean k() {
        return this.e;
    }

    public hq6<T> l(hq6<T> other) {
        int iCompare;
        int iCompare2;
        T t;
        oa1 oa1Var;
        oa1 oa1Var2;
        int iCompare3;
        oa1 oa1Var3;
        bqc.checkNotNull(other);
        bqc.checkArgument(this.a.equals(other.a));
        boolean z = this.b;
        T tG = g();
        oa1 oa1VarF = f();
        if (!j()) {
            z = other.b;
            tG = other.g();
            oa1VarF = other.f();
        } else if (other.j() && ((iCompare = this.a.compare(g(), other.g())) < 0 || (iCompare == 0 && other.f() == oa1.OPEN))) {
            tG = other.g();
            oa1VarF = other.f();
        }
        boolean z2 = z;
        boolean z3 = this.e;
        T tI = i();
        oa1 oa1VarH = h();
        if (!k()) {
            z3 = other.e;
            tI = other.i();
            oa1VarH = other.h();
        } else if (other.k() && ((iCompare2 = this.a.compare(i(), other.i())) > 0 || (iCompare2 == 0 && other.h() == oa1.OPEN))) {
            tI = other.i();
            oa1VarH = other.h();
        }
        boolean z4 = z3;
        T t2 = tI;
        if (z2 && z4 && ((iCompare3 = this.a.compare(tG, t2)) > 0 || (iCompare3 == 0 && oa1VarF == (oa1Var3 = oa1.OPEN) && oa1VarH == oa1Var3))) {
            oa1Var = oa1.OPEN;
            oa1Var2 = oa1.CLOSED;
            t = t2;
        } else {
            t = tG;
            oa1Var = oa1VarF;
            oa1Var2 = oa1VarH;
        }
        return new hq6<>(this.a, z2, t, oa1Var, z4, t2, oa1Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean m() {
        return (k() && q(w1b.a(i()))) || (j() && p(w1b.a(g())));
    }

    public hq6<T> o() {
        hq6<T> hq6Var = this.C;
        if (hq6Var != null) {
            return hq6Var;
        }
        hq6<T> hq6Var2 = new hq6<>(wqb.from(this.a).reverse(), this.e, i(), h(), this.b, g(), f());
        hq6Var2.C = this;
        this.C = hq6Var2;
        return hq6Var2;
    }

    public boolean p(@kzb T t) {
        if (!k()) {
            return false;
        }
        int iCompare = this.a.compare(t, w1b.a(i()));
        return ((iCompare == 0) & (h() == oa1.OPEN)) | (iCompare > 0);
    }

    public boolean q(@kzb T t) {
        if (!j()) {
            return false;
        }
        int iCompare = this.a.compare(t, w1b.a(g()));
        return ((iCompare == 0) & (f() == oa1.OPEN)) | (iCompare < 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(j9h.c);
        oa1 oa1Var = this.d;
        oa1 oa1Var2 = oa1.CLOSED;
        sb.append(oa1Var == oa1Var2 ? g2.k : '(');
        sb.append(this.b ? this.c : "-∞");
        sb.append(g2.g);
        sb.append(this.e ? this.f : "∞");
        sb.append(this.m == oa1Var2 ? g2.l : ')');
        return sb.toString();
    }
}
