package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposableLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n+ 2 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,632:1\n26#2:633\n1223#3,6:634\n*S KotlinDebug\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n*L\n596#1:633\n629#1:634,6\n*E\n"})
public final class wk2 {
    public static final int a = 10;
    public static final int b = 3;

    @dza
    public static final Object c = new Object();

    public static final int bitsForSlot(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    @dza
    @pl2
    public static final uk2 composableLambda(@dza jm2 jm2Var, int i, boolean z, @dza Object obj) {
        vk2 vk2Var;
        jm2Var.startMovableGroup(Integer.rotateLeft(i, 1), c);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            vk2Var = new vk2(i, z, obj);
            jm2Var.updateRememberedValue(vk2Var);
        } else {
            t08.checkNotNull(objRememberedValue, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            vk2Var = (vk2) objRememberedValue;
            vk2Var.update(obj);
        }
        jm2Var.endMovableGroup();
        return vk2Var;
    }

    @dza
    @pl2
    public static final uk2 composableLambdaInstance(int i, boolean z, @dza Object obj) {
        return new vk2(i, z, obj);
    }

    public static final int differentBits(int i) {
        return bitsForSlot(2, i);
    }

    @dza
    @pl2
    @rk2
    public static final uk2 rememberComposableLambda(int i, boolean z, @dza Object obj, @k1b jm2 jm2Var, int i2) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1573003438, i2, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new vk2(i, z, obj);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        vk2 vk2Var = (vk2) objRememberedValue;
        vk2Var.update(obj);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return vk2Var;
    }

    public static final boolean replacableWith(@k1b mad madVar, @dza mad madVar2) {
        if (madVar != null) {
            if ((madVar instanceof nad) && (madVar2 instanceof nad)) {
                nad nadVar = (nad) madVar;
                if (!nadVar.getValid() || t08.areEqual(madVar, madVar2) || t08.areEqual(nadVar.getAnchor(), ((nad) madVar2).getAnchor())) {
                }
            }
            return false;
        }
        return true;
    }

    public static final int sameBits(int i) {
        return bitsForSlot(1, i);
    }
}
