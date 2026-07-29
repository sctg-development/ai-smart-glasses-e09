package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hw3<T, R> extends fw3<R> implements vgb<T> {
    private static final long serialVersionUID = -266195175408988651L;
    public p84 C;

    public hw3(vgb<? super R> vgbVar) {
        super(vgbVar);
    }

    @Override // defpackage.fw3, defpackage.p84
    public void dispose() {
        super.dispose();
        this.C.dispose();
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        T t = this.b;
        if (t == null) {
            complete();
        } else {
            this.b = null;
            complete(t);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        this.b = null;
        error(th);
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (d94.validate(this.C, p84Var)) {
            this.C = p84Var;
            this.a.onSubscribe(this);
        }
    }
}
