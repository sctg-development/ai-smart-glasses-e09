package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3116:1\n270#1,6:3119\n277#1,68:3126\n394#1,18:3217\n241#1:3235\n266#1,10:3236\n277#1,48:3247\n415#1:3295\n331#1,14:3296\n419#1,3:3311\n241#1:3324\n266#1,10:3325\n277#1,68:3336\n241#1:3414\n266#1,10:3415\n277#1,68:3426\n241#1:3498\n266#1,10:3499\n277#1,68:3510\n241#1:3579\n266#1,10:3580\n277#1,68:3591\n906#1,52:3661\n984#1,8:3717\n878#1:3725\n902#1,33:3726\n994#1:3759\n936#1,14:3760\n955#1,3:3775\n999#1,6:3778\n906#1,52:3792\n984#1,8:3848\n878#1:3856\n902#1,33:3857\n994#1:3890\n936#1,14:3891\n955#1,3:3906\n999#1,6:3909\n878#1:3924\n902#1,48:3925\n955#1,3:3974\n878#1:3977\n902#1,48:3978\n955#1,3:4027\n241#1:4039\n266#1,10:4040\n277#1,68:4051\n878#1:4120\n902#1,48:4121\n955#1,3:4170\n1#2:3117\n3099#3:3118\n3099#3:3125\n3099#3:3246\n3099#3:3335\n3099#3:3425\n3099#3:3497\n3099#3:3509\n3099#3:3590\n3099#3:3660\n3099#3:3923\n3099#3:4030\n3099#3:4031\n3113#3:4032\n3113#3:4033\n3112#3:4034\n3112#3:4035\n3112#3:4036\n3113#3:4037\n3112#3:4038\n3099#3:4050\n3100#3:4173\n3099#3:4174\n3099#3:4175\n3099#3:4176\n3100#3:4177\n3099#3:4178\n3100#3:4201\n3099#3:4202\n3099#3:4203\n3100#3:4204\n3099#3:4254\n3100#3:4255\n3100#3:4256\n3100#3:4274\n3100#3:4275\n351#4,9:3194\n360#4,2:3211\n369#4,4:3213\n373#4,8:3314\n351#4,9:3405\n360#4,2:3495\n369#4,4:3713\n373#4,8:3784\n369#4,4:3844\n373#4,8:3915\n206#5:3203\n207#5:3206\n206#5:3207\n207#5:3210\n57#6,2:3204\n57#6,2:3208\n57#6,2:3322\n266#7:3310\n266#7:3404\n266#7:3494\n266#7:3578\n266#7:3659\n266#7:4119\n902#8:3774\n902#8:3905\n902#8:3973\n902#8:4026\n902#8:4169\n33#9,11:4179\n33#9,11:4190\n68#10,3:4205\n42#10,8:4208\n68#10,3:4216\n42#10,8:4219\n42#10,8:4227\n68#10,3:4235\n42#10,8:4238\n42#10,8:4246\n774#11:4257\n865#11,2:4258\n2318#11,14:4260\n774#11:4276\n865#11,2:4277\n2318#11,14:4279\n774#11:4293\n865#11,2:4294\n2318#11,14:4296\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n110#1:3119,6\n110#1:3126,68\n151#1:3217,18\n151#1:3235\n151#1:3236,10\n151#1:3247,48\n151#1:3295\n151#1:3296,14\n151#1:3311,3\n191#1:3324\n191#1:3325,10\n191#1:3336,68\n222#1:3414\n222#1:3415,10\n222#1:3426,68\n353#1:3498\n353#1:3499,10\n353#1:3510,68\n411#1:3579\n411#1:3580,10\n411#1:3591,68\n687#1:3661,52\n716#1:3717,8\n716#1:3725\n716#1:3726,33\n716#1:3759\n716#1:3760,14\n716#1:3775,3\n716#1:3778,6\n752#1:3792,52\n768#1:3848,8\n768#1:3856\n768#1:3857,33\n768#1:3890\n768#1:3891,14\n768#1:3906,3\n768#1:3909,6\n801#1:3924\n801#1:3925,48\n801#1:3974,3\n991#1:3977\n991#1:3978,48\n991#1:4027,3\n1484#1:4039\n1484#1:4040,10\n1484#1:4051,68\n1532#1:4120\n1532#1:4121,48\n1532#1:4170,3\n67#1:3118\n110#1:3125\n151#1:3246\n191#1:3335\n222#1:3425\n275#1:3497\n353#1:3509\n411#1:3590\n626#1:3660\n791#1:3923\n1027#1:4030\n1076#1:4031\n1394#1:4032\n1396#1:4033\n1426#1:4034\n1436#1:4035\n1445#1:4036\n1446#1:4037\n1453#1:4038\n1484#1:4050\n1898#1:4173\n1900#1:4174\n1902#1:4175\n1915#1:4176\n1926#1:4177\n1927#1:4178\n2229#1:4201\n2242#1:4202\n2252#1:4203\n2255#1:4204\n2572#1:4254\n2574#1:4255\n2599#1:4256\n2661#1:4274\n2662#1:4275\n131#1:3194,9\n131#1:3211,2\n150#1:3213,4\n150#1:3314,8\n218#1:3405,9\n218#1:3495,2\n715#1:3713,4\n715#1:3784,8\n766#1:3844,4\n766#1:3915,8\n135#1:3203\n135#1:3206\n138#1:3207\n138#1:3210\n135#1:3204,2\n138#1:3208,2\n180#1:3322,2\n151#1:3310\n191#1:3404\n222#1:3494\n353#1:3578\n411#1:3659\n1484#1:4119\n716#1:3774\n768#1:3905\n801#1:3973\n991#1:4026\n1532#1:4169\n2131#1:4179,11\n2186#1:4190,11\n2394#1:4205,3\n2394#1:4208,8\n2449#1:4216,3\n2449#1:4219,8\n2468#1:4227,8\n2498#1:4235,3\n2498#1:4238,8\n2559#1:4246,8\n2608#1:4257\n2608#1:4258,2\n2609#1:4260,14\n2673#1:4276\n2673#1:4277,2\n2674#1:4279,14\n2714#1:4293\n2714#1:4294,2\n2715#1:4296,14\n*E\n"})
public class te1<E> implements zr1<E> {
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;

