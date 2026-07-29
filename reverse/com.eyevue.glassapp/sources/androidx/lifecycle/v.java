package androidx.lifecycle;

import defpackage.dza;
import defpackage.g84;
import defpackage.gdd;
import defpackage.ira;
import defpackage.js8;
import defpackage.k1b;
import defpackage.ko1;
import defpackage.lpd;
import defpackage.mf1;
import defpackage.mo1;
import defpackage.of1;
import defpackage.opd;
import defpackage.ora;
import defpackage.p9f;
import defpackage.r13;
import defpackage.s13;
import defpackage.s68;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uq9;
import defpackage.uy2;
import defpackage.v08;
import defpackage.w08;
import defpackage.wd9;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.zi3;
import java.util.concurrent.CancellationException;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class v {

    @si3(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ j c;
        public final /* synthetic */ j.b d;
        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> e;

        /* JADX INFO: renamed from: androidx.lifecycle.v$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,165:1\n314#2,11:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n97#1:166,11\n*E\n"})
        @si3(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", i = {0, 0}, l = {uq9.y1}, m = "invokeSuspend", n = {"launchedJob", "observer"}, s = {"L$0", "L$1"})
        public static final class C0137a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public final /* synthetic */ j C;
            public final /* synthetic */ j.b F;
            public final /* synthetic */ r13 H;
            public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> L;
            public Object a;
            public Object b;
            public Object c;
            public Object d;
            public Object e;
            public Object f;
            public int m;

            /* JADX INFO: renamed from: androidx.lifecycle.v$a$a$a, reason: collision with other inner class name */
            public static final class C0138a implements n {
                public final /* synthetic */ j.a a;
                public final /* synthetic */ gdd.h<s68> b;
                public final /* synthetic */ r13 c;
                public final /* synthetic */ j.a d;
                public final /* synthetic */ ko1<u1h> e;
                public final /* synthetic */ ira f;
                public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> m;

                /* JADX INFO: renamed from: androidx.lifecycle.v$a$a$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,165:1\n120#2,10:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n109#1:166,10\n*E\n"})
                @si3(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {0, 1}, l = {171, BuiltinOperator.RANK}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
                public static final class C0139a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public Object a;
                    public Object b;
                    public int c;
                    public final /* synthetic */ ira d;
                    public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> e;

                    /* JADX INFO: renamed from: androidx.lifecycle.v$a$a$a$a$a, reason: collision with other inner class name */
                    @si3(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
                    public static final class C0140a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                        public int a;
                        public /* synthetic */ Object b;
                        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C0140a(wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super C0140a> uy2Var) {
                            super(2, uy2Var);
                            this.c = wm6Var;
                        }

                        @Override // defpackage.wo0
                        @dza
                        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                            C0140a c0140a = new C0140a(this.c, uy2Var);
                            c0140a.b = obj;
                            return c0140a;
                        }

                        @Override // defpackage.wm6
                        @k1b
                        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                            return ((C0140a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                        }

                        @Override // defpackage.wo0
                        @k1b
                        public final Object invokeSuspend(@dza Object obj) {
                            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                            int i = this.a;
                            if (i == 0) {
                                opd.throwOnFailure(obj);
                                r13 r13Var = (r13) this.b;
                                wm6<r13, uy2<? super u1h>, Object> wm6Var = this.c;
                                this.a = 1;
                                if (wm6Var.invoke(r13Var, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                opd.throwOnFailure(obj);
                            }
                            return u1h.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0139a(ira iraVar, wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super C0139a> uy2Var) {
                        super(2, uy2Var);
                        this.d = iraVar;
                        this.e = wm6Var;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new C0139a(this.d, this.e, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0139a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) throws Throwable {
                        ira iraVar;
                        wm6<r13, uy2<? super u1h>, Object> wm6Var;
                        ira iraVar2;
                        Throwable th;
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.c;
                        try {
                            if (i == 0) {
                                opd.throwOnFailure(obj);
                                iraVar = this.d;
                                wm6Var = this.e;
                                this.a = iraVar;
                                this.b = wm6Var;
                                this.c = 1;
                                if (iraVar.lock(null, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    if (i != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    iraVar2 = (ira) this.a;
                                    try {
                                        opd.throwOnFailure(obj);
                                        u1h u1hVar = u1h.a;
                                        iraVar2.unlock(null);
                                        return u1hVar;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        iraVar2.unlock(null);
                                        throw th;
                                    }
                                }
                                wm6Var = (wm6) this.b;
                                ira iraVar3 = (ira) this.a;
                                opd.throwOnFailure(obj);
                                iraVar = iraVar3;
                            }
                            C0140a c0140a = new C0140a(wm6Var, null);
                            this.a = iraVar;
                            this.b = null;
                            this.c = 2;
                            if (s13.coroutineScope(c0140a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            iraVar2 = iraVar;
                            u1h u1hVar2 = u1h.a;
                            iraVar2.unlock(null);
                            return u1hVar2;
                        } catch (Throwable th3) {
                            iraVar2 = iraVar;
                            th = th3;
                            iraVar2.unlock(null);
                            throw th;
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public C0138a(j.a aVar, gdd.h<s68> hVar, r13 r13Var, j.a aVar2, ko1<? super u1h> ko1Var, ira iraVar, wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
                    this.a = aVar;
                    this.b = hVar;
                    this.c = r13Var;
                    this.d = aVar2;
                    this.e = ko1Var;
                    this.f = iraVar;
                    this.m = wm6Var;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [T, s68] */
                @Override // androidx.lifecycle.n
                public final void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
                    t08.checkNotNullParameter(js8Var, "<anonymous parameter 0>");
                    t08.checkNotNullParameter(aVar, "event");
                    if (aVar == this.a) {
                        this.b.a = of1.launch$default(this.c, null, null, new C0139a(this.f, this.m, null), 3, null);
                        return;
                    }
                    if (aVar == this.d) {
                        s68 s68Var = this.b.a;
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.b.a = null;
                    }
                    if (aVar == j.a.ON_DESTROY) {
                        ko1<u1h> ko1Var = this.e;
                        lpd.a aVar2 = lpd.b;
                        ko1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0137a(j jVar, j.b bVar, r13 r13Var, wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super C0137a> uy2Var) {
                super(2, uy2Var);
                this.C = jVar;
                this.F = bVar;
                this.H = r13Var;
                this.L = wm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0137a(this.C, this.F, this.H, this.L, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0137a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
            /* JADX WARN: Type inference failed for: r10v0, types: [T, androidx.lifecycle.v$a$a$a, java.lang.Object] */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) throws Throwable {
                gdd.h hVar;
                gdd.h hVar2;
                s68 s68Var;
                n nVar;
                s68 s68Var2;
                n nVar2;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.m;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    hVar2 = (gdd.h) this.b;
                    hVar = (gdd.h) this.a;
                    try {
                        opd.throwOnFailure(obj);
                        s68Var2 = (s68) hVar.a;
                        if (s68Var2 != null) {
                            s68.a.cancel$default(s68Var2, (CancellationException) null, 1, (Object) null);
                        }
                        nVar2 = (n) hVar2.a;
                        if (nVar2 != null) {
                            this.C.removeObserver(nVar2);
                        }
                        return u1h.a;
                    } catch (Throwable th) {
                        th = th;
                        s68Var = (s68) hVar.a;
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        nVar = (n) hVar2.a;
                        if (nVar != null) {
                            this.C.removeObserver(nVar);
                        }
                        throw th;
                    }
                }
                opd.throwOnFailure(obj);
                if (this.C.getCurrentState() == j.b.DESTROYED) {
                    return u1h.a;
                }
                gdd.h hVar3 = new gdd.h();
                gdd.h hVar4 = new gdd.h();
                try {
                    j.b bVar = this.F;
                    j jVar = this.C;
                    r13 r13Var = this.H;
                    wm6<r13, uy2<? super u1h>, Object> wm6Var = this.L;
                    this.a = hVar3;
                    this.b = hVar4;
                    this.c = bVar;
                    this.d = jVar;
                    this.e = r13Var;
                    this.f = wm6Var;
                    this.m = 1;
                    mo1 mo1Var = new mo1(v08.intercepted(this), 1);
                    mo1Var.initCancellability();
                    j.a.C0134a c0134a = j.a.Companion;
                    ?? c0138a = new C0138a(c0134a.upTo(bVar), hVar3, r13Var, c0134a.downFrom(bVar), mo1Var, ora.Mutex$default(false, 1, null), wm6Var);
                    hVar4.a = c0138a;
                    t08.checkNotNull(c0138a, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    jVar.addObserver((n) c0138a);
                    Object result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    hVar = hVar3;
                    hVar2 = hVar4;
                    s68Var2 = (s68) hVar.a;
                    if (s68Var2 != null) {
                        s68.a.cancel$default(s68Var2, (CancellationException) null, 1, (Object) null);
                    }
                    nVar2 = (n) hVar2.a;
                    if (nVar2 != null) {
                        this.C.removeObserver(nVar2);
                    }
                    return u1h.a;
                } catch (Throwable th2) {
                    th = th2;
                    hVar = hVar3;
                    hVar2 = hVar4;
                    s68Var = (s68) hVar.a;
                    if (s68Var != null) {
                        s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                    }
                    nVar = (n) hVar2.a;
                    if (nVar != null) {
                        this.C.removeObserver(nVar);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(j jVar, j.b bVar, wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = jVar;
            this.d = bVar;
            this.e = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, this.e, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                wd9 immediate = g84.getMain().getImmediate();
                C0137a c0137a = new C0137a(this.c, this.d, r13Var, this.e, null);
                this.a = 1;
                if (mf1.withContext(immediate, c0137a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @k1b
    public static final Object repeatOnLifecycle(@dza j jVar, @dza j.b bVar, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        if (bVar == j.b.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (jVar.getCurrentState() == j.b.DESTROYED) {
            return u1h.a;
        }
        Object objCoroutineScope = s13.coroutineScope(new a(jVar, bVar, wm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @k1b
    public static final Object repeatOnLifecycle(@dza js8 js8Var, @dza j.b bVar, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(js8Var.getLifecycle(), bVar, wm6Var, uy2Var);
        return objRepeatOnLifecycle == w08.getCOROUTINE_SUSPENDED() ? objRepeatOnLifecycle : u1h.a;
    }
}
