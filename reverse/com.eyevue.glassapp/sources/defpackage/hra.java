package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class hra {
    public static final int c = 0;

    @dza
    public final AtomicReference<c> a = new AtomicReference<>(null);

    @dza
    public final ira b = ora.Mutex$default(false, 1, null);

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,214:1\n120#2,10:215\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutate$2\n*L\n130#1:215,10\n*E\n"})
    @si3(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {220, 132}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class a<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public final /* synthetic */ gm6<uy2<? super R>, Object> C;
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ tqa f;
        public final /* synthetic */ hra m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(tqa tqaVar, hra hraVar, gm6<? super uy2<? super R>, ? extends Object> gm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.f = tqaVar;
            this.m = hraVar;
            this.C = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.f, this.m, this.C, uy2Var);
            aVar.e = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super R> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, ira] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ira iraVar;
            gm6<uy2<? super R>, Object> gm6Var;
            c cVar;
            hra hraVar;
            c cVar2;
            Throwable th;
            hra hraVar2;
            ira iraVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r1 = this.d;
            try {
                try {
                    if (r1 == 0) {
                        opd.throwOnFailure(obj);
                        r13 r13Var = (r13) this.e;
                        tqa tqaVar = this.f;
                        y03.b bVar = r13Var.getCoroutineContext().get(s68.y);
                        t08.checkNotNull(bVar);
                        c cVar3 = new c(tqaVar, (s68) bVar);
                        this.m.tryMutateOrCancel(cVar3);
                        iraVar = this.m.b;
                        gm6<uy2<? super R>, Object> gm6Var2 = this.C;
                        hra hraVar3 = this.m;
                        this.e = cVar3;
                        this.a = iraVar;
                        this.b = gm6Var2;
                        this.c = hraVar3;
                        this.d = 1;
                        if (iraVar.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        gm6Var = gm6Var2;
                        cVar = cVar3;
                        hraVar = hraVar3;
                    } else {
                        if (r1 != 1) {
                            if (r1 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            hraVar2 = (hra) this.b;
                            iraVar2 = (ira) this.a;
                            cVar2 = (c) this.e;
                            try {
                                opd.throwOnFailure(obj);
                                fra.a(hraVar2.a, cVar2, null);
                                iraVar2.unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                fra.a(hraVar2.a, cVar2, null);
                                throw th;
                            }
                        }
                        hraVar = (hra) this.c;
                        gm6Var = (gm6) this.b;
                        ira iraVar3 = (ira) this.a;
                        cVar = (c) this.e;
                        opd.throwOnFailure(obj);
                        iraVar = iraVar3;
                    }
                    this.e = cVar;
                    this.a = iraVar;
                    this.b = hraVar;
                    this.c = null;
                    this.d = 2;
                    Object objInvoke = gm6Var.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hraVar2 = hraVar;
                    iraVar2 = iraVar;
                    obj = objInvoke;
                    cVar2 = cVar;
                    fra.a(hraVar2.a, cVar2, null);
                    iraVar2.unlock(null);
                    return obj;
                } catch (Throwable th3) {
                    cVar2 = cVar;
                    th = th3;
                    hraVar2 = hraVar;
                    fra.a(hraVar2.a, cVar2, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r1.unlock(null);
                throw th4;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,214:1\n120#2,10:215\n*S KotlinDebug\n*F\n+ 1 MutatorMutex.kt\nandroidx/compose/foundation/MutatorMutex$mutateWith$2\n*L\n171#1:215,10\n*E\n"})
    @si3(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", i = {0, 0, 1, 1}, l = {220, 173}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class b<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public final /* synthetic */ hra C;
        public final /* synthetic */ wm6<T, uy2<? super R>, Object> F;
        public final /* synthetic */ T H;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public /* synthetic */ Object f;
        public final /* synthetic */ tqa m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(tqa tqaVar, hra hraVar, wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, T t, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.m = tqaVar;
            this.C = hraVar;
            this.F = wm6Var;
            this.H = t;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.m, this.C, this.F, this.H, uy2Var);
            bVar.f = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super R> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, ira] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ira iraVar;
            wm6 wm6Var;
            Object obj2;
            c cVar;
            hra hraVar;
            c cVar2;
            Throwable th;
            hra hraVar2;
            ira iraVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r1 = this.e;
            try {
                try {
                    if (r1 == 0) {
                        opd.throwOnFailure(obj);
                        r13 r13Var = (r13) this.f;
                        tqa tqaVar = this.m;
                        y03.b bVar = r13Var.getCoroutineContext().get(s68.y);
                        t08.checkNotNull(bVar);
                        c cVar3 = new c(tqaVar, (s68) bVar);
                        this.C.tryMutateOrCancel(cVar3);
                        iraVar = this.C.b;
                        wm6Var = this.F;
                        Object obj3 = this.H;
                        hra hraVar3 = this.C;
                        this.f = cVar3;
                        this.a = iraVar;
                        this.b = wm6Var;
                        this.c = obj3;
                        this.d = hraVar3;
                        this.e = 1;
                        if (iraVar.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = obj3;
                        cVar = cVar3;
                        hraVar = hraVar3;
                    } else {
                        if (r1 != 1) {
                            if (r1 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            hraVar2 = (hra) this.b;
                            iraVar2 = (ira) this.a;
                            cVar2 = (c) this.f;
                            try {
                                opd.throwOnFailure(obj);
                                fra.a(hraVar2.a, cVar2, null);
                                iraVar2.unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                fra.a(hraVar2.a, cVar2, null);
                                throw th;
                            }
                        }
                        hraVar = (hra) this.d;
                        obj2 = this.c;
                        wm6Var = (wm6) this.b;
                        ira iraVar3 = (ira) this.a;
                        cVar = (c) this.f;
                        opd.throwOnFailure(obj);
                        iraVar = iraVar3;
                    }
                    this.f = cVar;
                    this.a = iraVar;
                    this.b = hraVar;
                    this.c = null;
                    this.d = null;
                    this.e = 2;
                    Object objInvoke = wm6Var.invoke(obj2, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hraVar2 = hraVar;
                    iraVar2 = iraVar;
                    obj = objInvoke;
                    cVar2 = cVar;
                    fra.a(hraVar2.a, cVar2, null);
                    iraVar2.unlock(null);
                    return obj;
                } catch (Throwable th3) {
                    cVar2 = cVar;
                    th = th3;
                    hraVar2 = hraVar;
                    fra.a(hraVar2.a, cVar2, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r1.unlock(null);
                throw th4;
            }
        }
    }

    public static final class c {

        @dza
        public final tqa a;

        @dza
        public final s68 b;

        public c(@dza tqa tqaVar, @dza s68 s68Var) {
            this.a = tqaVar;
            this.b = s68Var;
        }

        public final boolean canInterrupt(@dza c cVar) {
            return this.a.compareTo(cVar.a) >= 0;
        }

        public final void cancel() {
            this.b.cancel((CancellationException) new zqa());
        }

        @dza
        public final s68 getJob() {
            return this.b;
        }

        @dza
        public final tqa getPriority() {
            return this.a;
        }
    }

    public static /* synthetic */ Object mutate$default(hra hraVar, tqa tqaVar, gm6 gm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tqaVar = tqa.Default;
        }
        return hraVar.mutate(tqaVar, gm6Var, uy2Var);
    }

    public static /* synthetic */ Object mutateWith$default(hra hraVar, Object obj, tqa tqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            tqaVar = tqa.Default;
        }
        return hraVar.mutateWith(obj, tqaVar, wm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryMutateOrCancel(c cVar) {
        c cVar2;
        do {
            cVar2 = this.a.get();
            if (cVar2 != null && !cVar.canInterrupt(cVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!fra.a(this.a, cVar2, cVar));
        if (cVar2 != null) {
            cVar2.cancel();
        }
    }

    @k1b
    public final <R> Object mutate(@dza tqa tqaVar, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new a(tqaVar, this, gm6Var, null), uy2Var);
    }

    @k1b
    public final <T, R> Object mutateWith(T t, @dza tqa tqaVar, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new b(tqaVar, this, wm6Var, t, null), uy2Var);
    }

    @o1d
    public final boolean tryLock() {
        return ira.a.tryLock$default(this.b, null, 1, null);
    }

    public final boolean tryMutate(@dza dm6<u1h> dm6Var) {
        boolean zTryLock = tryLock();
        if (zTryLock) {
            try {
                dm6Var.invoke();
            } finally {
                wp7.finallyStart(1);
                unlock();
                wp7.finallyEnd(1);
            }
        }
        return zTryLock;
    }

    @o1d
    public final void unlock() {
        ira.a.unlock$default(this.b, null, 1, null);
    }
}
