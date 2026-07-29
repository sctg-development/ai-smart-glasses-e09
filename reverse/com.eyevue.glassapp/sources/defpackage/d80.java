package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d80 {
    @dza
    public final StackTraceElement coroutineBoundary() {
        return e13.artificialFrame(new Exception(), m1i.class.getSimpleName());
    }

    @dza
    public final StackTraceElement coroutineCreation() {
        return e13.artificialFrame(new Exception(), n1i.class.getSimpleName());
    }
}
