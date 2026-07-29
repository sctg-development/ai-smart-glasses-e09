package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,256:1\n1#2:257\n77#3:258\n1223#4,6:259\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n*L\n164#1:258\n169#1:259,6\n*E\n"})
public final class tgc {

    @dza
    public static final uzc<ur1> a = vn2.staticCompositionLocalOf(b.a);

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ qgc a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(qgc qgcVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = qgcVar;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            tgc.InterceptPlatformTextInput(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    public static final class b extends ah8 implements dm6<ur1> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @k1b
        public final ur1 invoke() {
            return null;
        }
    }

    @si3(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {143}, m = "establishTextInputSession", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return tgc.establishTextInputSession(null, null, this);
        }
    }

    @si3(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {rb2.r, rb2.t}, m = "interceptedTextInputSession", n = {}, s = {})
    public static final class d extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return tgc.interceptedTextInputSession(null, null, null, this);
        }
    }

    @sk2(scheme = "[0[0]]")
    @o55
    @rk2
    public static final void InterceptPlatformTextInput(@dza qgc qgcVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1315007550);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? jm2VarStartRestartGroup.changed(qgcVar) : jm2VarStartRestartGroup.changedInstance(qgcVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1315007550, i2, -1, "androidx.compose.ui.platform.InterceptPlatformTextInput (PlatformTextInputModifierNode.kt:162)");
            }
            uzc<ur1> uzcVar = a;
            ur1 ur1Var = (ur1) jm2VarStartRestartGroup.consume(uzcVar);
            boolean zChanged = jm2VarStartRestartGroup.changed(ur1Var);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new ur1(qgcVar, ur1Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ur1 ur1Var2 = (ur1) objRememberedValue;
            ur1Var2.updateInterceptor(qgcVar);
            vn2.CompositionLocalProvider(uzcVar.provides(ur1Var2), wm6Var, jm2VarStartRestartGroup, (i2 & 112) | yzc.i);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(qgcVar, wm6Var, i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final Object establishTextInputSession(@dza sgc sgcVar, @dza wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, @dza uy2<?> uy2Var) {
        c cVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.b = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.b;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (!sgcVar.getNode().isAttached()) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            gtb gtbVarRequireOwner = xw3.requireOwner(sgcVar);
            ur1 ur1Var = (ur1) xw3.requireLayoutNode(sgcVar).getCompositionLocalMap().get(a);
            cVar.b = 1;
            if (interceptedTextInputSession(gtbVarRequireOwner, ur1Var, wm6Var, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object interceptedTextInputSession(gtb gtbVar, ur1 ur1Var, wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, uy2<?> uy2Var) {
        d dVar;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i = dVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.b = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        Object obj = dVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = dVar.b;
        if (i2 != 0) {
            if (i2 == 1) {
                opd.throwOnFailure(obj);
                throw new bg8();
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            throw new bg8();
        }
        opd.throwOnFailure(obj);
        if (ur1Var == null) {
            dVar.b = 1;
            if (gtbVar.textInputSession(wm6Var, dVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new bg8();
        }
        dVar.b = 2;
        if (ur1Var.textInputSession(gtbVar, wm6Var, dVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        throw new bg8();
    }
}
