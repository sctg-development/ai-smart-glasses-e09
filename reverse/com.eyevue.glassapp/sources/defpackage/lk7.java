package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class lk7<K extends Enum<K>, V> extends uk7.b<K, V> {
    public final transient EnumMap<K, V> f;

    @i48
    public static class b<K extends Enum<K>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final EnumMap<K, V> a;

        public b(EnumMap<K, V> delegate) {
            this.a = delegate;
        }

        public Object readResolve() {
            return new lk7(this.a);
        }
    }

    public static <K extends Enum<K>, V> uk7<K, V> k(EnumMap<K, V> map) {
        int size = map.size();
        if (size == 0) {
            return uk7.of();
        }
        if (size != 1) {
            return new lk7(map);
        }
        Map.Entry entry = (Map.Entry) e48.getOnlyElement(map.entrySet());
        return uk7.of((Enum) entry.getKey(), entry.getValue());
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    @Override // defpackage.uk7, java.util.Map
    public boolean containsKey(@tv1 Object key) {
        return this.f.containsKey(key);
    }

    @Override // defpackage.uk7, java.util.Map
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof lk7) {
            object = ((lk7) object).f;
        }
        return this.f.equals(object);
    }

    @Override // defpackage.uk7, java.util.Map
    @tv1
    public V get(@tv1 Object key) {
        return this.f.get(key);
    }

    @Override // defpackage.uk7
    public boolean h() {
        return false;
    }

    @Override // defpackage.uk7
    public i3h<K> i() {
        return f48.unmodifiableIterator(this.f.keySet().iterator());
    }

    @Override // uk7.b
    public i3h<Map.Entry<K, V>> j() {
        return lg9.D(this.f.entrySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.f.size();
    }

    @Override // uk7.b, defpackage.uk7
    @i48
    public Object writeReplace() {
        return new b(this.f);
    }

    private lk7(EnumMap<K, V> delegate) {
        this.f = delegate;
        bqc.checkArgument(!delegate.isEmpty());
    }
}
