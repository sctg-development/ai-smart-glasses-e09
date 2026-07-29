package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ag9<K, V> extends z2<K, V, c0d<V>> implements lk8<Map<K, c0d<V>>> {

    public static final class b<K, V> extends z2.a<K, V, c0d<V>> {
        public ag9<K, V> build() {
            return new ag9<>(this.a);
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
        public b<K, V> putAll(c0d<Map<K, c0d<V>>> c0dVar) {
            super.putAll((c0d) c0dVar);
            return this;
        }
    }

    public static <K, V> b<K, V> builder(int i) {
        return new b<>(i);
    }

    private ag9(Map<K, c0d<V>> map) {
        super(map);
    }

    @Override // defpackage.c0d
    public Map<K, c0d<V>> get() {
        return b();
    }
}
