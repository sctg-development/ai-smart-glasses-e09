package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class ifd<K, V> extends dk7<K, V> {
    public static final ifd<Object, Object> L = new ifd<>();
    public final transient int C;
    public final transient int F;
    public final transient ifd<V, K> H;

    @tv1
    public final transient Object f;

    @nkh
    public final transient Object[] m;

    /* JADX WARN: Multi-variable type inference failed */
    private ifd() {
        this.f = null;
        this.m = new Object[0];
        this.C = 0;
        this.F = 0;
        this.H = this;
    }

    @Override // defpackage.uk7
    public ml7<Map.Entry<K, V>> c() {
        return new kfd.a(this, this.m, this.C, this.F);
    }

    @Override // defpackage.uk7
    public ml7<K> d() {
        return new kfd.b(this, new kfd.c(this.m, this.C, this.F));
    }

    @Override // defpackage.uk7, java.util.Map
    @tv1
    public V get(@tv1 Object obj) {
        V v = (V) kfd.m(this.f, this.m, this.F, this.C, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // defpackage.uk7
    public boolean h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.F;
    }

    @Override // defpackage.dk7, defpackage.uk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.dk7, defpackage.gz0
    public dk7<V, K> inverse() {
        return this.H;
    }

    public ifd(Object[] alternatingKeysAndValues, int size) {
        this.m = alternatingKeysAndValues;
        this.F = size;
        this.C = 0;
        int iG = size >= 2 ? ml7.g(size) : 0;
        this.f = kfd.l(alternatingKeysAndValues, size, iG, 0);
        this.H = new ifd<>(kfd.l(alternatingKeysAndValues, size, iG, 1), alternatingKeysAndValues, size, this);
    }

    private ifd(@tv1 Object valueHashTable, Object[] alternatingKeysAndValues, int size, ifd<V, K> inverse) {
        this.f = valueHashTable;
        this.m = alternatingKeysAndValues;
        this.C = 1;
        this.F = size;
        this.H = inverse;
    }
}
