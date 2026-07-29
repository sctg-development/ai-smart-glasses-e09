package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c36<T> extends vw5<T> implements w3e<T> {
    public final T b;

    public c36(final T value) {
        this.b = value;
    }

    @Override // defpackage.w3e, defpackage.sqf
    public T get() {
        return this.b;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        s.onSubscribe(new u3e(s, this.b));
    }
}
