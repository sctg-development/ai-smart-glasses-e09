package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class fo6<F, T> extends mw4<F> implements Serializable {
    private static final long serialVersionUID = 0;
    public final bn6<? super F, ? extends T> a;
    public final mw4<T> b;

    public fo6(bn6<? super F, ? extends T> function, mw4<T> resultEquivalence) {
        this.a = (bn6) bqc.checkNotNull(function);
        this.b = (mw4) bqc.checkNotNull(resultEquivalence);
    }

    @Override // defpackage.mw4
    public boolean a(F f, F f2) {
        return this.b.equivalent(this.a.apply(f), this.a.apply(f2));
    }

    @Override // defpackage.mw4
    public int b(F f) {
        return this.b.hash(this.a.apply(f));
    }

    public boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fo6)) {
            return false;
        }
        fo6 fo6Var = (fo6) obj;
        return this.a.equals(fo6Var.a) && this.b.equals(fo6Var.b);
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b);
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + wja.d;
    }
}
