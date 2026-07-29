package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface nna<E> extends Collection<E> {

    public interface a<E> {
        boolean equals(@tv1 Object o);

        int getCount();

        @kzb
        E getElement();

        int hashCode();

        String toString();
    }

    @vn1
    int add(@kzb E element, int occurrences);

    @vn1
    boolean add(@kzb E element);

    boolean contains(@tv1 Object element);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> elements);

    int count(@be2(b15.S4) @tv1 Object element);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    boolean equals(@tv1 Object object);

    int hashCode();

    @Override // java.util.Collection, java.lang.Iterable, defpackage.w8f
    Iterator<E> iterator();

    @vn1
    int remove(@be2(b15.S4) @tv1 Object element, int occurrences);

    @vn1
    boolean remove(@tv1 Object element);

    @vn1
    boolean removeAll(Collection<?> c);

    @vn1
    boolean retainAll(Collection<?> c);

    @vn1
    int setCount(@kzb E element, int count);

    @vn1
    boolean setCount(@kzb E element, int oldCount, int newCount);

    int size();

    String toString();
}
