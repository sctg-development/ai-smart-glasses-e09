package defpackage;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/StateListIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n1#2:497\n*E\n"})
public final class kff<T> implements ListIterator<T>, hc8 {

    @dza
    public final p7f<T> a;
    public int b;
    public int c = -1;
    public int d;

    public kff(@dza p7f<T> p7fVar, int i) {
        this.a = p7fVar;
        this.b = i - 1;
        this.d = p7fVar.getStructure$runtime_release();
    }

    private final void validateModification() {
        if (this.a.getStructure$runtime_release() != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(T t) {
        validateModification();
        this.a.add(this.b + 1, t);
        this.c = -1;
        this.b++;
        this.d = this.a.getStructure$runtime_release();
    }

    @dza
    public final p7f<T> getList() {
        return this.a;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.b < this.a.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.b >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        validateModification();
        int i = this.b + 1;
        this.c = i;
        q7f.validateRange(i, this.a.size());
        T t = this.a.get(i);
        this.b = i;
        return t;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.b + 1;
    }

    @Override // java.util.ListIterator
    public T previous() {
        validateModification();
        q7f.validateRange(this.b, this.a.size());
        int i = this.b;
        this.c = i;
        T t = this.a.get(i);
        this.b--;
        return t;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        validateModification();
        this.a.remove(this.b);
        this.b--;
        this.c = -1;
        this.d = this.a.getStructure$runtime_release();
    }

    @Override // java.util.ListIterator
    public void set(T t) {
        validateModification();
        int i = this.c;
        if (i < 0) {
            q7f.invalidIteratorSet();
            throw new bg8();
        }
        this.a.set(i, t);
        this.d = this.a.getStructure$runtime_release();
    }
}
