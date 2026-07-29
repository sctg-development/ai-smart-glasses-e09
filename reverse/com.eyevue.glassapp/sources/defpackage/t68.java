package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class t68 extends CancellationException implements b03<t68> {

    @dza
    @cb8
    public final transient s68 a;

    public t68(@dza String str, @k1b Throwable th, @dza s68 s68Var) {
        super(str);
        this.a = s68Var;
        if (th != null) {
            initCause(th);
        }
    }

    public boolean equals(@k1b Object obj) {
        if (obj != this) {
            if (obj instanceof t68) {
                t68 t68Var = (t68) obj;
                if (!t08.areEqual(t68Var.getMessage(), getMessage()) || !t08.areEqual(t68Var.a, this.a) || !t08.areEqual(t68Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        t08.checkNotNull(message);
        int iHashCode = ((message.hashCode() * 31) + this.a.hashCode()) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    @dza
    public String toString() {
        return super.toString() + "; job=" + this.a;
    }

    @Override // defpackage.b03
    @k1b
    public t68 createCopy() {
        return null;
    }
}
