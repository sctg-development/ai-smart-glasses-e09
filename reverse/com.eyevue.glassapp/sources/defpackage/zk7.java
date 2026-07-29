package defpackage;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class zk7<K, V> extends gk7<V> {
    public final uk7<K, V> c;

    public class a extends i3h<V> {
        public final i3h<Map.Entry<K, V>> a;

        public a() {
            this.a = zk7.this.c.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return this.a.next().getValue();
        }
    }

    public class b extends qk7<V> {
        public final /* synthetic */ qk7 d;
        public final /* synthetic */ zk7 e;

        public b(final zk7 this$0, final qk7 val$entryList) {
            this.d = val$entryList;
            this.e = this$0;
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) ((Map.Entry) this.d.get(i)).getValue();
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d.size();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @g17
    @i48
    public static class c<V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final uk7<?, V> a;

        public c(uk7<?, V> map) {
            this.a = map;
        }

        public Object readResolve() {
            return this.a.values();
        }
    }

    public zk7(uk7<K, V> map) {
        this.c = map;
    }

    @Override // defpackage.gk7
    public qk7<V> asList() {
        return new b(this, this.c.entrySet().asList());
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return object != null && f48.contains(iterator(), object);
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.c.size();
    }

    @Override // defpackage.gk7
    @g17
    public Object writeReplace() {
        return new c(this.c);
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<V> iterator() {
        return new a();
    }
}
