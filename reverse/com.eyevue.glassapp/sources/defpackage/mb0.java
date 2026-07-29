package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class mb0 extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean isTerminated() {
        return get() == bz4.a;
    }

    public Throwable terminate() {
        return bz4.terminate(this);
    }

    public boolean tryAddThrowable(Throwable t) {
        return bz4.addThrowable(this, t);
    }

    public boolean tryAddThrowableOrReport(Throwable t) {
        if (tryAddThrowable(t)) {
            return true;
        }
        dxd.onError(t);
        return false;
    }

    public void tryTerminateAndReport() {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == bz4.a) {
            return;
        }
        dxd.onError(thTerminate);
    }

    public void tryTerminateConsumer(oof<?> consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            consumer.onComplete();
        } else if (thTerminate != bz4.a) {
            consumer.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(wgb<?> consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            consumer.onComplete();
        } else if (thTerminate != bz4.a) {
            consumer.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(yv9<?> consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            consumer.onComplete();
        } else if (thTerminate != bz4.a) {
            consumer.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(l1f<?> consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null || thTerminate == bz4.a) {
            return;
        }
        consumer.onError(thTerminate);
    }

    public void tryTerminateConsumer(mh2 consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            consumer.onComplete();
        } else if (thTerminate != bz4.a) {
            consumer.onError(thTerminate);
        }
    }

    public void tryTerminateConsumer(jq4<?> consumer) {
        Throwable thTerminate = terminate();
        if (thTerminate == null) {
            consumer.onComplete();
        } else if (thTerminate != bz4.a) {
            consumer.onError(thTerminate);
        }
    }
}
