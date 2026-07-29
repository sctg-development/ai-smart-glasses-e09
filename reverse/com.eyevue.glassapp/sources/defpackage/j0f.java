package defpackage;

import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class j0f<T, R> extends c4b<R> {
    public final oxe<T> a;
    public final im6<? super T, ? extends Stream<? extends R>> b;

    public j0f(oxe<T> source, im6<? super T, ? extends Stream<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(@iya wgb<? super R> s) {
        this.a.subscribe(new ju9.a(s, this.b));
    }
}
