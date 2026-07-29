package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class y65<T> extends wqb<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final uk7<T, Integer> c;

    public y65(List<T> valuesInOrder) {
        this(lg9.p(valuesInOrder));
    }

    private int rank(T value) {
        Integer num = this.c.get(value);
        if (num != null) {
            return num.intValue();
        }
        throw new wqb.c(value);
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(T left, T right) {
        return rank(left) - rank(right);
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object instanceof y65) {
            return this.c.equals(((y65) object).c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.c.keySet() + wja.d;
    }

    public y65(uk7<T, Integer> rankMap) {
        this.c = rankMap;
    }
}
