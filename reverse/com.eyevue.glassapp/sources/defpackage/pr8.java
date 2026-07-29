package defpackage;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class pr8<T> extends wqb<Iterable<T>> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Comparator<? super T> c;

    public pr8(Comparator<? super T> elementOrder) {
        this.c = elementOrder;
    }

    @Override // java.util.Comparator
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof pr8) {
            return this.c.equals(((pr8) object).c);
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ 2075626741;
    }

    public String toString() {
        return this.c + ".lexicographical()";
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(Iterable<T> leftIterable, Iterable<T> rightIterable) {
        Iterator<T> it = leftIterable.iterator();
        Iterator<T> it2 = rightIterable.iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.c.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }
}
