package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class gw3<T, R> extends ew3<R> implements wgb<T> {
    private static final long serialVersionUID = -266195175408988651L;
    public o84 C;

    public gw3(wgb<? super R> downstream) {
        super(downstream);
    }

    @Override // defpackage.ew3, defpackage.o84
    public void dispose() {
        super.dispose();
        this.C.dispose();
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        T t = this.b;
        if (t == null) {
            complete();
        } else {
            this.b = null;
            complete(t);
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        this.b = null;
        error(t);
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (c94.validate(this.C, d)) {
            this.C = d;
            this.a.onSubscribe(this);
        }
    }
}
