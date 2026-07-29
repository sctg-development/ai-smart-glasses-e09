package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 7 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 8 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n+ 9 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1583:1\n732#1,3:1587\n361#1,2:1597\n363#1,5:1602\n368#1,5:1608\n373#1,2:1616\n361#1,2:1618\n363#1,5:1623\n368#1,5:1629\n373#1,2:1637\n169#1,2:1645\n734#1:1647\n536#1:1648\n169#1,2:1649\n537#1,15:1651\n169#1,2:1666\n169#1,2:1668\n169#1,2:1681\n732#1,3:1683\n732#1,3:1686\n169#1,2:1689\n732#1,3:1691\n169#1,2:1694\n169#1,2:1698\n169#1,2:1700\n536#1:1704\n169#1,2:1705\n537#1,15:1707\n1#2:1584\n1#2:1607\n1#2:1628\n27#3:1585\n27#3:1696\n27#3:1702\n16#4:1586\n16#4:1697\n16#4:1703\n295#5,2:1590\n295#5,2:1592\n22#6:1594\n159#7:1595\n159#7:1596\n149#7,4:1722\n275#8,3:1599\n278#8,3:1613\n275#8,3:1620\n278#8,3:1634\n275#8,6:1639\n351#9,11:1670\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n241#1:1587,3\n324#1:1597,2\n324#1:1602,5\n324#1:1608,5\n324#1:1616,2\n357#1:1618,2\n357#1:1623,5\n357#1:1629,5\n357#1:1637,2\n377#1:1645,2\n422#1:1647\n468#1:1648\n468#1:1649,2\n468#1:1651,15\n536#1:1666,2\n579#1:1668,2\n621#1:1681,2\n648#1:1683,3\n657#1:1686,3\n721#1:1689,2\n750#1:1691,3\n763#1:1694,2\n836#1:1698,2\n858#1:1700,2\n1023#1:1704\n1023#1:1705,2\n1023#1:1707,15\n324#1:1607\n357#1:1628\n204#1:1585\n766#1:1696\n911#1:1702\n204#1:1586\n766#1:1697\n911#1:1703\n252#1:1590,2\n256#1:1592,2\n264#1:1594\n270#1:1595\n272#1:1596\n1327#1:1722,4\n324#1:1599,3\n324#1:1613,3\n357#1:1620,3\n357#1:1634,3\n362#1:1639,6\n585#1:1670,11\n*E\n"})
@qz3(level = uz3.ERROR, message = "This is internal API and may be removed in the future releases")
public class b78 implements s68, uw1, k0c {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(b78.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(b78.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    @p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$AwaitContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    public static final class a<T> extends mo1<T> {

        @dza
        public final b78 F;

        public a(@dza uy2<? super T> uy2Var, @dza b78 b78Var) {
            super(uy2Var, 1);
            this.F = b78Var;
        }

        @Override // defpackage.mo1
        @dza
        public String b() {
            return "AwaitContinuation";
        }

        @Override // defpackage.mo1
        @dza
        public Throwable getContinuationCancellationCause(@dza s68 s68Var) {
            Throwable rootCause;
            Object state$kotlinx_coroutines_core = this.F.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof c) || (rootCause = ((c) state$kotlinx_coroutines_core).getRootCause()) == null) {
                return state$kotlinx_coroutines_core instanceof xi2 ? ((xi2) state$kotlinx_coroutines_core).a : s68Var.getCancellationException();
            }
            return rootCause;
        }
    }

    public static final class b extends a78 {

        @k1b
        public final Object C;

        @dza
        public final b78 e;

        @dza
        public final c f;

        @dza
        public final tw1 m;

        public b(@dza b78 b78Var, @dza c cVar, @dza tw1 tw1Var, @k1b Object obj) {
            this.e = b78Var;
            this.f = cVar;
            this.m = tw1Var;
            this.C = obj;
        }

        @Override // defpackage.a78
        public boolean getOnCancelling() {
            return false;
        }

        @Override // defpackage.a78
        public void invoke(@k1b Throwable th) {
            this.e.continueCompleting(this.f, this.m, this.C);
        }
    }

    @p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$Finishing\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1583:1\n1#2:1584\n*E\n"})
    public static final class c implements tm7 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        @dza
        public final sxa a;

