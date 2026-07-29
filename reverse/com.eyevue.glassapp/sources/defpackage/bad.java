package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public interface bad<E> {

    public static final class a {

        /* JADX INFO: renamed from: bad$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.channels.ReceiveChannel$DefaultImpls", f = "Channel.kt", i = {}, l = {380}, m = "receiveOrNull", n = {}, s = {})
        public static final class C0199a<E> extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public C0199a(uy2<? super C0199a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.receiveOrNull(null, this);
            }
        }

        public static /* synthetic */ void cancel$default(bad badVar, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            badVar.cancel(cancellationException);
        }

        @dza
        public static <E> ice<E> getOnReceiveOrNull(@dza bad<? extends E> badVar) {
            t08.checkNotNull(badVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel<E of kotlinx.coroutines.channels.ReceiveChannel>");
            return ((te1) badVar).getOnReceiveOrNull();
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in favor of onReceiveCatching extension", replaceWith = @bkd(expression = "onReceiveCatching", imports = {}))
        public static /* synthetic */ void getOnReceiveOrNull$annotations() {
        }

        @ty3
        public static /* synthetic */ void isClosedForReceive$annotations() {
        }

        @q55
        public static /* synthetic */ void isEmpty$annotations() {
        }

        @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
        @k1b
        public static <E> E poll(@dza bad<? extends E> badVar) throws Throwable {
            Object objMo878tryReceivePtdJZtk = badVar.mo878tryReceivePtdJZtk();
            if (ts1.m4521isSuccessimpl(objMo878tryReceivePtdJZtk)) {
                return (E) ts1.m4517getOrThrowimpl(objMo878tryReceivePtdJZtk);
            }
            Throwable thM4515exceptionOrNullimpl = ts1.m4515exceptionOrNullimpl(objMo878tryReceivePtdJZtk);
            if (thM4515exceptionOrNullimpl == null) {
                return null;
            }
            throw kdf.recoverStackTrace(thM4515exceptionOrNullimpl);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
        @zb9
        @k1b
        public static <E> Object receiveOrNull(@dza bad<? extends E> badVar, @dza uy2<? super E> uy2Var) {
            C0199a c0199a;
            Object objMo877receiveCatchingJP2dKIU;
            if (uy2Var instanceof C0199a) {
                c0199a = (C0199a) uy2Var;
                int i = c0199a.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0199a.b = i - Integer.MIN_VALUE;
                } else {
                    c0199a = new C0199a(uy2Var);
                }
            } else {
                c0199a = new C0199a(uy2Var);
            }
            Object obj = c0199a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0199a.b;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                c0199a.b = 1;
                objMo877receiveCatchingJP2dKIU = badVar.mo877receiveCatchingJP2dKIU(c0199a);
                if (objMo877receiveCatchingJP2dKIU == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                objMo877receiveCatchingJP2dKIU = ((ts1) obj).m4523unboximpl();
            }
            return ts1.m4516getOrNullimpl(objMo877receiveCatchingJP2dKIU);
        }

        public static /* synthetic */ boolean cancel$default(bad badVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return badVar.cancel(th);
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void cancel(@k1b CancellationException cancellationException);

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean cancel(Throwable th);

    @dza
    ice<E> getOnReceive();

    @dza
    ice<ts1<E>> getOnReceiveCatching();

    @dza
    ice<E> getOnReceiveOrNull();

    boolean isClosedForReceive();

    boolean isEmpty();

    @dza
    ls1<E> iterator();

    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
    @k1b
    E poll();

    @k1b
    Object receive(@dza uy2<? super E> uy2Var);

    @k1b
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU, reason: not valid java name */
    Object mo877receiveCatchingJP2dKIU(@dza uy2<? super ts1<? extends E>> uy2Var);

    @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
    @zb9
    @k1b
    Object receiveOrNull(@dza uy2<? super E> uy2Var);

    @dza
    /* JADX INFO: renamed from: tryReceive-PtdJZtk, reason: not valid java name */
    Object mo878tryReceivePtdJZtk();
}
