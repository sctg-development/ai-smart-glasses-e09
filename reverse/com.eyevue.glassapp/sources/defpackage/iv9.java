package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class iv9<T> extends fr9<T> implements w3e<T> {
    public final T a;

    public iv9(T value) {
        this.a = value;
    }

    @Override // defpackage.w3e, defpackage.sqf
    public T get() {
        return this.a;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> yv9Var) {
        yv9Var.onSubscribe(o84.disposed());
        yv9Var.onSuccess(this.a);
    }
}
