package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
@ehb
public interface dc1<E> extends pfe<E> {

    public static final class a {
        public static /* synthetic */ void cancel$default(dc1 dc1Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            dc1Var.cancel(cancellationException);
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean offer(@dza dc1<E> dc1Var, E e) {
            return pfe.a.offer(dc1Var, e);
        }

        public static /* synthetic */ boolean cancel$default(dc1 dc1Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return dc1Var.cancel(th);
        }
    }

    void cancel(@k1b CancellationException cancellationException);

    @qz3(level = uz3.HIDDEN, message = "Binary compatibility only")
    /* synthetic */ boolean cancel(Throwable th);

    @dza
    bad<E> openSubscription();
}
