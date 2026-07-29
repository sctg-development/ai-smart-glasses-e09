package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class f2e<T> extends l1<T> {

    @dza
    public final wm6<dv5<? super T>, uy2<? super u1h>, Object> a;

    /* JADX WARN: Multi-variable type inference failed */
    public f2e(@dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.a = wm6Var;
    }

    @Override // defpackage.l1
    @k1b
    public Object collectSafely(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        Object objInvoke = this.a.invoke(dv5Var, uy2Var);
        return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
    }
}
