package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nConflatedBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,90:1\n562#2,2:91\n529#2,2:93\n529#2,2:95\n562#2,2:97\n*S KotlinDebug\n*F\n+ 1 ConflatedBufferedChannel.kt\nkotlinx/coroutines/channels/ConflatedBufferedChannel\n*L\n33#1:91,2\n45#1:93,2\n77#1:95,2\n80#1:97,2\n*E\n"})
public class wq2<E> extends te1<E> {
    public final int N;

    @dza
    public final pe1 Q;

    public /* synthetic */ wq2(int i, pe1 pe1Var, gm6 gm6Var, int i2, oo3 oo3Var) {
        this(i, pe1Var, (i2 & 4) != 0 ? null : gm6Var);
    }

    /* JADX INFO: renamed from: trySendDropLatest-Mj0NB7M, reason: not valid java name */
    private final Object m5125trySendDropLatestMj0NB7M(E e, boolean z) {
        gm6<E, u1h> gm6Var;
        o0h o0hVarCallUndeliveredElementCatchingException$default;
        Object objMo1088trySendJP2dKIU = super.mo1088trySendJP2dKIU(e);
        if (ts1.m4521isSuccessimpl(objMo1088trySendJP2dKIU) || ts1.m4519isClosedimpl(objMo1088trySendJP2dKIU)) {
            return objMo1088trySendJP2dKIU;
        }
        if (!z || (gm6Var = this.b) == null || (o0hVarCallUndeliveredElementCatchingException$default = bob.callUndeliveredElementCatchingException$default(gm6Var, e, null, 2, null)) == null) {
            return ts1.b.m4526successJP2dKIU(u1h.a);
        }
        throw o0hVarCallUndeliveredElementCatchingException$default;
    }

    /* JADX INFO: renamed from: trySendImpl-Mj0NB7M, reason: not valid java name */
    private final Object m5126trySendImplMj0NB7M(E e, boolean z) {
        return this.Q == pe1.DROP_LATEST ? m5125trySendDropLatestMj0NB7M(e, z) : t(e);
    }

    public static /* synthetic */ <E> Object u(wq2<E> wq2Var, E e, uy2<? super u1h> uy2Var) throws Throwable {
        o0h o0hVarCallUndeliveredElementCatchingException$default;
        Object objM5126trySendImplMj0NB7M = wq2Var.m5126trySendImplMj0NB7M(e, true);
        if (!(objM5126trySendImplMj0NB7M instanceof ts1.a)) {
            return u1h.a;
        }
        ts1.m4515exceptionOrNullimpl(objM5126trySendImplMj0NB7M);
        gm6<E, u1h> gm6Var = wq2Var.b;
        if (gm6Var == null || (o0hVarCallUndeliveredElementCatchingException$default = bob.callUndeliveredElementCatchingException$default(gm6Var, e, null, 2, null)) == null) {
            throw wq2Var.g();
        }
        rz4.addSuppressed(o0hVarCallUndeliveredElementCatchingException$default, wq2Var.g());
        throw o0hVarCallUndeliveredElementCatchingException$default;
    }

    public static /* synthetic */ <E> Object v(wq2<E> wq2Var, E e, uy2<? super Boolean> uy2Var) {
        Object objM5126trySendImplMj0NB7M = wq2Var.m5126trySendImplMj0NB7M(e, true);
        if (objM5126trySendImplMj0NB7M instanceof ts1.c) {
            return fb1.boxBoolean(false);
        }
        return fb1.boxBoolean(true);
    }

    @Override // defpackage.te1
    public boolean i() {
        return this.Q == pe1.DROP_OLDEST;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.te1
    public void p(@dza oce<?> oceVar, @k1b Object obj) {
        Object objMo1088trySendJP2dKIU = mo1088trySendJP2dKIU(obj);
        if (!(objMo1088trySendJP2dKIU instanceof ts1.c)) {
            oceVar.selectInRegistrationPhase(u1h.a);
        } else {
            if (!(objMo1088trySendJP2dKIU instanceof ts1.a)) {
                throw new IllegalStateException("unreachable");
            }
            ts1.m4515exceptionOrNullimpl(objMo1088trySendJP2dKIU);
            oceVar.selectInRegistrationPhase(ue1.getCHANNEL_CLOSED());
        }
    }

    @Override // defpackage.te1, defpackage.pfe
    @k1b
    public Object send(E e, @dza uy2<? super u1h> uy2Var) {
        return u(this, e, uy2Var);
    }

    @Override // defpackage.te1
    @k1b
    public Object sendBroadcast$kotlinx_coroutines_core(E e, @dza uy2<? super Boolean> uy2Var) {
        return v(this, e, uy2Var);
    }

    @Override // defpackage.te1
    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return false;
    }

    @Override // defpackage.te1, defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e) {
        return m5126trySendImplMj0NB7M(e, false);
    }

    public wq2(int i, @dza pe1 pe1Var, @k1b gm6<? super E, u1h> gm6Var) {
        super(i, gm6Var);
        this.N = i;
        this.Q = pe1Var;
        if (pe1Var == pe1.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + sdd.getOrCreateKotlinClass(te1.class).getSimpleName() + " instead").toString());
        }
        if (i >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i + " was specified").toString());
    }
}
