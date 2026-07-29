package defpackage;

import androidx.compose.foundation.gestures.DraggableElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,649:1\n1223#2,6:650\n*S KotlinDebug\n*F\n+ 1 Draggable.kt\nandroidx/compose/foundation/gestures/DraggableKt\n*L\n139#1:650,6\n*E\n"})
public final class hh4 {

    @dza
    public static final an6<r13, kib, uy2<? super u1h>, Object> a = new a(null);

    @dza
    public static final an6<r13, Float, uy2<? super u1h>, Object> b = new b(null);

    @si3(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStarted$1", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements an6<r13, kib, uy2<? super u1h>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, kib kibVar, uy2<? super u1h> uy2Var) {
            return m2180invoked4ec7I(r13Var, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m2180invoked4ec7I(@dza r13 r13Var, long j, @k1b uy2<? super u1h> uy2Var) {
            return new a(uy2Var).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.DraggableKt$NoOpOnDragStopped$1", f = "Draggable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements an6<r13, Float, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(3, uy2Var);
        }

        @k1b
        public final Object invoke(@dza r13 r13Var, float f, @k1b uy2<? super u1h> uy2Var) {
            return new b(uy2Var).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, Float f, uy2<? super u1h> uy2Var) {
            return invoke(r13Var, f.floatValue(), uy2Var);
        }
    }

    public static final class c extends ah8 implements gm6<Float, u1h> {
        public final /* synthetic */ bff<gm6<Float, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(bff<? extends gm6<? super Float, u1h>> bffVar) {
            super(1);
            this.a = bffVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Float f) {
            invoke(f.floatValue());
            return u1h.a;
        }

        public final void invoke(float f) {
            this.a.getValue().invoke(Float.valueOf(f));
        }
    }

    @dza
    public static final kh4 DraggableState(@dza gm6<? super Float, u1h> gm6Var) {
        return new xo3(gm6Var);
    }

    @dza
    @edf
    public static final e draggable(@dza e eVar, @dza kh4 kh4Var, @dza xqb xqbVar, boolean z, @k1b voa voaVar, boolean z2, @dza an6<? super r13, ? super kib, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza an6<? super r13, ? super Float, ? super uy2<? super u1h>, ? extends Object> an6Var2, boolean z3) {
        return eVar.then(new DraggableElement(kh4Var, xqbVar, z, voaVar, z2, an6Var, an6Var2, z3));
    }

    @dza
    @rk2
    public static final kh4 rememberDraggableState(@dza gm6<? super Float, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-183245213, i, -1, "androidx.compose.foundation.gestures.rememberDraggableState (Draggable.kt:136)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, i & 14);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = DraggableState(new c(bffVarRememberUpdatedState));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        kh4 kh4Var = (kh4) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return kh4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-3MmeM6k, reason: not valid java name */
    public static final float m2177toFloat3MmeM6k(long j, xqb xqbVar) {
        return xqbVar == xqb.Vertical ? kib.m2900getYimpl(j) : kib.m2899getXimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-sF-c-tU, reason: not valid java name */
    public static final float m2178toFloatsFctU(long j, xqb xqbVar) {
        return xqbVar == xqb.Vertical ? kch.m2581getYimpl(j) : kch.m2580getXimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toValidVelocity-TH1AsA0, reason: not valid java name */
    public static final long m2179toValidVelocityTH1AsA0(long j) {
        return lch.Velocity(Float.isNaN(kch.m2580getXimpl(j)) ? 0.0f : kch.m2580getXimpl(j), Float.isNaN(kch.m2581getYimpl(j)) ? 0.0f : kch.m2581getYimpl(j));
    }
}
