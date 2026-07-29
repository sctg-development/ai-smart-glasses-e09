package defpackage;

import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class m3h<E> extends ona.m<E> implements a9f<E> {
    private static final long serialVersionUID = 0;

    @tv1
    @jm8
    public transient m3h<E> d;

    public m3h(a9f<E> delegate) {
        super(delegate);
    }

    @Override // defpackage.a9f, defpackage.w8f
    public Comparator<? super E> comparator() {
        return m().comparator();
    }

    @Override // defpackage.a9f
    public a9f<E> descendingMultiset() {
        m3h<E> m3hVar = this.d;
        if (m3hVar != null) {
            return m3hVar;
        }
        m3h<E> m3hVar2 = new m3h<>(m().descendingMultiset());
        m3hVar2.d = this;
        this.d = m3hVar2;
        return m3hVar2;
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> firstEntry() {
        return m().firstEntry();
    }

    @Override // defpackage.a9f
    public a9f<E> headMultiset(@kzb E upperBound, oa1 boundType) {
        return ona.unmodifiableSortedMultiset(m().headMultiset(upperBound, boundType));
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> lastEntry() {
        return m().lastEntry();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.a9f
    public a9f<E> subMultiset(@kzb E lowerBound, oa1 lowerBoundType, @kzb E upperBound, oa1 upperBoundType) {
        return ona.unmodifiableSortedMultiset(m().subMultiset(lowerBound, lowerBoundType, upperBound, upperBoundType));
    }

    @Override // defpackage.a9f
    public a9f<E> tailMultiset(@kzb E lowerBound, oa1 boundType) {
        return ona.unmodifiableSortedMultiset(m().tailMultiset(lowerBound, boundType));
    }

    @Override // ona.m
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public NavigableSet<E> v() {
        return sne.unmodifiableNavigableSet(m().elementSet());
    }

    @Override // ona.m, defpackage.xg6
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public a9f<E> m() {
        return (a9f) super.m();
    }

    @Override // ona.m, defpackage.xg6, defpackage.nna
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
