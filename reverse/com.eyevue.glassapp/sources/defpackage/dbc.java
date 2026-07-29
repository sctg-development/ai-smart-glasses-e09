package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dbc<K, V> extends r4<K> implements nl7<K> {
    public static final int c = 8;

    @dza
    public final sac<K, V> b;

    public dbc(@dza sac<K, V> sacVar) {
        this.b = sacVar;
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
        return new ebc(this.b);
    }
}