        public c(@dza sxa sxaVar, boolean z, @k1b Throwable th) {
            this.a = sxaVar;
            this._isCompleting$volatile = z ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> allocateList() {
            return new ArrayList<>(4);
        }

        private final Object getExceptionsHolder() {
            return d.get(this);
        }

        private final /* synthetic */ Object get_exceptionsHolder$volatile() {
            return this._exceptionsHolder$volatile;
        }

        private final /* synthetic */ int get_isCompleting$volatile() {
            return this._isCompleting$volatile;
        }

        private final /* synthetic */ Object get_rootCause$volatile() {
            return this._rootCause$volatile;
        }

        private final void setExceptionsHolder(Object obj) {
            d.set(this, obj);
        }

        private final /* synthetic */ void set_exceptionsHolder$volatile(Object obj) {
            this._exceptionsHolder$volatile = obj;
        }

        private final /* synthetic */ void set_isCompleting$volatile(int i) {
            this._isCompleting$volatile = i;
        }

        private final /* synthetic */ void set_rootCause$volatile(Object obj) {
            this._rootCause$volatile = obj;
        }

        public final void addExceptionLocked(@dza Throwable th) {
            Throwable rootCause = getRootCause();
            if (rootCause == null) {
                setRootCause(th);
                return;
            }
            if (th == rootCause) {
                return;
            }
            Object exceptionsHolder = getExceptionsHolder();
            if (exceptionsHolder == null) {
                setExceptionsHolder(th);
                return;
            }
            if (exceptionsHolder instanceof Throwable) {
                if (th == exceptionsHolder) {
                    return;
                }
                ArrayList<Throwable> arrayListAllocateList = allocateList();
                arrayListAllocateList.add(exceptionsHolder);
                arrayListAllocateList.add(th);
                setExceptionsHolder(arrayListAllocateList);
                return;
            }
            if (exceptionsHolder instanceof ArrayList) {
                ((ArrayList) exceptionsHolder).add(th);
                return;
            }
            throw new IllegalStateException(("State is " + exceptionsHolder).toString());
        }

        @Override // defpackage.tm7
        @dza
        public sxa getList() {
            return this.a;
        }

        @k1b
        public final Throwable getRootCause() {
            return (Throwable) c.get(this);
        }

        @Override // defpackage.tm7
        public boolean isActive() {
            return getRootCause() == null;
        }

        public final boolean isCancelling() {
            return getRootCause() != null;
        }

        public final boolean isCompleting() {
            return b.get(this) != 0;
        }

        public final boolean isSealed() {
            return getExceptionsHolder() == c78.h;
        }

        @dza
        public final List<Throwable> sealLocked(@k1b Throwable th) {
            ArrayList<Throwable> arrayListAllocateList;
            Object exceptionsHolder = getExceptionsHolder();
            if (exceptionsHolder == null) {
                arrayListAllocateList = allocateList();
            } else if (exceptionsHolder instanceof Throwable) {
                ArrayList<Throwable> arrayListAllocateList2 = allocateList();
                arrayListAllocateList2.add(exceptionsHolder);
                arrayListAllocateList = arrayListAllocateList2;
            } else {
                if (!(exceptionsHolder instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + exceptionsHolder).toString());
                }
                arrayListAllocateList = (ArrayList) exceptionsHolder;
            }
            Throwable rootCause = getRootCause();
            if (rootCause != null) {
                arrayListAllocateList.add(0, rootCause);
            }
            if (th != null && !t08.areEqual(th, rootCause)) {
                arrayListAllocateList.add(th);
            }
            setExceptionsHolder(c78.h);
            return arrayListAllocateList;
        }

        public final void setCompleting(boolean z) {
            b.set(this, z ? 1 : 0);
        }

        public final void setRootCause(@k1b Throwable th) {
            c.set(this, th);
        }

