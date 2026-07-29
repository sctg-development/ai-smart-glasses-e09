package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class tk8 extends uk8 {
    public final mca f;

    public static class b<K> implements Map.Entry<K, Object> {
        public Map.Entry<K, tk8> a;

        public tk8 getField() {
            return this.a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            tk8 value = this.a.getValue();
            if (value == null) {
                return null;
            }
            return value.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object value) {
            if (value instanceof mca) {
                return this.a.getValue().setValue((mca) value);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, tk8> entry) {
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
            return next.getValue() instanceof tk8 ? new b(next) : next;
        }
    }

    public tk8(mca defaultInstance, r75 extensionRegistry, ui1 bytes) {
        super(extensionRegistry, bytes);
        this.f = defaultInstance;
    }

    @Override // defpackage.uk8
    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.c == this.f;
    }

    @Override // defpackage.uk8
    public boolean equals(Object obj) {
        return getValue().equals(obj);
    }

    public mca getValue() {
        return getValue(this.f);
    }

    @Override // defpackage.uk8
    public int hashCode() {
        return getValue().hashCode();
    }

    public String toString() {
        return getValue().toString();
    }
}
