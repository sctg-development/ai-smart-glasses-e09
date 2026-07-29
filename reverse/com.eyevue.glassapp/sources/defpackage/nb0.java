package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nb0 extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        return az4.addThrowable(this, th);
    }

    public boolean isTerminated() {
        return get() == az4.a;
    }

    public Throwable terminate() {
        return az4.terminate(this);
    }
}
