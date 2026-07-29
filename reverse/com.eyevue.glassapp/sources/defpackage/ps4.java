package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum ps4 implements s5d<Object> {
    INSTANCE;

    public static void complete(oof<?> oofVar) {
        oofVar.onSubscribe(INSTANCE);
        oofVar.onComplete();
    }

    public static void error(Throwable th, oof<?> oofVar) {
        oofVar.onSubscribe(INSTANCE);
        oofVar.onError(th);
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.fxe
    public void clear() {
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
    public Object poll() {
        return null;
    }

    @Override // defpackage.vof
    public void request(long j) {
        cpf.validate(j);
    }

    @Override // defpackage.m5d
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // defpackage.fxe
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
