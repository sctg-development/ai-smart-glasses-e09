package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class yg1<F, T> extends wqb<F> implements Serializable {
    private static final long serialVersionUID = 0;
    public final bn6<F, ? extends T> c;
    public final wqb<T> d;

    public yg1(bn6<F, ? extends T> function, wqb<T> ordering) {
        this.c = (bn6) bqc.checkNotNull(function);
        this.d = (wqb) bqc.checkNotNull(ordering);
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@kzb F f, @kzb F f2) {
        return this.d.compare(this.c.apply(f), this.c.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof yg1)) {
            return false;
        }
        yg1 yg1Var = (yg1) object;
        return this.c.equals(yg1Var.c) && this.d.equals(yg1Var.d);
    }

    public int hashCode() {
        return v3b.hashCode(this.c, this.d);
    }

    public String toString() {
        return this.d + ".onResultOf(" + this.c + wja.d;
    }
}
