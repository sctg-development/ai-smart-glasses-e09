package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class uh6<E> extends xg6<E> implements a9f<E> {

    public abstract class a extends f04<E> {
        public a() {
        }

        @Override // defpackage.f04
        public a9f<E> x() {
            return uh6.this;
        }
    }

    public class b extends c9f.b<E> {
        public b() {
            super(uh6.this);
        }
    }

    public a9f<E> A(@kzb E lowerBound, oa1 lowerBoundType, @kzb E upperBound, oa1 upperBoundType) {
        return tailMultiset(lowerBound, lowerBoundType).headMultiset(upperBound, upperBoundType);
    }

    @Override // defpackage.a9f, defpackage.w8f
    public Comparator<? super E> comparator() {
        return m().comparator();
    }

    @Override // defpackage.a9f
    public a9f<E> descendingMultiset() {
        return m().descendingMultiset();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> firstEntry() {
        return m().firstEntry();
    }

    @Override // defpackage.a9f
    public a9f<E> headMultiset(@kzb E upperBound, oa1 boundType) {
        return m().headMultiset(upperBound, boundType);
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> lastEntry() {
        return m().lastEntry();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollFirstEntry() {
        return m().pollFirstEntry();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollLastEntry() {
        return m().pollLastEntry();
    }

    @Override // defpackage.a9f
    public a9f<E> subMultiset(@kzb E lowerBound, oa1 lowerBoundType, @kzb E upperBound, oa1 upperBoundType) {
        return m().subMultiset(lowerBound, lowerBoundType, upperBound, upperBoundType);
    }

    @Override // defpackage.a9f
    public a9f<E> tailMultiset(@kzb E lowerBound, oa1 boundType) {
        return m().tailMultiset(lowerBound, boundType);
    }

    @Override // defpackage.xg6
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public abstract a9f<E> m();

    @tv1
    public nna.a<E> w() {
        Iterator<nna.a<E>> it = entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        nna.a<E> next = it.next();
        return ona.immutableEntry(next.getElement(), next.getCount());
    }

    @tv1
    public nna.a<E> x() {
        Iterator<nna.a<E>> it = descendingMultiset().entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        nna.a<E> next = it.next();
        return ona.immutableEntry(next.getElement(), next.getCount());
    }

    @tv1
    public nna.a<E> y() {
        Iterator<nna.a<E>> it = entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        nna.a<E> next = it.next();
        nna.a<E> aVarImmutableEntry = ona.immutableEntry(next.getElement(), next.getCount());
        it.remove();
        return aVarImmutableEntry;
    }

    @tv1
    public nna.a<E> z() {
        Iterator<nna.a<E>> it = descendingMultiset().entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        nna.a<E> next = it.next();
        nna.a<E> aVarImmutableEntry = ona.immutableEntry(next.getElement(), next.getCount());
        it.remove();
        return aVarImmutableEntry;
    }

    @Override // defpackage.xg6, defpackage.nna
    public NavigableSet<E> elementSet() {
        return m().elementSet();
    }
}
