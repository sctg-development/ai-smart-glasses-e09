package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class kf9<K, V> extends z2<K, V, V> {
    public static final c0d<Map<Object, Object>> b = ws7.create(Collections.emptyMap());

    public static final class b<K, V> extends z2.a<K, V, V> {
        public kf9<K, V> build() {
            return new kf9<>(this.a);
        }

        private b(int i) {
            super(i);
        }

        @Override // z2.a
        public b<K, V> put(K k, c0d<V> c0dVar) {
            super.put((Object) k, (c0d) c0dVar);
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z2.a
        public b<K, V> putAll(c0d<Map<K, V>> c0dVar) {
            super.putAll((c0d) c0dVar);
            return this;
        }
    }

    public static <K, V> b<K, V> builder(int i) {
        return new b<>(i);
    }

    public static <K, V> c0d<Map<K, V>> emptyMapProvider() {
        return (c0d<Map<K, V>>) b;
    }

    private kf9(Map<K, c0d<V>> map) {
        super(map);
    }

    @Override // defpackage.c0d
    public Map<K, V> get() {
        LinkedHashMap linkedHashMapNewLinkedHashMapWithExpectedSize = be3.newLinkedHashMapWithExpectedSize(b().size());
        for (Map.Entry<K, c0d<V>> entry : b().entrySet()) {
            linkedHashMapNewLinkedHashMapWithExpectedSize.put(entry.getKey(), entry.getValue().get());
        }
        return Collections.unmodifiableMap(linkedHashMapNewLinkedHashMapWithExpectedSize);
    }
}
