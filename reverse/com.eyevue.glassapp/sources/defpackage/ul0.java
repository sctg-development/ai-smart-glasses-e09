package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt\n*L\n1#1,110:1\n25#2:111\n50#2:118\n49#2:119\n955#3,6:112\n955#3,6:120\n76#4:126\n89#5:127\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt\n*L\n86#1:111\n94#1:118\n94#1:119\n86#1:112,6\n94#1:120,6\n100#1:126\n84#1:127\n*E\n"})
public final class ul0 {

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ d a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, boolean z) {
            super(0);
            this.a = dVar;
            this.b = z;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.setEnabled(this.b);
        }
    }

    @p9f({"SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt$BackHandler$2\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,110:1\n62#2,5:111\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt$BackHandler$2\n*L\n105#1:111,5\n*E\n"})
    public static final class b extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ skb a;
        public final /* synthetic */ js8 b;
        public final /* synthetic */ d c;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BackHandler.kt\nandroidx/activity/compose/BackHandlerKt$BackHandler$2\n*L\n1#1,483:1\n106#2,2:484\n*E\n"})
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
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, dm6<u1h> dm6Var, int i, int i2) {
            super(2);
            this.a = z;
            this.b = dm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ul0.BackHandler(this.a, this.b, jm2Var, this.c | 1, this.d);
        }
    }

    public static final class d extends rkb {
        public final /* synthetic */ bff<dm6<u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(boolean z, bff<? extends dm6<u1h>> bffVar) {
            super(z);
            this.a = bffVar;
        }

        @Override // defpackage.rkb
        public void handleOnBackPressed() {
            ul0.BackHandler$lambda$0(this.a).invoke();
        }
    }

    @rk2
    public static final void BackHandler(boolean z, @dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(dm6Var) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z = true;
            }
            bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(dm6Var, jm2VarStartRestartGroup, (i3 >> 3) & 14);
            jm2VarStartRestartGroup.startReplaceableGroup(-3687241);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new d(z, bffVarRememberUpdatedState);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            d dVar = (d) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(z);
            jm2VarStartRestartGroup.startReplaceableGroup(-3686552);
            boolean zChanged = jm2VarStartRestartGroup.changed(boolValueOf) | jm2VarStartRestartGroup.changed(dVar);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new a(dVar, z);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            jm2VarStartRestartGroup.endReplaceableGroup();
            dp4.SideEffect((dm6) objRememberedValue2, jm2VarStartRestartGroup, 0);
            vkb current = i09.a.getCurrent(jm2VarStartRestartGroup, 6);
            if (current == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            skb onBackPressedDispatcher = current.getOnBackPressedDispatcher();
            js8 js8Var = (js8) jm2VarStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            dp4.DisposableEffect(js8Var, onBackPressedDispatcher, new b(onBackPressedDispatcher, js8Var, dVar), jm2VarStartRestartGroup, 72);
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup == null) {
            return;
        }
        i8eVarEndRestartGroup.updateScope(new c(z, dm6Var, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dm6<u1h> BackHandler$lambda$0(bff<? extends dm6<u1h>> bffVar) {
        return bffVar.getValue();
    }
}
