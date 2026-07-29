package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class hxb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, ? extends p1d<? extends R>> b;
    public final boolean c;
    public final int d;
    public final int e;

    public hxb(lxb<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, boolean delayError, int maxConcurrency, int prefetch) {
        this.a = source;
        this.b = mapper;
        this.c = delayError;
        this.d = maxConcurrency;
        this.e = prefetch;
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
                oofVarArr[i] = b16.subscribe(oofVarArrOnSubscribe[i], this.b, this.c, this.d, this.e);
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
