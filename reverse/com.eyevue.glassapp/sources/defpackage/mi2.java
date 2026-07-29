package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mi2<T> extends ww5<T> {
    public final ai2 b;

    public mi2(ai2 ai2Var) {
        this.b = ai2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe(new pof(oofVar));
    }
}
