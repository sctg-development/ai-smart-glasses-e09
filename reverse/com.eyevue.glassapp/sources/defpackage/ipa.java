package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ipa<K, V> extends ef9<K, V> implements Map.Entry<K, V>, ic8.a {

    @dza
    public final Map<K, av8<V>> d;

    @dza
    public av8<V> e;

    public ipa(@dza Map<K, av8<V>> map, K k, @dza av8<V> av8Var) {
        super(k, av8Var.getValue());
        this.d = map;
        this.e = av8Var;
    }

    @Override // defpackage.ef9, java.util.Map.Entry
    public V getValue() {
        return this.e.getValue();
    }

    @Override // defpackage.ef9, java.util.Map.Entry
    public V setValue(V v) {
        V value = this.e.getValue();
        this.e = this.e.withValue(v);
        this.d.put(getKey(), this.e);
        return value;
    }
}
