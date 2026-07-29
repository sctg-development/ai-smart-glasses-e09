package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class be6<T> extends AtomicReference<vof> implements v76<T>, p84 {
    private static final long serialVersionUID = -4403180040475402120L;
    public final sqc<? super T> a;
    public final su2<? super Throwable> b;
    public final j8 c;
    public boolean d;

    public be6(sqc<? super T> sqcVar, su2<? super Throwable> su2Var, j8 j8Var) {
        this.a = sqcVar;
        this.b = su2Var;
        this.c = j8Var;
    }

    @Override // defpackage.p84
    public void dispose() {
        cpf.cancel(this);
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == cpf.CANCELLED;
    }

    @Override // defpackage.oof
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

    @Override // defpackage.oof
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

    @Override // defpackage.oof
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

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        cpf.setOnce(this, vofVar, Long.MAX_VALUE);
    }
}
