package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class zm extends wqb<Object> implements Serializable {
    public static final zm c = new zm();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return c;
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(@tv1 Object left, @tv1 Object right) {
        return 0;
    }

    @Override // defpackage.wqb
    public <E> qk7<E> immutableSortedCopy(Iterable<E> iterable) {
        return qk7.copyOf(iterable);
    }

    @Override // defpackage.wqb
    public <S> wqb<S> reverse() {
        return this;
    }

    @Override // defpackage.wqb
    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        return dy8.newArrayList(iterable);
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
