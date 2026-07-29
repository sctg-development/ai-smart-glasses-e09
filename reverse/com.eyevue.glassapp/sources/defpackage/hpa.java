package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hpa<K, V> extends ef9<K, V> implements Map.Entry<K, V>, ic8.a {

    @dza
    public final aac<K, V> d;
    public V e;

    public hpa(@dza aac<K, V> aacVar, K k, V v) {
        super(k, v);
        this.d = aacVar;
        this.e = v;
    }

    @Override // defpackage.ef9, java.util.Map.Entry
    public V getValue() {
        return this.e;
    }

    @Override // java.util.Map.Entry
    public void setValue(V v) {
        this.e = v;
    }

    @Override // defpackage.ef9, java.util.Map.Entry
    public V setValue(V v) {
        V value = getValue();
        setValue((Object) v);
        this.d.setValue(getKey(), v);
        return value;
    }
}
