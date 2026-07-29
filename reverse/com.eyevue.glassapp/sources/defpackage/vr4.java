package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum vr4 implements k4d<Object> {
    INSTANCE,
    NEVER;

    public static void complete(vgb<?> vgbVar) {
        vgbVar.onSubscribe(INSTANCE);
        vgbVar.onComplete();
    }

    public static void error(Throwable th, vgb<?> vgbVar) {
        vgbVar.onSubscribe(INSTANCE);
        vgbVar.onError(th);
    }

    @Override // defpackage.fxe
    public void clear() {
    }

    @Override // defpackage.p84
    public void dispose() {
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.fxe
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.fxe
    @g1b
    public Object poll() throws Exception {
        return null;
    }

    @Override // defpackage.m5d
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // defpackage.fxe
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(zv9<?> zv9Var) {
        zv9Var.onSubscribe(INSTANCE);
        zv9Var.onComplete();
    }

    public static void error(Throwable th, nh2 nh2Var) {
        nh2Var.onSubscribe(INSTANCE);
        nh2Var.onError(th);
    }

    public static void complete(nh2 nh2Var) {
        nh2Var.onSubscribe(INSTANCE);
        nh2Var.onComplete();
    }

    public static void error(Throwable th, m1f<?> m1fVar) {
        m1fVar.onSubscribe(INSTANCE);
        m1fVar.onError(th);
    }

    public static void error(Throwable th, zv9<?> zv9Var) {
        zv9Var.onSubscribe(INSTANCE);
        zv9Var.onError(th);
    }
}
