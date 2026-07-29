package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class aq9<T> implements l1f<T>, yv9<T>, mh2, o84 {
    public final l1f<? super oza<T>> a;
    public o84 b;

    public aq9(l1f<? super oza<T>> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.o84
    public void dispose() {
        this.b.dispose();
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // defpackage.yv9
    public void onComplete() {
        this.a.onSuccess(oza.createOnComplete());
    }

    @Override // defpackage.l1f
    public void onError(Throwable e) {
        this.a.onSuccess(oza.createOnError(e));
    }

    @Override // defpackage.l1f
    public void onSubscribe(o84 d) {
        if (c94.validate(this.b, d)) {
            this.b = d;
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.l1f
    public void onSuccess(T t) {
        this.a.onSuccess(oza.createOnNext(t));
    }
}
