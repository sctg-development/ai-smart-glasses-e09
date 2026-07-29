package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ykc extends CancellationException {
    public ykc() {
        super("Pointer input was reset");
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(zrf.c);
        return this;
    }
}
