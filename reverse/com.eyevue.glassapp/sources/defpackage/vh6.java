package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class vh6<E> extends lh6<E> implements SortedSet<E> {
    @tv1
    public Comparator<? super E> comparator() {
        return m().comparator();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pf6
    public boolean d(@tv1 Object object) {
        try {
            return th6.m(comparator(), tailSet(object).first(), object) == 0;
        } catch (ClassCastException | NullPointerException | NoSuchElementException unused) {
            return false;
        }
    }

    @kzb
    public E first() {
        return m().first();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pf6
    public boolean g(@tv1 Object object) {
        try {
            Iterator<E> it = tailSet(object).iterator();
            if (it.hasNext()) {
                if (th6.m(comparator(), it.next(), object) == 0) {
                    it.remove();
                    return true;
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public SortedSet<E> headSet(@kzb E toElement) {
        return m().headSet(toElement);
    }

    @kzb
    public E last() {
        return m().last();
    }

    @Override // defpackage.lh6
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract SortedSet<E> m();

    public SortedSet<E> q(@kzb E fromElement, @kzb E toElement) {
        return tailSet(fromElement).headSet(toElement);
    }

    public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
        return m().subSet(fromElement, toElement);
    }

    public SortedSet<E> tailSet(@kzb E fromElement) {
        return m().tailSet(fromElement);
    }
}
