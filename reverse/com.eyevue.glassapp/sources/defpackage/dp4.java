package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,497:1\n1223#2,6:498\n1223#2,6:504\n1223#2,6:510\n1223#2,6:520\n1223#2,6:526\n1223#2,6:532\n1223#2,6:538\n1223#2,6:548\n1223#2,6:554\n86#3,4:516\n86#3,4:544\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n*L\n157#1:498,6\n197#1:504,6\n238#1:510,6\n278#1:520,6\n340#1:526,6\n363#1:532,6\n387#1:538,6\n420#1:548,6\n490#1:554,6\n278#1:516,4\n420#1:544,4\n*E\n"})
public final class dp4 {

    @dza
    public static final z84 a = new z84();

    @dza
    public static final String b = "DisposableEffect must provide one or more 'key' parameters that define the identity of the DisposableEffect and determine when its previous effect should be disposed and a new effect started for the new key.";

    @dza
    public static final String c = "LaunchedEffect must provide one or more 'key' parameters that define the identity of the LaunchedEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ wm6<r13, uy2<? super u1h>, Object> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, int i) {
            super(2);
            this.a = wm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            dp4.LaunchedEffect(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,497:1\n*E\n"})
    public static final class b extends ah8 implements dm6<tr4> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final tr4 invoke() {
            return tr4.a;
        }
    }

    @qz3(level = uz3.ERROR, message = b)
    @rk2
    public static final void DisposableEffect(@dza gm6<? super z84, ? extends y84> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-904483903, i, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:119)");
        }
        throw new IllegalStateException(b);
    }

    @qz3(level = uz3.ERROR, message = c)
    @rk2
    public static final void LaunchedEffect(@dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-805415771);
        if ((i & 1) != 0 || !jm2VarStartRestartGroup.getSkipping()) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-805415771, i, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:318)");
            }
            throw new IllegalStateException(c);
        }
        jm2VarStartRestartGroup.skipToGroupEnd();
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(wm6Var, i));
        }
    }

    @rk2
    public static final void SideEffect(@dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1288466761, i, -1, "androidx.compose.runtime.SideEffect (Effects.kt:48)");
        }
        jm2Var.recordSideEffect(dm6Var);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @dza
    @o1d
    public static final r13 createCompositionCoroutineScope(@dza y03 y03Var, @dza jm2 jm2Var) {
        s68.b bVar = s68.y;
        if (y03Var.get(bVar) == null) {
            y03 applyCoroutineContext = jm2Var.getApplyCoroutineContext();
            return s13.CoroutineScope(applyCoroutineContext.plus(x68.m5171Job((s68) applyCoroutineContext.get(bVar))).plus(y03Var));
        }
        tg2 tg2VarM5607Job$default = z68.m5607Job$default((s68) null, 1, (Object) null);
        tg2VarM5607Job$default.completeExceptionally(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return s13.CoroutineScope(tg2VarM5607Job$default);
    }

    @dza
    @rk2
    public static final r13 rememberCoroutineScope(@k1b dm6<? extends y03> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            dm6Var = b.a;
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new do2(createCompositionCoroutineScope(dm6Var.invoke(), jm2Var));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        return ((do2) objRememberedValue).getCoroutineScope();
    }

    @rk2
    public static final void DisposableEffect(@k1b Object obj, @dza gm6<? super z84, ? extends y84> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1371986847, i, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:155)");
        }
        boolean zChanged = jm2Var.changed(obj);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new x84(gm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void LaunchedEffect(@k1b Object obj, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1179185413, i, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:337)");
        }
        y03 applyCoroutineContext = jm2Var.getApplyCoroutineContext();
        boolean zChanged = jm2Var.changed(obj);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new xh8(applyCoroutineContext, wm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void DisposableEffect(@k1b Object obj, @k1b Object obj2, @dza gm6<? super z84, ? extends y84> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1429097729, i, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:195)");
        }
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new x84(gm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void LaunchedEffect(@k1b Object obj, @k1b Object obj2, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(590241125, i, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        y03 applyCoroutineContext = jm2Var.getApplyCoroutineContext();
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new xh8(applyCoroutineContext, wm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void DisposableEffect(@k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza gm6<? super z84, ? extends y84> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1239538271, i, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:236)");
        }
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2) | jm2Var.changed(obj3);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new x84(gm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void LaunchedEffect(@k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-54093371, i, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)");
        }
        y03 applyCoroutineContext = jm2Var.getApplyCoroutineContext();
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2) | jm2Var.changed(obj3);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new xh8(applyCoroutineContext, wm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void DisposableEffect(@dza Object[] objArr, @dza gm6<? super z84, ? extends y84> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1307627122, i, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:276)");
        }
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= jm2Var.changed(obj);
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            jm2Var.updateRememberedValue(new x84(gm6Var));
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }

    @rk2
    public static final void LaunchedEffect(@dza Object[] objArr, @dza wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-139560008, i, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:417)");
        }
        y03 applyCoroutineContext = jm2Var.getApplyCoroutineContext();
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= jm2Var.changed(obj);
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            jm2Var.updateRememberedValue(new xh8(applyCoroutineContext, wm6Var));
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }
}
