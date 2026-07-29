package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class k7b<T> extends w3<T, T> {
    public final tu2<? super o84> b;
    public final k8 c;

    public k7b(c4b<T> upstream, tu2<? super o84> onSubscribe, k8 onDispose) {
        super(upstream);
        this.b = onSubscribe;
        this.c = onDispose;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new e94(observer, this.b, this.c));
    }
}
