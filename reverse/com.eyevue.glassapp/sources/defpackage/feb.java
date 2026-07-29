package defpackage;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class feb<T> extends CompletableFuture<T> implements wgb<T> {
    public final AtomicReference<o84> a = new AtomicReference<>();
    public T b;

    public final void a() {
        this.b = null;
        this.a.lazySet(c94.DISPOSED);
    }

    public final void b() {
        c94.dispose(this.a);
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean mayInterruptIfRunning) {
        b();
        return super.cancel(mayInterruptIfRunning);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean complete(T value) {
        b();
        return super.complete(value);
    }

    @Override // java.util.concurrent.CompletableFuture
    public final boolean completeExceptionally(Throwable ex) {
        b();
        return super.completeExceptionally(ex);
    }

    @Override // defpackage.wgb
    public final void onError(Throwable t) {
        a();
        if (completeExceptionally(t)) {
            return;
        }
        dxd.onError(t);
    }

    @Override // defpackage.wgb, defpackage.yv9
    public final void onSubscribe(@iya o84 d) {
        c94.setOnce(this.a, d);
    }
}
