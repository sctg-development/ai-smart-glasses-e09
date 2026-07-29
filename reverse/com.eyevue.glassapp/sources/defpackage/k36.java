package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class k36<R, T> extends n1<T, R> {
    public final z46<? extends R, ? super T> c;

    public k36(ww5<T> ww5Var, z46<? extends R, ? super T> z46Var) {
        super(ww5Var);
        this.c = z46Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        try {
            oof<? super Object> oofVarApply = this.c.apply(oofVar);
            if (oofVarApply != null) {
                this.b.subscribe(oofVarApply);
                return;
            }
            throw new NullPointerException("Operator " + this.c + " returned a null Subscriber");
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
