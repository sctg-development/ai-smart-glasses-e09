package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextMeasurerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,55:1\n77#2:56\n77#2:57\n77#2:58\n1223#3,6:59\n*S KotlinDebug\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n*L\n47#1:56\n48#1:57\n49#1:58\n51#1:59,6\n*E\n"})
public final class r5g {
    public static final int a = 8;

    @dza
    @rk2
    public static final q5g rememberTextMeasurer(int i, @k1b jm2 jm2Var, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = a;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1538166871, i2, -1, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:45)");
        }
        lc6.b bVar = (lc6.b) jm2Var.consume(yn2.getLocalFontFamilyResolver());
        cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
        ti8 ti8Var = (ti8) jm2Var.consume(yn2.getLocalLayoutDirection());
        boolean zChanged = jm2Var.changed(bVar) | jm2Var.changed(cz3Var) | jm2Var.changed(ti8Var);
        if ((((i2 & 14) ^ 6) <= 4 || !jm2Var.changed(i)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z2 = zChanged | z;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new q5g(bVar, cz3Var, ti8Var, i);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        q5g q5gVar = (q5g) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return q5gVar;
    }
}
