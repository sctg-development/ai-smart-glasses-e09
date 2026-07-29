package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPersistentHashMapContentViews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentHashMapContentViews.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapEntries\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,52:1\n1#2:53\n*E\n"})
public final class gac<K, V> extends r4<Map.Entry<? extends K, ? extends V>> implements nl7<Map.Entry<? extends K, ? extends V>> {
    public static final int c = 8;

    @dza
    public final v9c<K, V> b;

    public gac(@dza v9c<K, V> v9cVar) {
        this.b = v9cVar;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return contains((Map.Entry) obj);
        }
        return false;
    }

    @Override // defpackage.s0
    public int getSize() {
        return this.b.size();
    }

    @Override // defpackage.r4, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<Map.Entry<K, V>> iterator() {
        return new hac(this.b.getNode$runtime_release());
    }

    public boolean contains(@dza Map.Entry<? extends K, ? extends V> entry) {
        if (entry == null) {
            return false;
        }
        V v = this.b.get(entry.getKey());
        if (v != null) {
            return t08.areEqual(v, entry.getValue());
        }
        return entry.getValue() == null && this.b.containsKey(entry.getKey());
    }
}
