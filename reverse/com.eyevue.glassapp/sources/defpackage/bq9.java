package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@b55
public final class bq9<T> implements m1f<T>, zv9<T>, nh2, p84 {
    public final m1f<? super pza<T>> a;
    public p84 b;

    public bq9(m1f<? super pza<T>> m1fVar) {
        this.a = m1fVar;
    }

    @Override // defpackage.p84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.zv9, defpackage.nh2
    public void onComplete() {
        this.a.onSuccess(pza.createOnComplete());
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.a.onSuccess(pza.createOnError(th));
    }

    @Override // defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.validate(this.b, p84Var)) {
            this.b = p84Var;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.m1f
    public void onSuccess(T t) {
        this.a.onSuccess(pza.createOnNext(t));
    }
}
