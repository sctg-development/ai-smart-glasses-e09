package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class sk8 extends vk8 {
    public final lca e;

    public static class b<K> implements Map.Entry<K, Object> {
        public Map.Entry<K, sk8> a;

        public sk8 getField() {
            return this.a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            sk8 value = this.a.getValue();
            if (value == null) {
                return null;
            }
            return value.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            if (value instanceof lca) {
                return this.a.getValue().setValue((lca) value);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, sk8> entry) {
            this.a = entry;
        }
    }

    public static class c<K> implements Iterator<Map.Entry<K, Object>> {
        public Iterator<Map.Entry<K, Object>> a;

        public c(Iterator<Map.Entry<K, Object>> iterator) {
            this.a = iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.a.next();
            return next.getValue() instanceof sk8 ? new b(next) : next;
        }
    }

    public sk8(lca defaultInstance, q75 extensionRegistry, vi1 bytes) {
        super(extensionRegistry, bytes);
        this.e = defaultInstance;
    }

    @Override // defpackage.vk8
    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.c == this.e;
    }

    @Override // defpackage.vk8
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public lca getValue() {
        return getValue(this.e);
    }

    @Override // defpackage.vk8
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
