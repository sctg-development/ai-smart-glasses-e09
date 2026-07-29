package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends CancellationException {

    @dza
    @cb8
    public final transient Object a;

    public l(@dza Object obj) {
        super("Flow was aborted, no more elements needed");
        this.a = obj;
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
