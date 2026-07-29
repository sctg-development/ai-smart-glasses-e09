package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class gra {
    public static final int c = 0;

    @dza
    public final AtomicReference<a> a = new AtomicReference<>(null);

    @dza
    public final ira b = ora.Mutex$default(false, 1, null);

    public static final class a {

        @dza
        public final uqa a;

        @dza
        public final s68 b;

        public a(@dza uqa uqaVar, @dza s68 s68Var) {
            this.a = uqaVar;
            this.b = s68Var;
        }

        public final boolean canInterrupt(@dza a aVar) {
            return this.a.compareTo(aVar.a) >= 0;
        }

        public final void cancel() {
            this.b.cancel((CancellationException) new ara());
        }

        @dza
        public final s68 getJob() {
            return this.b;
        }

        @dza
        public final uqa getPriority() {
            return this.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,178:1\n120#2,10:179\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutate$2\n*L\n130#1:179,10\n*E\n"})
    @si3(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {k17.u, 132}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class b<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public final /* synthetic */ gm6<uy2<? super R>, Object> C;
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public /* synthetic */ Object e;
        public final /* synthetic */ uqa f;
        public final /* synthetic */ gra m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(uqa uqaVar, gra graVar, gm6<? super uy2<? super R>, ? extends Object> gm6Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.f = uqaVar;
            this.m = graVar;
            this.C = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.f, this.m, this.C, uy2Var);
            bVar.e = obj;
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
            gm6<uy2<? super R>, Object> gm6Var;
            a aVar;
            gra graVar;
            a aVar2;
            Throwable th;
            gra graVar2;
            ira iraVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r1 = this.d;
            try {
                try {
                    if (r1 == 0) {
                        opd.throwOnFailure(obj);
                        r13 r13Var = (r13) this.e;
                        uqa uqaVar = this.f;
                        y03.b bVar = r13Var.getCoroutineContext().get(s68.y);
                        t08.checkNotNull(bVar);
                        a aVar3 = new a(uqaVar, (s68) bVar);
                        this.m.tryMutateOrCancel(aVar3);
                        iraVar = this.m.b;
                        gm6<uy2<? super R>, Object> gm6Var2 = this.C;
                        gra graVar3 = this.m;
                        this.e = aVar3;
                        this.a = iraVar;
                        this.b = gm6Var2;
                        this.c = graVar3;
                        this.d = 1;
                        if (iraVar.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        gm6Var = gm6Var2;
                        aVar = aVar3;
                        graVar = graVar3;
                    } else {
                        if (r1 != 1) {
                            if (r1 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            graVar2 = (gra) this.b;
                            iraVar2 = (ira) this.a;
                            aVar2 = (a) this.e;
                            try {
                                opd.throwOnFailure(obj);
                                fra.a(graVar2.a, aVar2, null);
                                iraVar2.unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                fra.a(graVar2.a, aVar2, null);
                                throw th;
                            }
                        }
                        graVar = (gra) this.c;
                        gm6Var = (gm6) this.b;
                        ira iraVar3 = (ira) this.a;
                        aVar = (a) this.e;
                        opd.throwOnFailure(obj);
                        iraVar = iraVar3;
                    }
                    this.e = aVar;
                    this.a = iraVar;
                    this.b = graVar;
                    this.c = null;
                    this.d = 2;
                    Object objInvoke = gm6Var.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    graVar2 = graVar;
                    iraVar2 = iraVar;
                    obj = objInvoke;
                    aVar2 = aVar;
                    fra.a(graVar2.a, aVar2, null);
                    iraVar2.unlock(null);
                    return obj;
                } catch (Throwable th3) {
                    aVar2 = aVar;
                    th = th3;
                    graVar2 = graVar;
                    fra.a(graVar2.a, aVar2, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r1.unlock(null);
                throw th4;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nInternalMutatorMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutateWith$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,178:1\n120#2,10:179\n*S KotlinDebug\n*F\n+ 1 InternalMutatorMutex.kt\nandroidx/compose/animation/core/MutatorMutex$mutateWith$2\n*L\n169#1:179,10\n*E\n"})
    @si3(c = "androidx.compose.animation.core.MutatorMutex$mutateWith$2", f = "InternalMutatorMutex.kt", i = {0, 0, 1, 1}, l = {k17.u, 171}, m = "invokeSuspend", n = {"mutator", "$this$withLock_u24default$iv", "mutator", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class c<R> extends yrf implements wm6<r13, uy2<? super R>, Object> {
        public final /* synthetic */ gra C;
        public final /* synthetic */ wm6<T, uy2<? super R>, Object> F;
        public final /* synthetic */ T H;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public int e;
        public /* synthetic */ Object f;
        public final /* synthetic */ uqa m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(uqa uqaVar, gra graVar, wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, T t, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.m = uqaVar;
            this.C = graVar;
            this.F = wm6Var;
            this.H = t;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.m, this.C, this.F, this.H, uy2Var);
            cVar.f = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super R> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, ira] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            ira iraVar;
            wm6 wm6Var;
            Object obj2;
            a aVar;
            gra graVar;
            a aVar2;
            Throwable th;
            gra graVar2;
            ira iraVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r1 = this.e;
            try {
                try {
                    if (r1 == 0) {
                        opd.throwOnFailure(obj);
                        r13 r13Var = (r13) this.f;
                        uqa uqaVar = this.m;
                        y03.b bVar = r13Var.getCoroutineContext().get(s68.y);
                        t08.checkNotNull(bVar);
                        a aVar3 = new a(uqaVar, (s68) bVar);
                        this.C.tryMutateOrCancel(aVar3);
                        iraVar = this.C.b;
                        wm6Var = this.F;
                        Object obj3 = this.H;
                        gra graVar3 = this.C;
                        this.f = aVar3;
                        this.a = iraVar;
                        this.b = wm6Var;
                        this.c = obj3;
                        this.d = graVar3;
                        this.e = 1;
                        if (iraVar.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = obj3;
                        aVar = aVar3;
                        graVar = graVar3;
                    } else {
                        if (r1 != 1) {
                            if (r1 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            graVar2 = (gra) this.b;
                            iraVar2 = (ira) this.a;
                            aVar2 = (a) this.f;
                            try {
                                opd.throwOnFailure(obj);
                                fra.a(graVar2.a, aVar2, null);
                                iraVar2.unlock(null);
                                return obj;
                            } catch (Throwable th2) {
                                th = th2;
                                fra.a(graVar2.a, aVar2, null);
                                throw th;
                            }
                        }
                        graVar = (gra) this.d;
                        obj2 = this.c;
                        wm6Var = (wm6) this.b;
                        ira iraVar3 = (ira) this.a;
                        aVar = (a) this.f;
                        opd.throwOnFailure(obj);
                        iraVar = iraVar3;
                    }
                    this.f = aVar;
                    this.a = iraVar;
                    this.b = graVar;
                    this.c = null;
                    this.d = null;
                    this.e = 2;
                    Object objInvoke = wm6Var.invoke(obj2, this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    graVar2 = graVar;
                    iraVar2 = iraVar;
                    obj = objInvoke;
                    aVar2 = aVar;
                    fra.a(graVar2.a, aVar2, null);
                    iraVar2.unlock(null);
                    return obj;
                } catch (Throwable th3) {
                    aVar2 = aVar;
                    th = th3;
                    graVar2 = graVar;
                    fra.a(graVar2.a, aVar2, null);
                    throw th;
                }
            } catch (Throwable th4) {
                r1.unlock(null);
                throw th4;
            }
        }
    }

    public static /* synthetic */ Object mutate$default(gra graVar, uqa uqaVar, gm6 gm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            uqaVar = uqa.Default;
        }
        return graVar.mutate(uqaVar, gm6Var, uy2Var);
    }

    public static /* synthetic */ Object mutateWith$default(gra graVar, Object obj, uqa uqaVar, wm6 wm6Var, uy2 uy2Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            uqaVar = uqa.Default;
        }
        return graVar.mutateWith(obj, uqaVar, wm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryMutateOrCancel(a aVar) {
        a aVar2;
        do {
            aVar2 = this.a.get();
            if (aVar2 != null && !aVar.canInterrupt(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!fra.a(this.a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.cancel();
        }
    }

    @k1b
    public final <R> Object mutate(@dza uqa uqaVar, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new b(uqaVar, this, gm6Var, null), uy2Var);
    }

    @k1b
    public final <T, R> Object mutateWith(T t, @dza uqa uqaVar, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        return s13.coroutineScope(new c(uqaVar, this, wm6Var, t, null), uy2Var);
    }
}
