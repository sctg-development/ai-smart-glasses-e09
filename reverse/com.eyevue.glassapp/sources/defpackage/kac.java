package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class kac<K, V> extends s0<V> implements hk7<V> {
    public static final int b = 8;

    @dza
    public final v9c<K, V> a;

    public kac(@dza v9c<K, V> v9cVar) {
        this.a = v9cVar;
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
        return new lac(this.a.getNode$runtime_release());
    }
}
