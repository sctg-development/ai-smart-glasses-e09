package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public final class wfe<T> implements dv5<T> {

    @dza
    public final pfe<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public wfe(@dza pfe<? super T> pfeVar) {
        this.a = pfeVar;
    }

    @Override // defpackage.dv5
    @k1b
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        Object objSend = this.a.send(t, uy2Var);
        return objSend == w08.getCOROUTINE_SUSPENDED() ? objSend : u1h.a;
    }
}
