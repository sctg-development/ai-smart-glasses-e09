package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c86<T> extends he2 {
    public final p1d<T> a;
    public final im6<? super T, ? extends zh2> b;
    public final boolean c;

    public c86(p1d<T> source, im6<? super T, ? extends zh2> mapper, boolean delayErrors) {
        this.a = source;
        this.b = mapper;
        this.c = delayErrors;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        this.a.subscribe(new b86.a(observer, this.b, this.c));
    }
}
