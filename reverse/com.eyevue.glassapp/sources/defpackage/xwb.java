package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class xwb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, ? extends p1d<? extends R>> b;
    public final int c;
    public final yw4 d;

    public xwb(lxb<T> source, im6<? super T, ? extends p1d<? extends R>> mapper, int prefetch, yw4 errorMode) {
        this.a = source;
        Objects.requireNonNull(mapper, "mapper");
        this.b = mapper;
        this.c = prefetch;
        Objects.requireNonNull(errorMode, "errorMode");
        this.d = errorMode;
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
                oofVarArr[i] = hy5.subscribe(oofVarArrOnSubscribe[i], this.b, this.c, this.d);
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
