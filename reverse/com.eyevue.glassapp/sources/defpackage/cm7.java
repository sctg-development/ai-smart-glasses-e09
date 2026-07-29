package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class cm7<T> implements Iterable<T> {
    public final tl7<T, Void> a;

    public static class a<T> implements Iterator<T> {
        public final Iterator<Map.Entry<T, Void>> a;

        public a(Iterator<Map.Entry<T, Void>> it) {
            this.a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return this.a.next().getKey();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }

    public cm7(List<T> list, Comparator<T> comparator) {
        this.a = tl7.a.buildFrom(list, Collections.emptyMap(), tl7.a.identityTranslator(), comparator);
    }

    public boolean contains(T t) {
        return this.a.containsKey(t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cm7) {
            return this.a.equals(((cm7) obj).a);
        }
        return false;
    }

    public T getMaxEntry() {
        return this.a.getMaxKey();
    }

    public T getMinEntry() {
        return this.a.getMinKey();
    }

    public T getPredecessorEntry(T t) {
        return this.a.getPredecessorKey(t);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public int indexOf(T t) {
        return this.a.indexOf(t);
    }

    public cm7<T> insert(T t) {
        return new cm7<>(this.a.insert(t, null));
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.a.iterator());
    }

    public Iterator<T> iteratorFrom(T t) {
        return new a(this.a.iteratorFrom(t));
    }

    public cm7<T> remove(T t) {
        tl7<T, Void> tl7VarRemove = this.a.remove(t);
        return tl7VarRemove == this.a ? this : new cm7<>(tl7VarRemove);
    }

    public Iterator<T> reverseIterator() {
        return new a(this.a.reverseIterator());
    }

    public Iterator<T> reverseIteratorFrom(T t) {
        return new a(this.a.reverseIteratorFrom(t));
    }

    public int size() {
        return this.a.size();
    }

    public cm7<T> unionWith(cm7<T> cm7Var) {
        cm7<T> cm7VarInsert;
        if (size() < cm7Var.size()) {
            cm7VarInsert = cm7Var;
            cm7Var = this;
        } else {
            cm7VarInsert = this;
        }
        Iterator<T> it = cm7Var.iterator();
        while (it.hasNext()) {
            cm7VarInsert = cm7VarInsert.insert(it.next());
        }
        return cm7VarInsert;
    }

    private cm7(tl7<T, Void> tl7Var) {
        this.a = tl7Var;
    }
}
