package defpackage;

import androidx.lifecycle.j;
import androidx.lifecycle.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zr8 implements r13 {

    @si3(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.jvm.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return zr8.this.new a(this.c, uy2Var);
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
                j lifecycle$lifecycle_common = zr8.this.getLifecycle$lifecycle_common();
                wm6<r13, uy2<? super u1h>, Object> wm6Var = this.c;
                this.a = 1;
                if (s.whenCreated(lifecycle$lifecycle_common, wm6Var, this) == coroutine_suspended) {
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

    @si3(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.jvm.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return zr8.this.new b(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                j lifecycle$lifecycle_common = zr8.this.getLifecycle$lifecycle_common();
                wm6<r13, uy2<? super u1h>, Object> wm6Var = this.c;
                this.a = 1;
                if (s.whenResumed(lifecycle$lifecycle_common, wm6Var, this) == coroutine_suspended) {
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

    @si3(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.jvm.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return zr8.this.new c(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                j lifecycle$lifecycle_common = zr8.this.getLifecycle$lifecycle_common();
                wm6<r13, uy2<? super u1h>, Object> wm6Var = this.c;
                this.a = 1;
                if (s.whenStarted(lifecycle$lifecycle_common, wm6Var, this) == coroutine_suspended) {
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

    @dza
    public abstract j getLifecycle$lifecycle_common();

    @qz3(message = "launchWhenCreated is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.CREATED.")
    @dza
    public final s68 launchWhenCreated(@dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        return of1.launch$default(this, null, null, new a(wm6Var, null), 3, null);
    }

    @qz3(message = "launchWhenResumed is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.RESUMED.")
    @dza
    public final s68 launchWhenResumed(@dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        return of1.launch$default(this, null, null, new b(wm6Var, null), 3, null);
    }

    @qz3(message = "launchWhenStarted is deprecated as it can lead to wasted resources in some cases. Replace with suspending repeatOnLifecycle to run the block whenever the Lifecycle state is at least Lifecycle.State.STARTED.")
    @dza
    public final s68 launchWhenStarted(@dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "block");
        return of1.launch$default(this, null, null, new c(wm6Var, null), 3, null);
    }
}
