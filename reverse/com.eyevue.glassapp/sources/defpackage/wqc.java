package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt\n*L\n1#1,172:1\n473#2,4:173\n477#2,2:181\n481#2:187\n25#3:177\n25#3:188\n955#4,3:178\n958#4,3:184\n955#4,6:189\n473#5:183\n76#6:195\n89#7:196\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt\n*L\n79#1:173,4\n79#1:181,2\n79#1:187\n79#1:177\n81#1:188\n79#1:178,3\n79#1:184,3\n81#1:189,6\n79#1:183\n135#1:195\n78#1:196\n*E\n"})
public final class wqc {

    @si3(c = "androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ d b;
        public final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, boolean z, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = dVar;
            this.c = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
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
            this.b.setEnabled(this.c);
            return u1h.a;
        }
    }

    @p9f({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt$PredictiveBackHandler$2\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,172:1\n62#2,5:173\n*S KotlinDebug\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt$PredictiveBackHandler$2\n*L\n140#1:173,5\n*E\n"})
    public static final class b extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ skb a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ d c;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 PredictiveBackHandler.kt\nandroidx/activity/compose/PredictiveBackHandlerKt$PredictiveBackHandler$2\n*L\n1#1,483:1\n141#2,2:484\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ d a;

            public a(d dVar) {
                this.a = dVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(skb skbVar, js8 js8Var, d dVar) {
            super(1);
            this.a = skbVar;
            this.b = js8Var;
            this.c = dVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            this.a.addCallback(this.b, this.c);
            return new a(this.c);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ wm6<iu5<tl0>, uy2<u1h>, Object> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z, wm6<iu5<tl0>, ? super uy2<u1h>, ? extends Object> wm6Var, int i, int i2) {
            super(2);
            this.a = z;
            this.b = wm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            wqc.PredictiveBackHandler(this.a, this.b, jm2Var, this.c | 1, this.d);
        }
    }

    public static final class d extends rkb {

        @k1b
        public qkb a;
        public final /* synthetic */ r13 b;
        public final /* synthetic */ bff<wm6<iu5<tl0>, uy2<u1h>, Object>> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z, r13 r13Var, bff<? extends wm6<iu5<tl0>, ? super uy2<u1h>, ? extends Object>> bffVar) {
            super(z);
            this.b = r13Var;
            this.c = bffVar;
        }

        @k1b
        public final qkb getOnBackInstance() {
            return this.a;
        }

        @Override // defpackage.rkb
        public void handleOnBackCancelled() {
            super.handleOnBackCancelled();
            qkb qkbVar = this.a;
            if (qkbVar != null) {
                qkbVar.cancel();
            }
        }

        @Override // defpackage.rkb
        public void handleOnBackPressed() {
            qkb qkbVar = this.a;
            if (qkbVar != null && !qkbVar.isPredictiveBack()) {
                qkbVar.cancel();
                this.a = null;
            }
            if (this.a == null) {
                this.a = new qkb(this.b, false, wqc.PredictiveBackHandler$lambda$0(this.c));
            }
            qkb qkbVar2 = this.a;
            if (qkbVar2 != null) {
                qkbVar2.close();
            }
        }

        @Override // defpackage.rkb
        public void handleOnBackProgressed(@dza tl0 tl0Var) {
            super.handleOnBackProgressed(tl0Var);
            qkb qkbVar = this.a;
            if (qkbVar != null) {
                ts1.m4511boximpl(qkbVar.m3993sendJP2dKIU(tl0Var));
            }
        }

        @Override // defpackage.rkb
        public void handleOnBackStarted(@dza tl0 tl0Var) {
            super.handleOnBackStarted(tl0Var);
            qkb qkbVar = this.a;
            if (qkbVar != null) {
                qkbVar.cancel();
            }
            this.a = new qkb(this.b, true, wqc.PredictiveBackHandler$lambda$0(this.c));
        }

        public final void setOnBackInstance(@k1b qkb qkbVar) {
            this.a = qkbVar;
        }
    }

    @rk2
    public static final void PredictiveBackHandler(boolean z, @dza wm6<iu5<tl0>, ? super uy2<u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-642000585);
        if ((i2 & 1) != 0) {
            z = true;
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(wm6Var, jm2VarStartRestartGroup, 8);
        jm2VarStartRestartGroup.startReplaceableGroup(-723524056);
        jm2VarStartRestartGroup.startReplaceableGroup(-3687241);
        Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            do2 do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2VarStartRestartGroup));
            jm2VarStartRestartGroup.updateRememberedValue(do2Var);
            objRememberedValue = do2Var;
        }
        jm2VarStartRestartGroup.endReplaceableGroup();
        r13 coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
        jm2VarStartRestartGroup.endReplaceableGroup();
        jm2VarStartRestartGroup.startReplaceableGroup(-3687241);
        Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new d(z, coroutineScope, bffVarRememberUpdatedState);
            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
        }
        jm2VarStartRestartGroup.endReplaceableGroup();
        d dVar = (d) objRememberedValue2;
        dp4.LaunchedEffect(Boolean.valueOf(z), new a(dVar, z, null), jm2VarStartRestartGroup, (i & 14) | 64);
        vkb current = i09.a.getCurrent(jm2VarStartRestartGroup, 6);
        if (current == null) {
            throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
        }
        skb onBackPressedDispatcher = current.getOnBackPressedDispatcher();
        js8 js8Var = (js8) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
        dp4.DisposableEffect(js8Var, onBackPressedDispatcher, new b(onBackPressedDispatcher, js8Var, dVar), jm2VarStartRestartGroup, 72);
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup == null) {
            return;
        }
        i8eVarEndRestartGroup.updateScope(new c(z, wm6Var, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final wm6<iu5<tl0>, uy2<u1h>, Object> PredictiveBackHandler$lambda$0(bff<? extends wm6<iu5<tl0>, ? super uy2<u1h>, ? extends Object>> bffVar) {
        return (wm6) bffVar.getValue();
    }
}
