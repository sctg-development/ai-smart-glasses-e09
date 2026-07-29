package defpackage;

import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class kxb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, ? extends Stream<? extends R>> b;
    public final int c;

    public kxb(lxb<T> source, im6<? super T, ? extends Stream<? extends R>> mapper, int prefetch) {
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
        if (a(subscribers)) {
            int length = subscribers.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oofVarArr[i] = n16.subscribe(subscribers[i], this.b, this.c);
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
