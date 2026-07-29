package androidx.lifecycle;

import defpackage.ah8;
import defpackage.as8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.g13;
import defpackage.g84;
import defpackage.gm6;
import defpackage.js8;
import defpackage.k1b;
import defpackage.ko1;
import defpackage.lpd;
import defpackage.mo1;
import defpackage.o1d;
import defpackage.opd;
import defpackage.p9f;
import defpackage.t08;
import defpackage.tr4;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.v08;
import defpackage.w08;
import defpackage.wd9;
import defpackage.wp7;
import defpackage.zi3;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,207:1\n155#1,8:208\n155#1,8:216\n155#1,8:224\n155#1,8:232\n44#1,5:240\n155#1,8:245\n44#1,5:253\n155#1,8:258\n155#1,8:266\n155#1,8:274\n155#1,8:282\n314#2,9:290\n323#2,2:300\n17#3:299\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n48#1:208,8\n59#1:216,8\n72#1:224,8\n85#1:232,8\n99#1:240,5\n99#1:245,8\n99#1:253,5\n99#1:258,8\n112#1:266,8\n125#1:274,8\n138#1:282,8\n178#1:290,9\n178#1:300,2\n194#1:299\n*E\n"})
public final class h0 {

    @p9f({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,207:1\n17#2:208\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2\n*L\n202#1:208\n*E\n"})
    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ g13 a;
        public final /* synthetic */ j b;
        public final /* synthetic */ b c;

        /* JADX INFO: renamed from: androidx.lifecycle.h0$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2\n*L\n1#1,18:1\n202#2:19\n*E\n"})
        public static final class RunnableC0133a implements Runnable {
            public final /* synthetic */ j a;
            public final /* synthetic */ b b;

            public RunnableC0133a(j jVar, b bVar) {
                this.a = jVar;
                this.b = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeObserver(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g13 g13Var, j jVar, b bVar) {
            super(1);
            this.a = g13Var;
            this.b = jVar;
            this.c = bVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            g13 g13Var = this.a;
            tr4 tr4Var = tr4.a;
            if (g13Var.isDispatchNeeded(tr4Var)) {
                this.a.mo4859dispatch(tr4Var, new RunnableC0133a(this.b, this.c));
            } else {
                this.b.removeObserver(this.c);
            }
        }
    }

    public static final class b implements n {
        public final /* synthetic */ j.b a;
        public final /* synthetic */ j b;
        public final /* synthetic */ ko1<R> c;
        public final /* synthetic */ dm6<R> d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(j.b bVar, j jVar, ko1<? super R> ko1Var, dm6<? extends R> dm6Var) {
            this.a = bVar;
            this.b = jVar;
            this.c = ko1Var;
            this.d = dm6Var;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
            Object objM3125constructorimpl;
            t08.checkNotNullParameter(js8Var, "source");
            t08.checkNotNullParameter(aVar, "event");
            if (aVar != j.a.Companion.upTo(this.a)) {
                if (aVar == j.a.ON_DESTROY) {
                    this.b.removeObserver(this);
                    uy2 uy2Var = this.c;
                    lpd.a aVar2 = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(new as8())));
                    return;
                }
                return;
            }
            this.b.removeObserver(this);
            uy2 uy2Var2 = this.c;
            dm6<R> dm6Var = this.d;
            try {
                lpd.a aVar3 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(dm6Var.invoke());
            } catch (Throwable th) {
                lpd.a aVar4 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            uy2Var2.resumeWith(objM3125constructorimpl);
        }
    }

    @p9f({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,18:1\n194#2:19\n*E\n"})
    public static final class c implements Runnable {
        public final /* synthetic */ j a;
        public final /* synthetic */ b b;

        public c(j jVar, b bVar) {
            this.a = jVar;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.addObserver(this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$withStateAtLeastUnchecked$2\n*L\n1#1,207:1\n*E\n"})
    public static final class d<R> extends ah8 implements dm6<R> {
        public final /* synthetic */ dm6<R> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(dm6<? extends R> dm6Var) {
            super(0);
            this.a = dm6Var;
        }

        @Override // defpackage.dm6
        public final R invoke() {
            return this.a.invoke();
        }
    }

    @k1b
    @o1d
    public static final <R> Object suspendWithStateAtLeastUnchecked(@dza j jVar, @dza j.b bVar, boolean z, @dza g13 g13Var, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        b bVar2 = new b(bVar, jVar, mo1Var, dm6Var);
        if (z) {
            g13Var.mo4859dispatch(tr4.a, new c(jVar, bVar2));
        } else {
            jVar.addObserver(bVar2);
        }
        mo1Var.invokeOnCancellation(new a(g13Var, jVar, bVar2));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @k1b
    public static final <R> Object withCreated(@dza j jVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j.b bVar = j.b.CREATED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (jVar.getCurrentState() == j.b.DESTROYED) {
                throw new as8();
            }
            if (jVar.getCurrentState().compareTo(bVar) >= 0) {
                return dm6Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(jVar, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    private static final <R> Object withCreated$$forInline(j jVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        j.b bVar = j.b.CREATED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    @k1b
    public static final <R> Object withResumed(@dza j jVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j.b bVar = j.b.RESUMED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (jVar.getCurrentState() == j.b.DESTROYED) {
                throw new as8();
            }
            if (jVar.getCurrentState().compareTo(bVar) >= 0) {
                return dm6Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(jVar, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    private static final <R> Object withResumed$$forInline(j jVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        j.b bVar = j.b.RESUMED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    @k1b
    public static final <R> Object withStarted(@dza j jVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j.b bVar = j.b.STARTED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (jVar.getCurrentState() == j.b.DESTROYED) {
                throw new as8();
            }
            if (jVar.getCurrentState().compareTo(bVar) >= 0) {
                return dm6Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(jVar, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    private static final <R> Object withStarted$$forInline(j jVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        j.b bVar = j.b.STARTED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    @k1b
    public static final <R> Object withStateAtLeast(@dza j jVar, @dza j.b bVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        if (bVar.compareTo(j.b.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
        }
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (jVar.getCurrentState() == j.b.DESTROYED) {
                throw new as8();
            }
            if (jVar.getCurrentState().compareTo(bVar) >= 0) {
                return dm6Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(jVar, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    private static final <R> Object withStateAtLeast$$forInline(j jVar, j.b bVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        if (bVar.compareTo(j.b.CREATED) >= 0) {
            g84.getMain().getImmediate();
            wp7.mark(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
    }

    @k1b
    @o1d
    public static final <R> Object withStateAtLeastUnchecked(@dza j jVar, @dza j.b bVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (jVar.getCurrentState() == j.b.DESTROYED) {
                throw new as8();
            }
            if (jVar.getCurrentState().compareTo(bVar) >= 0) {
                return dm6Var.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(jVar, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    @o1d
    private static final <R> Object withStateAtLeastUnchecked$$forInline(j jVar, j.b bVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    private static final <R> Object withCreated$$forInline(js8 js8Var, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        js8Var.getLifecycle();
        j.b bVar = j.b.CREATED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    private static final <R> Object withResumed$$forInline(js8 js8Var, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        js8Var.getLifecycle();
        j.b bVar = j.b.RESUMED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    private static final <R> Object withStarted$$forInline(js8 js8Var, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        js8Var.getLifecycle();
        j.b bVar = j.b.STARTED;
        g84.getMain().getImmediate();
        wp7.mark(3);
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(js8 js8Var, j.b bVar, dm6<? extends R> dm6Var, uy2<? super R> uy2Var) {
        js8Var.getLifecycle();
        if (bVar.compareTo(j.b.CREATED) >= 0) {
            g84.getMain().getImmediate();
            wp7.mark(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
    }

    @k1b
    public static final <R> Object withCreated(@dza js8 js8Var, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j lifecycle = js8Var.getLifecycle();
        j.b bVar = j.b.CREATED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != j.b.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(bVar) >= 0) {
                    return dm6Var.invoke();
                }
            } else {
                throw new as8();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    @k1b
    public static final <R> Object withResumed(@dza js8 js8Var, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j lifecycle = js8Var.getLifecycle();
        j.b bVar = j.b.RESUMED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != j.b.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(bVar) >= 0) {
                    return dm6Var.invoke();
                }
            } else {
                throw new as8();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    @k1b
    public static final <R> Object withStarted(@dza js8 js8Var, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j lifecycle = js8Var.getLifecycle();
        j.b bVar = j.b.STARTED;
        wd9 immediate = g84.getMain().getImmediate();
        boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != j.b.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(bVar) >= 0) {
                    return dm6Var.invoke();
                }
            } else {
                throw new as8();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
    }

    @k1b
    public static final <R> Object withStateAtLeast(@dza js8 js8Var, @dza j.b bVar, @dza dm6<? extends R> dm6Var, @dza uy2<? super R> uy2Var) {
        j lifecycle = js8Var.getLifecycle();
        if (bVar.compareTo(j.b.CREATED) >= 0) {
            wd9 immediate = g84.getMain().getImmediate();
            boolean zIsDispatchNeeded = immediate.isDispatchNeeded(uy2Var.getContext());
            if (!zIsDispatchNeeded) {
                if (lifecycle.getCurrentState() != j.b.DESTROYED) {
                    if (lifecycle.getCurrentState().compareTo(bVar) >= 0) {
                        return dm6Var.invoke();
                    }
                } else {
                    throw new as8();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, bVar, zIsDispatchNeeded, immediate, new d(dm6Var), uy2Var);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
    }
}
