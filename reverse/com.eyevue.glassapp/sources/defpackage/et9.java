package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class et9 extends gr9<Object> implements t3e<Object> {
    public static final et9 a = new et9();

    @Override // defpackage.t3e, java.util.concurrent.Callable
    public Object call() {
        return null;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super Object> zv9Var) {
        vr4.complete(zv9Var);
    }
}
