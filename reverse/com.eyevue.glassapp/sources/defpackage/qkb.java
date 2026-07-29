package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class qkb {
    public final boolean a;

    @dza
    public final zr1<tl0> b = ms1.Channel$default(-2, pe1.SUSPEND, null, 4, null);

    @dza
    public final s68 c;

    @si3(c = "androidx.activity.compose.OnBackInstance$job$1", f = "PredictiveBackHandler.kt", i = {0}, l = {154}, m = "invokeSuspend", n = {"completed"}, s = {"L$0"})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ wm6<iu5<tl0>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ qkb d;

        /* JADX INFO: renamed from: qkb$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.activity.compose.OnBackInstance$job$1$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0615a extends yrf implements an6<dv5<? super tl0>, Throwable, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ gdd.a b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0615a(gdd.a aVar, uy2<? super C0615a> uy2Var) {
                super(3, uy2Var);
                this.b = aVar;
            }

            @Override // defpackage.an6
            @k1b
            public final Object invoke(@dza dv5<? super tl0> dv5Var, @k1b Throwable th, @k1b uy2<? super u1h> uy2Var) {
                return new C0615a(this.b, uy2Var).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.b.a = true;
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super iu5<tl0>, ? super uy2<? super u1h>, ? extends Object> wm6Var, qkb qkbVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = qkbVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            gdd.a aVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gdd.a aVar2 = new gdd.a();
                wm6<iu5<tl0>, uy2<? super u1h>, Object> wm6Var = this.c;
                iu5<tl0> iu5VarOnCompletion = mv5.onCompletion(mv5.consumeAsFlow(this.d.getChannel()), new C0615a(aVar2, null));
                this.a = aVar2;
                this.b = 1;
                if (wm6Var.invoke(iu5VarOnCompletion, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aVar = aVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (gdd.a) this.a;
                opd.throwOnFailure(obj);
            }
            if (aVar.a) {
                return u1h.a;
            }
            throw new IllegalStateException("You must collect the progress flow");
        }
    }

    public qkb(@dza r13 r13Var, boolean z, @dza wm6<? super iu5<tl0>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.a = z;
        this.c = of1.launch$default(r13Var, null, null, new a(wm6Var, this, null), 3, null);
    }

    public final void cancel() {
        this.b.cancel(new CancellationException("onBack cancelled"));
        s68.a.cancel$default(this.c, (CancellationException) null, 1, (Object) null);
    }

    public final boolean close() {
        return pfe.a.close$default(this.b, null, 1, null);
    }

    @dza
    public final zr1<tl0> getChannel() {
        return this.b;
    }

    @dza
    public final s68 getJob() {
        return this.c;
    }

    public final boolean isPredictiveBack() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: send-JP2dKIU, reason: not valid java name */
    public final Object m3993sendJP2dKIU(@dza tl0 tl0Var) {
        return this.b.mo1088trySendJP2dKIU(tl0Var);
    }
}
