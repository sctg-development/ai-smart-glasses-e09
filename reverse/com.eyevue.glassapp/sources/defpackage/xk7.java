package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class xk7<K, V> extends ml7<Map.Entry<K, V>> {

    @g17
    @i48
    public static class a<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final uk7<K, V> a;

        public a(uk7<K, V> map) {
            this.a = map;
        }

        public Object readResolve() {
            return this.a.entrySet();
        }
    }

    public static final class b<K, V> extends xk7<K, V> {
        public final transient qk7<Map.Entry<K, V>> C;
        public final transient uk7<K, V> m;

        public b(uk7<K, V> map, Map.Entry<K, V>[] entries) {
            this(map, qk7.e(entries));
        }

        @Override // defpackage.gk7
        @g17("not used in GWT")
        public int a(Object[] dst, int offset) {
            return this.C.a(dst, offset);
        }

        @Override // defpackage.ml7
        public qk7<Map.Entry<K, V>> h() {
            return this.C;
        }

        @Override // defpackage.xk7
        public uk7<K, V> j() {
            return this.m;
        }

        @Override // defpackage.xk7, defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        public b(uk7<K, V> map, qk7<Map.Entry<K, V>> entries) {
            this.m = map;
            this.C = entries;
        }

        @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<Map.Entry<K, V>> iterator() {
            return this.C.iterator();
        }
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        if (!(object instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) object;
        V v = j().get(entry.getKey());
        return v != null && v.equals(entry.getValue());
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public int hashCode() {
        return j().hashCode();
    }

    @Override // defpackage.ml7
    @g17
    public boolean i() {
        return j().g();
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return j().h();
    }

    public abstract uk7<K, V> j();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return j().size();
    }

    @Override // defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new a(j());
    }
}
