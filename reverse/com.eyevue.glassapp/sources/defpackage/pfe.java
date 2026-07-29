package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface pfe<E> {

    public static final class a {
        public static /* synthetic */ boolean close$default(pfe pfeVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return pfeVar.close(th);
        }

        @ty3
        public static /* synthetic */ void isClosedForSend$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean offer(@dza pfe<? super E> pfeVar, E e) throws Throwable {
            Object objMo1088trySendJP2dKIU = pfeVar.mo1088trySendJP2dKIU(e);
            if (ts1.m4521isSuccessimpl(objMo1088trySendJP2dKIU)) {
                return true;
            }
            Throwable thM4515exceptionOrNullimpl = ts1.m4515exceptionOrNullimpl(objMo1088trySendJP2dKIU);
            if (thM4515exceptionOrNullimpl == null) {
                return false;
            }
            throw kdf.recoverStackTrace(thM4515exceptionOrNullimpl);
        }
    }

    boolean close(@k1b Throwable th);

    @dza
    kce<E, pfe<E>> getOnSend();

    void invokeOnClose(@dza gm6<? super Throwable, u1h> gm6Var);

    boolean isClosedForSend();

    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    boolean offer(E e);

    @k1b
    Object send(E e, @dza uy2<? super u1h> uy2Var);

    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    Object mo1088trySendJP2dKIU(E e);
}
