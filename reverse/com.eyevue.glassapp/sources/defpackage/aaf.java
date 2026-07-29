package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,56:1\n124#2,6:57\n131#2,5:72\n136#2:83\n138#2:86\n289#3,9:63\n298#3,2:84\n4032#4,6:77\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n40#1:57,6\n40#1:72,5\n40#1:83\n40#1:86\n40#1:63,9\n40#1:84,2\n40#1:77,6\n*E\n"})
public final class aaf {
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Spacer(@dza e eVar, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-72882467, i, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:38)");
        }
        baf bafVar = baf.a;
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        e eVarMaterializeModifier = c.materializeModifier(jm2Var, eVar);
        wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
        hm2.a aVar = hm2.p;
        dm6<hm2> constructor = aVar.getConstructor();
        if (jm2Var.getApplier() == null) {
            nl2.invalidApplier();
        }
        jm2Var.startReusableNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(constructor);
        } else {
            jm2Var.useNode();
        }
        jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
        j5h.m2427setimpl(jm2VarM2420constructorimpl, bafVar, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        jm2Var.endNode();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
    }
}
