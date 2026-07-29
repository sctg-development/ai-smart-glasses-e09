package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class fha extends CancellationException {
    public fha() {
        super("The Modifier.Node was detached");
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(sga.a);
        return this;
    }
}
