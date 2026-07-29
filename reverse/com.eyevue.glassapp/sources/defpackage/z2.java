package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z2<K, V, V2> implements ld5<Map<K, V2>> {
    public final Map<K, c0d<V>> a;

    public static abstract class a<K, V, V2> {
        public final LinkedHashMap<K, c0d<V>> a;

        public a(int i) {
            this.a = be3.newLinkedHashMapWithExpectedSize(i);
        }

        public a<K, V, V2> put(K k, c0d<V> c0dVar) {
            this.a.put((K) ypc.checkNotNull(k, "key"), (c0d<V>) ypc.checkNotNull(c0dVar, "provider"));
            return this;
        }

        public a<K, V, V2> putAll(c0d<Map<K, V2>> c0dVar) {
            if (c0dVar instanceof zw3) {
                return putAll(((zw3) c0dVar).a());
            }
            this.a.putAll(((z2) c0dVar).a);
            return this;
        }
    }

    public z2(Map<K, c0d<V>> map) {
        this.a = Collections.unmodifiableMap(map);
    }

    public final Map<K, c0d<V>> b() {
        return this.a;
    }
}
