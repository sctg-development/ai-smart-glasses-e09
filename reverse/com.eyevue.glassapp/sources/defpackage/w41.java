package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class w41<T> {

    @dza
    public final m13<T> a;

    @dza
    public final wm6<ky8<T>, uy2<? super u1h>, Object> b;
    public final long c;

    @dza
    public final r13 d;

    @dza
    public final dm6<u1h> e;

    @k1b
    public s68 f;

    @k1b
    public s68 g;

    @si3(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", i = {}, l = {ftg.D}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ w41<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(w41<T> w41Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = w41Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, uy2Var);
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
                long j = this.b.c;
                this.a = 1;
                if (qw3.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            if (!this.b.a.hasActiveObservers()) {
                s68 s68Var = this.b.f;
                if (s68Var != null) {
                    s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                }
                this.b.f = null;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ w41<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(w41<T> w41Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = w41Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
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
                ly8 ly8Var = new ly8(this.c.a, ((r13) this.b).getCoroutineContext());
                wm6 wm6Var = this.c.b;
                this.a = 1;
                if (wm6Var.invoke(ly8Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            this.c.e.invoke();
            return u1h.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w41(@dza m13<T> m13Var, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, long j, @dza r13 r13Var, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(m13Var, "liveData");
        t08.checkNotNullParameter(wm6Var, "block");
        t08.checkNotNullParameter(r13Var, "scope");
        t08.checkNotNullParameter(dm6Var, "onDone");
        this.a = m13Var;
        this.b = wm6Var;
        this.c = j;
        this.d = r13Var;
        this.e = dm6Var;
    }

    @be9
    public final void cancel() {
        if (this.g != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        this.g = of1.launch$default(this.d, g84.getMain().getImmediate(), null, new a(this, null), 2, null);
    }

    @be9
    public final void maybeRun() {
        s68 s68Var = this.g;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.g = null;
        if (this.f != null) {
            return;
        }
        this.f = of1.launch$default(this.d, null, null, new b(this, null), 3, null);
    }
}
