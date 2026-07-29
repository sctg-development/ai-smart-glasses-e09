package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d7f<K, V, E> implements Set<E>, nc8 {

    @dza
    public final r7f<K, V> a;

    public d7f(@dza r7f<K, V> r7fVar) {
        this.a = r7fVar;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.a.clear();
    }

    @dza
    public final r7f<K, V> getMap() {
        return this.a;
    }

    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) n82.toArray(this, tArr);
    }
}
