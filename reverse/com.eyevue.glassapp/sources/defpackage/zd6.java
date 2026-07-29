package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zd6<T> extends AtomicReference<p84> implements vgb<T>, p84 {
    private static final long serialVersionUID = -4403180040475402120L;
    public final sqc<? super T> a;
    public final su2<? super Throwable> b;
    public final j8 c;
    public boolean d;

    public zd6(sqc<? super T> sqcVar, su2<? super Throwable> su2Var, j8 j8Var) {
        this.a = sqcVar;
        this.b = su2Var;
        this.c = j8Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        d94.dispose(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return d94.isDisposed(get());
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        try {
            this.c.run();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        if (this.d) {
            exd.onError(th);
            return;
        }
        this.d = true;
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(th, th2));
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        if (this.d) {
            return;
        }
        try {
            if (this.a.test(t)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            dispose();
            onError(th);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        d94.setOnce(this, p84Var);
    }
}
