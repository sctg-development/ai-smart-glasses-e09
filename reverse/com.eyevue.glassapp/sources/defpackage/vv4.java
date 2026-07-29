package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.Enum;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@i48
@np4
public final class vv4<K extends Enum<K>, V> extends i0<K, V> {

    @g17
    private static final long serialVersionUID = 0;
    public transient Class<K> f;

    private vv4(Class<K> keyType) {
        super(new EnumMap(keyType), new HashMap());
        this.f = keyType;
    }

    public static <K extends Enum<K>, V> vv4<K, V> create(Class<K> keyType) {
        return new vv4<>(keyType);
    }

    @g17
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        this.f = (Class) object;
        s(new EnumMap(this.f), new HashMap());
        die.b(this, stream);
    }

    @g17
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.f);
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

    @Override // defpackage.i0, defpackage.tg6, java.util.Map, defpackage.gz0
    public /* bridge */ /* synthetic */ Set values() {
        return super.values();
    }

    public static <K extends Enum<K>, V> vv4<K, V> create(Map<K, ? extends V> map) {
        vv4<K, V> vv4VarCreate = create(lv4.w(map));
        vv4VarCreate.putAll(map);
        return vv4VarCreate;
    }

    @Override // defpackage.i0, defpackage.gz0
    @vn1
    @tv1
    public V forcePut(K k, @kzb V v) {
        return (V) super.forcePut(k, (Object) v);
    }

    @Override // defpackage.i0, defpackage.tg6, java.util.Map
    @vn1
    @tv1
    public V put(K k, @kzb V v) {
        return (V) super.put(k, (Object) v);
    }
}
