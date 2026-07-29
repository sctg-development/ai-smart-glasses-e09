package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class zac<K, V> extends h3<V> implements Collection<V>, dc8 {
    public static final int b = 8;

    @dza
    public final tac<K, V> a;

    public zac(@dza tac<K, V> tacVar) {
        this.a = tacVar;
    }

    @Override // defpackage.h3, java.util.AbstractCollection, java.util.Collection
    public boolean add(V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.a.containsValue(obj);
    }

    @Override // defpackage.h3
    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<V> iterator() {
        return new abc(this.a);
    }
}
