package defpackage;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class dd2<T> extends wqb<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Comparator<T> c;

    public dd2(Comparator<T> comparator) {
        this.c = (Comparator) bqc.checkNotNull(comparator);
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@kzb T a, @kzb T b) {
        return this.c.compare(a, b);
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof dd2) {
            return this.c.equals(((dd2) object).c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return this.c.toString();
    }
}
