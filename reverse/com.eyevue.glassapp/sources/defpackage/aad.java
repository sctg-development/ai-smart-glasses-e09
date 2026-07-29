package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class aad<E> implements boh {

    @dza
    @cb8
    public final mo1<ts1<? extends E>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public aad(@dza mo1<? super ts1<? extends E>> mo1Var) {
        this.a = mo1Var;
    }

    @Override // defpackage.boh
    public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
        this.a.invokeOnCancellation(sbeVar, i);
    }
}
