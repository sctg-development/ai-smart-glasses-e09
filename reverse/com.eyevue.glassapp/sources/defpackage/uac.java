package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPersistentOrderedMapBuilderContentViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentOrderedMapBuilderContentViews.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMapBuilderEntries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class uac<K, V> extends w2<Map.Entry<K, V>, K, V> {
    public static final int c = 8;

    @dza
    public final tac<K, V> b;

    public uac(@dza tac<K, V> tacVar) {
        this.b = tacVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.b.clear();
    }

    @Override // defpackage.w2
    public boolean containsEntry(@dza Map.Entry<? extends K, ? extends V> entry) {
        V v = this.b.get(entry.getKey());
        if (v != null) {
            return t08.areEqual(v, entry.getValue());
        }
        return entry.getValue() == null && this.b.containsKey(entry.getKey());
    }

    @Override // defpackage.k3
    public int getSize() {
        return this.b.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @dza
    public Iterator<Map.Entry<K, V>> iterator() {
        return new vac(this.b);
    }

    @Override // defpackage.w2
    public boolean removeEntry(@dza Map.Entry<? extends K, ? extends V> entry) {
        return this.b.remove(entry.getKey(), entry.getValue());
    }

    @Override // defpackage.k3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(@dza Map.Entry<K, V> entry) {
        throw new UnsupportedOperationException();
    }
}
