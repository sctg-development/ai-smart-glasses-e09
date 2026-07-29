package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class x4<E> extends g3<E> implements a9f<E> {

    @i17
    public final Comparator<? super E> c;

    @tv1
    @jm8
    public transient a9f<E> d;

    public class a extends f04<E> {
        public a() {
        }

        @Override // defpackage.f04, defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return x4.this.descendingIterator();
        }

        @Override // defpackage.f04
        public Iterator<nna.a<E>> w() {
            return x4.this.g();
        }

        @Override // defpackage.f04
        public a9f<E> x() {
            return x4.this;
        }
    }

    public x4() {
        this(wqb.natural());
    }

    public Comparator<? super E> comparator() {
        return this.c;
    }

    public Iterator<E> descendingIterator() {
        return ona.f(descendingMultiset());
    }

    public a9f<E> descendingMultiset() {
        a9f<E> a9fVar = this.d;
        if (a9fVar != null) {
            return a9fVar;
        }
        a9f<E> a9fVarE = e();
        this.d = a9fVarE;
        return a9fVarE;
    }

    public a9f<E> e() {
        return new a();
    }

    @Override // defpackage.g3
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public NavigableSet<E> a() {
        return new c9f.b(this);
    }

    @tv1
    public nna.a<E> firstEntry() {
        Iterator<nna.a<E>> itD = d();
        if (itD.hasNext()) {
            return itD.next();
        }
        return null;
    }

    public abstract Iterator<nna.a<E>> g();

    @tv1
    public nna.a<E> lastEntry() {
        Iterator<nna.a<E>> itG = g();
        if (itG.hasNext()) {
            return itG.next();
        }
        return null;
    }

    @tv1
    public nna.a<E> pollFirstEntry() {
        Iterator<nna.a<E>> itD = d();
        if (!itD.hasNext()) {
            return null;
        }
        nna.a<E> next = itD.next();
        nna.a<E> aVarImmutableEntry = ona.immutableEntry(next.getElement(), next.getCount());
        itD.remove();
        return aVarImmutableEntry;
    }

    @tv1
    public nna.a<E> pollLastEntry() {
        Iterator<nna.a<E>> itG = g();
        if (!itG.hasNext()) {
            return null;
        }
        nna.a<E> next = itG.next();
        nna.a<E> aVarImmutableEntry = ona.immutableEntry(next.getElement(), next.getCount());
        itG.remove();
        return aVarImmutableEntry;
    }

    public a9f<E> subMultiset(@kzb E fromElement, oa1 fromBoundType, @kzb E toElement, oa1 toBoundType) {
        bqc.checkNotNull(fromBoundType);
        bqc.checkNotNull(toBoundType);
        return tailMultiset(fromElement, fromBoundType).headMultiset(toElement, toBoundType);
    }

    public x4(Comparator<? super E> comparator) {
        this.c = (Comparator) bqc.checkNotNull(comparator);
    }

    @Override // defpackage.g3, defpackage.nna
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