    @cb8
    @k1b
    public final gm6<E, u1h> b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    @k1b
    public final an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(te1.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(te1.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(te1.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater m = AtomicLongFieldUpdater.newUpdater(te1.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(te1.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater F = AtomicReferenceFieldUpdater.newUpdater(te1.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater H = AtomicReferenceFieldUpdater.newUpdater(te1.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater L = AtomicReferenceFieldUpdater.newUpdater(te1.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater M = AtomicReferenceFieldUpdater.newUpdater(te1.class, Object.class, "closeHandler$volatile");

    @p9f({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n906#2,52:3117\n984#2,8:3173\n878#2:3181\n902#2,33:3182\n994#2:3215\n936#2,14:3216\n955#2,3:3231\n999#2,6:3234\n369#3,4:3169\n373#3,8:3240\n902#4:3230\n57#5,2:3248\n57#5,2:3251\n1#6:3250\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1619#1:3117,52\n1657#1:3173,8\n1657#1:3181\n1657#1:3182,33\n1657#1:3215\n1657#1:3216,14\n1657#1:3231,3\n1657#1:3234,6\n1655#1:3169,4\n1655#1:3240,8\n1657#1:3230\n1693#1:3248,2\n1741#1:3251,2\n*E\n"})
    public final class a implements ls1<E>, boh {

        @k1b
        public Object a = ue1.x;

        @k1b
        public mo1<? super Boolean> b;

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object hasNextOnNoWaiterSuspend(us1<E> us1Var, int i, long j, uy2<? super Boolean> uy2Var) {
            Boolean boolBoxBoolean;
            te1<E> te1Var = te1.this;
            mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
            try {
                this.b = orCreateCancellableContinuation;
                Object objUpdateCellReceive = te1Var.updateCellReceive(us1Var, i, j, this);
                if (objUpdateCellReceive != ue1.o) {
                    an6 an6VarBindCancellationFun = null;
                    if (objUpdateCellReceive == ue1.q) {
                        if (j < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                            us1Var.cleanPrev();
                        }
                        us1 us1Var2 = (us1) te1.getReceiveSegment$volatile$FU().get(te1Var);
                        while (true) {
                            if (te1Var.isClosedForReceive()) {
                                onClosedHasNextNoWaiterSuspend();
                                break;
                            }
                            long andIncrement = te1.getReceivers$volatile$FU().getAndIncrement(te1Var);
                            int i2 = ue1.b;
                            long j2 = andIncrement / ((long) i2);
                            int i3 = (int) (andIncrement % ((long) i2));
                            if (us1Var2.c != j2) {
                                us1 us1VarFindSegmentReceive = te1Var.findSegmentReceive(j2, us1Var2);
                                if (us1VarFindSegmentReceive != null) {
                                    us1Var2 = us1VarFindSegmentReceive;
                                }
                            }
                            Object objUpdateCellReceive2 = te1Var.updateCellReceive(us1Var2, i3, andIncrement, this);
                            if (objUpdateCellReceive2 == ue1.o) {
                                te1Var.prepareReceiverForSuspension(this, us1Var2, i3);
                                break;
                            }
                            if (objUpdateCellReceive2 == ue1.q) {
                                if (andIncrement < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                                    us1Var2.cleanPrev();
                                }
                            } else {
                                if (objUpdateCellReceive2 == ue1.p) {
                                    throw new IllegalStateException("unexpected");
                                }
                                us1Var2.cleanPrev();
                                this.a = objUpdateCellReceive2;
                                this.b = null;
                                boolBoxBoolean = fb1.boxBoolean(true);
                                gm6<E, u1h> gm6Var = te1Var.b;
                                if (gm6Var != null) {
                                    an6VarBindCancellationFun = te1Var.bindCancellationFun(gm6Var, objUpdateCellReceive2);
                                }
                            }
                        }
                    } else {
                        us1Var.cleanPrev();
                        this.a = objUpdateCellReceive;
                        this.b = null;
                        boolBoxBoolean = fb1.boxBoolean(true);
                        gm6<E, u1h> gm6Var2 = te1Var.b;
                        if (gm6Var2 != null) {
                            an6VarBindCancellationFun = te1Var.bindCancellationFun(gm6Var2, objUpdateCellReceive);
                        }
                    }
                    orCreateCancellableContinuation.resume(boolBoxBoolean, (an6<? super Throwable, ? super Boolean, ? super y03, u1h>) an6VarBindCancellationFun);
                    break;
                }
                te1Var.prepareReceiverForSuspension(this, us1Var, i);
                Object result = orCreateCancellableContinuation.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(uy2Var);
                }
                return result;
            } catch (Throwable th) {
                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th;
            }
        }

        private final boolean onClosedHasNext() throws Throwable {
            this.a = ue1.getCHANNEL_CLOSED();
            Throwable thF = te1.this.f();
            if (thF == null) {
                return false;
            }
            throw kdf.recoverStackTrace(thF);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onClosedHasNextNoWaiterSuspend() {
            mo1<? super Boolean> mo1Var = this.b;
            t08.checkNotNull(mo1Var);
            this.b = null;
            this.a = ue1.getCHANNEL_CLOSED();
            Throwable thF = te1.this.f();
            if (thF == null) {
                lpd.a aVar = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(Boolean.FALSE));
            } else {
                lpd.a aVar2 = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(thF)));
            }
        }

        @Override // defpackage.ls1
        @k1b
        public Object hasNext(@dza uy2<? super Boolean> uy2Var) throws Throwable {
            boolean zOnClosedHasNext = true;
            if (this.a == ue1.x || this.a == ue1.getCHANNEL_CLOSED()) {
                te1<E> te1Var = te1.this;
                us1<E> us1Var = (us1) te1.getReceiveSegment$volatile$FU().get(te1Var);
                while (!te1Var.isClosedForReceive()) {
                    long andIncrement = te1.getReceivers$volatile$FU().getAndIncrement(te1Var);
                    int i = ue1.b;
                    long j = andIncrement / ((long) i);
                    int i2 = (int) (andIncrement % ((long) i));
                    if (us1Var.c != j) {
                        us1<E> us1VarFindSegmentReceive = te1Var.findSegmentReceive(j, us1Var);
                        if (us1VarFindSegmentReceive == null) {
                            continue;
                        } else {
                            us1Var = us1VarFindSegmentReceive;
                        }
                    }
                    Object objUpdateCellReceive = te1Var.updateCellReceive(us1Var, i2, andIncrement, null);
                    if (objUpdateCellReceive == ue1.o) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objUpdateCellReceive == ue1.q) {
                        if (andIncrement < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                            us1Var.cleanPrev();
                        }
                    } else {
                        if (objUpdateCellReceive == ue1.p) {
                            return hasNextOnNoWaiterSuspend(us1Var, i2, andIncrement, uy2Var);
                        }
                        us1Var.cleanPrev();
                        this.a = objUpdateCellReceive;
                    }
                }
                zOnClosedHasNext = onClosedHasNext();
            }
            return fb1.boxBoolean(zOnClosedHasNext);
        }

        @Override // defpackage.boh
        public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
            mo1<? super Boolean> mo1Var = this.b;
            if (mo1Var != null) {
                mo1Var.invokeOnCancellation(sbeVar, i);
            }
        }

        @Override // defpackage.ls1
        @fb8(name = v85.b)
        @qz3(level = uz3.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        public /* synthetic */ Object next(uy2 uy2Var) {
            return ls1.a.next(this, uy2Var);
        }

        public final boolean tryResumeHasNext(E e) {
            mo1<? super Boolean> mo1Var = this.b;
            t08.checkNotNull(mo1Var);
            this.b = null;
            this.a = e;
            Boolean bool = Boolean.TRUE;
            te1<E> te1Var = te1.this;
            gm6<E, u1h> gm6Var = te1Var.b;
            return ue1.tryResume0(mo1Var, bool, gm6Var != null ? te1Var.bindCancellationFun(gm6Var, e) : null);
        }

        public final void tryResumeHasNextOnClosedChannel() {
            mo1<? super Boolean> mo1Var = this.b;
            t08.checkNotNull(mo1Var);
            this.b = null;
            this.a = ue1.getCHANNEL_CLOSED();
            Throwable thF = te1.this.f();
            if (thF == null) {
                lpd.a aVar = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(Boolean.FALSE));
            } else {
                lpd.a aVar2 = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(thF)));
            }
        }

        @Override // defpackage.ls1
        public E next() throws Throwable {
            E e = (E) this.a;
            if (e == ue1.x) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.a = ue1.x;
            if (e != ue1.getCHANNEL_CLOSED()) {
                return e;
            }
            throw kdf.recoverStackTrace(te1.this.getReceiveException());
        }
    }

    public static final class b implements boh {
        public final /* synthetic */ mo1<Boolean> a;

        @dza
        public final ko1<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@dza ko1<? super Boolean> ko1Var) {
            t08.checkNotNull(ko1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.a = (mo1) ko1Var;
            this.b = ko1Var;
        }

        @dza
        public final ko1<Boolean> getCont() {
            return this.b;
        }

        @Override // defpackage.boh
        public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
            this.a.invokeOnCancellation(sbeVar, i);
        }
    }

    public /* synthetic */ class c extends eo6 implements an6<Throwable, E, y03, u1h> {
        public c(Object obj) {
            super(3, obj, te1.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th, Object obj, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
            invoke2(th, obj, y03Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th, E e, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
            ((te1) this.receiver).onCancellationImplDoNotCall(th, e, y03Var);
        }
    }

    public /* synthetic */ class d extends eo6 implements an6<Throwable, ts1<? extends E>, y03, u1h> {
        public d(Object obj) {
            super(3, obj, te1.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th, Object obj, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
            m4494invoke5_sEAP8(th, ((ts1) obj).m4523unboximpl(), y03Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-5_sEAP8, reason: not valid java name */
        public final void m4494invoke5_sEAP8(Throwable th, Object obj, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
            ((te1) this.receiver).m4492onCancellationChannelResultImplDoNotCall5_sEAP8(th, obj, y03Var);
        }
    }

    public /* synthetic */ class e extends eo6 implements an6<te1<?>, oce<?>, Object, u1h> {
        public static final e a = new e();

        public e() {
            super(3, te1.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(te1<?> te1Var, oce<?> oceVar, Object obj) {
            invoke2(te1Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(te1<?> te1Var, oce<?> oceVar, Object obj) {
            te1Var.registerSelectForReceive(oceVar, obj);
        }
    }

    public /* synthetic */ class f extends eo6 implements an6<te1<?>, Object, Object, Object> {
        public static final f a = new f();

        public f() {
            super(3, te1.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(te1<?> te1Var, Object obj, Object obj2) {
            return te1Var.processResultSelectReceive(obj, obj2);
        }
    }

    public /* synthetic */ class g extends eo6 implements an6<te1<?>, oce<?>, Object, u1h> {
        public static final g a = new g();

        public g() {
            super(3, te1.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(te1<?> te1Var, oce<?> oceVar, Object obj) {
            invoke2(te1Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(te1<?> te1Var, oce<?> oceVar, Object obj) {
            te1Var.registerSelectForReceive(oceVar, obj);
        }
    }

    public /* synthetic */ class h extends eo6 implements an6<te1<?>, Object, Object, Object> {
        public static final h a = new h();

        public h() {
            super(3, te1.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(te1<?> te1Var, Object obj, Object obj2) {
            return te1Var.processResultSelectReceiveCatching(obj, obj2);
        }
    }

    public /* synthetic */ class i extends eo6 implements an6<te1<?>, oce<?>, Object, u1h> {
        public static final i a = new i();

        public i() {
            super(3, te1.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(te1<?> te1Var, oce<?> oceVar, Object obj) {
            invoke2(te1Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(te1<?> te1Var, oce<?> oceVar, Object obj) {
            te1Var.registerSelectForReceive(oceVar, obj);
        }
    }

    public /* synthetic */ class j extends eo6 implements an6<te1<?>, Object, Object, Object> {
        public static final j a = new j();

        public j() {
            super(3, te1.class, "processResultSelectReceiveOrNull", "processResultSelectReceiveOrNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(te1<?> te1Var, Object obj, Object obj2) {
            return te1Var.processResultSelectReceiveOrNull(obj, obj2);
        }
    }

    public /* synthetic */ class k extends eo6 implements an6<te1<?>, oce<?>, Object, u1h> {
        public static final k a = new k();

        public k() {
            super(3, te1.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(te1<?> te1Var, oce<?> oceVar, Object obj) throws IllegalAccessException, InvocationTargetException {
            invoke2(te1Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(te1<?> te1Var, oce<?> oceVar, Object obj) throws IllegalAccessException, InvocationTargetException {
            te1Var.p(oceVar, obj);
        }
    }

    public /* synthetic */ class l extends eo6 implements an6<te1<?>, Object, Object, Object> {
        public static final l a = new l();

        public l() {
            super(3, te1.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(te1<?> te1Var, Object obj, Object obj2) {
            return te1Var.processResultSelectSend(obj, obj2);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {}, l = {759}, m = "receiveCatching-JP2dKIU$suspendImpl", n = {}, s = {})
    public static final class m<E> extends xy2 {
        public /* synthetic */ Object a;
        public final /* synthetic */ te1<E> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(te1<E> te1Var, uy2<? super m> uy2Var) {
            super(uy2Var);
            this.b = te1Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            Object objN = te1.n(this.b, this);
            return objN == w08.getCOROUTINE_SUSPENDED() ? objN : ts1.m4511boximpl(objN);
        }
    }

    @si3(c = "kotlinx.coroutines.channels.BufferedChannel", f = "BufferedChannel.kt", i = {0, 0, 0, 0}, l = {3117}, m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", n = {"this", "segment", "index", "r"}, s = {"L$0", "L$1", "I$0", "J$0"})
    public static final class n extends xy2 {
        public Object a;
        public Object b;
        public int c;
        public long d;
        public /* synthetic */ Object e;
        public final /* synthetic */ te1<E> f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(te1<E> te1Var, uy2<? super n> uy2Var) {
            super(uy2Var);
            this.f = te1Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            Object objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk = this.f.m4493receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
            return objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk == w08.getCOROUTINE_SUSPENDED() ? objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk : ts1.m4511boximpl(objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk);
        }
    }

    public static final class o implements an6 {
        public static final o a = new o();

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((us1) obj, ((Number) obj2).intValue(), ((Number) obj3).longValue());
        }

        public final Void invoke(us1<E> us1Var, int i, long j) {
            throw new IllegalStateException("unexpected");
        }
    }

    public static final class p implements en6 {
        public static final p a = new p();

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((us1<Object>) obj, ((Number) obj2).intValue(), obj3, ((Number) obj4).longValue());
        }

        public final Void invoke(us1<E> us1Var, int i, E e, long j) {
            throw new IllegalStateException("unexpected");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public te1(int i2, @k1b gm6<? super E, u1h> gm6Var) {
        this.a = i2;
        this.b = gm6Var;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = ue1.initialBufferEnd(i2);
        this.completedExpandBuffersAndPauseFlag$volatile = getBufferEndCounter();
        us1 us1Var = new us1(0L, null, this, 3);
        this.sendSegment$volatile = us1Var;
        this.receiveSegment$volatile = us1Var;
        if (isRendezvousOrUnlimited()) {
            us1Var = ue1.a;
            t08.checkNotNull(us1Var, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = us1Var;
        this.c = gm6Var != 0 ? new an6() { // from class: re1
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return te1.onUndeliveredElementReceiveCancellationConstructor$lambda$57$lambda$56(this.a, (oce) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = ue1.A;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final an6<Throwable, Object, y03, u1h> bindCancellationFun(final gm6<? super E, u1h> gm6Var, final E e2) {
        return new an6() { // from class: se1
            @Override // defpackage.an6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return te1.bindCancellationFun$lambda$89(gm6Var, e2, (Throwable) obj, obj2, (y03) obj3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h bindCancellationFun$lambda$89(gm6 gm6Var, Object obj, Throwable th, Object obj2, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        bob.callUndeliveredElement(gm6Var, obj, y03Var);
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bc8<u1h> bindCancellationFunResult(gm6<? super E, u1h> gm6Var) {
        return new d(this);
    }

    private final boolean bufferOrRendezvousSend(long j2) {
        return j2 < getBufferEndCounter() || j2 < getReceiversCounter$kotlinx_coroutines_core() + ((long) this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void cancelSuspendedReceiveRequests(us1<E> us1Var, long j2) {
        Object objM4914constructorimpl$default = vp7.m4914constructorimpl$default(null, 1, null);
        loop0: while (us1Var != null) {
            for (int i2 = ue1.b - 1; -1 < i2; i2--) {
                if ((us1Var.c * ((long) ue1.b)) + ((long) i2) < j2) {
                    break loop0;
                }
                while (true) {
                    Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != ue1.g) {
                        if (!(state$kotlinx_coroutines_core instanceof coh)) {
                            if (!(state$kotlinx_coroutines_core instanceof boh)) {
                                break;
                            }
                            if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                                objM4914constructorimpl$default = vp7.m4919plusFjFbRPM(objM4914constructorimpl$default, state$kotlinx_coroutines_core);
                                us1Var.onCancelledRequest(i2, true);
                                break;
                            }
                        } else {
                            if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                                objM4914constructorimpl$default = vp7.m4919plusFjFbRPM(objM4914constructorimpl$default, ((coh) state$kotlinx_coroutines_core).a);
                                us1Var.onCancelledRequest(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                            us1Var.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
            us1Var = (us1) us1Var.getPrev();
        }
        if (objM4914constructorimpl$default != null) {
            if (!(objM4914constructorimpl$default instanceof ArrayList)) {
                resumeReceiverOnClosedChannel((boh) objM4914constructorimpl$default);
                return;
            }
            t08.checkNotNull(objM4914constructorimpl$default, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM4914constructorimpl$default;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                resumeReceiverOnClosedChannel((boh) arrayList.get(size));
            }
        }
    }

    private final us1<E> closeLinkedList() {
        Object obj = H.get(this);
        us1 us1Var = (us1) C.get(this);
        if (us1Var.c > ((us1) obj).c) {
            obj = us1Var;
        }
        us1 us1Var2 = (us1) F.get(this);
        if (us1Var2.c > ((us1) obj).c) {
            obj = us1Var2;
        }
        return (us1) qp2.close((rp2) obj);
    }

    private final void completeCancel(long j2) throws IllegalAccessException, InvocationTargetException {
        removeUnprocessedElements(completeClose(j2));
    }

    private final us1<E> completeClose(long j2) {
        us1<E> us1VarCloseLinkedList = closeLinkedList();
        if (i()) {
            long jMarkAllEmptyCellsAsClosed = markAllEmptyCellsAsClosed(us1VarCloseLinkedList);
            if (jMarkAllEmptyCellsAsClosed != -1) {
                e(jMarkAllEmptyCellsAsClosed);
            }
        }
        cancelSuspendedReceiveRequests(us1VarCloseLinkedList, j2);
        return us1VarCloseLinkedList;
    }

    private final void completeCloseOrCancel() {
        isClosedForSend();
    }

    private final void expandBuffer() {
        if (isRendezvousOrUnlimited()) {
            return;
        }
        us1<E> us1Var = (us1) H.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            int i2 = ue1.b;
            long j2 = andIncrement / ((long) i2);
            if (getSendersCounter$kotlinx_coroutines_core() <= andIncrement) {
                if (us1Var.c < j2 && us1Var.getNext() != 0) {
                    moveSegmentBufferEndToSpecifiedOrLast(j2, us1Var);
                }
                h(this, 0L, 1, null);
                return;
            }
            if (us1Var.c != j2) {
                us1<E> us1VarFindSegmentBufferEnd = findSegmentBufferEnd(j2, us1Var, andIncrement);
                if (us1VarFindSegmentBufferEnd == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentBufferEnd;
                }
            }
            if (updateCellExpandBuffer(us1Var, (int) (andIncrement % ((long) i2)), andIncrement)) {
                h(this, 0L, 1, null);
                return;
            }
            h(this, 0L, 1, null);
        }
    }

    private final us1<E> findSegmentBufferEnd(long j2, us1<E> us1Var, long j3) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = H;
        wm6 wm6Var = (wm6) ue1.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = qp2.findSegmentInternal(us1Var, j2, wm6Var);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (ace.m113isClosedimpl(objFindSegmentInternal)) {
            completeCloseOrCancel();
            moveSegmentBufferEndToSpecifiedOrLast(j2, us1Var);
            h(this, 0L, 1, null);
            return null;
        }
        us1<E> us1Var2 = (us1) ace.m111getSegmentimpl(objFindSegmentInternal);
        if (us1Var2.c <= j2) {
            return us1Var2;
        }
        long j4 = us1Var2.c;
        int i2 = ue1.b;
        if (f.compareAndSet(this, j3 + 1, j4 * ((long) i2))) {
            incCompletedExpandBufferAttempts((us1Var2.c * ((long) i2)) - j3);
            return null;
        }
        h(this, 0L, 1, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final us1<E> findSegmentReceive(long j2, us1<E> us1Var) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = F;
        wm6 wm6Var = (wm6) ue1.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = qp2.findSegmentInternal(us1Var, j2, wm6Var);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (ace.m113isClosedimpl(objFindSegmentInternal)) {
            completeCloseOrCancel();
            if (us1Var.c * ((long) ue1.b) >= getSendersCounter$kotlinx_coroutines_core()) {
                return null;
            }
            us1Var.cleanPrev();
            return null;
        }
        us1<E> us1Var2 = (us1) ace.m111getSegmentimpl(objFindSegmentInternal);
        if (!isRendezvousOrUnlimited() && j2 <= getBufferEndCounter() / ((long) ue1.b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = H;
            while (true) {
                sbe sbeVar2 = (sbe) atomicReferenceFieldUpdater2.get(this);
                if (sbeVar2.c >= us1Var2.c || !us1Var2.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                if (j4.a(atomicReferenceFieldUpdater2, this, sbeVar2, us1Var2)) {
                    if (!sbeVar2.decPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    sbeVar2.remove();
                    break;
                }
                if (us1Var2.decPointers$kotlinx_coroutines_core()) {
                    us1Var2.remove();
                }
            }
        }
        long j3 = us1Var2.c;
        if (j3 <= j2) {
            return us1Var2;
        }
        int i2 = ue1.b;
        updateReceiversCounterIfLower(j3 * ((long) i2));
        if (us1Var2.c * ((long) i2) >= getSendersCounter$kotlinx_coroutines_core()) {
            return null;
        }
        us1Var2.cleanPrev();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final us1<E> findSegmentSend(long j2, us1<E> us1Var) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C;
        wm6 wm6Var = (wm6) ue1.createSegmentFunction();
        loop0: while (true) {
            objFindSegmentInternal = qp2.findSegmentInternal(us1Var, j2, wm6Var);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        if (ace.m113isClosedimpl(objFindSegmentInternal)) {
            completeCloseOrCancel();
            if (us1Var.c * ((long) ue1.b) >= getReceiversCounter$kotlinx_coroutines_core()) {
                return null;
            }
            us1Var.cleanPrev();
            return null;
        }
        us1<E> us1Var2 = (us1) ace.m111getSegmentimpl(objFindSegmentInternal);
        long j3 = us1Var2.c;
        if (j3 <= j2) {
            return us1Var2;
        }
        int i2 = ue1.b;
        updateSendersCounterIfLower(j3 * ((long) i2));
        if (us1Var2.c * ((long) i2) >= getReceiversCounter$kotlinx_coroutines_core()) {
            return null;
        }
        us1Var2.cleanPrev();
        return null;
    }

    private final /* synthetic */ Object getAndUpdate$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, ? extends Object> gm6Var) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!j4.a(atomicReferenceFieldUpdater, obj, obj2, gm6Var.invoke(obj2)));
        return obj2;
    }

    private final /* synthetic */ long getBufferEnd$volatile() {
        return this.bufferEnd$volatile;
    }

    private final long getBufferEndCounter() {
        return f.get(this);
    }

    private final /* synthetic */ Object getBufferEndSegment$volatile() {
        return this.bufferEndSegment$volatile;
    }

    private final /* synthetic */ Object getCloseHandler$volatile() {
        return this.closeHandler$volatile;
    }

    private final /* synthetic */ long getCompletedExpandBuffersAndPauseFlag$volatile() {
        return this.completedExpandBuffersAndPauseFlag$volatile;
    }

    public static /* synthetic */ void getOnReceive$annotations() {
    }

    public static /* synthetic */ void getOnReceiveCatching$annotations() {
    }

    public static /* synthetic */ void getOnReceiveOrNull$annotations() {
    }

    public static /* synthetic */ void getOnSend$annotations() {
    }

    private static /* synthetic */ void getOnUndeliveredElementReceiveCancellationConstructor$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable getReceiveException() {
        Throwable thF = f();
        return thF == null ? new n32(ws1.a) : thF;
    }

    private final /* synthetic */ Object getReceiveSegment$volatile() {
        return this.receiveSegment$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater getReceiveSegment$volatile$FU() {
        return F;
    }

    private final /* synthetic */ long getReceivers$volatile() {
        return this.receivers$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater getReceivers$volatile$FU() {
        return e;
    }

    private final /* synthetic */ Object getSendSegment$volatile() {
        return this.sendSegment$volatile;
    }

    private final /* synthetic */ long getSendersAndCloseStatus$volatile() {
        return this.sendersAndCloseStatus$volatile;
    }

    private final /* synthetic */ Object get_closeCause$volatile() {
        return this._closeCause$volatile;
    }

    public static /* synthetic */ void h(te1 te1Var, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        te1Var.incCompletedExpandBufferAttempts(j2);
    }

    private final void incCompletedExpandBufferAttempts(long j2) {
        if ((m.addAndGet(this, j2) & 4611686018427387904L) != 0) {
            while ((m.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    private final void invokeCloseHandler() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = M;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!j4.a(atomicReferenceFieldUpdater, this, obj, obj == null ? ue1.y : ue1.z));
        if (obj == null) {
            return;
        }
        ((gm6) obj).invoke(f());
    }

    private final boolean isCellNonEmpty(us1<E> us1Var, int i2, long j2) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
            if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != ue1.g) {
                if (state$kotlinx_coroutines_core == ue1.f) {
                    return true;
                }
                if (state$kotlinx_coroutines_core == ue1.l || state$kotlinx_coroutines_core == ue1.getCHANNEL_CLOSED() || state$kotlinx_coroutines_core == ue1.k || state$kotlinx_coroutines_core == ue1.j) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == ue1.i) {
                    return true;
                }
                return state$kotlinx_coroutines_core != ue1.h && j2 == getReceiversCounter$kotlinx_coroutines_core();
            }
        } while (!us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.j));
        expandBuffer();
        return false;
    }

    private final boolean isClosed(long j2, boolean z) throws IllegalAccessException, InvocationTargetException {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            completeClose(j2 & ue1.G);
            if (z && hasElements$kotlinx_coroutines_core()) {
                return false;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            completeCancel(j2 & ue1.G);
        }
        return true;
    }

    @q55
    public static /* synthetic */ void isClosedForReceive$annotations() {
    }

    private final boolean isClosedForReceive0(long j2) {
        return isClosed(j2, true);
    }

    @q55
    public static /* synthetic */ void isClosedForSend$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isClosedForSend0(long j2) {
        return isClosed(j2, false);
    }

    @q55
    public static /* synthetic */ void isEmpty$annotations() {
    }

    private final boolean isRendezvousOrUnlimited() {
        long bufferEndCounter = getBufferEndCounter();
        return bufferEndCounter == 0 || bufferEndCounter == Long.MAX_VALUE;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    public static /* synthetic */ <E> Object m(te1<E> te1Var, uy2<? super E> uy2Var) throws Throwable {
        us1<E> us1Var = (us1) getReceiveSegment$volatile$FU().get(te1Var);
        while (!te1Var.isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(te1Var);
            int i2 = ue1.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (us1Var.c != j2) {
                us1<E> us1VarFindSegmentReceive = te1Var.findSegmentReceive(j2, us1Var);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            }
            Object objUpdateCellReceive = te1Var.updateCellReceive(us1Var, i3, andIncrement, null);
            if (objUpdateCellReceive == ue1.o) {
                throw new IllegalStateException("unexpected");
            }
            if (objUpdateCellReceive != ue1.q) {
                if (objUpdateCellReceive == ue1.p) {
                    return te1Var.receiveOnNoWaiterSuspend(us1Var, i3, andIncrement, uy2Var);
                }
                us1Var.cleanPrev();
                return objUpdateCellReceive;
            }
            if (andIncrement < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
        }
        throw kdf.recoverStackTrace(te1Var.getReceiveException());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long markAllEmptyCellsAsClosed(us1<E> us1Var) {
        do {
            int i2 = ue1.b;
            while (true) {
                i2--;
                if (-1 < i2) {
                    long j2 = (us1Var.c * ((long) ue1.b)) + ((long) i2);
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        while (true) {
                            Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
                            if (state$kotlinx_coroutines_core != null && state$kotlinx_coroutines_core != ue1.g) {
                                if (state$kotlinx_coroutines_core != ue1.f) {
                                    break;
                                }
                                return j2;
                            }
                            if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                                us1Var.onSlotCleaned();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            us1Var = (us1) us1Var.getPrev();
        } while (us1Var != null);
        return -1L;
    }

    private final void markCancellationStarted() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, ue1.constructSendersAndCloseStatus(ue1.G & j2, 1)));
    }

    private final void markCancelled() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, ue1.constructSendersAndCloseStatus(ue1.G & j2, 3)));
    }

    private final void markClosed() {
        long j2;
        long jConstructSendersAndCloseStatus;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jConstructSendersAndCloseStatus = ue1.constructSendersAndCloseStatus(j2 & ue1.G, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jConstructSendersAndCloseStatus = ue1.constructSendersAndCloseStatus(j2 & ue1.G, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, jConstructSendersAndCloseStatus));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void moveSegmentBufferEndToSpecifiedOrLast(long j2, us1<E> us1Var) {
        us1<E> us1Var2;
        us1<E> us1Var3;
        while (us1Var.c < j2 && (us1Var3 = (us1) us1Var.getNext()) != null) {
            us1Var = us1Var3;
        }
        while (true) {
            if (!us1Var.isRemoved() || (us1Var2 = (us1) us1Var.getNext()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = H;
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(this);
                    if (sbeVar.c >= us1Var.c) {
                        return;
                    }
                    if (!us1Var.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, this, sbeVar, us1Var)) {
                        if (sbeVar.decPointers$kotlinx_coroutines_core()) {
                            sbeVar.remove();
                            return;
                        }
                        return;
                    } else if (us1Var.decPointers$kotlinx_coroutines_core()) {
                        us1Var.remove();
                    }
                }
            } else {
                us1Var = us1Var2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ <E> Object n(te1<E> te1Var, uy2<? super ts1<? extends E>> uy2Var) {
        m mVar;
        if (uy2Var instanceof m) {
            mVar = (m) uy2Var;
            int i2 = mVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.c = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(te1Var, uy2Var);
            }
        } else {
            mVar = new m(te1Var, uy2Var);
        }
        m mVar2 = mVar;
        Object obj = mVar2.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = mVar2.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return ((ts1) obj).m4523unboximpl();
        }
        opd.throwOnFailure(obj);
        us1<E> us1Var = (us1) getReceiveSegment$volatile$FU().get(te1Var);
        while (!te1Var.isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(te1Var);
            int i4 = ue1.b;
            long j2 = andIncrement / ((long) i4);
            int i5 = (int) (andIncrement % ((long) i4));
            if (us1Var.c != j2) {
                us1<E> us1VarFindSegmentReceive = te1Var.findSegmentReceive(j2, us1Var);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            }
            Object objUpdateCellReceive = te1Var.updateCellReceive(us1Var, i5, andIncrement, null);
            if (objUpdateCellReceive == ue1.o) {
                throw new IllegalStateException("unexpected");
            }
            if (objUpdateCellReceive != ue1.q) {
                if (objUpdateCellReceive != ue1.p) {
                    us1Var.cleanPrev();
                    return ts1.b.m4526successJP2dKIU(objUpdateCellReceive);
                }
                mVar2.c = 1;
                Object objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk = te1Var.m4493receiveCatchingOnNoWaiterSuspendGKJJFZk(us1Var, i5, andIncrement, mVar2);
                return objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk == coroutine_suspended ? coroutine_suspended : objM4493receiveCatchingOnNoWaiterSuspendGKJJFZk;
            }
            if (andIncrement < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
        }
        return ts1.b.m4524closedJP2dKIU(te1Var.f());
    }

    public static /* synthetic */ Object o(te1 te1Var, Object obj, gm6 gm6Var, an6 an6Var, dm6 dm6Var, an6 an6Var2, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: receiveImpl");
        }
        if ((i2 & 16) != 0) {
            an6Var2 = o.a;
        }
        us1 us1Var = (us1) getReceiveSegment$volatile$FU().get(te1Var);
        while (!te1Var.isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(te1Var);
            int i3 = ue1.b;
            long j2 = andIncrement / ((long) i3);
            int i4 = (int) (andIncrement % ((long) i3));
            if (us1Var.c != j2) {
                us1 us1VarFindSegmentReceive = te1Var.findSegmentReceive(j2, us1Var);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            }
            Object objUpdateCellReceive = te1Var.updateCellReceive(us1Var, i4, andIncrement, obj);
            if (objUpdateCellReceive == ue1.o) {
                boh bohVar = obj instanceof boh ? (boh) obj : null;
                if (bohVar != null) {
                    te1Var.prepareReceiverForSuspension(bohVar, us1Var, i4);
                }
                return an6Var.invoke(us1Var, Integer.valueOf(i4), Long.valueOf(andIncrement));
            }
            if (objUpdateCellReceive != ue1.q) {
                if (objUpdateCellReceive == ue1.p) {
                    return an6Var2.invoke(us1Var, Integer.valueOf(i4), Long.valueOf(andIncrement));
                }
                us1Var.cleanPrev();
                return gm6Var.invoke(objUpdateCellReceive);
            }
            if (andIncrement < te1Var.getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
        }
        return dm6Var.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCancellationChannelResultImplDoNotCall-5_sEAP8, reason: not valid java name */
    public final void m4492onCancellationChannelResultImplDoNotCall5_sEAP8(Throwable th, Object obj, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var = this.b;
        t08.checkNotNull(gm6Var);
        Object objM4516getOrNullimpl = ts1.m4516getOrNullimpl(obj);
        t08.checkNotNull(objM4516getOrNullimpl);
        bob.callUndeliveredElement(gm6Var, objM4516getOrNullimpl, y03Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCancellationImplDoNotCall(Throwable th, E e2, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var = this.b;
        t08.checkNotNull(gm6Var);
        bob.callUndeliveredElement(gm6Var, e2, y03Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosedReceiveCatchingOnNoWaiterSuspend(ko1<? super ts1<? extends E>> ko1Var) {
        lpd.a aVar = lpd.b;
        ko1Var.resumeWith(lpd.m3125constructorimpl(ts1.m4511boximpl(ts1.b.m4524closedJP2dKIU(f()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosedReceiveOnNoWaiterSuspend(ko1<? super E> ko1Var) {
        lpd.a aVar = lpd.b;
        ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(getReceiveException())));
    }

    private final void onClosedSelectOnReceive(oce<?> oceVar) {
        oceVar.selectInRegistrationPhase(ue1.getCHANNEL_CLOSED());
    }

    private final void onClosedSelectOnSend(E e2, oce<?> oceVar) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var = this.b;
        if (gm6Var != null) {
            bob.callUndeliveredElement(gm6Var, e2, oceVar.getContext());
        }
        oceVar.selectInRegistrationPhase(ue1.getCHANNEL_CLOSED());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onClosedSend(E e2, uy2<? super u1h> uy2Var) throws IllegalAccessException, InvocationTargetException {
        o0h o0hVarCallUndeliveredElementCatchingException$default;
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        gm6<E, u1h> gm6Var = this.b;
        if (gm6Var == null || (o0hVarCallUndeliveredElementCatchingException$default = bob.callUndeliveredElementCatchingException$default(gm6Var, e2, null, 2, null)) == null) {
            Throwable thG = g();
            lpd.a aVar = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(thG)));
        } else {
            rz4.addSuppressed(o0hVarCallUndeliveredElementCatchingException$default, g());
            lpd.a aVar2 = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(o0hVarCallUndeliveredElementCatchingException$default)));
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosedSendOnNoWaiterSuspend(E e2, ko1<? super u1h> ko1Var) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var = this.b;
        if (gm6Var != null) {
            bob.callUndeliveredElement(gm6Var, e2, ko1Var.getContext());
        }
        Throwable thG = g();
        lpd.a aVar = lpd.b;
        ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(thG)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final an6 onUndeliveredElementReceiveCancellationConstructor$lambda$57$lambda$56(final te1 te1Var, final oce oceVar, Object obj, final Object obj2) {
        return new an6() { // from class: qe1
            @Override // defpackage.an6
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return te1.onUndeliveredElementReceiveCancellationConstructor$lambda$57$lambda$56$lambda$55(obj2, te1Var, oceVar, (Throwable) obj3, obj4, (y03) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h onUndeliveredElementReceiveCancellationConstructor$lambda$57$lambda$56$lambda$55(Object obj, te1 te1Var, oce oceVar, Throwable th, Object obj2, y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        if (obj != ue1.getCHANNEL_CLOSED()) {
            bob.callUndeliveredElement(te1Var.b, obj, oceVar.getContext());
        }
        return u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareReceiverForSuspension(boh bohVar, us1<E> us1Var, int i2) {
        l();
        bohVar.invokeOnCancellation(us1Var, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareSenderForSuspension(boh bohVar, us1<E> us1Var, int i2) {
        bohVar.invokeOnCancellation(us1Var, i2 + ue1.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processResultSelectReceive(Object obj, Object obj2) throws Throwable {
        if (obj2 != ue1.getCHANNEL_CLOSED()) {
            return obj2;
        }
        throw getReceiveException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processResultSelectReceiveCatching(Object obj, Object obj2) {
        return ts1.m4511boximpl(obj2 == ue1.getCHANNEL_CLOSED() ? ts1.b.m4524closedJP2dKIU(f()) : ts1.b.m4526successJP2dKIU(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processResultSelectReceiveOrNull(Object obj, Object obj2) throws Throwable {
        if (obj2 != ue1.getCHANNEL_CLOSED()) {
            return obj2;
        }
        if (f() == null) {
            return null;
        }
        throw getReceiveException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object processResultSelectSend(Object obj, Object obj2) throws Throwable {
        if (obj2 != ue1.getCHANNEL_CLOSED()) {
            return this;
        }
        throw g();
    }

    public static /* synthetic */ <E> Object q(te1<E> te1Var, E e2, uy2<? super u1h> uy2Var) throws IllegalAccessException, InvocationTargetException {
        us1<E> us1Var = (us1) C.get(te1Var);
        while (true) {
            long andIncrement = d.getAndIncrement(te1Var);
            long j2 = ue1.G & andIncrement;
            boolean zIsClosedForSend0 = te1Var.isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var.c != j3) {
                us1<E> us1VarFindSegmentSend = te1Var.findSegmentSend(j3, us1Var);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    Object objOnClosedSend = te1Var.onClosedSend(e2, uy2Var);
                    if (objOnClosedSend != w08.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOnClosedSend;
                }
            }
            int iUpdateCellSend = te1Var.updateCellSend(us1Var, i3, e2, j2, null, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
                break;
            }
            if (iUpdateCellSend != 1) {
                if (iUpdateCellSend == 2) {
                    if (!zIsClosedForSend0) {
                        break;
                    }
                    us1Var.onSlotCleaned();
                    Object objOnClosedSend2 = te1Var.onClosedSend(e2, uy2Var);
                    if (objOnClosedSend2 != w08.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOnClosedSend2;
                }
                if (iUpdateCellSend == 3) {
                    Object objSendOnNoWaiterSuspend = te1Var.sendOnNoWaiterSuspend(us1Var, i3, e2, j2, uy2Var);
                    if (objSendOnNoWaiterSuspend != w08.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objSendOnNoWaiterSuspend;
                }
                if (iUpdateCellSend == 4) {
                    if (j2 < te1Var.getReceiversCounter$kotlinx_coroutines_core()) {
                        us1Var.cleanPrev();
                    }
                    Object objOnClosedSend3 = te1Var.onClosedSend(e2, uy2Var);
                    if (objOnClosedSend3 != w08.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOnClosedSend3;
                }
                if (iUpdateCellSend == 5) {
                    us1Var.cleanPrev();
                }
            } else {
                break;
            }
        }
        return u1h.a;
    }

    public static /* synthetic */ <E> Object r(te1<E> te1Var, E e2, uy2<? super Boolean> uy2Var) {
        us1 us1Var;
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        if (te1Var.b != null) {
            throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`");
        }
        b bVar = new b(mo1Var);
        us1 us1Var2 = (us1) C.get(te1Var);
        while (true) {
            long andIncrement = d.getAndIncrement(te1Var);
            long j2 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = te1Var.isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentSend = te1Var.findSegmentSend(j3, us1Var2);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    lpd.a aVar = lpd.b;
                    mo1Var.resumeWith(lpd.m3125constructorimpl(fb1.boxBoolean(false)));
                    break;
                }
            } else {
                us1Var = us1Var2;
            }
            us1 us1Var3 = us1Var;
            int iUpdateCellSend = te1Var.updateCellSend(us1Var, i3, e2, j2, bVar, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var3.cleanPrev();
            } else if (iUpdateCellSend != 1) {
                if (iUpdateCellSend == 2) {
                    if (!zIsClosedForSend0) {
                        te1Var.prepareSenderForSuspension(bVar, us1Var3, i3);
                        break;
                    }
                    us1Var3.onSlotCleaned();
                } else {
                    if (iUpdateCellSend == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iUpdateCellSend != 4) {
                        if (iUpdateCellSend == 5) {
                            us1Var3.cleanPrev();
                        }
                        us1Var2 = us1Var3;
                    } else if (j2 < te1Var.getReceiversCounter$kotlinx_coroutines_core()) {
                        us1Var3.cleanPrev();
                    }
                }
                lpd.a aVar2 = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(fb1.boxBoolean(false)));
                break;
            }
            lpd.a aVar3 = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(fb1.boxBoolean(true)));
            break;
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: receiveCatchingOnNoWaiterSuspend-GKJJFZk, reason: not valid java name */
    public final Object m4493receiveCatchingOnNoWaiterSuspendGKJJFZk(us1<E> us1Var, int i2, long j2, uy2<? super ts1<? extends E>> uy2Var) {
        n nVar;
        ts1 ts1VarM4511boximpl;
        an6 an6Var;
        if (uy2Var instanceof n) {
            nVar = (n) uy2Var;
            int i3 = nVar.m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nVar.m = i3 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, uy2Var);
            }
        } else {
            nVar = new n(this, uy2Var);
        }
        Object result = nVar.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = nVar.m;
        if (i4 == 0) {
            opd.throwOnFailure(result);
            nVar.a = this;
            nVar.b = us1Var;
            nVar.c = i2;
            nVar.d = j2;
            nVar.m = 1;
            mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(nVar));
            try {
                t08.checkNotNull(orCreateCancellableContinuation, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$38>>");
                aad aadVar = new aad(orCreateCancellableContinuation);
                Object objUpdateCellReceive = updateCellReceive(us1Var, i2, j2, aadVar);
                if (objUpdateCellReceive != ue1.o) {
                    if (objUpdateCellReceive == ue1.q) {
                        if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                            us1Var.cleanPrev();
                        }
                        us1 us1Var2 = (us1) getReceiveSegment$volatile$FU().get(this);
                        while (true) {
                            if (isClosedForReceive()) {
                                onClosedReceiveCatchingOnNoWaiterSuspend(orCreateCancellableContinuation);
                                break;
                            }
                            long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
                            int i5 = ue1.b;
                            long j3 = andIncrement / ((long) i5);
                            int i6 = (int) (andIncrement % ((long) i5));
                            if (us1Var2.c != j3) {
                                us1 us1VarFindSegmentReceive = findSegmentReceive(j3, us1Var2);
                                if (us1VarFindSegmentReceive != null) {
                                    us1Var2 = us1VarFindSegmentReceive;
                                }
                            }
                            Object objUpdateCellReceive2 = updateCellReceive(us1Var2, i6, andIncrement, aadVar);
                            if (objUpdateCellReceive2 == ue1.o) {
                                prepareReceiverForSuspension(aadVar, us1Var2, i6);
                                break;
                            }
                            if (objUpdateCellReceive2 == ue1.q) {
                                if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                    us1Var2.cleanPrev();
                                }
                            } else {
                                if (objUpdateCellReceive2 == ue1.p) {
                                    throw new IllegalStateException("unexpected");
                                }
                                us1Var2.cleanPrev();
                                ts1VarM4511boximpl = ts1.m4511boximpl(ts1.b.m4526successJP2dKIU(objUpdateCellReceive2));
                                gm6<E, u1h> gm6Var = this.b;
                                an6Var = (an6) (gm6Var != null ? bindCancellationFunResult(gm6Var) : null);
                            }
                        }
                    } else {
                        us1Var.cleanPrev();
                        ts1VarM4511boximpl = ts1.m4511boximpl(ts1.b.m4526successJP2dKIU(objUpdateCellReceive));
                        gm6<E, u1h> gm6Var2 = this.b;
                        an6Var = (an6) (gm6Var2 != null ? bindCancellationFunResult(gm6Var2) : null);
                    }
                    orCreateCancellableContinuation.resume(ts1VarM4511boximpl, (an6<? super Throwable, ? super ts1, ? super y03, u1h>) an6Var);
                    break;
                }
                prepareReceiverForSuspension(aadVar, us1Var, i2);
                result = orCreateCancellableContinuation.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(nVar);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th) {
                orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(result);
        }
        return ((ts1) result).m4523unboximpl();
    }

    private final <R> R receiveImpl(Object obj, gm6<? super E, ? extends R> gm6Var, an6<? super us1<E>, ? super Integer, ? super Long, ? extends R> an6Var, dm6<? extends R> dm6Var, an6<? super us1<E>, ? super Integer, ? super Long, ? extends R> an6Var2) {
        us1 us1Var = (us1) getReceiveSegment$volatile$FU().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
            int i2 = ue1.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (us1Var.c != j2) {
                us1 us1VarFindSegmentReceive = findSegmentReceive(j2, us1Var);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            }
            usf usfVar = (Object) updateCellReceive(us1Var, i3, andIncrement, obj);
            if (usfVar == ue1.o) {
                boh bohVar = obj instanceof boh ? (boh) obj : null;
                if (bohVar != null) {
                    prepareReceiverForSuspension(bohVar, us1Var, i3);
                }
                return an6Var.invoke(us1Var, Integer.valueOf(i3), Long.valueOf(andIncrement));
            }
            if (usfVar != ue1.q) {
                if (usfVar == ue1.p) {
                    return an6Var2.invoke(us1Var, Integer.valueOf(i3), Long.valueOf(andIncrement));
                }
                us1Var.cleanPrev();
                return gm6Var.invoke(usfVar);
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
        }
        return dm6Var.invoke();
    }

    private final void receiveImplOnNoWaiter(us1<E> us1Var, int i2, long j2, boh bohVar, gm6<? super E, u1h> gm6Var, dm6<u1h> dm6Var) {
        usf usfVar = (Object) updateCellReceive(us1Var, i2, j2, bohVar);
        if (usfVar == ue1.o) {
            prepareReceiverForSuspension(bohVar, us1Var, i2);
            return;
        }
        if (usfVar != ue1.q) {
            us1Var.cleanPrev();
            gm6Var.invoke(usfVar);
            return;
        }
        if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
            us1Var.cleanPrev();
        }
        us1 us1Var2 = (us1) getReceiveSegment$volatile$FU().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
            int i3 = ue1.b;
            long j3 = andIncrement / ((long) i3);
            int i4 = (int) (andIncrement % ((long) i3));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentReceive = findSegmentReceive(j3, us1Var2);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var2 = us1VarFindSegmentReceive;
                }
            }
            usf usfVar2 = (Object) updateCellReceive(us1Var2, i4, andIncrement, bohVar);
            if (usfVar2 == ue1.o) {
                if (bohVar == null) {
                    bohVar = null;
                }
                if (bohVar != null) {
                    prepareReceiverForSuspension(bohVar, us1Var2, i4);
                }
                u1h u1hVar = u1h.a;
                return;
            }
            if (usfVar2 != ue1.q) {
                if (usfVar2 == ue1.p) {
                    throw new IllegalStateException("unexpected");
                }
                us1Var2.cleanPrev();
                gm6Var.invoke(usfVar2);
                return;
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                us1Var2.cleanPrev();
            }
        }
        dm6Var.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object receiveOnNoWaiterSuspend(us1<E> us1Var, int i2, long j2, uy2<? super E> uy2Var) {
        an6 an6Var;
        mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            Object objUpdateCellReceive = updateCellReceive(us1Var, i2, j2, orCreateCancellableContinuation);
            if (objUpdateCellReceive != ue1.o) {
                if (objUpdateCellReceive == ue1.q) {
                    if (j2 < getSendersCounter$kotlinx_coroutines_core()) {
                        us1Var.cleanPrev();
                    }
                    us1 us1Var2 = (us1) getReceiveSegment$volatile$FU().get(this);
                    while (true) {
                        if (isClosedForReceive()) {
                            onClosedReceiveOnNoWaiterSuspend(orCreateCancellableContinuation);
                            break;
                        }
                        long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
                        int i3 = ue1.b;
                        long j3 = andIncrement / ((long) i3);
                        int i4 = (int) (andIncrement % ((long) i3));
                        if (us1Var2.c != j3) {
                            us1 us1VarFindSegmentReceive = findSegmentReceive(j3, us1Var2);
                            if (us1VarFindSegmentReceive != null) {
                                us1Var2 = us1VarFindSegmentReceive;
                            }
                        }
                        objUpdateCellReceive = updateCellReceive(us1Var2, i4, andIncrement, orCreateCancellableContinuation);
                        if (objUpdateCellReceive == ue1.o) {
                            mo1 mo1Var = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                            if (mo1Var == null) {
                                break;
                            }
                            prepareReceiverForSuspension(mo1Var, us1Var2, i4);
                            break;
                        }
                        if (objUpdateCellReceive == ue1.q) {
                            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                                us1Var2.cleanPrev();
                            }
                        } else {
                            if (objUpdateCellReceive == ue1.p) {
                                throw new IllegalStateException("unexpected");
                            }
                            us1Var2.cleanPrev();
                            gm6<E, u1h> gm6Var = this.b;
                            an6Var = (an6) (gm6Var != null ? bindCancellationFun(gm6Var) : null);
                        }
                    }
                } else {
                    us1Var.cleanPrev();
                    gm6<E, u1h> gm6Var2 = this.b;
                    an6Var = (an6) (gm6Var2 != null ? bindCancellationFun(gm6Var2) : null);
                }
                orCreateCancellableContinuation.resume(objUpdateCellReceive, (an6<? super Throwable, ? super Object, ? super y03, u1h>) an6Var);
                break;
            }
            prepareReceiverForSuspension(orCreateCancellableContinuation, us1Var, i2);
            Object result = orCreateCancellableContinuation.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerSelectForReceive(oce<?> oceVar, Object obj) {
        us1 us1Var = (us1) getReceiveSegment$volatile$FU().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
            int i2 = ue1.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (us1Var.c != j2) {
                us1 us1VarFindSegmentReceive = findSegmentReceive(j2, us1Var);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            }
            Object objUpdateCellReceive = updateCellReceive(us1Var, i3, andIncrement, oceVar);
            if (objUpdateCellReceive == ue1.o) {
                boh bohVar = oceVar instanceof boh ? (boh) oceVar : null;
                if (bohVar != null) {
                    prepareReceiverForSuspension(bohVar, us1Var, i3);
                    return;
                }
                return;
            }
            if (objUpdateCellReceive != ue1.q) {
                if (objUpdateCellReceive == ue1.p) {
                    throw new IllegalStateException("unexpected");
                }
                us1Var.cleanPrev();
                oceVar.selectInRegistrationPhase(objUpdateCellReceive);
                return;
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
        }
        onClosedSelectOnReceive(oceVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void removeUnprocessedElements(us1<E> us1Var) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var = this.b;
        o0h o0hVarCallUndeliveredElementCatchingException = null;
        Object objM4914constructorimpl$default = vp7.m4914constructorimpl$default(null, 1, null);
        loop0: do {
            for (int i2 = ue1.b - 1; -1 < i2; i2--) {
                long j2 = (us1Var.c * ((long) ue1.b)) + ((long) i2);
                while (true) {
                    Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core == ue1.k) {
                        break loop0;
                    }
                    if (state$kotlinx_coroutines_core != ue1.f) {
                        if (state$kotlinx_coroutines_core != ue1.g && state$kotlinx_coroutines_core != null) {
                            if (!(state$kotlinx_coroutines_core instanceof boh) && !(state$kotlinx_coroutines_core instanceof coh)) {
                                if (state$kotlinx_coroutines_core != ue1.i && state$kotlinx_coroutines_core != ue1.h) {
                                    if (state$kotlinx_coroutines_core != ue1.i) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                                    break loop0;
                                }
                                boh bohVar = state$kotlinx_coroutines_core instanceof coh ? ((coh) state$kotlinx_coroutines_core).a : (boh) state$kotlinx_coroutines_core;
                                if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                                    if (gm6Var != null) {
                                        o0hVarCallUndeliveredElementCatchingException = bob.callUndeliveredElementCatchingException(gm6Var, us1Var.getElement$kotlinx_coroutines_core(i2), o0hVarCallUndeliveredElementCatchingException);
                                    }
                                    objM4914constructorimpl$default = vp7.m4919plusFjFbRPM(objM4914constructorimpl$default, bohVar);
                                    us1Var.cleanElement$kotlinx_coroutines_core(i2);
                                    us1Var.onSlotCleaned();
                                    break;
                                }
                            }
                        } else {
                            if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                                us1Var.onSlotCleaned();
                                break;
                            }
                        }
                    } else {
                        if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                            if (gm6Var != null) {
                                o0hVarCallUndeliveredElementCatchingException = bob.callUndeliveredElementCatchingException(gm6Var, us1Var.getElement$kotlinx_coroutines_core(i2), o0hVarCallUndeliveredElementCatchingException);
                            }
                            us1Var.cleanElement$kotlinx_coroutines_core(i2);
                            us1Var.onSlotCleaned();
                            break;
                        }
                    }
                }
            }
            us1Var = (us1) us1Var.getPrev();
        } while (us1Var != null);
        if (objM4914constructorimpl$default != null) {
            if (objM4914constructorimpl$default instanceof ArrayList) {
                t08.checkNotNull(objM4914constructorimpl$default, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objM4914constructorimpl$default;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    resumeSenderOnCancelledChannel((boh) arrayList.get(size));
                }
            } else {
                resumeSenderOnCancelledChannel((boh) objM4914constructorimpl$default);
            }
        }
        if (o0hVarCallUndeliveredElementCatchingException != null) {
            throw o0hVarCallUndeliveredElementCatchingException;
        }
    }

    private final void resumeReceiverOnClosedChannel(boh bohVar) {
        resumeWaiterOnClosedChannel(bohVar, true);
    }

    private final void resumeSenderOnCancelledChannel(boh bohVar) {
        resumeWaiterOnClosedChannel(bohVar, false);
    }

    private final void resumeWaiterOnClosedChannel(boh bohVar, boolean z) {
        if (bohVar instanceof b) {
            ko1<Boolean> cont = ((b) bohVar).getCont();
            lpd.a aVar = lpd.b;
            cont.resumeWith(lpd.m3125constructorimpl(Boolean.FALSE));
            return;
        }
        if (bohVar instanceof ko1) {
            uy2 uy2Var = (uy2) bohVar;
            lpd.a aVar2 = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(z ? getReceiveException() : g())));
        } else if (bohVar instanceof aad) {
            mo1<ts1<? extends E>> mo1Var = ((aad) bohVar).a;
            lpd.a aVar3 = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(ts1.m4511boximpl(ts1.b.m4524closedJP2dKIU(f()))));
        } else if (bohVar instanceof a) {
            ((a) bohVar).tryResumeHasNextOnClosedChannel();
        } else {
            if (bohVar instanceof oce) {
                ((oce) bohVar).trySelect(this, ue1.getCHANNEL_CLOSED());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + bohVar).toString());
        }
    }

    public static /* synthetic */ Object s(te1 te1Var, Object obj, Object obj2, dm6 dm6Var, wm6 wm6Var, dm6 dm6Var2, en6 en6Var, int i2, Object obj3) {
        us1 us1Var;
        if (obj3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendImpl");
        }
        en6 en6Var2 = (i2 & 32) != 0 ? p.a : en6Var;
        us1 us1Var2 = (us1) C.get(te1Var);
        while (true) {
            long andIncrement = d.getAndIncrement(te1Var);
            long j2 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = te1Var.isClosedForSend0(andIncrement);
            int i3 = ue1.b;
            long j3 = j2 / ((long) i3);
            int i4 = (int) (j2 % ((long) i3));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentSend = te1Var.findSegmentSend(j3, us1Var2);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    return dm6Var2.invoke();
                }
            } else {
                us1Var = us1Var2;
            }
            int iUpdateCellSend = te1Var.updateCellSend(us1Var, i4, obj, j2, obj2, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
                return dm6Var.invoke();
            }
            if (iUpdateCellSend == 1) {
                return dm6Var.invoke();
            }
            if (iUpdateCellSend == 2) {
                if (zIsClosedForSend0) {
                    us1Var.onSlotCleaned();
                    return dm6Var2.invoke();
                }
                boh bohVar = obj2 instanceof boh ? (boh) obj2 : null;
                if (bohVar != null) {
                    te1Var.prepareSenderForSuspension(bohVar, us1Var, i4);
                }
                return wm6Var.invoke(us1Var, Integer.valueOf(i4));
            }
            if (iUpdateCellSend == 3) {
                return en6Var2.invoke(us1Var, Integer.valueOf(i4), obj, Long.valueOf(j2));
            }
            if (iUpdateCellSend == 4) {
                if (j2 < te1Var.getReceiversCounter$kotlinx_coroutines_core()) {
                    us1Var.cleanPrev();
                }
                return dm6Var2.invoke();
            }
            if (iUpdateCellSend == 5) {
                us1Var.cleanPrev();
            }
            us1Var2 = us1Var;
        }
    }

    private final <R> R sendImpl(E e2, Object obj, dm6<? extends R> dm6Var, wm6<? super us1<E>, ? super Integer, ? extends R> wm6Var, dm6<? extends R> dm6Var2, en6<? super us1<E>, ? super Integer, ? super E, ? super Long, ? extends R> en6Var) {
        us1 us1Var;
        us1 us1Var2 = (us1) C.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentSend = findSegmentSend(j3, us1Var2);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    return dm6Var2.invoke();
                }
            } else {
                us1Var = us1Var2;
            }
            int iUpdateCellSend = updateCellSend(us1Var, i3, e2, j2, obj, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
                return dm6Var.invoke();
            }
            if (iUpdateCellSend == 1) {
                return dm6Var.invoke();
            }
            if (iUpdateCellSend == 2) {
                if (zIsClosedForSend0) {
                    us1Var.onSlotCleaned();
                    return dm6Var2.invoke();
                }
                boh bohVar = obj instanceof boh ? (boh) obj : null;
                if (bohVar != null) {
                    prepareSenderForSuspension(bohVar, us1Var, i3);
                }
                return wm6Var.invoke(us1Var, Integer.valueOf(i3));
            }
            if (iUpdateCellSend == 3) {
                return en6Var.invoke(us1Var, Integer.valueOf(i3), e2, Long.valueOf(j2));
            }
            if (iUpdateCellSend == 4) {
                if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                    us1Var.cleanPrev();
                }
                return dm6Var2.invoke();
            }
            if (iUpdateCellSend == 5) {
                us1Var.cleanPrev();
            }
            us1Var2 = us1Var;
        }
    }

    private final void sendImplOnNoWaiter(us1<E> us1Var, int i2, E e2, long j2, boh bohVar, dm6<u1h> dm6Var, dm6<u1h> dm6Var2) {
        us1 us1Var2;
        u1h u1hVarInvoke;
        boh bohVar2 = bohVar;
        int iUpdateCellSend = updateCellSend(us1Var, i2, e2, j2, bohVar, false);
        if (iUpdateCellSend == 0) {
            us1Var.cleanPrev();
            dm6Var.invoke();
            return;
        }
        if (iUpdateCellSend == 1) {
            dm6Var.invoke();
            return;
        }
        if (iUpdateCellSend == 2) {
            prepareSenderForSuspension(bohVar2, us1Var, i2);
            return;
        }
        if (iUpdateCellSend == 4) {
            if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
            dm6Var2.invoke();
            return;
        }
        if (iUpdateCellSend != 5) {
            throw new IllegalStateException("unexpected");
        }
        us1Var.cleanPrev();
        us1 us1Var3 = (us1) C.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j3 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
            int i3 = ue1.b;
            long j4 = j3 / ((long) i3);
            int i4 = (int) (j3 % ((long) i3));
            if (us1Var3.c != j4) {
                us1 us1VarFindSegmentSend = findSegmentSend(j4, us1Var3);
                if (us1VarFindSegmentSend != null) {
                    us1Var2 = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    u1hVarInvoke = dm6Var2.invoke();
                    break;
                }
            } else {
                us1Var2 = us1Var3;
            }
            us1 us1Var4 = us1Var2;
            int iUpdateCellSend2 = updateCellSend(us1Var2, i4, e2, j3, bohVar, zIsClosedForSend0);
            if (iUpdateCellSend2 == 0) {
                us1Var4.cleanPrev();
                u1hVarInvoke = dm6Var.invoke();
                break;
            }
            if (iUpdateCellSend2 == 1) {
                u1hVarInvoke = dm6Var.invoke();
                break;
            }
            if (iUpdateCellSend2 == 2) {
                if (!zIsClosedForSend0) {
                    if (bohVar2 == null) {
                        bohVar2 = null;
                    }
                    if (bohVar2 != null) {
                        prepareSenderForSuspension(bohVar2, us1Var4, i4);
                    }
                    u1hVarInvoke = u1h.a;
                    break;
                }
                us1Var4.onSlotCleaned();
                u1hVarInvoke = dm6Var2.invoke();
                break;
            }
            if (iUpdateCellSend2 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iUpdateCellSend2 == 4) {
                if (j3 < getReceiversCounter$kotlinx_coroutines_core()) {
                    us1Var4.cleanPrev();
                }
                u1hVarInvoke = dm6Var2.invoke();
                break;
            } else {
                if (iUpdateCellSend2 == 5) {
                    us1Var4.cleanPrev();
                }
                us1Var3 = us1Var4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    public final Object sendOnNoWaiterSuspend(us1<E> us1Var, int i2, E e2, long j2, uy2<? super u1h> uy2Var) {
        Object objM3125constructorimpl;
        Object result;
        us1 us1Var2;
        mo1 orCreateCancellableContinuation = oo1.getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            int iUpdateCellSend = updateCellSend(us1Var, i2, e2, j2, orCreateCancellableContinuation, false);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
            } else {
                if (iUpdateCellSend != 1) {
                    if (iUpdateCellSend != 2) {
                        if (iUpdateCellSend != 4) {
                            if (iUpdateCellSend != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            us1Var.cleanPrev();
                            us1 us1Var3 = (us1) C.get(this);
                            while (true) {
                                long andIncrement = d.getAndIncrement(this);
                                long j3 = andIncrement & ue1.G;
                                boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
                                int i3 = ue1.b;
                                long j4 = j3 / ((long) i3);
                                int i4 = (int) (j3 % ((long) i3));
                                if (us1Var3.c != j4) {
                                    us1 us1VarFindSegmentSend = findSegmentSend(j4, us1Var3);
                                    if (us1VarFindSegmentSend != null) {
                                        us1Var2 = us1VarFindSegmentSend;
                                    } else if (zIsClosedForSend0) {
                                    }
                                } else {
                                    us1Var2 = us1Var3;
                                }
                                us1 us1Var4 = us1Var2;
                                int iUpdateCellSend2 = updateCellSend(us1Var2, i4, e2, j3, orCreateCancellableContinuation, zIsClosedForSend0);
                                if (iUpdateCellSend2 == 0) {
                                    us1Var4.cleanPrev();
                                    lpd.a aVar2 = lpd.b;
                                    objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
                                } else if (iUpdateCellSend2 == 1) {
                                    lpd.a aVar3 = lpd.b;
                                    objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
                                } else if (iUpdateCellSend2 == 2) {
                                    if (!zIsClosedForSend0) {
                                        mo1 mo1Var = orCreateCancellableContinuation != null ? orCreateCancellableContinuation : null;
                                        if (mo1Var == null) {
                                            break;
                                        }
                                        prepareSenderForSuspension(mo1Var, us1Var4, i4);
                                        break;
                                    }
                                    us1Var4.onSlotCleaned();
                                } else {
                                    if (iUpdateCellSend2 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iUpdateCellSend2 != 4) {
                                        if (iUpdateCellSend2 == 5) {
                                            us1Var4.cleanPrev();
                                        }
                                        us1Var3 = us1Var4;
                                    } else if (j3 < getReceiversCounter$kotlinx_coroutines_core()) {
                                        us1Var4.cleanPrev();
                                    }
                                }
                            }
                        } else if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                            us1Var.cleanPrev();
                        }
                        onClosedSendOnNoWaiterSuspend(e2, orCreateCancellableContinuation);
                        break;
                    } else {
                        prepareSenderForSuspension(orCreateCancellableContinuation, us1Var, i2);
                    }
                    result = orCreateCancellableContinuation.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(uy2Var);
                    }
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        return result;
                    }
                    return u1h.a;
                }
                lpd.a aVar4 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(u1h.a);
            }
            orCreateCancellableContinuation.resumeWith(objM3125constructorimpl);
            result = orCreateCancellableContinuation.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                return result;
            }
            return u1h.a;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    private final /* synthetic */ void setBufferEnd$volatile(long j2) {
        this.bufferEnd$volatile = j2;
    }

    private final /* synthetic */ void setBufferEndSegment$volatile(Object obj) {
        this.bufferEndSegment$volatile = obj;
    }

    private final /* synthetic */ void setCloseHandler$volatile(Object obj) {
        this.closeHandler$volatile = obj;
    }

    private final /* synthetic */ void setCompletedExpandBuffersAndPauseFlag$volatile(long j2) {
        this.completedExpandBuffersAndPauseFlag$volatile = j2;
    }

    private final /* synthetic */ void setReceiveSegment$volatile(Object obj) {
        this.receiveSegment$volatile = obj;
    }

    private final /* synthetic */ void setReceivers$volatile(long j2) {
        this.receivers$volatile = j2;
    }

    private final /* synthetic */ void setSendSegment$volatile(Object obj) {
        this.sendSegment$volatile = obj;
    }

    private final /* synthetic */ void setSendersAndCloseStatus$volatile(long j2) {
        this.sendersAndCloseStatus$volatile = j2;
    }

    private final /* synthetic */ void set_closeCause$volatile(Object obj) {
        this._closeCause$volatile = obj;
    }

    private final boolean shouldSendSuspend(long j2) {
        if (isClosedForSend0(j2)) {
            return false;
        }
        return !bufferOrRendezvousSend(j2 & ue1.G);
    }

    private final boolean tryResumeReceiver(Object obj, E e2) {
        if (obj instanceof oce) {
            return ((oce) obj).trySelect(this, e2);
        }
        if (obj instanceof aad) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            mo1<ts1<? extends E>> mo1Var = ((aad) obj).a;
            ts1 ts1VarM4511boximpl = ts1.m4511boximpl(ts1.b.m4526successJP2dKIU(e2));
            gm6<E, u1h> gm6Var = this.b;
            return ue1.tryResume0(mo1Var, ts1VarM4511boximpl, (an6) (gm6Var != null ? bindCancellationFunResult(gm6Var) : null));
        }
        if (obj instanceof a) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).tryResumeHasNext(e2);
        }
        if (obj instanceof ko1) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            ko1 ko1Var = (ko1) obj;
            gm6<E, u1h> gm6Var2 = this.b;
            return ue1.tryResume0(ko1Var, e2, (an6) (gm6Var2 != null ? bindCancellationFun(gm6Var2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final boolean tryResumeSender(Object obj, us1<E> us1Var, int i2) {
        if (obj instanceof ko1) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return ue1.a((ko1) obj, u1h.a, null, 2, null);
        }
        if (obj instanceof oce) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            atg atgVarTrySelectDetailed = ((nce) obj).trySelectDetailed(this, u1h.a);
            if (atgVarTrySelectDetailed == atg.REREGISTER) {
                us1Var.cleanElement$kotlinx_coroutines_core(i2);
            }
            return atgVarTrySelectDetailed == atg.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return ue1.a(((b) obj).getCont(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final /* synthetic */ void update$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, Long> gm6Var) {
        long j2;
        do {
            j2 = atomicLongFieldUpdater.get(obj);
        } while (!atomicLongFieldUpdater.compareAndSet(obj, j2, gm6Var.invoke(Long.valueOf(j2)).longValue()));
    }

    private final boolean updateCellExpandBuffer(us1<E> us1Var, int i2, long j2) {
        Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
        if (!(state$kotlinx_coroutines_core instanceof boh) || j2 < e.get(this) || !us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.i)) {
            return updateCellExpandBufferSlow(us1Var, i2, j2);
        }
        if (tryResumeSender(state$kotlinx_coroutines_core, us1Var, i2)) {
            us1Var.setState$kotlinx_coroutines_core(i2, ue1.f);
            return true;
        }
        us1Var.setState$kotlinx_coroutines_core(i2, ue1.l);
        us1Var.onCancelledRequest(i2, false);
        return false;
    }

    private final boolean updateCellExpandBufferSlow(us1<E> us1Var, int i2, long j2) {
        while (true) {
            Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
            if (state$kotlinx_coroutines_core instanceof boh) {
                if (j2 < e.get(this)) {
                    if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, new coh((boh) state$kotlinx_coroutines_core))) {
                        return true;
                    }
                } else if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.i)) {
                    if (tryResumeSender(state$kotlinx_coroutines_core, us1Var, i2)) {
                        us1Var.setState$kotlinx_coroutines_core(i2, ue1.f);
                        return true;
                    }
                    us1Var.setState$kotlinx_coroutines_core(i2, ue1.l);
                    us1Var.onCancelledRequest(i2, false);
                    return false;
                }
            } else {
                if (state$kotlinx_coroutines_core == ue1.l) {
                    return false;
                }
                if (state$kotlinx_coroutines_core == null) {
                    if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.g)) {
                        return true;
                    }
                } else {
                    if (state$kotlinx_coroutines_core == ue1.f || state$kotlinx_coroutines_core == ue1.j || state$kotlinx_coroutines_core == ue1.k || state$kotlinx_coroutines_core == ue1.m || state$kotlinx_coroutines_core == ue1.getCHANNEL_CLOSED()) {
                        return true;
                    }
                    if (state$kotlinx_coroutines_core != ue1.h) {
                        throw new IllegalStateException(("Unexpected cell state: " + state$kotlinx_coroutines_core).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateCellReceive(us1<E> us1Var, int i2, long j2, Object obj) {
        Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
        if (state$kotlinx_coroutines_core == null) {
            if (j2 >= (d.get(this) & ue1.G)) {
                if (obj == null) {
                    return ue1.p;
                }
                if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, obj)) {
                    expandBuffer();
                    return ue1.o;
                }
            }
        } else if (state$kotlinx_coroutines_core == ue1.f && us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.k)) {
            expandBuffer();
            return us1Var.retrieveElement$kotlinx_coroutines_core(i2);
        }
        return updateCellReceiveSlow(us1Var, i2, j2, obj);
    }

    private final Object updateCellReceiveSlow(us1<E> us1Var, int i2, long j2, Object obj) {
        while (true) {
            Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
            if (state$kotlinx_coroutines_core == null || state$kotlinx_coroutines_core == ue1.g) {
                if (j2 < (d.get(this) & ue1.G)) {
                    if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.j)) {
                        expandBuffer();
                        return ue1.q;
                    }
                } else {
                    if (obj == null) {
                        return ue1.p;
                    }
                    if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, obj)) {
                        expandBuffer();
                        return ue1.o;
                    }
                }
            } else {
                if (state$kotlinx_coroutines_core != ue1.f) {
                    if (state$kotlinx_coroutines_core != ue1.l && state$kotlinx_coroutines_core != ue1.j) {
                        if (state$kotlinx_coroutines_core == ue1.getCHANNEL_CLOSED()) {
                            expandBuffer();
                            return ue1.q;
                        }
                        if (state$kotlinx_coroutines_core != ue1.i && us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.h)) {
                            boolean z = state$kotlinx_coroutines_core instanceof coh;
                            if (z) {
                                state$kotlinx_coroutines_core = ((coh) state$kotlinx_coroutines_core).a;
                            }
                            if (tryResumeSender(state$kotlinx_coroutines_core, us1Var, i2)) {
                                us1Var.setState$kotlinx_coroutines_core(i2, ue1.k);
                                expandBuffer();
                                return us1Var.retrieveElement$kotlinx_coroutines_core(i2);
                            }
                            us1Var.setState$kotlinx_coroutines_core(i2, ue1.l);
                            us1Var.onCancelledRequest(i2, false);
                            if (z) {
                                expandBuffer();
                            }
                            return ue1.q;
                        }
                    }
                    return ue1.q;
                }
                if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.k)) {
                    expandBuffer();
                    return us1Var.retrieveElement$kotlinx_coroutines_core(i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int updateCellSend(us1<E> us1Var, int i2, E e2, long j2, Object obj, boolean z) {
        us1Var.storeElement$kotlinx_coroutines_core(i2, e2);
        if (z) {
            return updateCellSendSlow(us1Var, i2, e2, j2, obj, z);
        }
        Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
        if (state$kotlinx_coroutines_core == null) {
            if (bufferOrRendezvousSend(j2)) {
                if (us1Var.casState$kotlinx_coroutines_core(i2, null, ue1.f)) {
                    return 1;
                }
            } else {
                if (obj == null) {
                    return 3;
                }
                if (us1Var.casState$kotlinx_coroutines_core(i2, null, obj)) {
                    return 2;
                }
            }
        } else if (state$kotlinx_coroutines_core instanceof boh) {
            us1Var.cleanElement$kotlinx_coroutines_core(i2);
            if (tryResumeReceiver(state$kotlinx_coroutines_core, e2)) {
                us1Var.setState$kotlinx_coroutines_core(i2, ue1.k);
                k();
                return 0;
            }
            if (us1Var.getAndSetState$kotlinx_coroutines_core(i2, ue1.m) != ue1.m) {
                us1Var.onCancelledRequest(i2, true);
            }
            return 5;
        }
        return updateCellSendSlow(us1Var, i2, e2, j2, obj, z);
    }

    private final int updateCellSendSlow(us1<E> us1Var, int i2, E e2, long j2, Object obj, boolean z) {
        while (true) {
            Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i2);
            if (state$kotlinx_coroutines_core == null) {
                if (!bufferOrRendezvousSend(j2) || z) {
                    if (z) {
                        if (us1Var.casState$kotlinx_coroutines_core(i2, null, ue1.l)) {
                            us1Var.onCancelledRequest(i2, false);
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (us1Var.casState$kotlinx_coroutines_core(i2, null, obj)) {
                            return 2;
                        }
                    }
                } else if (us1Var.casState$kotlinx_coroutines_core(i2, null, ue1.f)) {
                    return 1;
                }
            } else {
                if (state$kotlinx_coroutines_core != ue1.g) {
                    if (state$kotlinx_coroutines_core == ue1.m) {
                        us1Var.cleanElement$kotlinx_coroutines_core(i2);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == ue1.j) {
                        us1Var.cleanElement$kotlinx_coroutines_core(i2);
                        return 5;
                    }
                    if (state$kotlinx_coroutines_core == ue1.getCHANNEL_CLOSED()) {
                        us1Var.cleanElement$kotlinx_coroutines_core(i2);
                        completeCloseOrCancel();
                        return 4;
                    }
                    us1Var.cleanElement$kotlinx_coroutines_core(i2);
                    if (state$kotlinx_coroutines_core instanceof coh) {
                        state$kotlinx_coroutines_core = ((coh) state$kotlinx_coroutines_core).a;
                    }
                    if (tryResumeReceiver(state$kotlinx_coroutines_core, e2)) {
                        us1Var.setState$kotlinx_coroutines_core(i2, ue1.k);
                        k();
                        return 0;
                    }
                    if (us1Var.getAndSetState$kotlinx_coroutines_core(i2, ue1.m) != ue1.m) {
                        us1Var.onCancelledRequest(i2, true);
                    }
                    return 5;
                }
                if (us1Var.casState$kotlinx_coroutines_core(i2, state$kotlinx_coroutines_core, ue1.f)) {
                    return 1;
                }
            }
        }
    }

    private final void updateReceiversCounterIfLower(long j2) {
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j2) {
                return;
            }
        } while (!e.compareAndSet(this, j3, j2));
    }

    private final void updateSendersCounterIfLower(long j2) {
        long j3;
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            j4 = ue1.G & j3;
            if (j4 >= j2) {
                return;
            }
        } while (!d.compareAndSet(this, j3, ue1.constructSendersAndCloseStatus(j4, (int) (j3 >> 60))));
    }

    @Override // defpackage.bad
    public final boolean cancel(@k1b Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public boolean cancelImpl$kotlinx_coroutines_core(@k1b Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return d(th, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkSegmentStructureInvariants() {
        if (isRendezvousOrUnlimited()) {
            if (H.get(this) != ue1.a) {
                throw new IllegalStateException(("bufferEndSegment must be NULL_SEGMENT for rendezvous and unlimited channels; they do not manipulate it.\nChannel state: " + this).toString());
            }
        } else if (((us1) F.get(this)).c > ((us1) H.get(this)).c) {
            throw new IllegalStateException(("bufferEndSegment should not have lower id than receiveSegment.\nChannel state: " + this).toString());
        }
        List listListOf = t82.listOf((Object[]) new us1[]{F.get(this), C.get(this), H.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((us1) obj) != ue1.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((us1) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((us1) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        us1 us1Var = (us1) next;
        if (us1Var.getPrev() != 0) {
            throw new IllegalStateException(("All processed segments should be unreachable from the data structure, but the `prev` link of the leftmost segment is non-null.\nChannel state: " + this).toString());
        }
        while (us1Var.getNext() != 0) {
            S next3 = us1Var.getNext();
            t08.checkNotNull(next3);
            if (((us1) next3).getPrev() != 0) {
                S next4 = us1Var.getNext();
                t08.checkNotNull(next4);
                if (((us1) next4).getPrev() != us1Var) {
                    throw new IllegalStateException(("The `segment.next.prev === segment` invariant is violated.\nChannel state: " + this).toString());
                }
            }
            int i2 = ue1.b;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i4);
                if (!t08.areEqual(state$kotlinx_coroutines_core, ue1.f) && !(state$kotlinx_coroutines_core instanceof boh)) {
                    if (t08.areEqual(state$kotlinx_coroutines_core, ue1.m) || t08.areEqual(state$kotlinx_coroutines_core, ue1.l) || t08.areEqual(state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                        if (us1Var.getElement$kotlinx_coroutines_core(i4) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i3++;
                    } else {
                        if (!t08.areEqual(state$kotlinx_coroutines_core, ue1.j) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.k)) {
                            throw new IllegalStateException(("Unexpected segment cell state: " + state$kotlinx_coroutines_core + ".\nChannel state: " + this).toString());
                        }
                        if (us1Var.getElement$kotlinx_coroutines_core(i4) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                    }
                }
            }
            if (i3 == ue1.b && us1Var != F.get(this) && us1Var != C.get(this) && us1Var != H.get(this)) {
                throw new IllegalStateException(("Logically removed segment is reachable.\nChannel state: " + this).toString());
            }
            S next5 = us1Var.getNext();
            t08.checkNotNull(next5);
            us1Var = (us1) next5;
        }
    }

    @Override // defpackage.pfe
    public boolean close(@k1b Throwable th) {
        return d(th, false);
    }

    public boolean d(@k1b Throwable th, boolean z) {
        if (z) {
            markCancellationStarted();
        }
        boolean zA = j4.a(L, this, ue1.A, th);
        if (z) {
            markCancelled();
        } else {
            markClosed();
        }
        completeCloseOrCancel();
        j();
        if (zA) {
            invokeCloseHandler();
        }
        return zA;
    }

    public final void e(long j2) {
        o0h o0hVarCallUndeliveredElementCatchingException$default;
        us1<E> us1Var = (us1) F.get(this);
        while (true) {
            long j3 = e.get(this);
            if (j2 < Math.max(((long) this.a) + j3, getBufferEndCounter())) {
                return;
            }
            if (e.compareAndSet(this, j3, j3 + 1)) {
                int i2 = ue1.b;
                long j4 = j3 / ((long) i2);
                int i3 = (int) (j3 % ((long) i2));
                if (us1Var.c != j4) {
                    us1<E> us1VarFindSegmentReceive = findSegmentReceive(j4, us1Var);
                    if (us1VarFindSegmentReceive == null) {
                        continue;
                    } else {
                        us1Var = us1VarFindSegmentReceive;
                    }
                }
                Object objUpdateCellReceive = updateCellReceive(us1Var, i3, j3, null);
                if (objUpdateCellReceive != ue1.q) {
                    us1Var.cleanPrev();
                    gm6<E, u1h> gm6Var = this.b;
                    if (gm6Var != null && (o0hVarCallUndeliveredElementCatchingException$default = bob.callUndeliveredElementCatchingException$default(gm6Var, objUpdateCellReceive, null, 2, null)) != null) {
                        throw o0hVarCallUndeliveredElementCatchingException$default;
                    }
                } else if (j3 < getSendersCounter$kotlinx_coroutines_core()) {
                    us1Var.cleanPrev();
                }
            }
        }
    }

    @k1b
    public final Throwable f() {
        return (Throwable) L.get(this);
    }

    @dza
    public final Throwable g() {
        Throwable thF = f();
        return thF == null ? new o32(ws1.a) : thF;
    }

    @Override // defpackage.bad
    @dza
    public ice<E> getOnReceive() {
        e eVar = e.a;
        t08.checkNotNull(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(eVar, 3);
        f fVar = f.a;
        t08.checkNotNull(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new jce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(fVar, 3), this.c);
    }

    @Override // defpackage.bad
    @dza
    public ice<ts1<E>> getOnReceiveCatching() {
        g gVar = g.a;
        t08.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(gVar, 3);
        h hVar = h.a;
        t08.checkNotNull(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new jce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(hVar, 3), this.c);
    }

    @Override // defpackage.bad
    @dza
    public ice<E> getOnReceiveOrNull() {
        i iVar = i.a;
        t08.checkNotNull(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(iVar, 3);
        j jVar = j.a;
        t08.checkNotNull(jVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new jce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(jVar, 3), this.c);
    }

    @Override // defpackage.pfe
    @dza
    public kce<E, te1<E>> getOnSend() {
        k kVar = k.a;
        t08.checkNotNull(kVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(kVar, 3);
        l lVar = l.a;
        t08.checkNotNull(lVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new lce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(lVar, 3), null, 8, null);
    }

    public final long getReceiversCounter$kotlinx_coroutines_core() {
        return e.get(this);
    }

    public final long getSendersCounter$kotlinx_coroutines_core() {
        return d.get(this) & ue1.G;
    }

    public final boolean hasElements$kotlinx_coroutines_core() {
        while (true) {
            us1<E> us1VarFindSegmentReceive = (us1) F.get(this);
            long receiversCounter$kotlinx_coroutines_core = getReceiversCounter$kotlinx_coroutines_core();
            if (getSendersCounter$kotlinx_coroutines_core() <= receiversCounter$kotlinx_coroutines_core) {
                return false;
            }
            int i2 = ue1.b;
            long j2 = receiversCounter$kotlinx_coroutines_core / ((long) i2);
            if (us1VarFindSegmentReceive.c == j2 || (us1VarFindSegmentReceive = findSegmentReceive(j2, us1VarFindSegmentReceive)) != null) {
                us1VarFindSegmentReceive.cleanPrev();
                if (isCellNonEmpty(us1VarFindSegmentReceive, (int) (receiversCounter$kotlinx_coroutines_core % ((long) i2)), receiversCounter$kotlinx_coroutines_core)) {
                    return true;
                }
                e.compareAndSet(this, receiversCounter$kotlinx_coroutines_core, 1 + receiversCounter$kotlinx_coroutines_core);
            } else if (((us1) F.get(this)).c < j2) {
                return false;
            }
        }
    }

    public boolean i() {
        return false;
    }

    @Override // defpackage.pfe
    public void invokeOnClose(@dza gm6<? super Throwable, u1h> gm6Var) {
        if (j4.a(M, this, null, gm6Var)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = M;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != ue1.y) {
                if (obj == ue1.z) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!j4.a(M, this, ue1.y, ue1.z));
        gm6Var.invoke(f());
    }

    @Override // defpackage.bad
    public boolean isClosedForReceive() {
        return isClosedForReceive0(d.get(this));
    }

    @Override // defpackage.pfe
    public boolean isClosedForSend() {
        return isClosedForSend0(d.get(this));
    }

    @Override // defpackage.bad
    public boolean isEmpty() {
        if (isClosedForReceive() || hasElements$kotlinx_coroutines_core()) {
            return false;
        }
        return !isClosedForReceive();
    }

    @Override // defpackage.bad
    @dza
    public ls1<E> iterator() {
        return new a();
    }

    public void j() {
    }

    public void k() {
    }

    public void l() {
    }

    @Override // defpackage.pfe
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @bkd(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(E e2) {
        return zr1.a.offer(this, e2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(@dza oce<?> oceVar, @k1b Object obj) throws IllegalAccessException, InvocationTargetException {
        us1 us1Var = (us1) C.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = ue1.G & andIncrement;
            boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var.c != j3) {
                us1 us1VarFindSegmentSend = findSegmentSend(j3, us1Var);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    break;
                }
            }
            int iUpdateCellSend = updateCellSend(us1Var, i3, obj, j2, oceVar, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
            } else if (iUpdateCellSend != 1) {
                if (iUpdateCellSend == 2) {
                    if (zIsClosedForSend0) {
                        us1Var.onSlotCleaned();
                        break;
                    }
                    boh bohVar = oceVar instanceof boh ? (boh) oceVar : null;
                    if (bohVar != null) {
                        prepareSenderForSuspension(bohVar, us1Var, i3);
                        return;
                    }
                    return;
                }
                if (iUpdateCellSend == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iUpdateCellSend == 4) {
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        break;
                    }
                    us1Var.cleanPrev();
                    break;
                } else if (iUpdateCellSend == 5) {
                    us1Var.cleanPrev();
                }
            }
            oceVar.selectInRegistrationPhase(u1h.a);
            return;
        }
        onClosedSelectOnSend(obj, oceVar);
    }

    @Override // defpackage.bad
    @qz3(level = uz3.ERROR, message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation", replaceWith = @bkd(expression = "tryReceive().getOrNull()", imports = {}))
    @k1b
    public E poll() {
        return (E) zr1.a.poll(this);
    }

    @Override // defpackage.bad
    @k1b
    public Object receive(@dza uy2<? super E> uy2Var) {
        return m(this, uy2Var);
    }

    @Override // defpackage.bad
    @k1b
    /* JADX INFO: renamed from: receiveCatching-JP2dKIU */
    public Object mo877receiveCatchingJP2dKIU(@dza uy2<? super ts1<? extends E>> uy2Var) {
        return n(this, uy2Var);
    }

    @Override // defpackage.bad
    @qz3(level = uz3.ERROR, message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation", replaceWith = @bkd(expression = "receiveCatching().getOrNull()", imports = {}))
    @zb9
    @k1b
    public Object receiveOrNull(@dza uy2<? super E> uy2Var) {
        return zr1.a.receiveOrNull(this, uy2Var);
    }

    @Override // defpackage.pfe
    @k1b
    public Object send(E e2, @dza uy2<? super u1h> uy2Var) {
        return q(this, e2, uy2Var);
    }

    @k1b
    public Object sendBroadcast$kotlinx_coroutines_core(E e2, @dza uy2<? super Boolean> uy2Var) {
        return r(this, e2, uy2Var);
    }

    public boolean shouldSendSuspend$kotlinx_coroutines_core() {
        return shouldSendSuspend(d.get(this));
    }

    @dza
    public final Object t(E e2) {
        us1 us1Var;
        Object obj = ue1.f;
        us1 us1Var2 = (us1) C.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentSend = findSegmentSend(j3, us1Var2);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    return ts1.b.m4524closedJP2dKIU(g());
                }
            } else {
                us1Var = us1Var2;
            }
            int iUpdateCellSend = updateCellSend(us1Var, i3, e2, j2, obj, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
                return ts1.b.m4526successJP2dKIU(u1h.a);
            }
            if (iUpdateCellSend == 1) {
                return ts1.b.m4526successJP2dKIU(u1h.a);
            }
            if (iUpdateCellSend == 2) {
                if (zIsClosedForSend0) {
                    us1Var.onSlotCleaned();
                    return ts1.b.m4524closedJP2dKIU(g());
                }
                boh bohVar = obj instanceof boh ? (boh) obj : null;
                if (bohVar != null) {
                    prepareSenderForSuspension(bohVar, us1Var, i3);
                }
                e((us1Var.c * ((long) i2)) + ((long) i3));
                return ts1.b.m4526successJP2dKIU(u1h.a);
            }
            if (iUpdateCellSend == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iUpdateCellSend == 4) {
                if (j2 < getReceiversCounter$kotlinx_coroutines_core()) {
                    us1Var.cleanPrev();
                }
                return ts1.b.m4524closedJP2dKIU(g());
            }
            if (iUpdateCellSend == 5) {
                us1Var.cleanPrev();
            }
            us1Var2 = us1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + g2.g);
        sb.append("data=[");
        int i3 = 0;
        List listListOf = t82.listOf((Object[]) new us1[]{F.get(this), C.get(this), H.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((us1) obj) != ue1.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((us1) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((us1) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        us1 us1Var = (us1) next;
        long receiversCounter$kotlinx_coroutines_core = getReceiversCounter$kotlinx_coroutines_core();
        long sendersCounter$kotlinx_coroutines_core = getSendersCounter$kotlinx_coroutines_core();
        loop2: while (true) {
            int i4 = ue1.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j4 = (us1Var.c * ((long) ue1.b)) + ((long) i5);
                if (j4 >= sendersCounter$kotlinx_coroutines_core && j4 >= receiversCounter$kotlinx_coroutines_core) {
                    break loop2;
                }
                Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i5);
                Object element$kotlinx_coroutines_core = us1Var.getElement$kotlinx_coroutines_core(i5);
                if (state$kotlinx_coroutines_core instanceof ko1) {
                    string = (j4 >= receiversCounter$kotlinx_coroutines_core || j4 < sendersCounter$kotlinx_coroutines_core) ? (j4 >= sendersCounter$kotlinx_coroutines_core || j4 < receiversCounter$kotlinx_coroutines_core) ? "cont" : "send" : "receive";
                } else if (state$kotlinx_coroutines_core instanceof oce) {
                    string = (j4 >= receiversCounter$kotlinx_coroutines_core || j4 < sendersCounter$kotlinx_coroutines_core) ? (j4 >= sendersCounter$kotlinx_coroutines_core || j4 < receiversCounter$kotlinx_coroutines_core) ? "select" : "onSend" : "onReceive";
                } else if (state$kotlinx_coroutines_core instanceof aad) {
                    string = "receiveCatching";
                } else if (state$kotlinx_coroutines_core instanceof b) {
                    string = "sendBroadcast";
                } else if (state$kotlinx_coroutines_core instanceof coh) {
                    string = "EB(" + state$kotlinx_coroutines_core + ')';
                } else if (t08.areEqual(state$kotlinx_coroutines_core, ue1.h) || t08.areEqual(state$kotlinx_coroutines_core, ue1.i)) {
                    string = "resuming_sender";
                } else {
                    if (state$kotlinx_coroutines_core != null && !t08.areEqual(state$kotlinx_coroutines_core, ue1.g) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.k) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.j) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.m) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.l) && !t08.areEqual(state$kotlinx_coroutines_core, ue1.getCHANNEL_CLOSED())) {
                        string = state$kotlinx_coroutines_core.toString();
                    }
                }
                if (element$kotlinx_coroutines_core != null) {
                    sb.append('(' + string + g2.g + element$kotlinx_coroutines_core + "),");
                } else {
                    sb.append(string + g2.g);
                }
            }
            us1Var = (us1) us1Var.getNext();
            if (us1Var == null) {
                break;
            }
            i3 = 0;
        }
        if (gmf.last(sb) == ',') {
            t08.checkNotNullExpressionValue(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final String toStringDebug$kotlinx_coroutines_core() {
        String strValueOf;
        StringBuilder sb = new StringBuilder();
        sb.append("S=" + getSendersCounter$kotlinx_coroutines_core() + ",R=" + getReceiversCounter$kotlinx_coroutines_core() + ",B=" + getBufferEndCounter() + ",B'=" + m.get(this) + ",C=" + ((int) (d.get(this) >> 60)) + g2.g);
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 1) {
            sb.append("CANCELLATION_STARTED,");
        } else if (i2 == 2) {
            sb.append("CLOSED,");
        } else if (i2 == 3) {
            sb.append("CANCELLED,");
        }
        sb.append("SEND_SEGM=" + aj3.getHexAddress(C.get(this)) + ",RCV_SEGM=" + aj3.getHexAddress(F.get(this)));
        if (!isRendezvousOrUnlimited()) {
            sb.append(",EB_SEGM=" + aj3.getHexAddress(H.get(this)));
        }
        sb.append(ou6.a.d);
        List listListOf = t82.listOf((Object[]) new us1[]{F.get(this), C.get(this), H.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((us1) obj) != ue1.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((us1) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((us1) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        us1 us1Var = (us1) next;
        do {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aj3.getHexAddress(us1Var));
            sb2.append("=[");
            sb2.append(us1Var.isRemoved() ? "*" : "");
            sb2.append(us1Var.c);
            sb2.append(",prev=");
            us1 us1Var2 = (us1) us1Var.getPrev();
            sb2.append(us1Var2 != null ? aj3.getHexAddress(us1Var2) : null);
            sb2.append(g2.g);
            sb.append(sb2.toString());
            int i3 = ue1.b;
            for (int i4 = 0; i4 < i3; i4++) {
                Object state$kotlinx_coroutines_core = us1Var.getState$kotlinx_coroutines_core(i4);
                Object element$kotlinx_coroutines_core = us1Var.getElement$kotlinx_coroutines_core(i4);
                if (state$kotlinx_coroutines_core instanceof ko1) {
                    strValueOf = "cont";
                } else if (state$kotlinx_coroutines_core instanceof oce) {
                    strValueOf = "select";
                } else if (state$kotlinx_coroutines_core instanceof aad) {
                    strValueOf = "receiveCatching";
                } else if (state$kotlinx_coroutines_core instanceof b) {
                    strValueOf = "send(broadcast)";
                } else if (state$kotlinx_coroutines_core instanceof coh) {
                    strValueOf = "EB(" + state$kotlinx_coroutines_core + ')';
                } else {
                    strValueOf = String.valueOf(state$kotlinx_coroutines_core);
                }
                sb.append(g2.k + i4 + "]=(" + strValueOf + g2.g + element$kotlinx_coroutines_core + "),");
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("next=");
            us1 us1Var3 = (us1) us1Var.getNext();
            sb3.append(us1Var3 != null ? aj3.getHexAddress(us1Var3) : null);
            sb3.append("]  ");
            sb.append(sb3.toString());
            us1Var = (us1) us1Var.getNext();
        } while (us1Var != null);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bad
    @dza
    /* JADX INFO: renamed from: tryReceive-PtdJZtk */
    public Object mo878tryReceivePtdJZtk() {
        us1 us1Var;
        long j2 = e.get(this);
        long j3 = d.get(this);
        if (isClosedForReceive0(j3)) {
            return ts1.b.m4524closedJP2dKIU(f());
        }
        if (j2 >= (j3 & ue1.G)) {
            return ts1.b.m4525failurePtdJZtk();
        }
        Object obj = ue1.m;
        us1 us1Var2 = (us1) getReceiveSegment$volatile$FU().get(this);
        while (!isClosedForReceive()) {
            long andIncrement = getReceivers$volatile$FU().getAndIncrement(this);
            int i2 = ue1.b;
            long j4 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (us1Var2.c != j4) {
                us1 us1VarFindSegmentReceive = findSegmentReceive(j4, us1Var2);
                if (us1VarFindSegmentReceive == null) {
                    continue;
                } else {
                    us1Var = us1VarFindSegmentReceive;
                }
            } else {
                us1Var = us1Var2;
            }
            Object objUpdateCellReceive = updateCellReceive(us1Var, i3, andIncrement, obj);
            if (objUpdateCellReceive == ue1.o) {
                boh bohVar = obj instanceof boh ? (boh) obj : null;
                if (bohVar != null) {
                    prepareReceiverForSuspension(bohVar, us1Var, i3);
                }
                waitExpandBufferCompletion$kotlinx_coroutines_core(andIncrement);
                us1Var.onSlotCleaned();
                return ts1.b.m4525failurePtdJZtk();
            }
            if (objUpdateCellReceive != ue1.q) {
                if (objUpdateCellReceive == ue1.p) {
                    throw new IllegalStateException("unexpected");
                }
                us1Var.cleanPrev();
                return ts1.b.m4526successJP2dKIU(objUpdateCellReceive);
            }
            if (andIncrement < getSendersCounter$kotlinx_coroutines_core()) {
                us1Var.cleanPrev();
            }
            us1Var2 = us1Var;
        }
        return ts1.b.m4524closedJP2dKIU(f());
    }

    @Override // defpackage.pfe
    @dza
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo1088trySendJP2dKIU(E e2) {
        us1 us1Var;
        if (shouldSendSuspend(d.get(this))) {
            return ts1.b.m4525failurePtdJZtk();
        }
        Object obj = ue1.l;
        us1 us1Var2 = (us1) C.get(this);
        while (true) {
            long andIncrement = d.getAndIncrement(this);
            long j2 = andIncrement & ue1.G;
            boolean zIsClosedForSend0 = isClosedForSend0(andIncrement);
            int i2 = ue1.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (us1Var2.c != j3) {
                us1 us1VarFindSegmentSend = findSegmentSend(j3, us1Var2);
                if (us1VarFindSegmentSend != null) {
                    us1Var = us1VarFindSegmentSend;
                } else if (zIsClosedForSend0) {
                    break;
                }
            } else {
                us1Var = us1Var2;
            }
            int iUpdateCellSend = updateCellSend(us1Var, i3, e2, j2, obj, zIsClosedForSend0);
            if (iUpdateCellSend == 0) {
                us1Var.cleanPrev();
            } else if (iUpdateCellSend != 1) {
                if (iUpdateCellSend == 2) {
                    if (zIsClosedForSend0) {
                        us1Var.onSlotCleaned();
                        break;
                    }
                    boh bohVar = obj instanceof boh ? (boh) obj : null;
                    if (bohVar != null) {
                        prepareSenderForSuspension(bohVar, us1Var, i3);
                    }
                    us1Var.onSlotCleaned();
                    return ts1.b.m4525failurePtdJZtk();
                }
                if (iUpdateCellSend == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iUpdateCellSend == 4) {
                    if (j2 >= getReceiversCounter$kotlinx_coroutines_core()) {
                        break;
                    }
                    us1Var.cleanPrev();
                    break;
                }
                if (iUpdateCellSend == 5) {
                    us1Var.cleanPrev();
                }
                us1Var2 = us1Var;
            }
            return ts1.b.m4526successJP2dKIU(u1h.a);
        }
        return ts1.b.m4524closedJP2dKIU(g());
    }

    public final void waitExpandBufferCompletion$kotlinx_coroutines_core(long j2) {
        long j3;
        long j4;
        if (isRendezvousOrUnlimited()) {
            return;
        }
        while (getBufferEndCounter() <= j2) {
        }
        int i2 = ue1.c;
        for (int i3 = 0; i3 < i2; i3++) {
            long bufferEndCounter = getBufferEndCounter();
            if (bufferEndCounter == (m.get(this) & 4611686018427387903L) && bufferEndCounter == getBufferEndCounter()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = m;
        do {
            j3 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, ue1.constructEBCompletedAndPauseFlag(j3 & 4611686018427387903L, true)));
        while (true) {
            long bufferEndCounter2 = getBufferEndCounter();
            long j5 = m.get(this);
            long j6 = j5 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j5) != 0;
            if (bufferEndCounter2 == j6 && bufferEndCounter2 == getBufferEndCounter()) {
                break;
            } else if (!z) {
                m.compareAndSet(this, j5, ue1.constructEBCompletedAndPauseFlag(j6, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = m;
        do {
            j4 = atomicLongFieldUpdater2.get(this);
        } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, ue1.constructEBCompletedAndPauseFlag(j4 & 4611686018427387903L, false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final bc8<u1h> bindCancellationFun(gm6<? super E, u1h> gm6Var) {
        return new c(this);
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    @Override // defpackage.bad
    public final void cancel() {
        cancelImpl$kotlinx_coroutines_core(null);
    }

    @Override // defpackage.bad
    public final void cancel(@k1b CancellationException cancellationException) {
        cancelImpl$kotlinx_coroutines_core(cancellationException);
    }

    public /* synthetic */ te1(int i2, gm6 gm6Var, int i3, oo3 oo3Var) {
        this(i2, (i3 & 2) != 0 ? null : gm6Var);
    }
}
