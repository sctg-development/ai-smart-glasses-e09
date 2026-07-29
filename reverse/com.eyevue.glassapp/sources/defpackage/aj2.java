package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class aj2<T> extends CompletableFuture<T> implements yv9<T>, l1f<T>, mh2 {
    public final AtomicReference<o84> a = new AtomicReference<>();
    public final boolean b;
    public final T c;

    public aj2(boolean hasDefault, T defaultItem) {
        this.b = hasDefault;
        this.c = defaultItem;
    }

    public void a() {
        c94.dispose(this.a);
    }

    public void b() {
        this.a.lazySet(c94.DISPOSED);
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        a();
        return super.cancel(mayInterruptIfRunning);
    }

    @Override // java.util.concurrent.CompletableFuture
    public boolean complete(T value) {
        a();
        return super.complete(value);
    }

    @Override // java.util.concurrent.CompletableFuture
    public boolean completeExceptionally(Throwable ex) {
        a();
        return super.completeExceptionally(ex);
    }

    @Override // defpackage.yv9
    public void onComplete() {
        if (this.b) {
            complete(this.c);
        } else {
            completeExceptionally(new NoSuchElementException("The source was empty"));
        }
    }

    @Override // defpackage.yv9, defpackage.l1f
    public void onError(Throwable t) {
        b();
        if (completeExceptionally(t)) {
            return;
        }
        dxd.onError(t);
    }

    @Override // defpackage.yv9
    public void onSubscribe(@iya o84 d) {
        c94.setOnce(this.a, d);
    }

    @Override // defpackage.yv9
    public void onSuccess(@iya T t) {
        b();
        complete(t);
    }
}
