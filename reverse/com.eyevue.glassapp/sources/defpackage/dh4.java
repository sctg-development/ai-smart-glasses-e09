package defpackage;

import androidx.compose.foundation.gestures.Draggable2DCompatElement;
import androidx.compose.foundation.gestures.Draggable2DElement;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDraggable2D.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,509:1\n1223#2,6:510\n*S KotlinDebug\n*F\n+ 1 Draggable2D.kt\nandroidx/compose/foundation/gestures/Draggable2DKt\n*L\n123#1:510,6\n*E\n"})
public final class dh4 {

    @dza
    public static final an6<r13, kib, uy2<? super u1h>, Object> a = new b(null);

    @dza
    public static final gm6<kib, u1h> b = a.a;

    @dza
    public static final an6<r13, kch, uy2<? super u1h>, Object> c = new d(null);

    @dza
    public static final gm6<kch, u1h> d = c.a;

    public static final class a extends ah8 implements gm6<kib, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m1344invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1344invokek4lQ0M(long j) {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStarted$1", f = "Draggable2D.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements an6<r13, kib, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, kib kibVar, uy2<? super u1h> uy2Var) {
            return m1345invoked4ec7I(r13Var, kibVar.m2909unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m1345invoked4ec7I(@dza r13 r13Var, long j, @k1b uy2<? super u1h> uy2Var) {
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
    }

    public static final class c extends ah8 implements gm6<kch, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kch kchVar) {
            m1346invokeTH1AsA0(kchVar.m2589unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-TH1AsA0, reason: not valid java name */
        public final void m1346invokeTH1AsA0(long j) {
        }
    }

    @si3(c = "androidx.compose.foundation.gestures.Draggable2DKt$NoOpOnDragStopped$1", f = "Draggable2D.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements an6<r13, kch, uy2<? super u1h>, Object> {
        public int a;

        public d(uy2<? super d> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, kch kchVar, uy2<? super u1h> uy2Var) {
            return m1347invokeLuvzFrg(r13Var, kchVar.m2589unboximpl(), uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke-LuvzFrg, reason: not valid java name */
        public final Object m1347invokeLuvzFrg(@dza r13 r13Var, long j, @k1b uy2<? super u1h> uy2Var) {
            return new d(uy2Var).invokeSuspend(u1h.a);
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

    public static final class e extends ah8 implements gm6<kib, u1h> {
        public final /* synthetic */ bff<gm6<kib, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(bff<? extends gm6<? super kib, u1h>> bffVar) {
            super(1);
            this.a = bffVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m1348invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1348invokek4lQ0M(long j) {
            this.a.getValue().invoke(kib.m2888boximpl(j));
        }
    }

    @dza
    @u55
    public static final eh4 Draggable2DState(@dza gm6<? super kib, u1h> gm6Var) {
        return new wo3(gm6Var);
    }

    @dza
    @edf
    @u55
    public static final androidx.compose.ui.e draggable2D(@dza androidx.compose.ui.e eVar, @dza eh4 eh4Var, boolean z, @k1b voa voaVar, boolean z2, @dza gm6<? super kib, u1h> gm6Var, @dza gm6<? super kch, u1h> gm6Var2, boolean z3) {
        return eVar.then(new Draggable2DElement(eh4Var, z, voaVar, z2, gm6Var, gm6Var2, z3));
    }

    @dza
    @rk2
    @u55
    public static final eh4 rememberDraggable2DState(@dza gm6<? super kib, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1150277615, i, -1, "androidx.compose.foundation.gestures.rememberDraggable2DState (Draggable2D.kt:120)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, i & 14);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = Draggable2DState(new e(bffVarRememberUpdatedState));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        eh4 eh4Var = (eh4) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eh4Var;
    }

    @qz3(level = uz3.HIDDEN, message = "Please use overload without the suspend onDragStarted onDragStopped and callbacks")
    @edf
    @u55
    public static final /* synthetic */ androidx.compose.ui.e draggable2D(androidx.compose.ui.e eVar, eh4 eh4Var, boolean z, voa voaVar, boolean z2, an6 an6Var, an6 an6Var2, boolean z3) {
        return eVar.then(new Draggable2DCompatElement(eh4Var, z, voaVar, z2, an6Var, an6Var2, z3));
    }
}
