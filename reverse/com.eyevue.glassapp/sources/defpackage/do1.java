package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class do1 extends CancellationException {

    @dza
    public static final do1 a = new do1();

    private do1() {
    }

    @Override // java.lang.Throwable
    @dza
    public Throwable fillInStackTrace() {
        setStackTrace(zrf.c);
        return this;
    }
}
