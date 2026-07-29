package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class aac<K, V> implements Iterator<Map.Entry<K, V>>, fc8 {
    public static final int b = 8;

    @dza
    public final y9c<K, V, Map.Entry<K, V>> a;

    public aac(@dza x9c<K, V> x9cVar) {
        zrg[] zrgVarArr = new zrg[8];
        for (int i = 0; i < 8; i++) {
            zrgVarArr[i] = new fsg(this);
        }
        this.a = new y9c<>(x9cVar, zrgVarArr);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.a.remove();
    }

    public final void setValue(K k, V v) {
        this.a.setValue(k, v);
    }

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        return this.a.next();
    }
}
