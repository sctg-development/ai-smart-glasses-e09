package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j36<R, T> extends m1<T, R> {
    public final y46<? extends R, ? super T> c;

    public j36(vw5<T> source, y46<? extends R, ? super T> operator) {
        super(source);
        this.c = operator;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        try {
            oof<? super Object> oofVarApply = this.c.apply(s);
            if (oofVarApply != null) {
                this.b.subscribe(oofVarApply);
                return;
            }
            throw new NullPointerException("Operator " + this.c + " returned a null Subscriber");
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