        @dza
        public String toString() {
            return "Finishing[cancelling=" + isCancelling() + ", completing=" + isCompleting() + ", rootCause=" + getRootCause() + ", exceptions=" + getExceptionsHolder() + ", list=" + getList() + g2.l;
        }
    }

    public final class d extends a78 {

        @dza
        public final oce<?> e;

        public d(oce<?> oceVar) {
            this.e = oceVar;
        }

        @Override // defpackage.a78
        public boolean getOnCancelling() {
            return false;
        }

        @Override // defpackage.a78
        public void invoke(@k1b Throwable th) {
            Object state$kotlinx_coroutines_core = b78.this.getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof xi2)) {
                state$kotlinx_coroutines_core = c78.unboxState(state$kotlinx_coroutines_core);
            }
            this.e.trySelect(b78.this, state$kotlinx_coroutines_core);
        }
    }

    public final class e extends a78 {

        @dza
        public final oce<?> e;

        public e(oce<?> oceVar) {
            this.e = oceVar;
        }

        @Override // defpackage.a78
        public boolean getOnCancelling() {
            return false;
        }

        @Override // defpackage.a78
        public void invoke(@k1b Throwable th) {
            this.e.trySelect(b78.this, u1h.a);
        }
    }

    @p9f({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n+ 2 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n*L\n1#1,1583:1\n275#2,6:1584\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$children$1\n*L\n1005#1:1584,6\n*E\n"})
    @si3(c = "kotlinx.coroutines.JobSupport$children$1", f = "JobSupport.kt", i = {1, 1, 1}, l = {1003, 1005}, m = "invokeSuspend", n = {"$this$sequence", "this_$iv", "cur$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class f extends jpd implements wm6<age<? super s68>, uy2<? super u1h>, Object> {
        public Object a;
        public Object b;
        public int c;
        public /* synthetic */ Object d;

        public f(uy2<? super f> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            f fVar = b78.this.new f(uy2Var);
            fVar.d = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super s68> ageVar, uy2<? super u1h> uy2Var) {
            return ((f) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Code duplicated, block: B:26:0x0080 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r6.c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r6.b
                e49 r1 = (defpackage.e49) r1
                java.lang.Object r3 = r6.a
                c49 r3 = (defpackage.c49) r3
                java.lang.Object r4 = r6.d
                age r4 = (defpackage.age) r4
                defpackage.opd.throwOnFailure(r7)
                goto L81
            L1e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L26:
                defpackage.opd.throwOnFailure(r7)
                goto L86
            L2a:
                defpackage.opd.throwOnFailure(r7)
                java.lang.Object r7 = r6.d
                age r7 = (defpackage.age) r7
                b78 r1 = defpackage.b78.this
                java.lang.Object r1 = r1.getState$kotlinx_coroutines_core()
                boolean r4 = r1 instanceof defpackage.tw1
                if (r4 == 0) goto L48
                tw1 r1 = (defpackage.tw1) r1
                uw1 r1 = r1.e
                r6.c = r3
                java.lang.Object r7 = r7.yield(r1, r6)
                if (r7 != r0) goto L86
                return r0
            L48:
                boolean r3 = r1 instanceof defpackage.tm7
                if (r3 == 0) goto L86
                tm7 r1 = (defpackage.tm7) r1
                sxa r1 = r1.getList()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.getNext()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                defpackage.t08.checkNotNull(r3, r4)
                e49 r3 = (defpackage.e49) r3
                r4 = r7
                r5 = r3
                r3 = r1
                r1 = r5
            L63:
                boolean r7 = defpackage.t08.areEqual(r1, r3)
                if (r7 != 0) goto L86
                boolean r7 = r1 instanceof defpackage.tw1
                if (r7 == 0) goto L81
                r7 = r1
                tw1 r7 = (defpackage.tw1) r7
                uw1 r7 = r7.e
                r6.d = r4
                r6.a = r3
                r6.b = r1
                r6.c = r2
                java.lang.Object r7 = r4.yield(r7, r6)
                if (r7 != r0) goto L81
                return r0
            L81:
                e49 r1 = r1.getNextNode()
                goto L63
            L86:
                u1h r7 = defpackage.u1h.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: b78.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ class g extends eo6 implements an6<b78, oce<?>, Object, u1h> {
        public static final g a = new g();

        public g() {
            super(3, b78.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(b78 b78Var, oce<?> oceVar, Object obj) {
            invoke2(b78Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(b78 b78Var, oce<?> oceVar, Object obj) {
            b78Var.onAwaitInternalRegFunc(oceVar, obj);
        }
    }

    public /* synthetic */ class h extends eo6 implements an6<b78, Object, Object, Object> {
        public static final h a = new h();

        public h() {
            super(3, b78.class, "onAwaitInternalProcessResFunc", "onAwaitInternalProcessResFunc(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // defpackage.an6
        public final Object invoke(b78 b78Var, Object obj, Object obj2) {
            return b78Var.onAwaitInternalProcessResFunc(obj, obj2);
        }
    }

    public /* synthetic */ class i extends eo6 implements an6<b78, oce<?>, Object, u1h> {
        public static final i a = new i();

        public i() {
            super(3, b78.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(b78 b78Var, oce<?> oceVar, Object obj) {
            invoke2(b78Var, oceVar, obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(b78 b78Var, oce<?> oceVar, Object obj) {
            b78Var.registerSelectForOnJoin(oceVar, obj);
        }
    }

    public b78(boolean z) {
        this._state$volatile = z ? c78.j : c78.i;
    }

    private final void addSuppressedExceptions(Throwable th, List<? extends Throwable> list) throws IllegalAccessException, InvocationTargetException {
        if (list.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th2 : list) {
            if (th2 != th && th2 != th && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                rz4.addSuppressed(th, th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitSuspend(uy2<Object> uy2Var) {
        a aVar = new a(v08.intercepted(uy2Var), this);
        aVar.initCancellability();
        oo1.disposeOnCancellation(aVar, z68.invokeOnCompletion$default(this, false, new rpd(aVar), 1, null));
        Object result = aVar.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    private final Object cancelMakeCompleting(Object obj) throws Throwable {
        Object objTryMakeCompleting;
        do {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof tm7) || ((state$kotlinx_coroutines_core instanceof c) && ((c) state$kotlinx_coroutines_core).isCompleting())) {
                return c78.a;
            }
            objTryMakeCompleting = tryMakeCompleting(state$kotlinx_coroutines_core, new xi2(createCauseException(obj), false, 2, null));
        } while (objTryMakeCompleting == c78.c);
        return objTryMakeCompleting;
    }

    private final boolean cancelParent(Throwable th) {
        if (j()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        sw1 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core == null || parentHandle$kotlinx_coroutines_core == dya.a) {
            return z;
        }
        return parentHandle$kotlinx_coroutines_core.childCancelled(th) || z;
    }

    private final void completeStateFinalization(tm7 tm7Var, Object obj) throws Throwable {
        sw1 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            parentHandle$kotlinx_coroutines_core.dispose();
            setParentHandle$kotlinx_coroutines_core(dya.a);
        }
        xi2 xi2Var = obj instanceof xi2 ? (xi2) obj : null;
        Throwable th = xi2Var != null ? xi2Var.a : null;
        if (!(tm7Var instanceof a78)) {
            sxa list = tm7Var.getList();
            if (list != null) {
                notifyCompletion(list, th);
                return;
            }
            return;
        }
        try {
            ((a78) tm7Var).invoke(th);
        } catch (Throwable th2) {
            handleOnCompletionException$kotlinx_coroutines_core(new yi2("Exception in completion handler " + tm7Var + " for " + this, th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void continueCompleting(c cVar, tw1 tw1Var, Object obj) {
        tw1 tw1VarNextChild = nextChild(tw1Var);
        if (tw1VarNextChild == null || !tryWaitForChild(cVar, tw1VarNextChild, obj)) {
            cVar.getList().close(2);
            tw1 tw1VarNextChild2 = nextChild(tw1Var);
            if (tw1VarNextChild2 == null || !tryWaitForChild(cVar, tw1VarNextChild2, obj)) {
                a(finalizeFinishingState(cVar, obj));
            }
        }
    }

    private final Throwable createCauseException(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new t68(c(), null, this) : th;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((k0c) obj).getChildJobCancellationCause();
    }

    public static /* synthetic */ t68 defaultCancellationException$kotlinx_coroutines_core$default(b78 b78Var, String str, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            th = null;
        }
        if (str == null) {
            str = b78Var.c();
        }
        return new t68(str, th, b78Var);
    }

    private final Object finalizeFinishingState(c cVar, Object obj) throws Throwable {
        boolean zIsCancelling;
        Throwable finalRootCause;
        xi2 xi2Var = obj instanceof xi2 ? (xi2) obj : null;
        Throwable th = xi2Var != null ? xi2Var.a : null;
        synchronized (cVar) {
            zIsCancelling = cVar.isCancelling();
            List<Throwable> listSealLocked = cVar.sealLocked(th);
            finalRootCause = getFinalRootCause(cVar, listSealLocked);
            if (finalRootCause != null) {
                addSuppressedExceptions(finalRootCause, listSealLocked);
            }
        }
        if (finalRootCause != null && finalRootCause != th) {
            obj = new xi2(finalRootCause, false, 2, null);
        }
        if (finalRootCause != null && (cancelParent(finalRootCause) || h(finalRootCause))) {
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((xi2) obj).makeHandled();
        }
        if (!zIsCancelling) {
            k(finalRootCause);
        }
        l(obj);
        j4.a(a, this, cVar, c78.boxIncomplete(obj));
        completeStateFinalization(cVar, obj);
        return obj;
    }

    public static /* synthetic */ void g() {
    }

    private final Throwable getExceptionOrNull(Object obj) {
        xi2 xi2Var = obj instanceof xi2 ? (xi2) obj : null;
        if (xi2Var != null) {
            return xi2Var.a;
        }
        return null;
    }

    private final Throwable getFinalRootCause(c cVar, List<? extends Throwable> list) {
        Object next;
        Object obj = null;
        if (list.isEmpty()) {
            if (cVar.isCancelling()) {
                return new t68(c(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it = list2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = list.get(0);
        if (th2 instanceof kcg) {
            for (Object obj2 : list2) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof kcg)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public static /* synthetic */ void getOnJoin$annotations() {
    }

    private final sxa getOrPromoteCancellingList(tm7 tm7Var) {
        sxa list = tm7Var.getList();
        if (list != null) {
            return list;
        }
        if (tm7Var instanceof kr4) {
            return new sxa();
        }
        if (tm7Var instanceof a78) {
            promoteSingleToNodeList((a78) tm7Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + tm7Var).toString());
    }

    private final /* synthetic */ Object get_parentHandle$volatile() {
        return this._parentHandle$volatile;
    }

    private final /* synthetic */ Object get_state$volatile() {
        return this._state$volatile;
    }

    private final boolean isCancelling(tm7 tm7Var) {
        return (tm7Var instanceof c) && ((c) tm7Var).isCancelling();
    }

    private final boolean joinInternal() {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                return false;
            }
        } while (startInternal(state$kotlinx_coroutines_core) < 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object joinSuspend(uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        oo1.disposeOnCancellation(mo1Var, z68.invokeOnCompletion$default(this, false, new upd(mo1Var), 1, null));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    private final Void loopOnState(gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(getState$kotlinx_coroutines_core());
        }
    }

    private final Object makeCancelling(Object obj) throws Throwable {
        Throwable thCreateCauseException = null;
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof c) {
                synchronized (state$kotlinx_coroutines_core) {
                    if (((c) state$kotlinx_coroutines_core).isSealed()) {
                        return c78.d;
                    }
                    boolean zIsCancelling = ((c) state$kotlinx_coroutines_core).isCancelling();
                    if (obj != null || !zIsCancelling) {
                        if (thCreateCauseException == null) {
                            thCreateCauseException = createCauseException(obj);
                        }
                        ((c) state$kotlinx_coroutines_core).addExceptionLocked(thCreateCauseException);
                    }
                    Throwable rootCause = zIsCancelling ? null : ((c) state$kotlinx_coroutines_core).getRootCause();
                    if (rootCause != null) {
                        notifyCancelling(((c) state$kotlinx_coroutines_core).getList(), rootCause);
                    }
                    return c78.a;
                }
            }
            if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                return c78.d;
            }
            if (thCreateCauseException == null) {
                thCreateCauseException = createCauseException(obj);
            }
            tm7 tm7Var = (tm7) state$kotlinx_coroutines_core;
            if (!tm7Var.isActive()) {
                Object objTryMakeCompleting = tryMakeCompleting(state$kotlinx_coroutines_core, new xi2(thCreateCauseException, false, 2, null));
                if (objTryMakeCompleting == c78.a) {
                    throw new IllegalStateException(("Cannot happen in " + state$kotlinx_coroutines_core).toString());
                }
                if (objTryMakeCompleting != c78.c) {
                    return objTryMakeCompleting;
                }
            } else if (tryMakeCancelling(tm7Var, thCreateCauseException)) {
                return c78.a;
            }
        }
    }

    private final tw1 nextChild(e49 e49Var) {
        while (e49Var.isRemoved()) {
            e49Var = e49Var.getPrevNode();
        }
        while (true) {
            e49Var = e49Var.getNextNode();
            if (!e49Var.isRemoved()) {
                if (e49Var instanceof tw1) {
                    return (tw1) e49Var;
                }
                if (e49Var instanceof sxa) {
                    return null;
                }
            }
        }
    }

    private final void notifyCancelling(sxa sxaVar, Throwable th) throws Throwable {
        k(th);
        sxaVar.close(4);
        Object next = sxaVar.getNext();
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        yi2 yi2Var = null;
        for (e49 nextNode = (e49) next; !t08.areEqual(nextNode, sxaVar); nextNode = nextNode.getNextNode()) {
            if ((nextNode instanceof a78) && ((a78) nextNode).getOnCancelling()) {
                try {
                    ((a78) nextNode).invoke(th);
                } catch (Throwable th2) {
                    if (yi2Var != null) {
                        rz4.addSuppressed(yi2Var, th2);
                    } else {
                        yi2Var = new yi2("Exception in completion handler " + nextNode + " for " + this, th2);
                        u1h u1hVar = u1h.a;
                    }
                }
            }
        }
        if (yi2Var != null) {
            handleOnCompletionException$kotlinx_coroutines_core(yi2Var);
        }
        cancelParent(th);
    }

    private final void notifyCompletion(sxa sxaVar, Throwable th) throws Throwable {
        sxaVar.close(1);
        Object next = sxaVar.getNext();
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        yi2 yi2Var = null;
        for (e49 nextNode = (e49) next; !t08.areEqual(nextNode, sxaVar); nextNode = nextNode.getNextNode()) {
            if (nextNode instanceof a78) {
                try {
                    ((a78) nextNode).invoke(th);
                } catch (Throwable th2) {
                    if (yi2Var != null) {
                        rz4.addSuppressed(yi2Var, th2);
                    } else {
                        yi2Var = new yi2("Exception in completion handler " + nextNode + " for " + this, th2);
                        u1h u1hVar = u1h.a;
                    }
                }
            }
        }
        if (yi2Var != null) {
            handleOnCompletionException$kotlinx_coroutines_core(yi2Var);
        }
    }

    private final void notifyHandlers(sxa sxaVar, Throwable th, gm6<? super a78, Boolean> gm6Var) throws Throwable {
        Object next = sxaVar.getNext();
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        yi2 yi2Var = null;
        for (e49 nextNode = (e49) next; !t08.areEqual(nextNode, sxaVar); nextNode = nextNode.getNextNode()) {
            if ((nextNode instanceof a78) && gm6Var.invoke(nextNode).booleanValue()) {
                try {
                    ((a78) nextNode).invoke(th);
                } catch (Throwable th2) {
                    if (yi2Var != null) {
                        rz4.addSuppressed(yi2Var, th2);
                    } else {
                        yi2Var = new yi2("Exception in completion handler " + nextNode + " for " + this, th2);
                        u1h u1hVar = u1h.a;
                    }
                }
            }
        }
        if (yi2Var != null) {
            handleOnCompletionException$kotlinx_coroutines_core(yi2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onAwaitInternalProcessResFunc(Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof xi2) {
            throw ((xi2) obj2).a;
        }
        return obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAwaitInternalRegFunc(oce<?> oceVar, Object obj) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                if (!(state$kotlinx_coroutines_core instanceof xi2)) {
                    state$kotlinx_coroutines_core = c78.unboxState(state$kotlinx_coroutines_core);
                }
                oceVar.selectInRegistrationPhase(state$kotlinx_coroutines_core);
                return;
            }
        } while (startInternal(state$kotlinx_coroutines_core) < 0);
        oceVar.disposeOnCompletion(z68.invokeOnCompletion$default(this, false, new d(oceVar), 1, null));
    }

    private final void promoteEmptyToNodeList(kr4 kr4Var) {
        sxa sxaVar = new sxa();
        Object om7Var = sxaVar;
        if (!kr4Var.isActive()) {
            om7Var = new om7(sxaVar);
        }
        j4.a(a, this, kr4Var, om7Var);
    }

    private final void promoteSingleToNodeList(a78 a78Var) {
        a78Var.addOneIfEmpty(new sxa());
        j4.a(a, this, a78Var, a78Var.getNextNode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerSelectForOnJoin(oce<?> oceVar, Object obj) {
        if (joinInternal()) {
            oceVar.disposeOnCompletion(z68.invokeOnCompletion$default(this, false, new e(oceVar), 1, null));
        } else {
            oceVar.selectInRegistrationPhase(u1h.a);
        }
    }

    private final /* synthetic */ void set_parentHandle$volatile(Object obj) {
        this._parentHandle$volatile = obj;
    }

    private final /* synthetic */ void set_state$volatile(Object obj) {
        this._state$volatile = obj;
    }

    private final int startInternal(Object obj) {
        if (obj instanceof kr4) {
            if (((kr4) obj).isActive()) {
                return 0;
            }
            if (!j4.a(a, this, obj, c78.j)) {
                return -1;
            }
            m();
            return 1;
        }
        if (!(obj instanceof om7)) {
            return 0;
        }
        if (!j4.a(a, this, obj, ((om7) obj).getList())) {
            return -1;
        }
        m();
        return 1;
    }

    private final String stateString(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof tm7) {
                return ((tm7) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof xi2 ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.isCancelling()) {
            return "Cancelling";
        }
        return cVar.isCompleting() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException toCancellationException$default(b78 b78Var, Throwable th, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i2 & 1) != 0) {
            str = null;
        }
        return b78Var.n(th, str);
    }

    private final boolean tryFinalizeSimpleState(tm7 tm7Var, Object obj) throws Throwable {
        if (!j4.a(a, this, tm7Var, c78.boxIncomplete(obj))) {
            return false;
        }
        k(null);
        l(obj);
        completeStateFinalization(tm7Var, obj);
        return true;
    }

    private final boolean tryMakeCancelling(tm7 tm7Var, Throwable th) throws Throwable {
        sxa orPromoteCancellingList = getOrPromoteCancellingList(tm7Var);
        if (orPromoteCancellingList == null) {
            return false;
        }
        if (!j4.a(a, this, tm7Var, new c(orPromoteCancellingList, false, th))) {
            return false;
        }
        notifyCancelling(orPromoteCancellingList, th);
        return true;
    }

    private final Object tryMakeCompleting(Object obj, Object obj2) throws Throwable {
        if (!(obj instanceof tm7)) {
            return c78.a;
        }
        if ((!(obj instanceof kr4) && !(obj instanceof a78)) || (obj instanceof tw1) || (obj2 instanceof xi2)) {
            return tryMakeCompletingSlowPath((tm7) obj, obj2);
        }
        return tryFinalizeSimpleState((tm7) obj, obj2) ? obj2 : c78.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object tryMakeCompletingSlowPath(tm7 tm7Var, Object obj) throws Throwable {
        sxa orPromoteCancellingList = getOrPromoteCancellingList(tm7Var);
        if (orPromoteCancellingList == null) {
            return c78.c;
        }
        c cVar = tm7Var instanceof c ? (c) tm7Var : null;
        if (cVar == null) {
            cVar = new c(orPromoteCancellingList, false, null);
        }
        gdd.h hVar = new gdd.h();
        synchronized (cVar) {
            if (cVar.isCompleting()) {
                return c78.a;
            }
            cVar.setCompleting(true);
            if (cVar != tm7Var && !j4.a(a, this, tm7Var, cVar)) {
                return c78.c;
            }
            boolean zIsCancelling = cVar.isCancelling();
            xi2 xi2Var = obj instanceof xi2 ? (xi2) obj : null;
            if (xi2Var != null) {
                cVar.addExceptionLocked(xi2Var.a);
            }
            ?? rootCause = zIsCancelling ? 0 : cVar.getRootCause();
            hVar.a = rootCause;
            u1h u1hVar = u1h.a;
            if (rootCause != 0) {
                notifyCancelling(orPromoteCancellingList, rootCause);
            }
            tw1 tw1VarNextChild = nextChild(orPromoteCancellingList);
            if (tw1VarNextChild != null && tryWaitForChild(cVar, tw1VarNextChild, obj)) {
                return c78.b;
            }
            orPromoteCancellingList.close(2);
            tw1 tw1VarNextChild2 = nextChild(orPromoteCancellingList);
            return (tw1VarNextChild2 == null || !tryWaitForChild(cVar, tw1VarNextChild2, obj)) ? finalizeFinishingState(cVar, obj) : c78.b;
        }
    }

    private final boolean tryPutNodeIntoList(a78 a78Var, wm6<? super tm7, ? super sxa, Boolean> wm6Var) {
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof kr4) {
                kr4 kr4Var = (kr4) state$kotlinx_coroutines_core;
                if (!kr4Var.isActive()) {
                    promoteEmptyToNodeList(kr4Var);
                } else if (j4.a(a, this, state$kotlinx_coroutines_core, a78Var)) {
                    return true;
                }
            } else {
                if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                    return false;
                }
                sxa list = ((tm7) state$kotlinx_coroutines_core).getList();
                if (list == null) {
                    t08.checkNotNull(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    promoteSingleToNodeList((a78) state$kotlinx_coroutines_core);
                } else if (wm6Var.invoke(state$kotlinx_coroutines_core, list).booleanValue()) {
                    return true;
                }
            }
        }
    }

    private final boolean tryWaitForChild(c cVar, tw1 tw1Var, Object obj) {
        while (x68.invokeOnCompletion(tw1Var.e, false, new b(this, cVar, tw1Var, obj)) == dya.a) {
            tw1Var = nextChild(tw1Var);
            if (tw1Var == null) {
                return false;
            }
        }
        return true;
    }

    public void a(@k1b Object obj) {
    }

    @Override // defpackage.s68
    @dza
    public final sw1 attachChild(@dza uw1 uw1Var) {
        tw1 tw1Var = new tw1(uw1Var);
        tw1Var.setJob(this);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof kr4) {
                kr4 kr4Var = (kr4) state$kotlinx_coroutines_core;
                if (!kr4Var.isActive()) {
                    promoteEmptyToNodeList(kr4Var);
                } else if (j4.a(a, this, state$kotlinx_coroutines_core, tw1Var)) {
                    break;
                }
            } else {
                Throwable rootCause = null;
                if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                    Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
                    xi2 xi2Var = state$kotlinx_coroutines_core2 instanceof xi2 ? (xi2) state$kotlinx_coroutines_core2 : null;
                    tw1Var.invoke(xi2Var != null ? xi2Var.a : null);
                    return dya.a;
                }
                sxa list = ((tm7) state$kotlinx_coroutines_core).getList();
                if (list != null) {
                    if (!list.addLast(tw1Var, 7)) {
                        boolean zAddLast = list.addLast(tw1Var, 3);
                        Object state$kotlinx_coroutines_core3 = getState$kotlinx_coroutines_core();
                        if (state$kotlinx_coroutines_core3 instanceof c) {
                            rootCause = ((c) state$kotlinx_coroutines_core3).getRootCause();
                        } else {
                            xi2 xi2Var2 = state$kotlinx_coroutines_core3 instanceof xi2 ? (xi2) state$kotlinx_coroutines_core3 : null;
                            if (xi2Var2 != null) {
                                rootCause = xi2Var2.a;
                            }
                        }
                        tw1Var.invoke(rootCause);
                        if (zAddLast) {
                            break;
                        }
                        return dya.a;
                    }
                    break;
                }
                t08.checkNotNull(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                promoteSingleToNodeList((a78) state$kotlinx_coroutines_core);
            }
        }
        return tw1Var;
    }

    @k1b
    public final Object b(@dza uy2<Object> uy2Var) throws Throwable {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                if (state$kotlinx_coroutines_core instanceof xi2) {
                    throw ((xi2) state$kotlinx_coroutines_core).a;
                }
                return c78.unboxState(state$kotlinx_coroutines_core);
            }
        } while (startInternal(state$kotlinx_coroutines_core) < 0);
        return awaitSuspend(uy2Var);
    }

    @dza
    public String c() {
        return "Job was cancelled";
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    public final boolean cancelCoroutine(@k1b Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(@k1b Object obj) throws Throwable {
        Object objMakeCancelling = c78.a;
        if (getOnCancelComplete$kotlinx_coroutines_core() && (objMakeCancelling = cancelMakeCompleting(obj)) == c78.b) {
            return true;
        }
        if (objMakeCancelling == c78.a) {
            objMakeCancelling = makeCancelling(obj);
        }
        if (objMakeCancelling == c78.a || objMakeCancelling == c78.b) {
            return true;
        }
        if (objMakeCancelling == c78.d) {
            return false;
        }
        a(objMakeCancelling);
        return true;
    }

    public void cancelInternal(@dza Throwable th) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(th);
    }

    public boolean childCancelled(@dza Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th) && getHandlesException$kotlinx_coroutines_core();
    }

    @k1b
    public final Throwable d() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof c) {
            Throwable rootCause = ((c) state$kotlinx_coroutines_core).getRootCause();
            if (rootCause != null) {
                return rootCause;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(state$kotlinx_coroutines_core instanceof tm7)) {
            if (state$kotlinx_coroutines_core instanceof xi2) {
                return ((xi2) state$kotlinx_coroutines_core).a;
            }
            return null;
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @dza
    public final t68 defaultCancellationException$kotlinx_coroutines_core(@k1b String str, @k1b Throwable th) {
        if (str == null) {
            str = c();
        }
        return new t68(str, th, this);
    }

    public final boolean e() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof xi2) && ((xi2) state$kotlinx_coroutines_core).getHandled();
    }

    @dza
    public final ice<?> f() {
        g gVar = g.a;
        t08.checkNotNull(gVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        an6 an6Var = (an6) kug.beforeCheckcastToFunctionOfArity(gVar, 3);
        h hVar = h.a;
        t08.checkNotNull(hVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new jce(this, an6Var, (an6) kug.beforeCheckcastToFunctionOfArity(hVar, 3), null, 8, null);
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) s68.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) s68.a.get(this, cVar);
    }

    @Override // defpackage.s68
    @dza
    public final CancellationException getCancellationException() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof c)) {
            if (state$kotlinx_coroutines_core instanceof tm7) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (state$kotlinx_coroutines_core instanceof xi2) {
                return toCancellationException$default(this, ((xi2) state$kotlinx_coroutines_core).a, null, 1, null);
            }
            return new t68(aj3.getClassSimpleName(this) + " has completed normally", null, this);
        }
        Throwable rootCause = ((c) state$kotlinx_coroutines_core).getRootCause();
        if (rootCause != null) {
            CancellationException cancellationExceptionN = n(rootCause, aj3.getClassSimpleName(this) + " is cancelling");
            if (cancellationExceptionN != null) {
                return cancellationExceptionN;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // defpackage.k0c
    @dza
    public CancellationException getChildJobCancellationCause() {
        Throwable rootCause;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof c) {
            rootCause = ((c) state$kotlinx_coroutines_core).getRootCause();
        } else if (state$kotlinx_coroutines_core instanceof xi2) {
            rootCause = ((xi2) state$kotlinx_coroutines_core).a;
        } else {
            if (state$kotlinx_coroutines_core instanceof tm7) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + state$kotlinx_coroutines_core).toString());
            }
            rootCause = null;
        }
        CancellationException cancellationException = rootCause instanceof CancellationException ? (CancellationException) rootCause : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new t68("Parent job is " + stateString(state$kotlinx_coroutines_core), rootCause, this);
    }

    @Override // defpackage.s68
    @dza
    public final yfe<s68> getChildren() {
        return dge.sequence(new f(null));
    }

    @k1b
    public final Object getCompletedInternal$kotlinx_coroutines_core() throws Throwable {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof tm7) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (state$kotlinx_coroutines_core instanceof xi2) {
            throw ((xi2) state$kotlinx_coroutines_core).a;
        }
        return c78.unboxState(state$kotlinx_coroutines_core);
    }

    @k1b
    public final Throwable getCompletionExceptionOrNull() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof tm7) {
            throw new IllegalStateException("This job has not completed yet");
        }
        return getExceptionOrNull(state$kotlinx_coroutines_core);
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    @Override // y03.b
    @dza
    public final y03.c<?> getKey() {
        return s68.y;
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    @Override // defpackage.s68
    @dza
    public final gce getOnJoin() {
        i iVar = i.a;
        t08.checkNotNull(iVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new hce(this, (an6) kug.beforeCheckcastToFunctionOfArity(iVar, 3), null, 4, null);
    }

    @Override // defpackage.s68
    @k1b
    public s68 getParent() {
        sw1 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            return parentHandle$kotlinx_coroutines_core.getParent();
        }
        return null;
    }

    @k1b
    public final sw1 getParentHandle$kotlinx_coroutines_core() {
        return (sw1) b.get(this);
    }

    @k1b
    public final Object getState$kotlinx_coroutines_core() {
        return a.get(this);
    }

    public boolean h(@dza Throwable th) {
        return false;
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(@dza Throwable th) throws Throwable {
        throw th;
    }

    public final void i(@k1b s68 s68Var) {
        if (s68Var == null) {
            setParentHandle$kotlinx_coroutines_core(dya.a);
            return;
        }
        s68Var.start();
        sw1 sw1VarAttachChild = s68Var.attachChild(this);
        setParentHandle$kotlinx_coroutines_core(sw1VarAttachChild);
        if (isCompleted()) {
            sw1VarAttachChild.dispose();
            setParentHandle$kotlinx_coroutines_core(dya.a);
        }
    }

    @Override // defpackage.s68
    @dza
    public final b94 invokeOnCompletion(@dza gm6<? super Throwable, u1h> gm6Var) {
        return invokeOnCompletionInternal$kotlinx_coroutines_core(true, new g28(gm6Var));
    }

    @dza
    public final b94 invokeOnCompletionInternal$kotlinx_coroutines_core(boolean z, @dza a78 a78Var) {
        boolean z2;
        boolean zAddLast;
        a78Var.setJob(this);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            z2 = true;
            if (!(state$kotlinx_coroutines_core instanceof kr4)) {
                if (!(state$kotlinx_coroutines_core instanceof tm7)) {
                    z2 = false;
                    break;
                }
                tm7 tm7Var = (tm7) state$kotlinx_coroutines_core;
                sxa list = tm7Var.getList();
                if (list == null) {
                    t08.checkNotNull(state$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    promoteSingleToNodeList((a78) state$kotlinx_coroutines_core);
                } else {
                    if (a78Var.getOnCancelling()) {
                        c cVar = tm7Var instanceof c ? (c) tm7Var : null;
                        Throwable rootCause = cVar != null ? cVar.getRootCause() : null;
                        if (rootCause != null) {
                            if (z) {
                                a78Var.invoke(rootCause);
                            }
                            return dya.a;
                        }
                        zAddLast = list.addLast(a78Var, 5);
                    } else {
                        zAddLast = list.addLast(a78Var, 1);
                    }
                    if (zAddLast) {
                        break;
                    }
                }
            } else {
                kr4 kr4Var = (kr4) state$kotlinx_coroutines_core;
                if (!kr4Var.isActive()) {
                    promoteEmptyToNodeList(kr4Var);
                } else if (j4.a(a, this, state$kotlinx_coroutines_core, a78Var)) {
                    break;
                }
            }
        }
        if (z2) {
            return a78Var;
        }
        if (z) {
            Object state$kotlinx_coroutines_core2 = getState$kotlinx_coroutines_core();
            xi2 xi2Var = state$kotlinx_coroutines_core2 instanceof xi2 ? (xi2) state$kotlinx_coroutines_core2 : null;
            a78Var.invoke(xi2Var != null ? xi2Var.a : null);
        }
        return dya.a;
    }

    @Override // defpackage.s68
    public boolean isActive() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof tm7) && ((tm7) state$kotlinx_coroutines_core).isActive();
    }

    @Override // defpackage.s68
    public final boolean isCancelled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof xi2) || ((state$kotlinx_coroutines_core instanceof c) && ((c) state$kotlinx_coroutines_core).isCancelling());
    }

    @Override // defpackage.s68
    public final boolean isCompleted() {
        return !(getState$kotlinx_coroutines_core() instanceof tm7);
    }

    public final boolean isCompletedExceptionally() {
        return getState$kotlinx_coroutines_core() instanceof xi2;
    }

    public boolean j() {
        return false;
    }

    @Override // defpackage.s68
    @k1b
    public final Object join(@dza uy2<? super u1h> uy2Var) {
        if (joinInternal()) {
            Object objJoinSuspend = joinSuspend(uy2Var);
            return objJoinSuspend == w08.getCOROUTINE_SUSPENDED() ? objJoinSuspend : u1h.a;
        }
        x68.ensureActive(uy2Var.getContext());
        return u1h.a;
    }

    public void k(@k1b Throwable th) {
    }

    public void l(@k1b Object obj) {
    }

    public void m() {
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(@k1b Object obj) throws Throwable {
        Object objTryMakeCompleting;
        do {
            objTryMakeCompleting = tryMakeCompleting(getState$kotlinx_coroutines_core(), obj);
            if (objTryMakeCompleting == c78.a) {
                return false;
            }
            if (objTryMakeCompleting == c78.b) {
                return true;
            }
        } while (objTryMakeCompleting == c78.c);
        a(objTryMakeCompleting);
        return true;
    }

    @k1b
    public final Object makeCompletingOnce$kotlinx_coroutines_core(@k1b Object obj) throws Throwable {
        Object objTryMakeCompleting;
        do {
            objTryMakeCompleting = tryMakeCompleting(getState$kotlinx_coroutines_core(), obj);
            if (objTryMakeCompleting == c78.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, getExceptionOrNull(obj));
            }
        } while (objTryMakeCompleting == c78.c);
        return objTryMakeCompleting;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return s68.a.minusKey(this, cVar);
    }

    @dza
    public final CancellationException n(@dza Throwable th, @k1b String str) {
        CancellationException t68Var = th instanceof CancellationException ? (CancellationException) th : null;
        if (t68Var == null) {
            if (str == null) {
                str = c();
            }
            t68Var = new t68(str, th, this);
        }
        return t68Var;
    }

    @dza
    public String nameString$kotlinx_coroutines_core() {
        return aj3.getClassSimpleName(this);
    }

    @Override // defpackage.uw1
    public final void parentCancelled(@dza k0c k0cVar) throws Throwable {
        cancelImpl$kotlinx_coroutines_core(k0cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return s68.a.plus(this, y03Var);
    }

    public final void removeNode$kotlinx_coroutines_core(@dza a78 a78Var) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof a78)) {
                if (!(state$kotlinx_coroutines_core instanceof tm7) || ((tm7) state$kotlinx_coroutines_core).getList() == null) {
                    return;
                }
                a78Var.mo982remove();
                return;
            }
            if (state$kotlinx_coroutines_core != a78Var) {
                return;
            }
        } while (!j4.a(a, this, state$kotlinx_coroutines_core, c78.j));
    }

    public final void setParentHandle$kotlinx_coroutines_core(@k1b sw1 sw1Var) {
        b.set(this, sw1Var);
    }

    @Override // defpackage.s68
    public final boolean start() {
        int iStartInternal;
        do {
            iStartInternal = startInternal(getState$kotlinx_coroutines_core());
            if (iStartInternal == 0) {
                return false;
            }
        } while (iStartInternal != 1);
        return true;
    }

    @sx7
    @dza
    public final String toDebugString() {
        return nameString$kotlinx_coroutines_core() + '{' + stateString(getState$kotlinx_coroutines_core()) + '}';
    }

    @dza
    public String toString() {
        return toDebugString() + '@' + aj3.getHexAddress(this);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable th) throws Throwable {
        Throwable t68Var;
        if (th == null || (t68Var = toCancellationException$default(this, th, null, 1, null)) == null) {
            t68Var = new t68(c(), null, this);
        }
        cancelInternal(t68Var);
        return true;
    }

    @Override // defpackage.s68
    @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @dza
    public s68 plus(@dza s68 s68Var) {
        return s68.a.plus((s68) this, s68Var);
    }

    @Override // defpackage.s68
    @dza
    public final b94 invokeOnCompletion(boolean z, boolean z2, @dza gm6<? super Throwable, u1h> gm6Var) {
        a78 g28Var;
        if (z) {
            g28Var = new f28(gm6Var);
        } else {
            g28Var = new g28(gm6Var);
        }
        return invokeOnCompletionInternal$kotlinx_coroutines_core(z2, g28Var);
    }

    @Override // defpackage.s68
    public void cancel(@k1b CancellationException cancellationException) throws Throwable {
        if (cancellationException == null) {
            cancellationException = new t68(c(), null, this);
        }
        cancelInternal(cancellationException);
    }
}
