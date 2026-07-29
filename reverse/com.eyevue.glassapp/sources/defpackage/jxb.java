package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class jxb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, ? extends Iterable<? extends R>> b;
    public final int c;

    public jxb(lxb<T> source, im6<? super T, ? extends Iterable<? extends R>> mapper, int prefetch) {
        this.a = source;
        this.b = mapper;
        this.c = prefetch;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super R>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oofVarArr[i] = p16.subscribe(oofVarArrOnSubscribe[i], this.b, this.c);
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
