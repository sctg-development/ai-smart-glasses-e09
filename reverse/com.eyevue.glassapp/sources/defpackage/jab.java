package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jab<R, T> extends x3<T, R> {
    public final mbb<? extends R, ? super T> b;

    public jab(eeb<T> eebVar, mbb<? extends R, ? super T> mbbVar) {
        super(eebVar);
        this.b = mbbVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        try {
            this.a.subscribe((vgb) d3b.requireNonNull(this.b.apply(vgbVar), "Operator " + this.b + " returned a null Observer"));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            exd.onError(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
