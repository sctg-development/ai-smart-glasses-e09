package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class oi2<T> extends c4b<T> {
    public final zh2 a;

    public oi2(zh2 source) {
        this.a = source;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new u8b.a(observer));
    }
}
