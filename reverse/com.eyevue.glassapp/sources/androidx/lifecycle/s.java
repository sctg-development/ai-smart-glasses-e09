package androidx.lifecycle;

import defpackage.dza;
import defpackage.fb8;
import defpackage.g84;
import defpackage.h4c;
import defpackage.js8;
import defpackage.k1b;
import defpackage.mf1;
import defpackage.opd;
import defpackage.qz3;
import defpackage.r13;
import defpackage.s68;
import defpackage.si3;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "PausingDispatcherKt")
public final class s {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.jvm.kt", i = {0}, l = {205}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"})
    public static final class a<T> extends yrf implements wm6<r13, uy2<? super T>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ j c;
        public final /* synthetic */ j.b d;
        public final /* synthetic */ wm6<r13, uy2<? super T>, Object> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(j jVar, j.b bVar, wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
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
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super T> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            k kVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) this.b;
                try {
                    opd.throwOnFailure(obj);
                    kVar.finish();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    kVar.finish();
                    throw th;
                }
            }
            opd.throwOnFailure(obj);
            s68 s68Var = (s68) ((r13) this.b).getCoroutineContext().get(s68.y);
            if (s68Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job");
            }
            h4c h4cVar = new h4c();
            k kVar2 = new k(this.c, this.d, h4cVar.c, s68Var);
            try {
                wm6<r13, uy2<? super T>, Object> wm6Var = this.e;
                this.b = kVar2;
                this.a = 1;
                obj = mf1.withContext(h4cVar, wm6Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                kVar = kVar2;
                kVar.finish();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                kVar = kVar2;
                kVar.finish();
                throw th;
            }
        }
    }

    @qz3(message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenCreated(@dza js8 js8Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenCreated(js8Var.getLifecycle(), wm6Var, uy2Var);
    }

    @qz3(message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenResumed(@dza js8 js8Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenResumed(js8Var.getLifecycle(), wm6Var, uy2Var);
    }

    @qz3(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenStarted(@dza js8 js8Var, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenStarted(js8Var.getLifecycle(), wm6Var, uy2Var);
    }

    @qz3(message = "whenStateAtLeast has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStateAtLeast for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenStateAtLeast(@dza j jVar, @dza j.b bVar, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return mf1.withContext(g84.getMain().getImmediate(), new a(jVar, bVar, wm6Var, null), uy2Var);
    }

    @qz3(message = "whenCreated has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withCreated for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenCreated(@dza j jVar, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenStateAtLeast(jVar, j.b.CREATED, wm6Var, uy2Var);
    }

    @qz3(message = "whenResumed has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withResumed for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenResumed(@dza j jVar, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenStateAtLeast(jVar, j.b.RESUMED, wm6Var, uy2Var);
    }

    @qz3(message = "whenStarted has been deprecated because it runs the block on a pausing dispatcher that suspends, rather than cancels work when the lifecycle state goes below the given state. Use withStarted for non-suspending work that needs to run only once when the Lifecycle changes.")
    @k1b
    public static final <T> Object whenStarted(@dza j jVar, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return whenStateAtLeast(jVar, j.b.STARTED, wm6Var, uy2Var);
    }
}
