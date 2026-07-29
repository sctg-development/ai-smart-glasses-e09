package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class jk5<K, V> extends AbstractCollection<V> {

    @zoh
    public final ik5<K, V> a;

    public jk5(ik5<K, V> multimap) {
        this.a = (ik5) bqc.checkNotNull(multimap);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object o) {
        return this.a.containsValue(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return lg9.G(this.a.entries().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(@tv1 Object o) {
        rqc<? super Map.Entry<K, V>> rqcVarEntryPredicate = this.a.entryPredicate();
        Iterator<Map.Entry<K, V>> it = this.a.unfiltered().entries().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (rqcVarEntryPredicate.apply(next) && v3b.equal(next.getValue(), o)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        return e48.removeIf(this.a.unfiltered().entries(), vqc.and(this.a.entryPredicate(), lg9.I(vqc.in(c))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        return e48.removeIf(this.a.unfiltered().entries(), vqc.and(this.a.entryPredicate(), lg9.I(vqc.not(vqc.in(c)))));
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.a.size();
    }
}
