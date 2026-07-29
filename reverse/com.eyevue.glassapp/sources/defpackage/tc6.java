package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nFontFamily.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamily.kt\nandroidx/compose/ui/text/font/FontListFontFamily\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
public final class tc6 extends mh5 implements List<fc6>, cc8 {
    public static final int L = 0;

    @dza
    public final List<fc6> H;

    /* JADX WARN: Multi-variable type inference failed */
    public tc6(@dza List<? extends fc6> list) {
        super(null);
        this.H = list;
        if (list.isEmpty()) {
            throw new IllegalStateException("At least one font should be passed to FontFamily");
        }
    }

    /* JADX INFO: renamed from: add, reason: avoid collision after fix types in other method */
    public void add2(int i, fc6 fc6Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection<? extends fc6> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean contains(@dza fc6 fc6Var) {
        return this.H.contains(fc6Var);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        return this.H.containsAll(collection);
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tc6) && t08.areEqual(this.H, ((tc6) obj).H);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    @dza
    public fc6 get(int i) {
        return this.H.get(i);
    }

    @dza
    public final List<fc6> getFonts() {
        return this.H;
    }

    public int getSize() {
        return this.H.size();
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        return this.H.hashCode();
    }

    public int indexOf(@dza fc6 fc6Var) {
        return this.H.indexOf(fc6Var);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.H.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<fc6> iterator() {
        return this.H.iterator();
    }

    public int lastIndexOf(@dza fc6 fc6Var) {
        return this.H.lastIndexOf(fc6Var);
    }

    @Override // java.util.List
    @dza
    public ListIterator<fc6> listIterator() {
        return this.H.listIterator();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public fc6 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<fc6> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: set, reason: avoid collision after fix types in other method */
    public fc6 set2(int i, fc6 fc6Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.List
    public void sort(Comparator<? super fc6> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @dza
    public List<fc6> subList(int i, int i2) {
        return this.H.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @dza
    public String toString() {
        return "FontListFontFamily(fonts=" + this.H + ')';
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i, fc6 fc6Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends fc6> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof fc6) {
            return contains((fc6) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof fc6) {
            return indexOf((fc6) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof fc6) {
            return lastIndexOf((fc6) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @dza
    public ListIterator<fc6> listIterator(int i) {
        return this.H.listIterator(i);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ fc6 remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ fc6 set(int i, fc6 fc6Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n82.toArray(this, tArr);
    }

    public boolean add(fc6 fc6Var) {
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
