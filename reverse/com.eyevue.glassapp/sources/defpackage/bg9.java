package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class bg9<K, V> extends uf9<K, V> {

    @tv1
    public volatile transient a<K, V> c;

    @tv1
    public volatile transient a<K, V> d;

    public static final class a<K, V> {
        public final K a;
        public final V b;

        public a(K key, V value) {
            this.a = key;
            this.b = value;
        }
    }

    public bg9(Map<K, V> backingMap) {
        super(backingMap);
    }

    private void addToCache(K key, V value) {
        addToCache(new a<>(key, value));
    }

    @Override // defpackage.uf9
    public void d() {
        super.d();
        this.c = null;
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uf9
    @tv1
    public V f(Object key) {
        bqc.checkNotNull(key);
        V vG = g(key);
        if (vG != null) {
            return vG;
        }
        V vH = h(key);
        if (vH != null) {
            addToCache(key, vH);
        }
        return vH;
    }

    @Override // defpackage.uf9
    @tv1
    public V g(@tv1 Object obj) {
        V v = (V) super.g(obj);
        if (v != null) {
            return v;
        }
        a<K, V> aVar = this.c;
        if (aVar != null && aVar.a == obj) {
            return aVar.b;
        }
        a<K, V> aVar2 = this.d;
        if (aVar2 == null || aVar2.a != obj) {
            return null;
        }
        addToCache(aVar2);
        return aVar2.b;
    }

    private void addToCache(a<K, V> entry) {
        this.d = this.c;
        this.c = entry;
    }
}
