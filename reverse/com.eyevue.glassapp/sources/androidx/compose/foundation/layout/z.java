package androidx.compose.foundation.layout;

import defpackage.an6;
import defpackage.dm6;
import defpackage.dza;
import defpackage.hm2;
import defpackage.iy9;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.nl2;
import defpackage.nu2;
import defpackage.o1d;
import defpackage.om;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.wn2;
import defpackage.xtd;
import defpackage.ytd;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,428:1\n78#2,6:429\n85#2,4:444\n89#2,2:454\n93#2:459\n368#3,9:435\n377#3,3:456\n4032#4,6:448\n1223#5,6:460\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n100#1:429,6\n100#1:444,4\n100#1:454,2\n100#1:459\n100#1:435,9\n100#1:456,3\n100#1:448,6\n125#1:460,6\n*E\n"})
public final class z {

    @dza
    public static final iy9 a = new a0(c.a.getStart(), om.a.getTop());

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void Row(@k1b androidx.compose.ui.e eVar, @k1b c.e eVar2, @k1b om.c cVar, @dza an6<? super xtd, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            eVar = androidx.compose.ui.e.m0;
        }
        if ((i2 & 2) != 0) {
            eVar2 = c.a.getStart();
        }
        if ((i2 & 4) != 0) {
            cVar = om.a.getTop();
        }
        iy9 iy9VarRowMeasurePolicy = rowMeasurePolicy(eVar2, cVar, jm2Var, (i >> 3) & 126);
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
        androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVar);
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        an6Var.invoke(ytd.a, jm2Var, Integer.valueOf(((i >> 6) & 112) | 6));
        jm2Var.endNode();
    }

    public static final long createRowConstraints(boolean z, int i, int i2, int i3, int i4) {
        return !z ? nu2.Constraints(i, i3, i2, i4) : ku2.b.m2971fitPrioritizingWidthZbe2FdA(i, i3, i2, i4);
    }

    @dza
    public static final iy9 getDefaultRowMeasurePolicy() {
        return a;
    }

    @o1d
    public static /* synthetic */ void getDefaultRowMeasurePolicy$annotations() {
    }

    @dza
    @rk2
    @o1d
    public static final iy9 rowMeasurePolicy(@dza c.e eVar, @dza om.c cVar, @k1b jm2 jm2Var, int i) {
        iy9 iy9Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-837807694, i, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:121)");
        }
        if (t08.areEqual(eVar, c.a.getStart()) && t08.areEqual(cVar, om.a.getTop())) {
            jm2Var.startReplaceGroup(-849160037);
            jm2Var.endReplaceGroup();
            iy9Var = a;
        } else {
            jm2Var.startReplaceGroup(-849109166);
            boolean z = ((((i & 14) ^ 6) > 4 && jm2Var.changed(eVar)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(cVar)) || (i & 48) == 32);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a0(eVar, cVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            iy9Var = (a0) objRememberedValue;
            jm2Var.endReplaceGroup();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return iy9Var;
    }
}
