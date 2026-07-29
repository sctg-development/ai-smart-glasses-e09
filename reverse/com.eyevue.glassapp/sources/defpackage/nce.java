package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,904:1\n1#2:905\n2632#3,3:906\n1863#3,2:918\n1863#3,2:926\n1863#3,2:928\n351#4,9:909\n360#4,2:920\n149#5,4:922\n*S KotlinDebug\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n*L\n529#1:906,3\n593#1:918,2\n749#1:926,2\n774#1:928,2\n569#1:909,9\n569#1:920,2\n734#1:922,4\n*E\n"})
@o1d
public class nce<R> implements ao1, ece<R>, pce<R> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(nce.class, Object.class, "state$volatile");

    @dza
    public final y03 a;

    @k1b
    public Object c;
    private volatile /* synthetic */ Object state$volatile = qce.f;

    @k1b
    public List<nce<R>.a> b = new ArrayList(2);
    public int d = -1;

    @k1b
    public Object e = qce.i;

    @p9f({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation$ClauseData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,904:1\n1#2:905\n*E\n"})
    public final class a {

        @dza
        @cb8
        public final Object a;

        @dza
        public final an6<Object, oce<?>, Object, u1h> b;

        @dza
        public final an6<Object, Object, Object, Object> c;

        @k1b
        public final Object d;

        @dza
        public final Object e;

        @cb8
        @k1b
        public final an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> f;

        @cb8
        @k1b
        public Object g;

        @cb8
        public int h = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza Object obj, @dza an6<Object, ? super oce<?>, Object, u1h> an6Var, @k1b an6<Object, Object, Object, ? extends Object> an6Var2, @dza Object obj2, @k1b Object obj3, an6<? super oce<?>, Object, Object, ? extends an6<? super Throwable, Object, ? super y03, u1h>> an6Var3) {
            this.a = obj;
            this.b = an6Var;
            this.c = an6Var2;
            this.d = obj2;
            this.e = obj3;
            this.f = an6Var3;
        }

        @k1b
        public final an6<Throwable, Object, y03, u1h> createOnCancellationAction(@dza oce<?> oceVar, @k1b Object obj) {
            an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> an6Var = this.f;
            if (an6Var != null) {
                return an6Var.invoke(oceVar, this.d, obj);
            }
            return null;
        }

        public final void dispose() {
            Object obj = this.g;
            nce<R> nceVar = nce.this;
            if (obj instanceof sbe) {
                ((sbe) obj).onCancellation(this.h, null, nceVar.getContext());
                return;
            }
            b94 b94Var = obj instanceof b94 ? (b94) obj : null;
            if (b94Var != null) {
                b94Var.dispose();
            }
        }

        @k1b
        public final Object invokeBlock(@k1b Object obj, @dza uy2<? super R> uy2Var) {
            Object obj2 = this.e;
            if (this.d == qce.getPARAM_CLAUSE_0()) {
                t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((gm6) obj2).invoke(uy2Var);
            }
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((wm6) obj2).invoke(obj, uy2Var);
        }

        @k1b
        public final Object processResult(@k1b Object obj) {
            return this.c.invoke(this.a, this.d, obj);
        }

        public final boolean tryRegisterAsWaiter(@dza nce<R> nceVar) {
            this.b.invoke(this.a, nceVar, this.d);
            return nceVar.e == qce.i;
        }
    }

    @si3(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {0}, l = {453, 456}, m = "doSelectSuspend", n = {"this"}, s = {"L$0"})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ nce<R> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(nce<R> nceVar, uy2<? super b> uy2Var) {
            super(uy2Var);
            this.c = nceVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.doSelectSuspend(this);
        }
    }

    @si3(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {}, l = {729}, m = "processResultAndInvokeBlockRecoveringException", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public final /* synthetic */ nce<R> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(nce<R> nceVar, uy2<? super c> uy2Var) {
            super(uy2Var);
            this.b = nceVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.processResultAndInvokeBlockRecoveringException(null, null, this);
        }
    }

    public nce(@dza y03 y03Var) {
        this.a = y03Var;
    }

    @o1d
    public static /* synthetic */ <R> Object a(nce<R> nceVar, uy2<? super R> uy2Var) {
        return nceVar.isSelected() ? nceVar.complete(uy2Var) : nceVar.doSelectSuspend(uy2Var);
    }

    private final void checkClauseObject(Object obj) {
        List<nce<R>.a> list = this.b;
        t08.checkNotNull(list);
        List<nce<R>.a> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).a == obj) {
                throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
            }
        }
    }

    private final void cleanup(nce<R>.a aVar) {
        List<nce<R>.a> list = this.b;
        if (list == null) {
            return;
        }
        for (nce<R>.a aVar2 : list) {
            if (aVar2 != aVar) {
                aVar2.dispose();
            }
        }
        f.set(this, qce.g);
        this.e = qce.i;
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object complete(uy2<? super R> uy2Var) {
        Object obj = f.get(this);
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        nce<R>.a aVar = (a) obj;
        Object obj2 = this.e;
        cleanup(aVar);
        return aVar.invokeBlock(aVar.processResult(obj2), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object doSelectSuspend(uy2<? super R> uy2Var) {
        b bVar;
        nce nceVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, uy2Var);
            }
        } else {
            bVar = new b(this, uy2Var);
        }
        Object objComplete = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                nce nceVar2 = (nce) bVar.a;
                opd.throwOnFailure(objComplete);
                nceVar = nceVar2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(objComplete);
            }
        }
        opd.throwOnFailure(objComplete);
        bVar.a = this;
        bVar.d = 1;
        if (waitUntilSelected(bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        nceVar = this;
        bVar.a = null;
        bVar.d = 2;
        objComplete = nceVar.complete(bVar);
        return objComplete == coroutine_suspended ? coroutine_suspended : objComplete;
    }

    private final nce<R>.a findClause(Object obj) {
        List<nce<R>.a> list = this.b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        for (Object obj3 : list) {
            if (((a) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        nce<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getInRegistrationPhase() {
        Object obj = f.get(this);
        return obj == qce.f || (obj instanceof List);
    }

    private final /* synthetic */ Object getState$volatile() {
        return this.state$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCancelled() {
        return f.get(this) == qce.h;
    }

    private final boolean isSelected() {
        return f.get(this) instanceof a;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processResultAndInvokeBlockRecoveringException(nce<R>.a aVar, Object obj, uy2<? super R> uy2Var) {
        c cVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, uy2Var);
            }
        } else {
            cVar = new c(this, uy2Var);
        }
        Object objInvokeBlock = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objInvokeBlock);
            Object objProcessResult = aVar.processResult(obj);
            cVar.c = 1;
            objInvokeBlock = aVar.invokeBlock(objProcessResult, cVar);
            if (objInvokeBlock == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objInvokeBlock);
        }
        return objInvokeBlock;
    }

    public static /* synthetic */ void register$default(nce nceVar, a aVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        nceVar.register(aVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reregisterClause(Object obj) {
        nce<R>.a aVarFindClause = findClause(obj);
        t08.checkNotNull(aVarFindClause);
        aVarFindClause.g = null;
        aVarFindClause.h = -1;
        register(aVarFindClause, true);
    }

    private final /* synthetic */ void setState$volatile(Object obj) {
        this.state$volatile = obj;
    }

    private final int trySelectInternal(Object obj, Object obj2) {
        while (true) {
            Object obj3 = f.get(this);
            if (obj3 instanceof ko1) {
                nce<R>.a aVarFindClause = findClause(obj);
                if (aVarFindClause == null) {
                    continue;
                } else {
                    an6<Throwable, Object, y03, u1h> an6VarCreateOnCancellationAction = aVarFindClause.createOnCancellationAction(this, obj2);
                    if (j4.a(f, this, obj3, aVarFindClause)) {
                        this.e = obj2;
                        if (qce.tryResume((ko1) obj3, an6VarCreateOnCancellationAction)) {
                            return 0;
                        }
                        this.e = qce.i;
                        return 2;
                    }
                }
            } else {
                if (t08.areEqual(obj3, qce.g) || (obj3 instanceof a)) {
                    return 3;
                }
                if (t08.areEqual(obj3, qce.h)) {
                    return 2;
                }
                if (t08.areEqual(obj3, qce.f)) {
                    if (j4.a(f, this, obj3, s82.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    if (j4.a(f, this, obj3, d92.plus((Collection<? extends Object>) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    private final /* synthetic */ void update$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, ? extends Object> gm6Var) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!j4.a(atomicReferenceFieldUpdater, obj, obj2, gm6Var.invoke(obj2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object waitUntilSelected(uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == qce.f) {
                if (j4.a(f, this, obj, mo1Var)) {
                    oo1.invokeOnCancellation(mo1Var, this);
                    break;
                }
            } else {
                if (!(obj instanceof List)) {
                    if (obj instanceof a) {
                        mo1Var.resume(u1h.a, ((a) obj).createOnCancellationAction(this, this.e));
                        break;
                    }
                    throw new IllegalStateException(("unexpected state: " + obj).toString());
                }
                if (j4.a(f, this, obj, qce.f)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        reregisterClause(it.next());
                    }
                }
            }
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @Override // defpackage.oce
    public void disposeOnCompletion(@dza b94 b94Var) {
        this.c = b94Var;
    }

    @k1b
    @o1d
    public Object doSelect(@dza uy2<? super R> uy2Var) {
        return a(this, uy2Var);
    }

    @Override // defpackage.oce
    @dza
    public y03 getContext() {
        return this.a;
    }

    @Override // defpackage.ece
    public <P, Q> void invoke(@dza kce<? super P, ? extends Q> kceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
        ece.a.invoke(this, kceVar, wm6Var);
    }

    @Override // defpackage.boh
    public void invokeOnCancellation(@dza sbe<?> sbeVar, int i) {
        this.c = sbeVar;
        this.d = i;
    }

    @Override // defpackage.ece
    @q55
    @qz3(level = uz3.ERROR, message = "Replaced with the same extension function", replaceWith = @bkd(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    @zb9
    public void onTimeout(long j, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var) {
        ece.a.onTimeout(this, j, gm6Var);
    }

    @fb8(name = "register")
    public final void register(@dza nce<R>.a aVar, boolean z) {
        if (f.get(this) instanceof a) {
            return;
        }
        if (!z) {
            checkClauseObject(aVar.a);
        }
        if (!aVar.tryRegisterAsWaiter(this)) {
            f.set(this, aVar);
            return;
        }
        if (!z) {
            List<nce<R>.a> list = this.b;
            t08.checkNotNull(list);
            list.add(aVar);
        }
        aVar.g = this.c;
        aVar.h = this.d;
        this.c = null;
        this.d = -1;
    }

    @Override // defpackage.oce
    public void selectInRegistrationPhase(@k1b Object obj) {
        this.e = obj;
    }

    @Override // defpackage.oce
    public boolean trySelect(@dza Object obj, @k1b Object obj2) {
        return trySelectInternal(obj, obj2) == 0;
    }

    @dza
    public final atg trySelectDetailed(@dza Object obj, @k1b Object obj2) {
        return qce.TrySelectDetailedResult(trySelectInternal(obj, obj2));
    }

    public void invoke(@dza gce gceVar, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var) {
        register$default(this, new a(gceVar.getClauseObject(), gceVar.getRegFunc(), gceVar.getProcessResFunc(), qce.getPARAM_CLAUSE_0(), gm6Var, gceVar.getOnCancellationConstructor()), false, 1, null);
    }

    public <Q> void invoke(@dza ice<? extends Q> iceVar, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
        register$default(this, new a(iceVar.getClauseObject(), iceVar.getRegFunc(), iceVar.getProcessResFunc(), null, wm6Var, iceVar.getOnCancellationConstructor()), false, 1, null);
    }

    public <P, Q> void invoke(@dza kce<? super P, ? extends Q> kceVar, P p, @dza wm6<? super Q, ? super uy2<? super R>, ? extends Object> wm6Var) {
        register$default(this, new a(kceVar.getClauseObject(), kceVar.getRegFunc(), kceVar.getProcessResFunc(), p, wm6Var, kceVar.getOnCancellationConstructor()), false, 1, null);
    }

    @Override // defpackage.ao1
    public void invoke(@k1b Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == qce.g) {
                return;
            }
        } while (!j4.a(atomicReferenceFieldUpdater, this, obj, qce.h));
        List<nce<R>.a> list = this.b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).dispose();
        }
        this.e = qce.i;
        this.b = null;
    }
}
