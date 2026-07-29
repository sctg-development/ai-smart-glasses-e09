package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLegacyAdaptingPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,139:1\n81#2:140\n107#2,2:141\n*S KotlinDebug\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n*L\n98#1:140\n98#1:141,2\n*E\n"})
public final class uq8 extends e.d implements sgc, sn2, cv6, xq8.a {
    public static final int h1 = 8;

    @dza
    public xq8 X;

    @dza
    public dr8 Y;

    @dza
    public k3g Z;

    @dza
    public final jqa g1 = o7f.mutableStateOf$default(null, null, 2, null);

    @si3(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ wm6<vgc, uy2<?>, Object> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super vgc, ? super uy2<?>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return uq8.this.new a(this.c, uy2Var);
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
                uq8 uq8Var = uq8.this;
                wm6<vgc, uy2<?>, Object> wm6Var = this.c;
                this.a = 1;
                if (tgc.establishTextInputSession(uq8Var, wm6Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        }
    }

    public uq8(@dza xq8 xq8Var, @dza dr8 dr8Var, @dza k3g k3gVar) {
        this.X = xq8Var;
        this.Y = dr8Var;
        this.Z = k3gVar;
    }

    private void setLayoutCoordinates(ri8 ri8Var) {
        this.g1.setValue(ri8Var);
    }

    @Override // xq8.a
    @k1b
    public ri8 getLayoutCoordinates() {
        return (ri8) this.g1.getValue();
    }

    @Override // xq8.a
    @dza
    public dr8 getLegacyTextFieldState() {
        return this.Y;
    }

    @Override // xq8.a
    @k1b
    public g8f getSoftwareKeyboardController() {
        return (g8f) tn2.currentValueOf(this, yn2.getLocalSoftwareKeyboardController());
    }

    @Override // xq8.a
    @dza
    public k3g getTextFieldSelectionManager() {
        return this.Z;
    }

    @Override // xq8.a
    @dza
    public bgh getViewConfiguration() {
        return (bgh) tn2.currentValueOf(this, yn2.getLocalViewConfiguration());
    }

    @Override // xq8.a
    @k1b
    public s68 launchTextInputSession(@dza wm6<? super vgc, ? super uy2<?>, ? extends Object> wm6Var) {
        if (isAttached()) {
            return of1.launch$default(getCoroutineScope(), null, v13.UNDISPATCHED, new a(wm6Var, null), 1, null);
        }
        return null;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        this.X.registerModifier(this);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        this.X.unregisterModifier(this);
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        setLayoutCoordinates(ri8Var);
    }

    public void setLegacyTextFieldState(@dza dr8 dr8Var) {
        this.Y = dr8Var;
    }

    public final void setServiceAdapter(@dza xq8 xq8Var) {
        if (isAttached()) {
            this.X.stopInput();
            this.X.unregisterModifier(this);
        }
        this.X = xq8Var;
        if (isAttached()) {
            this.X.registerModifier(this);
        }
    }

    public void setTextFieldSelectionManager(@dza k3g k3gVar) {
        this.Z = k3gVar;
    }
}
