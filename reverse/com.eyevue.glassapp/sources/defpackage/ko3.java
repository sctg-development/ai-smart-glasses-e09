package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nActualAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActualAndroid.android.kt\nandroidx/compose/runtime/DefaultChoreographerFrameClock\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,126:1\n314#2,11:127\n*S KotlinDebug\n*F\n+ 1 ActualAndroid.android.kt\nandroidx/compose/runtime/DefaultChoreographerFrameClock\n*L\n64#1:127,11\n*E\n"})
public final class ko3 implements fia {

    @dza
    public static final ko3 a = new ko3();
    public static final Choreographer b = (Choreographer) mf1.runBlocking(g84.getMain().getImmediate(), new a(null));

    @si3(c = "androidx.compose.runtime.DefaultChoreographerFrameClock$choreographer$1", f = "ActualAndroid.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super Choreographer>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Choreographer> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return Choreographer.getInstance();
        }
    }

    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ Choreographer.FrameCallback a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.a = frameCallback;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            ko3.b.removeFrameCallback(this.a);
        }
    }

    @p9f({"SMAP\nActualAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActualAndroid.android.kt\nandroidx/compose/runtime/DefaultChoreographerFrameClock$withFrameNanos$2$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
    public static final class c implements Choreographer.FrameCallback {
        public final /* synthetic */ ko1<R> a;
        public final /* synthetic */ gm6<Long, R> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ko1<? super R> ko1Var, gm6<? super Long, ? extends R> gm6Var) {
            this.a = ko1Var;
            this.b = gm6Var;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            Object objM3125constructorimpl;
            uy2 uy2Var = this.a;
            ko3 ko3Var = ko3.a;
            gm6<Long, R> gm6Var = this.b;
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(gm6Var.invoke(Long.valueOf(j)));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            uy2Var.resumeWith(objM3125constructorimpl);
        }
    }

    private ko3() {
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) fia.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) fia.a.get(this, cVar);
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return fia.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return fia.a.plus(this, y03Var);
    }

    @Override // defpackage.fia
    @k1b
    public <R> Object withFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        c cVar = new c(mo1Var, gm6Var);
        b.postFrameCallback(cVar);
        mo1Var.invokeOnCancellation(new b(cVar));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }
}
