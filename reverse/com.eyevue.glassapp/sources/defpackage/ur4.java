package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum ur4 implements j4d<Object> {
    INSTANCE,
    NEVER;

    public static void complete(wgb<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onComplete();
    }

    public static void error(Throwable e, wgb<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onError(e);
    }

    @Override // defpackage.exe
    public void clear() {
    }

    @Override // defpackage.o84
    public void dispose() {
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this == INSTANCE;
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

    @Override // defpackage.l5d
    public int requestFusion(int mode) {
        return mode & 2;
    }

    @Override // defpackage.exe
    public boolean offer(Object v1, Object v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(yv9<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onComplete();
    }

    public static void error(Throwable e, mh2 observer) {
        observer.onSubscribe(INSTANCE);
        observer.onError(e);
    }

    public static void complete(mh2 observer) {
        observer.onSubscribe(INSTANCE);
        observer.onComplete();
    }

    public static void error(Throwable e, l1f<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onError(e);
    }

    public static void error(Throwable e, yv9<?> observer) {
        observer.onSubscribe(INSTANCE);
        observer.onError(e);
    }
}
