package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r0f<T> extends pxe<T> {
    public final o2f<T> a;

    public r0f(o2f<T> o2fVar) {
        this.a = o2fVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(m1fVar);
    }
}
