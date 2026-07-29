package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ue1 {
    public static final int B = 0;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 3;
    public static final int F = 60;
    public static final long G = 1152921504606846975L;
    public static final long H = 4611686018427387904L;
    public static final long I = 4611686018427387903L;
    public static final long d = 0;
    public static final long e = Long.MAX_VALUE;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 3;
    public static final int v = 4;
    public static final int w = 5;

    @dza
    public static final us1<Object> a = new us1<>(-1, null, null, 0);

    @cb8
    public static final int b = cvf.systemProp$default("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, (Object) null);
    public static final int c = cvf.systemProp$default("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12, (Object) null);

    @dza
    @cb8
    public static final usf f = new usf("BUFFERED");

    @dza
    public static final usf g = new usf("SHOULD_BUFFER");

    @dza
    public static final usf h = new usf("S_RESUMING_BY_RCV");

    @dza
    public static final usf i = new usf("RESUMING_BY_EB");

    @dza
    public static final usf j = new usf("POISONED");

    @dza
    public static final usf k = new usf("DONE_RCV");

    @dza
    public static final usf l = new usf("INTERRUPTED_SEND");

    @dza
    public static final usf m = new usf("INTERRUPTED_RCV");

    @dza
    public static final usf n = new usf("CHANNEL_CLOSED");

    @dza
    public static final usf o = new usf("SUSPEND");

    @dza
    public static final usf p = new usf("SUSPEND_NO_WAITER");

    @dza
    public static final usf q = new usf("FAILED");

    @dza
    public static final usf x = new usf("NO_RECEIVE_RESULT");

    @dza
    public static final usf y = new usf("CLOSE_HANDLER_CLOSED");

    @dza
    public static final usf z = new usf("CLOSE_HANDLER_INVOKED");

    @dza
    public static final usf A = new usf("NO_CLOSE_CAUSE");

    /* JADX INFO: Add missing generic type declarations: [E] */
    public /* synthetic */ class a<E> extends eo6 implements wm6<Long, us1<E>, us1<E>> {
        public static final a a = new a();

        public a() {
            super(2, ue1.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final us1<E> invoke(long j, us1<E> us1Var) {
            return ue1.createSegment(j, us1Var);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Long l, Object obj) {
            return invoke(l.longValue(), (us1) obj);
        }
    }

    public static /* synthetic */ boolean a(ko1 ko1Var, Object obj, an6 an6Var, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            an6Var = null;
        }
        return tryResume0(ko1Var, obj, an6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long constructEBCompletedAndPauseFlag(long j2, boolean z2) {
        return (z2 ? 4611686018427387904L : 0L) + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long constructSendersAndCloseStatus(long j2, int i2) {
        return (((long) i2) << 60) + j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> us1<E> createSegment(long j2, us1<E> us1Var) {
        return new us1<>(j2, us1Var, us1Var.getChannel(), 0);
    }

    @dza
    public static final <E> bc8<us1<E>> createSegmentFunction() {
        return a.a;
    }

    @dza
    public static final usf getCHANNEL_CLOSED() {
        return n;
    }

    private static final long getEbCompletedCounter(long j2) {
        return j2 & 4611686018427387903L;
    }

    private static final boolean getEbPauseExpandBuffers(long j2) {
        return (j2 & 4611686018427387904L) != 0;
    }

    private static final int getSendersCloseStatus(long j2) {
        return (int) (j2 >> 60);
    }

    private static final long getSendersCounter(long j2) {
        return j2 & G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long initialBufferEnd(int i2) {
        if (i2 == 0) {
            return 0L;
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean tryResume0(ko1<? super T> ko1Var, T t2, an6<? super Throwable, ? super T, ? super y03, u1h> an6Var) {
        Object objTryResume = ko1Var.tryResume(t2, null, an6Var);
        if (objTryResume == null) {
            return false;
        }
        ko1Var.completeResume(objTryResume);
        return true;
    }
}
