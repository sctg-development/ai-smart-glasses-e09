package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,256:1\n249#1,7:258\n249#1,7:266\n249#1,7:274\n249#1,7:282\n249#1,7:290\n249#1,7:298\n249#1,7:306\n249#1,7:314\n249#1,7:322\n249#1,7:330\n249#1,7:338\n249#1,7:346\n135#2:257\n135#2:265\n135#2:273\n135#2:281\n135#2:289\n135#2:297\n135#2:305\n135#2:313\n135#2:321\n135#2:329\n135#2:337\n135#2:345\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n41#1:258,7\n59#1:266,7\n77#1:274,7\n95#1:282,7\n113#1:290,7\n131#1:298,7\n149#1:306,7\n167#1:314,7\n185#1:322,7\n203#1:330,7\n221#1:338,7\n240#1:346,7\n41#1:257\n59#1:265\n77#1:273\n95#1:281\n113#1:289\n131#1:297\n149#1:305\n167#1:313\n185#1:321\n203#1:329\n221#1:337\n240#1:345\n*E\n"})
public final class wvh {

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n185#2:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("captionBarPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n185#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class b extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public b() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getCaptionBar());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n113#2:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("displayCutoutPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n113#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class d extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public d() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getDisplayCutout());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n149#2:179\n*E\n"})
    public static final class e extends ah8 implements gm6<ms7, u1h> {
        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("imePadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n149#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class f extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public f() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getIme());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n240#2:179\n*E\n"})
    public static final class g extends ah8 implements gm6<ms7, u1h> {
        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("mandatorySystemGesturesPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n241#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class h extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public h() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getMandatorySystemGestures());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n167#2:179\n*E\n"})
    public static final class i extends ah8 implements gm6<ms7, u1h> {
        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("navigationBarsPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n167#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class j extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public j() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getNavigationBars());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n77#2:179\n*E\n"})
    public static final class k extends ah8 implements gm6<ms7, u1h> {
        public k() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("safeContentPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n77#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class l extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public l() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getSafeContent());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n41#2:179\n*E\n"})
    public static final class m extends ah8 implements gm6<ms7, u1h> {
        public m() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("safeDrawingPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n41#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class n extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public n() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getSafeDrawing());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n59#2:179\n*E\n"})
    public static final class o extends ah8 implements gm6<ms7, u1h> {
        public o() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("safeGesturesPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n59#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class p extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public p() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getSafeGestures());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n131#2:179\n*E\n"})
    public static final class q extends ah8 implements gm6<ms7, u1h> {
        public q() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("statusBarsPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n131#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class r extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public r() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getStatusBars());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n95#2:179\n*E\n"})
    public static final class s extends ah8 implements gm6<ms7, u1h> {
        public s() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("systemBarsPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n95#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class t extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public t() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getSystemBars());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n221#2:179\n*E\n"})
    public static final class u extends ah8 implements gm6<ms7, u1h> {
        public u() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("systemGesturesPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n221#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class v extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public v() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getSystemGestures());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,178:1\n203#2:179\n*E\n"})
    public static final class w extends ah8 implements gm6<ms7, u1h> {
        public w() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("waterfallPadding");
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt\n*L\n1#1,256:1\n1223#2,3:257\n1226#2,3:261\n203#3:260\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,3\n251#1:261,3\n*E\n"})
    public static final class x extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public x() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(ivhVarCurrent.getWaterfall());
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @p9f({"SMAP\nWindowInsetsPadding.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,256:1\n1223#2,6:257\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.android.kt\nandroidx/compose/foundation/layout/WindowInsetsPadding_androidKt$windowInsetsPadding$1\n*L\n251#1:257,6\n*E\n"})
    public static final class y extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ gm6<ivh, ysh> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(gm6<? super ivh, ? extends ysh> gm6Var) {
            super(3);
            this.a = gm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(359872873);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(359872873, i, -1, "androidx.compose.foundation.layout.windowInsetsPadding.<anonymous> (WindowInsetsPadding.android.kt:249)");
            }
            ivh ivhVarCurrent = ivh.x.current(jm2Var, 6);
            boolean zChanged = jm2Var.changed(ivhVarCurrent);
            gm6<ivh, ysh> gm6Var = this.a;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new cs7(gm6Var.invoke(ivhVarCurrent));
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            cs7 cs7Var = (cs7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return cs7Var;
        }
    }

    @dza
    public static final androidx.compose.ui.e captionBarPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new a() : js7.getNoInspectorInfo(), new b());
    }

    @dza
    public static final androidx.compose.ui.e displayCutoutPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new c() : js7.getNoInspectorInfo(), new d());
    }

    @dza
    public static final androidx.compose.ui.e imePadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new e() : js7.getNoInspectorInfo(), new f());
    }

    @dza
    public static final androidx.compose.ui.e mandatorySystemGesturesPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new g() : js7.getNoInspectorInfo(), new h());
    }

    @dza
    public static final androidx.compose.ui.e navigationBarsPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new i() : js7.getNoInspectorInfo(), new j());
    }

    @dza
    public static final androidx.compose.ui.e safeContentPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new k() : js7.getNoInspectorInfo(), new l());
    }

    @dza
    public static final androidx.compose.ui.e safeDrawingPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new m() : js7.getNoInspectorInfo(), new n());
    }

    @dza
    public static final androidx.compose.ui.e safeGesturesPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new o() : js7.getNoInspectorInfo(), new p());
    }

    @dza
    public static final androidx.compose.ui.e statusBarsPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new q() : js7.getNoInspectorInfo(), new r());
    }

    @dza
    public static final androidx.compose.ui.e systemBarsPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new s() : js7.getNoInspectorInfo(), new t());
    }

    @dza
    public static final androidx.compose.ui.e systemGesturesPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new u() : js7.getNoInspectorInfo(), new v());
    }

    @dza
    public static final androidx.compose.ui.e waterfallPadding(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new w() : js7.getNoInspectorInfo(), new x());
    }

    @edf
    private static final androidx.compose.ui.e windowInsetsPadding(androidx.compose.ui.e eVar, gm6<? super ms7, u1h> gm6Var, gm6<? super ivh, ? extends ysh> gm6Var2) {
        return androidx.compose.ui.c.composed(eVar, gm6Var, new y(gm6Var2));
    }
}
