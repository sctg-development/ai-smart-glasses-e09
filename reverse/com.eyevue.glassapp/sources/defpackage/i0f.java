package defpackage;

import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class i0f<T, R> extends vw5<R> {
    public final oxe<T> b;
    public final im6<? super T, ? extends Stream<? extends R>> c;

    public i0f(oxe<T> source, im6<? super T, ? extends Stream<? extends R>> mapper) {
        this.b = source;
        this.c = mapper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super R> s) {
        this.b.subscribe(new iu9.a(s, this.c));
    }
}
