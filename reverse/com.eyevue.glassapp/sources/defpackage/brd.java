package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class brd extends wqb<Comparable<?>> implements Serializable {
    public static final brd c = new brd();
    private static final long serialVersionUID = 0;

    private brd() {
    }

    private Object readResolve() {
        return c;
    }

    @Override // defpackage.wqb
    public <S extends Comparable<?>> wqb<S> reverse() {
        return wqb.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(Comparable<?> left, Comparable<?> right) {
        bqc.checkNotNull(left);
        if (left == right) {
            return 0;
        }
        return right.compareTo(left);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E max(E a, E b) {
        return (E) ata.e.min(a, b);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E min(E a, E b) {
        return (E) ata.e.max(a, b);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E max(E a, E b, E c2, E... rest) {
        return (E) ata.e.min(a, b, c2, rest);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E min(E a, E b, E c2, E... rest) {
        return (E) ata.e.max(a, b, c2, rest);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E max(Iterator<E> iterator) {
        return (E) ata.e.min(iterator);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E min(Iterator<E> iterator) {
        return (E) ata.e.max(iterator);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) ata.e.min(iterable);
    }

    @Override // defpackage.wqb
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) ata.e.max(iterable);
    }
}
