package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidUiFrameClock.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,61:1\n314#2,11:62\n*S KotlinDebug\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock\n*L\n38#1:62,11\n*E\n"})
public final class xv implements fia {
    public static final int c = 8;

    @dza
    public final Choreographer a;

    @k1b
    public final vv b;

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ vv a;
        public final /* synthetic */ Choreographer.FrameCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(vv vvVar, Choreographer.FrameCallback frameCallback) {
            super(1);
            this.a = vvVar;
            this.b = frameCallback;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.removeFrameCallback$ui_release(this.b);
        }
    }

    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ Choreographer.FrameCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Choreographer.FrameCallback frameCallback) {
            super(1);
            this.b = frameCallback;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            xv.this.getChoreographer().removeFrameCallback(this.b);
        }
    }

    @p9f({"SMAP\nAndroidUiFrameClock.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiFrameClock.android.kt\nandroidx/compose/ui/platform/AndroidUiFrameClock$withFrameNanos$2$callback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    public static final class c implements Choreographer.FrameCallback {
        public final /* synthetic */ ko1<R> a;
        public final /* synthetic */ xv b;
        public final /* synthetic */ gm6<Long, R> c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ko1<? super R> ko1Var, xv xvVar, gm6<? super Long, ? extends R> gm6Var) {
            this.a = ko1Var;
            this.b = xvVar;
            this.c = gm6Var;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            Object objM3125constructorimpl;
            uy2 uy2Var = this.a;
            gm6<Long, R> gm6Var = this.c;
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

    public xv(@dza Choreographer choreographer, @k1b vv vvVar) {
        this.a = choreographer;
        this.b = vvVar;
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

    @dza
    public final Choreographer getChoreographer() {
        return this.a;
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
        vv vvVar = this.b;
        if (vvVar == null) {
            y03.b bVar = uy2Var.getContext().get(yy2.s);
            vvVar = bVar instanceof vv ? (vv) bVar : null;
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        c cVar = new c(mo1Var, this, gm6Var);
        if (vvVar == null || !t08.areEqual(vvVar.getChoreographer(), getChoreographer())) {
            getChoreographer().postFrameCallback(cVar);
            mo1Var.invokeOnCancellation(new b(cVar));
        } else {
            vvVar.postFrameCallback$ui_release(cVar);
            mo1Var.invokeOnCancellation(new a(vvVar, cVar));
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    public xv(@dza Choreographer choreographer) {
        this(choreographer, null);
    }
}
