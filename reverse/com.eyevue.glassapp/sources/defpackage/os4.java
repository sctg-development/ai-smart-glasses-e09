package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum os4 implements r5d<Object> {
    INSTANCE;

    public static void complete(oof<?> s) {
        s.onSubscribe(INSTANCE);
        s.onComplete();
    }

    public static void error(Throwable e, oof<?> s) {
        s.onSubscribe(INSTANCE);
        s.onError(e);
    }

    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.exe
    public void clear() {
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.exe
    public boolean offer(Object value) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.exe
    @h1b
    public Object poll() {
        return null;
    }

    @Override // defpackage.vof
    public void request(long n) {
        bpf.validate(n);
    }

    @Override // defpackage.l5d
    public int requestFusion(int mode) {
        return mode & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // defpackage.exe
    public boolean offer(Object v1, Object v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
