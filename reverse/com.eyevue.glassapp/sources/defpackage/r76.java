package defpackage;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r76<T> extends CompletableFuture<T> implements u76<T> {
    public final AtomicReference<vof> a = new AtomicReference<>();
    public T b;

    public abstract void a(vof s);

    public final void b() {
        bpf.cancel(this.a);
    }

    public final void c() {
        this.b = null;
        this.a.lazySet(bpf.CANCELLED);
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

    @Override // defpackage.oof
    public final void onError(Throwable t) {
        c();
        if (completeExceptionally(t)) {
            return;
        }
        dxd.onError(t);
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(@iya vof s) {
        if (bpf.setOnce(this.a, s)) {
            a(s);
        }
    }
}
