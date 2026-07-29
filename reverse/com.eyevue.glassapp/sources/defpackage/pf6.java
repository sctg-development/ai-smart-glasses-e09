package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class pf6<E> extends ch6 implements Collection<E> {
    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a */
    public abstract Collection<E> m();

    @vn1
    public boolean add(@kzb E element) {
        return m().add(element);
    }

    @vn1
    public boolean addAll(Collection<? extends E> collection) {
        return m().addAll(collection);
    }

    public boolean b(Collection<? extends E> collection) {
        return f48.addAll(this, collection.iterator());
    }

    public void c() {
        f48.b(iterator());
    }

    public void clear() {
        m().clear();
    }

    public boolean contains(@tv1 Object object) {
        return m().contains(object);
    }

    public boolean containsAll(Collection<?> collection) {
        return m().containsAll(collection);
    }

    public boolean d(@tv1 Object object) {
        return f48.contains(iterator(), object);
    }

    public boolean e(Collection<?> collection) {
        return p82.b(this, collection);
    }

    public boolean f() {
        return !iterator().hasNext();
    }

    public boolean g(@tv1 Object object) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (v3b.equal(it.next(), object)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean h(Collection<?> collection) {
        return f48.removeAll(iterator(), collection);
    }

    public boolean i(Collection<?> collection) {
        return f48.retainAll(iterator(), collection);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m().isEmpty();
    }

    public Iterator<E> iterator() {
        return m().iterator();
    }

    public Object[] j() {
        return toArray(new Object[size()]);
    }

    public <T> T[] k(T[] tArr) {
        return (T[]) v2b.g(this, tArr);
    }

    public String l() {
        return p82.f(this);
    }

    @vn1
    public boolean remove(@tv1 Object object) {
        return m().remove(object);
    }

    @vn1
    public boolean removeAll(Collection<?> collection) {
        return m().removeAll(collection);
    }

    @vn1
    public boolean retainAll(Collection<?> collection) {
        return m().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return m().size();
    }

    public Object[] toArray() {
        return m().toArray();
    }

    @vn1
    public <T> T[] toArray(T[] tArr) {
        return (T[]) m().toArray(tArr);
    }
}
