package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public interface a9f<E> extends b9f<E>, w8f<E> {
    @Override // defpackage.w8f
    Comparator<? super E> comparator();

    a9f<E> descendingMultiset();

    @Override // defpackage.b9f, defpackage.nna
    NavigableSet<E> elementSet();

    @Override // defpackage.nna
    Set<nna.a<E>> entrySet();

    @tv1
    nna.a<E> firstEntry();

    a9f<E> headMultiset(@kzb E upperBound, oa1 boundType);

    @Override // defpackage.nna, java.util.Collection, java.lang.Iterable, defpackage.w8f
    Iterator<E> iterator();

    @tv1
    nna.a<E> lastEntry();

    @tv1
    nna.a<E> pollFirstEntry();

    @tv1
    nna.a<E> pollLastEntry();

    a9f<E> subMultiset(@kzb E lowerBound, oa1 lowerBoundType, @kzb E upperBound, oa1 upperBoundType);

    a9f<E> tailMultiset(@kzb E lowerBound, oa1 boundType);
}
