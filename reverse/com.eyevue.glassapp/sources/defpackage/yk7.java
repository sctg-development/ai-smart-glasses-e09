package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class yk7<K, V> extends yn7<K> {
    public final uk7<K, V> m;

    @g17
    @i48
    public static class a<K> implements Serializable {
        private static final long serialVersionUID = 0;
        public final uk7<K, ?> a;

        public a(uk7<K, ?> map) {
            this.a = map;
        }

        public Object readResolve() {
            return this.a.keySet();
        }
    }

    public yk7(uk7<K, V> map) {
        this.m = map;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return this.m.containsKey(object);
    }

    @Override // defpackage.yn7
    public K get(int index) {
        return this.m.entrySet().asList().get(index).getKey();
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.m.size();
    }

    @Override // defpackage.yn7, defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new a(this.m);
    }

    @Override // defpackage.yn7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<K> iterator() {
        return this.m.i();
    }
}
