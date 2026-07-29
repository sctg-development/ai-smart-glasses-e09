package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gbc<K, V> extends s0<V> implements hk7<V> {
    public static final int b = 8;

    @dza
    public final sac<K, V> a;

    public gbc(@dza sac<K, V> sacVar) {
        this.a = sacVar;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.a.containsValue(obj);
    }

    @Override // defpackage.s0
    public int getSize() {
        return this.a.size();
    }

    @Override // defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<V> iterator() {
        return new hbc(this.a);
    }
}
