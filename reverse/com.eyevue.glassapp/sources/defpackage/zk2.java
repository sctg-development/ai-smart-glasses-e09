package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposableLambdaN.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1223#2,6:194\n1#3:200\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvm.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n*L\n177#1:194,6\n*E\n"})
public final class zk2 {
    @dza
    @pl2
    public static final xk2 composableLambdaN(@dza jm2 jm2Var, int i, boolean z, int i2, @dza Object obj) {
        yk2 yk2Var;
        jm2Var.startReplaceableGroup(i);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            yk2Var = new yk2(i, z, i2);
            jm2Var.updateRememberedValue(yk2Var);
        } else {
            t08.checkNotNull(objRememberedValue, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaNImpl");
            yk2Var = (yk2) objRememberedValue;
        }
        yk2Var.update(obj);
        jm2Var.endReplaceableGroup();
        return yk2Var;
    }

    @dza
    @pl2
    public static final xk2 composableLambdaNInstance(int i, boolean z, int i2, @dza Object obj) {
        yk2 yk2Var = new yk2(i, z, i2);
        yk2Var.update(obj);
        return yk2Var;
    }

    @dza
    @pl2
    @rk2
    public static final xk2 rememberComposableLambdaN(int i, boolean z, int i2, @dza Object obj, @k1b jm2 jm2Var, int i3) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-293456346, i3, -1, "androidx.compose.runtime.internal.rememberComposableLambdaN (ComposableLambdaN.jvm.kt:176)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new yk2(i, z, i2);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        yk2 yk2Var = (yk2) objRememberedValue;
        yk2Var.update(obj);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return yk2Var;
    }
}
