package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class z0f<T, R> extends pxe<R> {
    public final o2f<T> a;
    public final t1f<? extends R, ? super T> b;

    public z0f(o2f<T> o2fVar, t1f<? extends R, ? super T> t1fVar) {
        this.a = o2fVar;
        this.b = t1fVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        try {
            this.a.subscribe((m1f) d3b.requireNonNull(this.b.apply(m1fVar), "The onLift returned a null SingleObserver"));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }
}
