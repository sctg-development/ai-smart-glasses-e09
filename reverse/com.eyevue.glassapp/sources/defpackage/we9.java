package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class we9<K, V> {
    public final Map<K, V> a;

    private we9(int i) {
        this.a = be3.newLinkedHashMapWithExpectedSize(i);
    }

    public static <K, V> we9<K, V> newMapBuilder(int i) {
        return new we9<>(i);
    }

    public Map<K, V> build() {
        return this.a.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.a);
    }

    public we9<K, V> put(K k, V v) {
        this.a.put(k, v);
        return this;
    }

    public we9<K, V> putAll(Map<K, V> map) {
        this.a.putAll(map);
        return this;
    }
}
