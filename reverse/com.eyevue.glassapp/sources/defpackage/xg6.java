package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class xg6<E> extends pf6<E> implements nna<E> {

    public class a extends ona.h<E> {
        public a() {
        }

        @Override // ona.h
        public nna<E> a() {
            return xg6.this;
        }

        @Override // ona.h, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return ona.c(a().entrySet().iterator());
        }
    }

    @vn1
    public int add(@kzb E element, int occurrences) {
        return m().add(element, occurrences);
    }

    @Override // defpackage.pf6
    public boolean b(Collection<? extends E> elementsToAdd) {
        return ona.a(this, elementsToAdd);
    }

    @Override // defpackage.pf6
    public void c() {
        f48.b(entrySet().iterator());
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        return m().count(element);
    }

    @Override // defpackage.pf6
    public boolean d(@tv1 Object object) {
        return count(object) > 0;
    }

    public Set<E> elementSet() {
        return m().elementSet();
    }

    public Set<nna.a<E>> entrySet() {
        return m().entrySet();
    }

    @Override // java.util.Collection, defpackage.nna
    public boolean equals(@tv1 Object object) {
        return object == this || m().equals(object);
    }

    @Override // defpackage.pf6
    public boolean g(@tv1 Object element) {
        return remove(element, 1) > 0;
    }

    @Override // defpackage.pf6
    public boolean h(Collection<?> elementsToRemove) {
        return ona.h(this, elementsToRemove);
    }

    @Override // java.util.Collection, defpackage.nna
    public int hashCode() {
        return m().hashCode();
    }

    @Override // defpackage.pf6
    public boolean i(Collection<?> elementsToRetain) {
        return ona.i(this, elementsToRetain);
    }

    @Override // defpackage.pf6
    public String l() {
        return entrySet().toString();
    }

    @Override // defpackage.pf6, defpackage.ch6
    public abstract nna<E> m();

    public boolean n(@kzb E element) {
        add(element, 1);
        return true;
    }

    public int o(@tv1 Object object) {
        for (nna.a<E> aVar : entrySet()) {
            if (v3b.equal(aVar.getElement(), object)) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    public boolean p(@tv1 Object object) {
        return ona.d(this, object);
    }

    public int q() {
        return entrySet().hashCode();
    }

    public Iterator<E> r() {
        return ona.f(this);
    }

    @vn1
    public int remove(@tv1 Object element, int occurrences) {
        return m().remove(element, occurrences);
    }

    public int s(@kzb E element, int count) {
        return ona.j(this, element, count);
    }

    @vn1
    public int setCount(@kzb E element, int count) {
        return m().setCount(element, count);
    }

    public boolean t(@kzb E element, int oldCount, int newCount) {
        return ona.k(this, element, oldCount, newCount);
    }

    public int u() {
        return ona.g(this);
    }

    @vn1
    public boolean setCount(@kzb E element, int oldCount, int newCount) {
        return m().setCount(element, oldCount, newCount);
    }
}
