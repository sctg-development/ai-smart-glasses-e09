package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class jo2<T> extends wqb<T> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Comparator<? super T>[] c;

    public jo2(Comparator<? super T> primary, Comparator<? super T> secondary) {
        this.c = new Comparator[]{primary, secondary};
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@kzb T left, @kzb T right) {
        int i = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.c;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(left, right);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof jo2) {
            return Arrays.equals(this.c, ((jo2) object).c);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.c);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.c) + wja.d;
    }

    public jo2(Iterable<? extends Comparator<? super T>> comparators) {
        this.c = (Comparator[]) e48.c(comparators, new Comparator[0]);
    }
}
