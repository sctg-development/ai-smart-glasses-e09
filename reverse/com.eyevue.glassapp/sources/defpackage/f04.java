package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class f04<E> extends xg6<E> implements a9f<E> {

    @tv1
    @jm8
    public transient Comparator<? super E> a;

    @tv1
    @jm8
    public transient NavigableSet<E> b;

    @tv1
    @jm8
    public transient Set<nna.a<E>> c;

    public class a extends ona.i<E> {
        public a() {
        }

        @Override // ona.i
        public nna<E> a() {
            return f04.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<nna.a<E>> iterator() {
            return f04.this.w();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f04.this.x().entrySet().size();
        }
    }

    @Override // defpackage.a9f, defpackage.w8f
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.a;
        if (comparator != null) {
            return comparator;
        }
        wqb wqbVarReverse = wqb.from(x().comparator()).reverse();
        this.a = wqbVarReverse;
        return wqbVarReverse;
    }

    @Override // defpackage.a9f
    public a9f<E> descendingMultiset() {
        return x();
    }

    @Override // defpackage.xg6, defpackage.nna
    public Set<nna.a<E>> entrySet() {
        Set<nna.a<E>> set = this.c;
        if (set != null) {
            return set;
        }
        Set<nna.a<E>> setV = v();
        this.c = setV;
        return setV;
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> firstEntry() {
        return x().lastEntry();
    }

    @Override // defpackage.a9f
    public a9f<E> headMultiset(@kzb E toElement, oa1 boundType) {
        return x().tailMultiset(toElement, boundType).descendingMultiset();
    }

    @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return ona.f(this);
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> lastEntry() {
        return x().firstEntry();
    }

    @Override // defpackage.xg6, defpackage.pf6, defpackage.ch6
    public nna<E> m() {
        return x();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollFirstEntry() {
        return x().pollLastEntry();
    }

    @Override // defpackage.a9f
    @tv1
    public nna.a<E> pollLastEntry() {
        return x().pollFirstEntry();
    }

    @Override // defpackage.a9f
    public a9f<E> subMultiset(@kzb E fromElement, oa1 fromBoundType, @kzb E toElement, oa1 toBoundType) {
        return x().subMultiset(toElement, toBoundType, fromElement, fromBoundType).descendingMultiset();
    }

    @Override // defpackage.a9f
    public a9f<E> tailMultiset(@kzb E fromElement, oa1 boundType) {
        return x().headMultiset(fromElement, boundType).descendingMultiset();
    }

    @Override // defpackage.pf6, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return j();
    }

    @Override // defpackage.ch6, defpackage.nna
    public String toString() {
        return entrySet().toString();
    }

    public Set<nna.a<E>> v() {
        return new a();
    }

    public abstract Iterator<nna.a<E>> w();

    public abstract a9f<E> x();

    @Override // defpackage.pf6, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) k(tArr);
    }

    @Override // defpackage.xg6, defpackage.nna
    public NavigableSet<E> elementSet() {
        NavigableSet<E> navigableSet = this.b;
        if (navigableSet != null) {
            return navigableSet;
        }
        c9f.b bVar = new c9f.b(this);
        this.b = bVar;
        return bVar;
    }
}
