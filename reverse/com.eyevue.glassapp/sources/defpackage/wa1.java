package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,339:1\n78#2,6:340\n85#2,4:355\n89#2,2:365\n93#2:370\n124#2,6:377\n131#2,5:392\n136#2:403\n138#2:406\n368#3,9:346\n377#3,3:367\n289#3,9:383\n298#3,2:404\n4032#4,6:359\n4032#4,6:397\n1223#5,6:371\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n73#1:340,6\n73#1:355,4\n73#1:365,2\n73#1:370\n238#1:377,6\n238#1:392,5\n238#1:403\n238#1:406\n73#1:346,9\n73#1:367,3\n238#1:383,9\n238#1:404,2\n73#1:359,6\n238#1:397,6\n117#1:371,6\n*E\n"})
public final class wa1 {

    @dza
    public static final HashMap<om, iy9> a = cacheFor(true);

    @dza
    public static final HashMap<om, iy9> b = cacheFor(false);

    @dza
    public static final iy9 c = new xa1(om.a.getTopStart(), false);

    @dza
    public static final iy9 d = b.a;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ e a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, int i) {
            super(2);
            this.a = eVar;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            wa1.Box(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class b implements iy9 {
        public static final b a = new b();

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            return n.layout$default(nVar, ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j), null, a.a, 4, null);
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void Box(@k1b e eVar, @k1b om omVar, boolean z, @dza an6<? super za1, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            eVar = e.m0;
        }
        if ((i2 & 2) != 0) {
            omVar = om.a.getTopStart();
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        iy9 iy9VarMaybeCachedBoxMeasurePolicy = maybeCachedBoxMeasurePolicy(omVar, z);
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
        e eVarMaterializeModifier = c.materializeModifier(jm2Var, eVar);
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        an6Var.invoke(androidx.compose.foundation.layout.e.a, jm2Var, Integer.valueOf(((i >> 6) & 112) | 6));
        jm2Var.endNode();
    }

    private static final HashMap<om, iy9> cacheFor(boolean z) {
        HashMap<om, iy9> map = new HashMap<>(9);
        om.a aVar = om.a;
        cacheFor$lambda$1$putAlignment(map, z, aVar.getTopStart());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getTopCenter());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getTopEnd());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getCenterStart());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getCenter());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getCenterEnd());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getBottomStart());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getBottomCenter());
        cacheFor$lambda$1$putAlignment(map, z, aVar.getBottomEnd());
        return map;
    }

    private static final void cacheFor$lambda$1$putAlignment(HashMap<om, iy9> map, boolean z, om omVar) {
        map.put(omVar, new xa1(omVar, z));
    }

    private static final va1 getBoxChildDataNode(fy9 fy9Var) {
        Object parentData = fy9Var.getParentData();
        if (parentData instanceof va1) {
            return (va1) parentData;
        }
        return null;
    }

    @dza
    public static final iy9 getEmptyBoxMeasurePolicy() {
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getMatchesParentSize(fy9 fy9Var) {
        va1 boxChildDataNode = getBoxChildDataNode(fy9Var);
        if (boxChildDataNode != null) {
            return boxChildDataNode.getMatchParentSize();
        }
        return false;
    }

    @dza
    @o1d
    public static final iy9 maybeCachedBoxMeasurePolicy(@dza om omVar, boolean z) {
        iy9 iy9Var = (z ? a : b).get(omVar);
        return iy9Var == null ? new xa1(omVar, z) : iy9Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void placeInBox(t.a aVar, t tVar, fy9 fy9Var, ti8 ti8Var, int i, int i2, om omVar) {
        om alignment;
        va1 boxChildDataNode = getBoxChildDataNode(fy9Var);
        t.a.m684place70tqf50$default(aVar, tVar, ((boxChildDataNode == null || (alignment = boxChildDataNode.getAlignment()) == null) ? omVar : alignment).mo2526alignKFBX0sM(yu7.IntSize(tVar.getWidth(), tVar.getHeight()), yu7.IntSize(i, i2), ti8Var), 0.0f, 2, null);
    }

    @dza
    @rk2
    @o1d
    public static final iy9 rememberBoxMeasurePolicy(@dza om omVar, boolean z, @k1b jm2 jm2Var, int i) {
        iy9 iy9Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(56522820, i, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:113)");
        }
        if (!t08.areEqual(omVar, om.a.getTopStart()) || z) {
            jm2Var.startReplaceGroup(-1710100211);
            boolean z2 = ((((i & 14) ^ 6) > 4 && jm2Var.changed(omVar)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && jm2Var.changed(z)) || (i & 48) == 32);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z2 || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new xa1(omVar, z);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            iy9Var = (xa1) objRememberedValue;
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(-1710139705);
            jm2Var.endReplaceGroup();
            iy9Var = c;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return iy9Var;
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Box(@dza e eVar, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-211209833);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-211209833, i2, -1, "androidx.compose.foundation.layout.Box (Box.kt:236)");
            }
            iy9 iy9Var = d;
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            e eVarMaterializeModifier = c.materializeModifier(jm2VarStartRestartGroup, eVar);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            hm2.a aVar = hm2.p;
            dm6<hm2> constructor = aVar.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar, i));
        }
    }
}
