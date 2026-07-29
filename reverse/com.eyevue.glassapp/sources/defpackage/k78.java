package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes7.dex */
@zhe(with = m78.class)
public final class k78 extends a88 implements List<a88>, cc8 {

    @dza
    public static final a Companion = new a(null);

    @dza
    public final List<a88> a;

    public static final class a {
        private a() {
        }

        @dza
        public final tc8<k78> serializer() {
            return m78.a;
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k78(@dza List<? extends a88> list) {
        super(null);
        t08.checkNotNullParameter(list, "content");
        this.a = list;
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public void add2(int i, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends a88> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        return this.a.contains(a88Var);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return this.a.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@k1b Object obj) {
        return t08.areEqual(this.a, obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    @dza
    public a88 get(int i) {
        return this.a.get(i);
    }

    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.a.hashCode();
    }

    public int indexOf(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        return this.a.indexOf(a88Var);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<a88> iterator() {
        return this.a.iterator();
    }

    public int lastIndexOf(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        return this.a.lastIndexOf(a88Var);
    }

    @Override // java.util.List
    @dza
    public ListIterator<a88> listIterator() {
        return this.a.listIterator();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public a88 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<a88> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public a88 set2(int i, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    public void sort(Comparator<? super a88> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @dza
    public List<a88> subList(int i, int i2) {
        return this.a.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @dza
    public String toString() {
        return d92.joinToString$default(this.a, ",", "[", "]", 0, null, null, 56, null);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends a88> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof a88) {
            return contains((a88) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof a88) {
            return indexOf((a88) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof a88) {
            return lastIndexOf((a88) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @dza
    public ListIterator<a88> listIterator(int i) {
        return this.a.listIterator(i);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ a88 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ a88 set(int i, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(this, tArr);
    }

    public boolean add(a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
