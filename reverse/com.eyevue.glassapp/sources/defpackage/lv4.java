package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@i48
@np4
public final class lv4<K extends Enum<K>, V extends Enum<V>> extends i0<K, V> {

    @g17
    private static final long serialVersionUID = 0;
    public transient Class<K> f;
    public transient Class<V> m;

    private lv4(Class<K> keyTypeOrObjectUnderJ2cl, Class<V> valueTypeOrObjectUnderJ2cl) {
        super(new EnumMap(keyTypeOrObjectUnderJ2cl), new EnumMap(valueTypeOrObjectUnderJ2cl));
        this.f = keyTypeOrObjectUnderJ2cl;
        this.m = valueTypeOrObjectUnderJ2cl;
    }

    public static <K extends Enum<K>, V extends Enum<V>> lv4<K, V> create(Class<K> keyType, Class<V> valueType) {
        return new lv4<>(keyType, valueType);
    }

    private static <V extends Enum<V>> Class<V> inferValueTypeOrObjectUnderJ2cl(Map<?, V> map) {
        if (map instanceof lv4) {
            return ((lv4) map).m;
        }
        bqc.checkArgument(!map.isEmpty());
        return qfc.b(map.values().iterator().next());
    }

    @g17
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        this.f = (Class) object;
        Object object2 = stream.readObject();
        Objects.requireNonNull(object2);
        this.m = (Class) object2;
        s(new EnumMap(this.f), new EnumMap(this.m));
        die.b(this, stream);
    }

    public static <K extends Enum<K>> Class<K> w(Map<K, ?> map) {
        if (map instanceof lv4) {
            return ((lv4) map).f;
        }
        if (map instanceof vv4) {
            return ((vv4) map).f;
        }
        bqc.checkArgument(!map.isEmpty());
        return qfc.b(map.keySet().iterator().next());
    }

    @g17
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f);
        stream.writeObject(this.m);
        die.i(this, stream);
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    public /* bridge */ /* synthetic */ boolean containsValue(@tv1 Object value) {
        return super.containsValue(value);
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i0, defpackage.gz0
    @vn1
    @tv1
    public /* bridge */ /* synthetic */ Object forcePut(@kzb Object key, @kzb Object value) {
        return super.forcePut(key, value);
    }

    @Override // defpackage.i0, defpackage.gz0
    public /* bridge */ /* synthetic */ gz0 inverse() {
        return super.inverse();
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @g17
    public Class<K> keyType() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public /* bridge */ /* synthetic */ Object put(@kzb Object key, @kzb Object value) {
        return super.put(key, value);
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    public /* bridge */ /* synthetic */ void putAll(Map map) {
        super.putAll(map);
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public /* bridge */ /* synthetic */ Object remove(@tv1 Object key) {
        return super.remove(key);
    }

    @Override // defpackage.i0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public K o(K key) {
        return (K) bqc.checkNotNull(key);
    }

    @Override // defpackage.i0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public V p(V value) {
        return (V) bqc.checkNotNull(value);
    }

    @g17
    public Class<V> valueType() {
        return this.m;
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map, defpackage.gz0
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }

    public static <K extends Enum<K>, V extends Enum<V>> lv4<K, V> create(Map<K, V> map) {
        lv4<K, V> lv4VarCreate = create(w(map), inferValueTypeOrObjectUnderJ2cl(map));
        lv4VarCreate.putAll(map);
        return lv4VarCreate;
    }
}
