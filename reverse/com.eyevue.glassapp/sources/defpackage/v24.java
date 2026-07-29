package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class v24 extends RuntimeException {

    @dza
    public final transient y03 a;

    public v24(@dza y03 y03Var) {
        this.a = y03Var;
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    @dza
    public String getLocalizedMessage() {
        return this.a.toString();
    }
}
