package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class nqa<B> extends tg6<hvg<? extends B>, B> implements gvg<B> {
    public final Map<hvg<? extends B>, B> a = lg9.newHashMap();

    public static final class a<K, V> extends ug6<K, V> {
        public final Map.Entry<K, V> a;

        /* JADX INFO: renamed from: nqa$a$a, reason: collision with other inner class name */
        public class C0565a extends lh6<Map.Entry<K, V>> {
            public final /* synthetic */ Set a;

            public C0565a(final Set val$entries) {
                this.a = val$entries;
            }

            @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return a.transformEntries(super.iterator());
            }

            @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
            public Set<Map.Entry<K, V>> m() {
                return this.a;
            }

            @Override // defpackage.pf6, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return j();
            }

            @Override // defpackage.pf6, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) k(tArr);
            }
        }

        private a(Map.Entry<K, V> delegate) {
            this.a = (Map.Entry) bqc.checkNotNull(delegate);
        }

        public static /* synthetic */ a e(Map.Entry entry) {
            return new a(entry);
        }

        public static <K, V> Set<Map.Entry<K, V>> g(Set<Map.Entry<K, V>> entries) {
            return new C0565a(entries);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <K, V> Iterator<Map.Entry<K, V>> transformEntries(Iterator<Map.Entry<K, V>> entries) {
            return f48.transform(entries, new bn6() { // from class: mqa
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return nqa.a.e((Map.Entry) obj);
                }
            });
        }

        @Override // defpackage.ug6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Map.Entry<K, V> m() {
            return this.a;
        }

        @Override // defpackage.ug6, java.util.Map.Entry
        @gzb
        public V setValue(@gzb V value) {
            throw new UnsupportedOperationException();
        }
    }

    @tv1
    private <T extends B> T trustedGet(hvg<T> hvgVar) {
        return this.a.get(hvgVar);
    }

    @tv1
    private <T extends B> T trustedPut(hvg<T> hvgVar, @gzb T t) {
        return this.a.put(hvgVar, t);
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: a */
    public Map<hvg<? extends B>, B> m() {
        return this.a;
    }

    @Override // defpackage.tg6, java.util.Map
    public Set<Map.Entry<hvg<? extends B>, B>> entrySet() {
        return a.g(super.entrySet());
    }

    @Override // defpackage.gvg
    @tv1
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) trustedGet(hvg.of((Class) cls));
    }

    @Override // defpackage.tg6, java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void putAll(Map<? extends hvg<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // defpackage.gvg
    @vn1
    @tv1
    public <T extends B> T putInstance(Class<T> cls, @gzb T t) {
        return (T) trustedPut(hvg.of((Class) cls), t);
    }

    @Override // defpackage.gvg
    @tv1
    public <T extends B> T getInstance(hvg<T> hvgVar) {
        return (T) trustedGet(hvgVar.h());
    }

    @Override // defpackage.tg6, java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public B put(hvg<? extends B> key, @gzb B value) {
        throw new UnsupportedOperationException("Please use putInstance() instead.");
    }

    @Override // defpackage.gvg
    @vn1
    @tv1
    public <T extends B> T putInstance(hvg<T> hvgVar, @gzb T t) {
        return (T) trustedPut(hvgVar.h(), t);
    }
}
