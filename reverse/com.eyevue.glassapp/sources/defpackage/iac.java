package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class iac<K, V> extends r4<K> implements nl7<K> {
    public static final int c = 8;

    @dza
    public final v9c<K, V> b;

    public iac(@dza v9c<K, V> v9cVar) {
        this.b = v9cVar;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.b.containsKey(obj);
    }

    @Override // defpackage.s0
    public int getSize() {
        return this.b.size();
    }

    @Override // defpackage.r4, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<K> iterator() {
        return new jac(this.b.getNode$runtime_release());
    }
}
