package androidx.compose.foundation.layout;

import defpackage.an6;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gb2;
import defpackage.hb2;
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

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,397:1\n78#2,6:398\n85#2,4:413\n89#2,2:423\n93#2:428\n368#3,9:404\n377#3,3:425\n4032#4,6:417\n1223#5,6:429\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n87#1:398,6\n87#1:413,4\n87#1:423,2\n87#1:428\n87#1:404,9\n87#1:425,3\n87#1:417,6\n109#1:429,6\n*E\n"})
public final class f {

    @dza
    public static final iy9 a = new g(c.a.getTop(), om.a.getStart());

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void Column(@k1b androidx.compose.ui.e eVar, @k1b c.m mVar, @k1b om.b bVar, @dza an6<? super gb2, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            eVar = androidx.compose.ui.e.m0;
        }
        if ((i2 & 2) != 0) {
            mVar = c.a.getTop();
        }
        if ((i2 & 4) != 0) {
            bVar = om.a.getStart();
        }
        iy9 iy9VarColumnMeasurePolicy = columnMeasurePolicy(mVar, bVar, jm2Var, (i >> 3) & 126);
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarColumnMeasurePolicy, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        an6Var.invoke(hb2.a, jm2Var, Integer.valueOf(((i >> 6) & 112) | 6));
        jm2Var.endNode();
    }

    @dza
    @rk2
    @o1d
    public static final iy9 columnMeasurePolicy(@dza c.m mVar, @dza om.b bVar, @k1b jm2 jm2Var, int i) {
        iy9 iy9Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1089876336, i, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:105)");
        }
        if (t08.areEqual(mVar, c.a.getTop()) && t08.areEqual(bVar, om.a.getStart())) {
            jm2Var.startReplaceGroup(345884104);
            jm2Var.endReplaceGroup();
            iy9Var = a;
        } else {
            jm2Var.startReplaceGroup(345937951);
            boolean z = ((((i & 14) ^ 6) > 4 && jm2Var.changed(mVar)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(bVar)) || (i & 48) == 32);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new g(mVar, bVar);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            iy9Var = (g) objRememberedValue;
            jm2Var.endReplaceGroup();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return iy9Var;
    }

    public static final long createColumnConstraints(boolean z, int i, int i2, int i3, int i4) {
        return !z ? nu2.Constraints(i2, i4, i, i3) : ku2.b.m2970fitPrioritizingHeightZbe2FdA(i2, i4, i, i3);
    }

    @dza
    public static final iy9 getDefaultColumnMeasurePolicy() {
        return a;
    }

    @o1d
    public static /* synthetic */ void getDefaultColumnMeasurePolicy$annotations() {
    }
}
