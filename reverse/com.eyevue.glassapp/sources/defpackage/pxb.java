package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pxb<T> extends lxb<T> {
    public final p1d<T>[] a;

    public pxb(p1d<T>[] sources) {
        this.a = sources;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.length;
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super T>[] subscribers) {
        oof<? super T>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            for (int i = 0; i < length; i++) {
                this.a[i].subscribe(oofVarArrOnSubscribe[i]);
            }
        }
    }
}
