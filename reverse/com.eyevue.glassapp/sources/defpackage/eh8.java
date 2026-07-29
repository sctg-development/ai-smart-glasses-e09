package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class eh8<T> extends AtomicReference<p84> implements vgb<T>, p84, ch8 {
    private static final long serialVersionUID = -7251123623727029452L;
    public final su2<? super T> a;
    public final su2<? super Throwable> b;
    public final j8 c;
    public final su2<? super p84> d;

    public eh8(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, su2<? super p84> su2Var3) {
        this.a = su2Var;
        this.b = su2Var2;
        this.c = j8Var;
        this.d = su2Var3;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.ch8
    public boolean hasCustomOnError() {
        return this.b != ho6.f;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == d94.DISPOSED;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(d94.DISPOSED);
        try {
            this.c.run();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        if (isDisposed()) {
            exd.onError(th);
            return;
        }
        lazySet(d94.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(th, th2));
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.a.accept(t);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.setOnce(this, p84Var)) {
            try {
                this.d.accept(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                p84Var.dispose();
                onError(th);
            }
        }
    }
}
