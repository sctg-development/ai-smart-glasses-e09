package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public abstract class bg6<V> extends ch6 implements Future<V> {

    public static abstract class a<V> extends bg6<V> {
        public final Future<V> a;

        public a(Future<V> delegate) {
            this.a = (Future) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.bg6, defpackage.ch6
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Future<V> m() {
            return this.a;
        }
    }

    @Override // defpackage.ch6
    /* JADX INFO: renamed from: a */
    public abstract Future<? extends V> m();

    @Override // java.util.concurrent.Future
    @vn1
    public boolean cancel(boolean mayInterruptIfRunning) {
        return m().cancel(mayInterruptIfRunning);
    }

    @Override // java.util.concurrent.Future
    @vn1
    @hzb
    public V get() throws ExecutionException, InterruptedException {
        return m().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return m().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return m().isDone();
    }

    @Override // java.util.concurrent.Future
    @vn1
    @hzb
    public V get(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        return m().get(timeout, unit);
    }
}
