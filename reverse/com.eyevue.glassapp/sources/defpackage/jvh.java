package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,748:1\n77#2:749\n148#3:750\n148#3:751\n148#3:752\n148#3:753\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n*L\n245#1:749\n278#1:750\n279#1:751\n280#1:752\n281#1:753\n*E\n"})
public final class jvh {
    @dza
    public static final ysh WindowInsets(int i, int i2, int i3, int i4) {
        return new wq5(i, i2, i3, i4);
    }

    public static /* synthetic */ ysh WindowInsets$default(int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return WindowInsets(i, i2, i3, i4);
    }

    @dza
    /* JADX INFO: renamed from: WindowInsets-a9UjIt4, reason: not valid java name */
    public static final ysh m2501WindowInsetsa9UjIt4(float f, float f2, float f3, float f4) {
        return new uq5(f, f2, f3, f4, null);
    }

    /* JADX INFO: renamed from: WindowInsets-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ ysh m2502WindowInsetsa9UjIt4$default(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = yf4.m5426constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = yf4.m5426constructorimpl(0);
        }
        return m2501WindowInsetsa9UjIt4(f, f2, f3, f4);
    }

    @dza
    public static final ysh add(@dza ysh yshVar, @dza ysh yshVar2) {
        return new nh(yshVar, yshVar2);
    }

    @dza
    public static final ysh asInsets(@dza cub cubVar) {
        return new fub(cubVar);
    }

    @q8d
    @dza
    @rk2
    public static final cub asPaddingValues(@dza ysh yshVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1485016250, i, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:244)");
        }
        ds7 ds7Var = new ds7(yshVar, (cz3) jm2Var.consume(yn2.getLocalDensity()));
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return ds7Var;
    }

    @dza
    public static final ysh exclude(@dza ysh yshVar, @dza ysh yshVar2) {
        return new yz4(yshVar, yshVar2);
    }

    @dza
    /* JADX INFO: renamed from: only-bOOhFvg, reason: not valid java name */
    public static final ysh m2503onlybOOhFvg(@dza ysh yshVar, int i) {
        return new xs8(yshVar, i, null);
    }

    @dza
    public static final ysh union(@dza ysh yshVar, @dza ysh yshVar2) {
        return new p1h(yshVar, yshVar2);
    }

    @dza
    public static final cub asPaddingValues(@dza ysh yshVar, @dza cz3 cz3Var) {
        return new ds7(yshVar, cz3Var);
    }
}
