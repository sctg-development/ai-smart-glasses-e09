package defpackage;

import androidx.mediarouter.media.j;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,426:1\n78#1,6:468\n85#1,4:483\n89#1,2:493\n93#1:498\n368#2,9:427\n377#2,3:442\n289#2,9:445\n298#2,2:460\n368#2,9:474\n377#2,3:495\n368#2,9:499\n377#2,3:514\n4032#3,6:436\n4032#3,6:454\n4032#3,6:487\n4032#3,6:508\n1223#4,6:462\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n*L\n171#1:468,6\n171#1:483,4\n171#1:493,2\n171#1:498\n82#1:427,9\n82#1:442,3\n128#1:445,9\n128#1:460,2\n171#1:474,9\n171#1:495,3\n253#1:499,9\n253#1:514,3\n88#1:436,6\n135#1:454,6\n171#1:487,6\n262#1:508,6\n174#1:462,6\n*E\n"})
public final class gj8 {
    public static final int a = 32767;

    public static final class a extends ah8 implements gm6<qj8, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            qj8Var.setCanMultiMeasure$ui_release(true);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ iy9 c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, iy9 iy9Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = wm6Var;
            this.c = iy9Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            gj8.MultiMeasureLayout(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    @p9f({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,426:1\n33#2,4:427\n38#2:449\n368#3,9:431\n377#3,3:446\n4032#4,6:440\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$combineAsVirtualLayouts$1\n*L\n182#1:427,4\n182#1:449\n184#1:431,9\n184#1:446,3\n188#1:440,6\n*E\n"})
    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ List<wm6<jm2, Integer, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends wm6<? super jm2, ? super Integer, u1h>> list) {
            super(2);
            this.a = list;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1953651383, i, -1, "androidx.compose.ui.layout.combineAsVirtualLayouts.<anonymous> (Layout.kt:181)");
            }
            List<wm6<jm2, Integer, u1h>> list = this.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                wm6<jm2, Integer, u1h> wm6Var = list.get(i2);
                int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
                hm2.a aVar = hm2.p;
                dm6<hm2> virtualConstructor = aVar.getVirtualConstructor();
                if (jm2Var.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2Var.startReusableNode();
                if (jm2Var.getInserting()) {
                    jm2Var.createNode(virtualConstructor);
                } else {
                    jm2Var.useNode();
                }
                jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
                wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                wm6Var.invoke(jm2Var, 0);
                jm2Var.endNode();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOf$1\n+ 2 Composer.kt\nandroidx/compose/runtime/SkippableUpdater\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,426:1\n4143#2,2:427\n4145#2,2:435\n4032#3,6:429\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOf$1\n*L\n207#1:427,2\n207#1:435,2\n210#1:429,6\n*E\n"})
    public static final class d extends ah8 implements an6<n4f<hm2>, jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.compose.ui.e eVar) {
            super(3);
            this.a = eVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(n4f<hm2> n4fVar, jm2 jm2Var, Integer num) {
            m1961invokeDeg8D_g(n4fVar.m3363unboximpl(), jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
        public final void m1961invokeDeg8D_g(@dza jm2 jm2Var, @k1b jm2 jm2Var2, int i) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1586257396, i, -1, "androidx.compose.ui.layout.materializerOf.<anonymous> (Layout.kt:204)");
            }
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var2, 0);
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var2, this.a);
            jm2Var.startReplaceableGroup(509942095);
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
            hm2.a aVar = hm2.p;
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2Var.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n+ 2 Composer.kt\nandroidx/compose/runtime/SkippableUpdater\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,426:1\n4143#2,2:427\n4145#2,2:435\n4032#3,6:429\n*S KotlinDebug\n*F\n+ 1 Layout.kt\nandroidx/compose/ui/layout/LayoutKt$materializerOfWithCompositionLocalInjection$1\n*L\n230#1:427,2\n230#1:435,2\n233#1:429,6\n*E\n"})
    public static final class e extends ah8 implements an6<n4f<hm2>, jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(androidx.compose.ui.e eVar) {
            super(3);
            this.a = eVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(n4f<hm2> n4fVar, jm2 jm2Var, Integer num) {
            m1962invokeDeg8D_g(n4fVar.m3363unboximpl(), jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        /* JADX INFO: renamed from: invoke-Deg8D_g, reason: not valid java name */
        public final void m1962invokeDeg8D_g(@dza jm2 jm2Var, @k1b jm2 jm2Var2, int i) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-55743822, i, -1, "androidx.compose.ui.layout.materializerOfWithCompositionLocalInjection.<anonymous> (Layout.kt:227)");
            }
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var2, 0);
            androidx.compose.ui.e eVarMaterializeWithCompositionLocalInjectionInternal = androidx.compose.ui.c.materializeWithCompositionLocalInjectionInternal(jm2Var2, this.a);
            jm2Var.startReplaceableGroup(509942095);
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2Var);
            hm2.a aVar = hm2.p;
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeWithCompositionLocalInjectionInternal, aVar.getSetModifier());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2Var.endReplaceableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @rzg
    @rk2
    public static final void Layout(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b androidx.compose.ui.e eVar, @dza iy9 iy9Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            eVar = androidx.compose.ui.e.m0;
        }
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
        androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVar);
        hm2.a aVar = hm2.p;
        dm6<hm2> constructor = aVar.getConstructor();
        int i3 = ((i << 6) & j.b) | 6;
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        wm6Var.invoke(jm2Var, Integer.valueOf((i3 >> 6) & 14));
        jm2Var.endNode();
    }

    @rzg
    @qz3(message = "This API is unsafe for UI performance at scale - using it incorrectly will lead to exponential performance issues. This API should be avoided whenever possible.")
    @rk2
    public static final void MultiMeasureLayout(@k1b androidx.compose.ui.e eVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @dza iy9 iy9Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1949933075);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(iy9Var) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1949933075, i3, -1, "androidx.compose.ui.layout.MultiMeasureLayout (Layout.kt:247)");
            }
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            dm6<qj8> constructor$ui_release = qj8.A1.getConstructor$ui_release();
            int i5 = ((i3 << 3) & j.b) | 6;
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor$ui_release);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            hm2.a aVar = hm2.p;
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            j5h.m2424initimpl(jm2VarM2420constructorimpl, a.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i5 >> 6) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(eVar2, wm6Var, iy9Var, i, i2));
        }
    }

    @dza
    @o1d
    public static final wm6<jm2, Integer, u1h> combineAsVirtualLayouts(@dza List<? extends wm6<? super jm2, ? super Integer, u1h>> list) {
        return wk2.composableLambdaInstance(-1953651383, true, new c(list));
    }

    @qz3(level = uz3.WARNING, message = "Needed only for backwards compatibility. Do not use.")
    @dza
    @fb8(name = "materializerOf")
    @o1d
    public static final an6<n4f<hm2>, jm2, Integer, u1h> materializerOf(@dza androidx.compose.ui.e eVar) {
        return wk2.composableLambdaInstance(-55743822, true, new e(eVar));
    }

    @fb8(name = "modifierMaterializerOf")
    @dza
    @o1d
    public static final an6<n4f<hm2>, jm2, Integer, u1h> modifierMaterializerOf(@dza androidx.compose.ui.e eVar) {
        return wk2.composableLambdaInstance(-1586257396, true, new d(eVar));
    }

    @rzg
    @rk2
    public static final void Layout(@k1b androidx.compose.ui.e eVar, @dza iy9 iy9Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 1) != 0) {
            eVar = androidx.compose.ui.e.m0;
        }
        int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
        androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVar);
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        jm2Var.endNode();
    }

    @rzg
    @rk2
    public static final void Layout(@dza List<? extends wm6<? super jm2, ? super Integer, u1h>> list, @k1b androidx.compose.ui.e eVar, @dza pla plaVar, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            eVar = androidx.compose.ui.e.m0;
        }
        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts = combineAsVirtualLayouts(list);
        boolean z = (((i & j.b) ^ 384) > 256 && jm2Var.changed(plaVar)) || (i & 384) == 256;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = rla.createMeasurePolicy(plaVar);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        iy9 iy9Var = (iy9) objRememberedValue;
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
        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
        wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
        if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
        wm6VarCombineAsVirtualLayouts.invoke(jm2Var, 0);
        jm2Var.endNode();
    }
}
