package defpackage;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@d17(emulated = true)
@mp4
public abstract class yk1<K, V> {

    public class a extends yk1<K, V> {
        public final /* synthetic */ Executor b;

        public a(final Executor val$executor) {
            this.b = val$executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$reload$0(yk1 yk1Var, Object obj, Object obj2) throws Exception {
            return yk1Var.reload(obj, obj2).get();
        }

        @Override // defpackage.yk1
        public V load(K k) throws Exception {
            return (V) yk1.this.load(k);
        }

        @Override // defpackage.yk1
        public Map<K, V> loadAll(Iterable<? extends K> keys) throws Exception {
            return yk1.this.loadAll(keys);
        }

        @Override // defpackage.yk1
        public lx8<V> reload(final K key, final V oldValue) {
            final yk1 yk1Var = yk1.this;
            mx8 mx8VarCreate = mx8.create(new Callable() { // from class: xk1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return yk1.a.lambda$reload$0(yk1Var, key, oldValue);
                }
            });
            this.b.execute(mx8VarCreate);
            return mx8VarCreate;
        }
    }

    public static final class b<K, V> extends yk1<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final bn6<K, V> a;

        public b(bn6<K, V> computingFunction) {
            this.a = (bn6) bqc.checkNotNull(computingFunction);
        }

        @Override // defpackage.yk1
        public V load(K k) {
            return this.a.apply((K) bqc.checkNotNull(k));
        }
    }

    public static final class c extends RuntimeException {
        public c(String message) {
            super(message);
        }
    }

    public static final class d<V> extends yk1<Object, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final qqf<V> a;

        public d(qqf<V> computingSupplier) {
            this.a = (qqf) bqc.checkNotNull(computingSupplier);
        }

        @Override // defpackage.yk1
        public V load(Object key) {
            bqc.checkNotNull(key);
            return this.a.get();
        }
    }

    public static final class e extends UnsupportedOperationException {
    }

    @g17
    public static <K, V> yk1<K, V> asyncReloading(final yk1<K, V> loader, final Executor executor) {
        bqc.checkNotNull(loader);
        bqc.checkNotNull(executor);
        return loader.new a(executor);
    }

    public static <K, V> yk1<K, V> from(bn6<K, V> function) {
        return new b(function);
    }

    public abstract V load(K key) throws Exception;

    public Map<K, V> loadAll(Iterable<? extends K> keys) throws Exception {
        throw new e();
    }

    @g17
    public lx8<V> reload(K key, V oldValue) throws Exception {
        bqc.checkNotNull(key);
        bqc.checkNotNull(oldValue);
        return np6.immediateFuture(load(key));
    }

    public static <V> yk1<Object, V> from(qqf<V> supplier) {
        return new d(supplier);
    }
}
