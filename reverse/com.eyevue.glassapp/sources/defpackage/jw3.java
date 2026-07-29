package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jw3<T, R> extends lw3<R> implements v76<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    public vof L;
    public boolean M;

    public jw3(oof<? super R> oofVar) {
        super(oofVar);
    }

    @Override // defpackage.lw3, defpackage.vof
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

    public void onError(Throwable th) {
        this.b = null;
        this.a.onError(th);
    }

    public void onSubscribe(vof vofVar) {
        if (cpf.validate(this.L, vofVar)) {
            this.L = vofVar;
            this.a.onSubscribe(this);
            vofVar.request(Long.MAX_VALUE);
        }
    }
}
