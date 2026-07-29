package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n350#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n*L\n101#1:105,6\n*E\n"})
public final class lpa<K, V> implements kpa<K, V> {

    @dza
    public final Map<K, V> a;

    @dza
    public final gm6<K, V> b;

    /* JADX WARN: Multi-variable type inference failed */
    public lpa(@dza Map<K, V> map, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(map, "map");
        t08.checkNotNullParameter(gm6Var, "default");
        this.a = map;
        this.b = gm6Var;
    }

    @Override // java.util.Map
    public void clear() {
        getMap().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return getMap().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return getMap().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@k1b Object obj) {
        return getMap().equals(obj);
    }

    @Override // java.util.Map
    @k1b
    public V get(Object obj) {
        return getMap().get(obj);
    }

    @dza
    public Set<Map.Entry<K, V>> getEntries() {
        return getMap().entrySet();
    }

    @dza
    public Set<K> getKeys() {
        return getMap().keySet();
    }

    @Override // defpackage.kpa, defpackage.hg9
    @dza
    public Map<K, V> getMap() {
        return this.a;
    }

    @Override // defpackage.hg9
    public V getOrImplicitDefault(K k) {
        Map<K, V> map = getMap();
        V v = map.get(k);
        return (v != null || map.containsKey(k)) ? v : this.b.invoke(k);
    }

    public int getSize() {
        return getMap().size();
    }

    @dza
    public Collection<V> getValues() {
        return getMap().values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return getMap().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getMap().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    @k1b
    public V put(K k, V v) {
        return getMap().put(k, v);
    }

    @Override // java.util.Map
    public void putAll(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, svg.h.c);
        getMap().putAll(map);
    }

    @Override // java.util.Map
    @k1b
    public V remove(Object obj) {
        return getMap().remove(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @dza
    public String toString() {
        return getMap().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }
}
