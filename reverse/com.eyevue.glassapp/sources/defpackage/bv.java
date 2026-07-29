package defpackage;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.z;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n*L\n1#1,258:1\n1223#2,6:259\n1223#2,6:283\n77#3:265\n546#4,17:266\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n70#1:259,6\n249#1:283,6\n81#1:265\n213#1:266,17\n*E\n"})
public final class bv {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ sib a;
        public final /* synthetic */ om b;
        public final /* synthetic */ wm6<jm2, Integer, u1h> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(sib sibVar, om omVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = sibVar;
            this.b = omVar;
            this.c = wm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            bv.HandlePopup(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ bgh a;
        public final /* synthetic */ long b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ androidx.compose.ui.e d;
        public final /* synthetic */ sib e;

        @p9f({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,258:1\n482#2:259\n98#3:260\n96#3,5:261\n101#3:294\n105#3:304\n78#4,6:266\n85#4,4:281\n89#4,2:291\n93#4:303\n368#5,9:272\n377#5:293\n378#5,2:301\n4032#6,6:285\n1223#7,6:295\n1223#7,6:305\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$SelectionHandle$1$1\n*L\n84#1:259\n93#1:260\n93#1:261,5\n93#1:294\n93#1:304\n93#1:266,6\n93#1:281,4\n93#1:291,2\n93#1:303\n93#1:272,9\n93#1:293\n93#1:301,2\n93#1:285,6\n102#1:295,6\n109#1:305,6\n*E\n"})
        public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ long a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ androidx.compose.ui.e c;
            public final /* synthetic */ sib d;

            /* JADX INFO: renamed from: bv$b$a$a, reason: collision with other inner class name */
            public static final class C0210a extends ah8 implements dm6<Boolean> {
                public final /* synthetic */ sib a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0210a(sib sibVar) {
                    super(0);
                    this.a = sibVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // defpackage.dm6
                @dza
                public final Boolean invoke() {
                    return Boolean.valueOf(oib.m3586isSpecifiedk4lQ0M(this.a.mo1740provideF1C5BW0()));
                }
            }

            /* JADX INFO: renamed from: bv$b$a$b, reason: collision with other inner class name */
            public static final class C0211b extends ah8 implements dm6<Boolean> {
                public final /* synthetic */ sib a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0211b(sib sibVar) {
                    super(0);
                    this.a = sibVar;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // defpackage.dm6
                @dza
                public final Boolean invoke() {
                    return Boolean.valueOf(oib.m3586isSpecifiedk4lQ0M(this.a.mo1740provideF1C5BW0()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, boolean z, androidx.compose.ui.e eVar, sib sibVar) {
                super(2);
                this.a = j;
                this.b = z;
                this.c = eVar;
                this.d = sibVar;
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
                    qm2.traceEventStart(-1426434671, i, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:83)");
                }
                if (this.a != rp7.d) {
                    jm2Var.startReplaceGroup(-837727128);
                    androidx.compose.foundation.layout.c.e right = this.b ? androidx.compose.foundation.layout.c.a.a.getRight() : androidx.compose.foundation.layout.c.a.a.getLeft();
                    androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default = c0.m379requiredSizeInqDBjuR0$default(this.c, dg4.m1333getWidthD9Ej5fM(this.a), dg4.m1331getHeightD9Ej5fM(this.a), 0.0f, 0.0f, 12, null);
                    sib sibVar = this.d;
                    boolean z = this.b;
                    iy9 iy9VarRowMeasurePolicy = z.rowMeasurePolicy(right, om.a.getTop(), jm2Var, 0);
                    int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2Var, 0);
                    wn2 currentCompositionLocalMap = jm2Var.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2Var, eVarM379requiredSizeInqDBjuR0$default);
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
                    ytd ytdVar = ytd.a;
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.m0;
                    boolean zChangedInstance = jm2Var.changedInstance(sibVar);
                    Object objRememberedValue = jm2Var.rememberedValue();
                    if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                        objRememberedValue = new C0210a(sibVar);
                        jm2Var.updateRememberedValue(objRememberedValue);
                    }
                    bv.SelectionHandleIcon(aVar2, (dm6) objRememberedValue, z, jm2Var, 6);
                    jm2Var.endNode();
                    jm2Var.endReplaceGroup();
                } else {
                    jm2Var.startReplaceGroup(-836867312);
                    androidx.compose.ui.e eVar = this.c;
                    boolean zChangedInstance2 = jm2Var.changedInstance(this.d);
                    sib sibVar2 = this.d;
                    Object objRememberedValue2 = jm2Var.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == jm2.a.getEmpty()) {
                        objRememberedValue2 = new C0211b(sibVar2);
                        jm2Var.updateRememberedValue(objRememberedValue2);
                    }
                    bv.SelectionHandleIcon(eVar, (dm6) objRememberedValue2, this.b, jm2Var, 0);
                    jm2Var.endReplaceGroup();
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(bgh bghVar, long j, boolean z, androidx.compose.ui.e eVar, sib sibVar) {
            super(2);
            this.a = bghVar;
            this.b = j;
            this.c = z;
            this.d = eVar;
            this.e = sibVar;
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
                qm2.traceEventStart(280174801, i, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:82)");
            }
            vn2.CompositionLocalProvider(yn2.getLocalViewConfiguration().provides(this.a), wk2.rememberComposableLambda(-1426434671, true, new a(this.b, this.c, this.d, this.e), jm2Var, 54), jm2Var, yzc.i | 48);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ sib a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ hnd c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ long e;
        public final /* synthetic */ androidx.compose.ui.e f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(sib sibVar, boolean z, hnd hndVar, boolean z2, long j, androidx.compose.ui.e eVar, int i, int i2) {
            super(2);
            this.a = sibVar;
            this.b = z;
            this.c = hndVar;
            this.d = z2;
            this.e = j;
            this.f = eVar;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            bv.m951SelectionHandlepzduO1o(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    public static final class d extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ sib a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(sib sibVar, boolean z, boolean z2) {
            super(1);
            this.a = sibVar;
            this.b = z;
            this.c = z2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            long jMo1740provideF1C5BW0 = this.a.mo1740provideF1C5BW0();
            dfeVar.set(tde.getSelectionHandleInfoKey(), new sde(this.b ? s17.SelectionStart : s17.SelectionEnd, jMo1740provideF1C5BW0, this.c ? rde.Left : rde.Right, oib.m3586isSpecifiedk4lQ0M(jMo1740provideF1C5BW0), null));
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ dm6<Boolean> b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(androidx.compose.ui.e eVar, dm6<Boolean> dm6Var, boolean z, int i) {
            super(2);
            this.a = eVar;
            this.b = dm6Var;
            this.c = z;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            bv.SelectionHandleIcon(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    @p9f({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,258:1\n77#2:259\n1223#3,6:260\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1\n*L\n135#1:259\n136#1:260,6\n*E\n"})
    public static final class f extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ dm6<Boolean> a;
        public final /* synthetic */ boolean b;

        public static final class a extends ah8 implements gm6<nk1, vh4> {
            public final /* synthetic */ long a;
            public final /* synthetic */ dm6<Boolean> b;
            public final /* synthetic */ boolean c;

            /* JADX INFO: renamed from: bv$f$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,258:1\n184#2,6:259\n272#2,14:265\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt$drawSelectionHandle$1$1$1$1\n*L\n145#1:259,6\n145#1:265,14\n*E\n"})
            public static final class C0212a extends ah8 implements gm6<lv2, u1h> {
                public final /* synthetic */ dm6<Boolean> a;
                public final /* synthetic */ boolean b;
                public final /* synthetic */ uf7 c;
                public final /* synthetic */ j92 d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0212a(dm6<Boolean> dm6Var, boolean z, uf7 uf7Var, j92 j92Var) {
                    super(1);
                    this.a = dm6Var;
                    this.b = z;
                    this.c = uf7Var;
                    this.d = j92Var;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
                    invoke2(lv2Var);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza lv2 lv2Var) {
                    lv2Var.drawContent();
                    if (this.a.invoke().booleanValue()) {
                        if (!this.b) {
                            wh4.m5060drawImagegbVJVH8$default(lv2Var, this.c, 0L, 0.0f, null, this.d, 0, 46, null);
                            return;
                        }
                        uf7 uf7Var = this.c;
                        j92 j92Var = this.d;
                        long jMo4388getCenterF1C5BW0 = lv2Var.mo4388getCenterF1C5BW0();
                        ph4 drawContext = lv2Var.getDrawContext();
                        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
                        drawContext.getCanvas().save();
                        try {
                            drawContext.getTransform().mo2193scale0AR0LA0(-1.0f, 1.0f, jMo4388getCenterF1C5BW0);
                            wh4.m5060drawImagegbVJVH8$default(lv2Var, uf7Var, 0L, 0.0f, null, j92Var, 0, 46, null);
                        } finally {
                            drawContext.getCanvas().restore();
                            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, dm6<Boolean> dm6Var, boolean z) {
                super(1);
                this.a = j;
                this.b = dm6Var;
                this.c = z;
            }

            @Override // defpackage.gm6
            @dza
            public final vh4 invoke(@dza nk1 nk1Var) {
                return nk1Var.onDrawWithContent(new C0212a(this.b, this.c, bv.createHandleImage(nk1Var, v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()) / 2.0f), j92.a.m2432tintxETnrds$default(j92.b, this.a, 0, 2, null)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(dm6<Boolean> dm6Var, boolean z) {
            super(3);
            this.a = dm6Var;
            this.b = z;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-196777734);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-196777734, i, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:134)");
            }
            long jM3222getHandleColor0d7_KjU = ((m6g) jm2Var.consume(n6g.getLocalTextSelectionColors())).m3222getHandleColor0d7_KjU();
            boolean zChanged = jm2Var.changed(jM3222getHandleColor0d7_KjU) | jm2Var.changed(this.a) | jm2Var.changed(this.b);
            dm6<Boolean> dm6Var = this.a;
            boolean z = this.b;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(jM3222getHandleColor0d7_KjU, dm6Var, z);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarDrawWithCache = androidx.compose.ui.draw.a.drawWithCache(eVar, (gm6) objRememberedValue);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarDrawWithCache;
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void HandlePopup(@dza sib sibVar, @dza om omVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(476043083);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? jm2VarStartRestartGroup.changed(sibVar) : jm2VarStartRestartGroup.changedInstance(sibVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changed(omVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 256 : 128;
        }
        if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(476043083, i2, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:247)");
            }
            boolean z = false;
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && jm2VarStartRestartGroup.changed(sibVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new u17(omVar, sibVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mu.Popup((u17) objRememberedValue, null, new fnc(false, false, false, (dbe) null, true, false, 15, (oo3) null), wm6Var, jm2VarStartRestartGroup, ((i2 << 3) & 7168) | 384, 2);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(sibVar, omVar, wm6Var, i));
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: SelectionHandle-pzduO1o, reason: not valid java name */
    public static final void m951SelectionHandlepzduO1o(@dza sib sibVar, boolean z, @dza hnd hndVar, boolean z2, long j, @dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        long jM1342getUnspecifiedMYxV2XQ;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-843755800);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? jm2VarStartRestartGroup.changed(sibVar) : jm2VarStartRestartGroup.changedInstance(sibVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(hndVar) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            jM1342getUnspecifiedMYxV2XQ = j;
            i3 |= ((i2 & 16) == 0 && jm2VarStartRestartGroup.changed(jM1342getUnspecifiedMYxV2XQ)) ? 16384 : 8192;
        } else {
            jM1342getUnspecifiedMYxV2XQ = j;
        }
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.d.c.k;
        } else if ((i & androidx.profileinstaller.d.c.k) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            } else if ((i2 & 16) != 0) {
                jM1342getUnspecifiedMYxV2XQ = dg4.b.m1342getUnspecifiedMYxV2XQ();
                i3 &= -57345;
            }
            long j2 = jM1342getUnspecifiedMYxV2XQ;
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-843755800, i3, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:64)");
            }
            boolean zIsLeftSelectionHandle = tde.isLeftSelectionHandle(z, hndVar, z2);
            r rVar = r.a;
            om topRight = zIsLeftSelectionHandle ? rVar.getTopRight() : rVar.getTopLeft();
            int i4 = i3 & 14;
            boolean zChanged = ((i3 & 112) == 32) | (i4 == 4 || ((i3 & 8) != 0 && jm2VarStartRestartGroup.changedInstance(sibVar))) | jm2VarStartRestartGroup.changed(zIsLeftSelectionHandle);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new d(sibVar, z, zIsLeftSelectionHandle);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            HandlePopup(sibVar, topRight, wk2.rememberComposableLambda(280174801, true, new b((bgh) jm2VarStartRestartGroup.consume(yn2.getLocalViewConfiguration()), j2, zIsLeftSelectionHandle, pee.semantics$default(eVar, false, (gm6) objRememberedValue, 1, null), sibVar), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, i4 | 384);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jM1342getUnspecifiedMYxV2XQ = j2;
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(sibVar, z, hndVar, z2, jM1342getUnspecifiedMYxV2XQ, eVar, i, i2));
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void SelectionHandleIcon(@dza androidx.compose.ui.e eVar, @dza dm6<Boolean> dm6Var, boolean z, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2111672474);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= jm2VarStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2111672474, i2, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:122)");
            }
            aaf.Spacer(drawSelectionHandle(c0.m385sizeVpY3zN4(eVar, tde.getHandleWidth(), tde.getHandleHeight()), dm6Var, z), jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new e(eVar, dm6Var, z, i));
        }
    }

    @dza
    public static final uf7 createHandleImage(@dza nk1 nk1Var, float f2) {
        int iCeil = ((int) Math.ceil(f2)) * 2;
        t17 t17Var = t17.a;
        uf7 imageBitmap = t17Var.getImageBitmap();
        cp1 canvas = t17Var.getCanvas();
        up1 canvasDrawScope = t17Var.getCanvasDrawScope();
        if (imageBitmap == null || canvas == null || iCeil > imageBitmap.getWidth() || iCeil > imageBitmap.getHeight()) {
            imageBitmap = wf7.m5033ImageBitmapx__hDU$default(iCeil, iCeil, vf7.b.m4854getAlpha8_sVssgQ(), false, null, 24, null);
            t17Var.setImageBitmap(imageBitmap);
            canvas = yp1.Canvas(imageBitmap);
            t17Var.setCanvas(canvas);
        }
        uf7 uf7Var = imageBitmap;
        cp1 cp1Var = canvas;
        if (canvasDrawScope == null) {
            canvasDrawScope = new up1();
            t17Var.setCanvasDrawScope(canvasDrawScope);
        }
        up1 up1Var = canvasDrawScope;
        ti8 layoutDirection = nk1Var.getLayoutDirection();
        long jSize = c4f.Size(uf7Var.getWidth(), uf7Var.getHeight());
        up1.a drawParams = up1Var.getDrawParams();
        cz3 cz3VarComponent1 = drawParams.component1();
        ti8 ti8VarComponent2 = drawParams.component2();
        cp1 cp1VarComponent3 = drawParams.component3();
        long jM4688component4NHjbRc = drawParams.m4688component4NHjbRc();
        up1.a drawParams2 = up1Var.getDrawParams();
        drawParams2.setDensity(nk1Var);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(cp1Var);
        drawParams2.m4691setSizeuvyYCjk(jSize);
        cp1Var.save();
        wh4.m5070drawRectnJ9OG0$default(up1Var, e92.b.m1610getBlack0d7_KjU(), 0L, up1Var.mo4389getSizeNHjbRc(), 0.0f, null, null, u31.b.m4595getClear0nO6VwU(), 58, null);
        wh4.m5070drawRectnJ9OG0$default(up1Var, p92.Color(4278190080L), kib.b.m2915getZeroF1C5BW0(), c4f.Size(f2, f2), 0.0f, null, null, 0, 120, null);
        wh4.m5057drawCircleVaOC9Bg$default(up1Var, p92.Color(4278190080L), f2, oib.Offset(f2, f2), 0.0f, null, null, 0, 120, null);
        cp1Var.restore();
        up1.a drawParams3 = up1Var.getDrawParams();
        drawParams3.setDensity(cz3VarComponent1);
        drawParams3.setLayoutDirection(ti8VarComponent2);
        drawParams3.setCanvas(cp1VarComponent3);
        drawParams3.m4691setSizeuvyYCjk(jM4688component4NHjbRc);
        return uf7Var;
    }

    @dza
    public static final androidx.compose.ui.e drawSelectionHandle(@dza androidx.compose.ui.e eVar, @dza dm6<Boolean> dm6Var, boolean z) {
        return androidx.compose.ui.c.composed$default(eVar, null, new f(dm6Var, z), 1, null);
    }
}
