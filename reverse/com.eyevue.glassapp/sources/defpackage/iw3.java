package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class iw3<T, R> extends kw3<R> implements u76<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    public vof L;
    public boolean M;

    public iw3(oof<? super R> downstream) {
        super(downstream);
    }

    @Override // defpackage.kw3, defpackage.vof
    public void cancel() {
        super.cancel();
        this.L.cancel();
    }

    public void onComplete() {
        if (this.M) {
            complete(this.b);
        } else {
            this.a.onComplete();
        }
    }

    public void onError(Throwable t) {
        this.b = null;
        this.a.onError(t);
    }

    public void onSubscribe(vof s) {
        if (bpf.validate(this.L, s)) {
            this.L = s;
            this.a.onSubscribe(this);
            s.request(Long.MAX_VALUE);
        }
    }
}
