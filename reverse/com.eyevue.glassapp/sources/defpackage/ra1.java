package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ra1<T> extends AtomicReference<vof> implements v76<T>, vof, p84, ch8 {
    private static final long serialVersionUID = -7251123623727029452L;
    public final su2<? super T> a;
    public final su2<? super Throwable> b;
    public final j8 c;
    public final su2<? super vof> d;
    public final int e;
    public int f;
    public final int m;

    public ra1(su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, su2<? super vof> su2Var3, int i) {
        this.a = su2Var;
        this.b = su2Var2;
        this.c = j8Var;
        this.d = su2Var3;
        this.e = i;
        this.m = i - (i >> 2);
    }

    @Override // defpackage.vof
    public void cancel() {
        cpf.cancel(this);
    }

    @Override // defpackage.p84
    public void dispose() {
        cancel();
    }

    @Override // defpackage.ch8
    public boolean hasCustomOnError() {
        return this.b != ho6.f;
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == cpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        vof vofVar = get();
        cpf cpfVar = cpf.CANCELLED;
        if (vofVar != cpfVar) {
            lazySet(cpfVar);
            try {
                this.c.run();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                exd.onError(th);
            }
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        vof vofVar = get();
        cpf cpfVar = cpf.CANCELLED;
        if (vofVar == cpfVar) {
            exd.onError(th);
            return;
        }
        lazySet(cpfVar);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            exd.onError(new zm2(th, th2));
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.a.accept(t);
            int i = this.f + 1;
            if (i == this.m) {
                this.f = 0;
                get().request(this.m);
            } else {
                this.f = i;
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // defpackage.v76, defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (cpf.setOnce(this, vofVar)) {
            try {
                this.d.accept(this);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vofVar.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.vof
    public void request(long j) {
        get().request(j);
    }
}
