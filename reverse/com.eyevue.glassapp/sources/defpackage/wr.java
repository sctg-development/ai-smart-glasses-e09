package defpackage;

import androidx.compose.foundation.layout.c0;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,107:1\n1223#2,6:108\n148#3:114\n83#4:115\n68#4:116\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt\n*L\n53#1:108,6\n44#1:114\n45#1:115\n45#1:116\n*E\n"})
public final class wr {
    public static final float a = 1.4142135f;
    public static final float b;
    public static final float c;

    @p9f({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,107:1\n482#2:108\n71#3:109\n69#3,5:110\n74#3:143\n78#3:147\n78#4,6:115\n85#4,4:130\n89#4,2:140\n93#4:146\n368#5,9:121\n377#5:142\n378#5,2:144\n4032#6,6:134\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$CursorHandle$1\n*L\n65#1:108\n66#1:109\n66#1:110,5\n66#1:143\n66#1:147\n66#1:115,6\n66#1:130,4\n66#1:140,2\n66#1:146\n66#1:121,9\n66#1:142\n66#1:144,2\n66#1:134,6\n*E\n"})
    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ long a;
        public final /* synthetic */ androidx.compose.ui.e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, androidx.compose.ui.e eVar) {
            super(2);
            this.a = j;
            this.b = eVar;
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
                qm2.traceEventStart(-1653527038, i, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:64)");
            }
            if (this.a != rp7.d) {
                jm2Var.startReplaceGroup(1828881000);
                androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default = c0.m379requiredSizeInqDBjuR0$default(this.b, dg4.m1333getWidthD9Ej5fM(this.a), dg4.m1331getHeightD9Ej5fM(this.a), 0.0f, 0.0f, 12, null);
                iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopCenter(), false);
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
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.e.a;
                wr.DefaultCursorHandle(null, jm2Var, 0, 1);
                jm2Var.endNode();
                jm2Var.endReplaceGroup();
            } else {
                jm2Var.startReplaceGroup(1829217412);
                wr.DefaultCursorHandle(this.b, jm2Var, 0, 0);
                jm2Var.endReplaceGroup();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ sib a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ long c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(sib sibVar, androidx.compose.ui.e eVar, long j, int i, int i2) {
            super(2);
            this.a = sibVar;
            this.b = eVar;
            this.c = j;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            wr.m5127CursorHandleUSBMPiE(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class c extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ sib a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(sib sibVar) {
            super(1);
            this.a = sibVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            dfeVar.set(tde.getSelectionHandleInfoKey(), new sde(s17.Cursor, this.a.mo1740provideF1C5BW0(), rde.Middle, true, null));
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.compose.ui.e eVar, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = i;
            this.c = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            wr.DefaultCursorHandle(this.a, jm2Var, oad.updateChangedFlags(this.b | 1), this.c);
        }
    }

    @p9f({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,107:1\n77#2:108\n1223#3,6:109\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1\n*L\n88#1:108\n90#1:109,6\n*E\n"})
    public static final class e extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public static final e a = new e();

        public static final class a extends ah8 implements gm6<nk1, vh4> {
            public final /* synthetic */ long a;

            /* JADX INFO: renamed from: wr$e$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nAndroidCursorHandle.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,107:1\n272#2,14:108\n*S KotlinDebug\n*F\n+ 1 AndroidCursorHandle.android.kt\nandroidx/compose/foundation/text/AndroidCursorHandle_androidKt$drawCursorHandle$1$1$1$1\n*L\n97#1:108,14\n*E\n"})
            public static final class C0763a extends ah8 implements gm6<lv2, u1h> {
                public final /* synthetic */ float a;
                public final /* synthetic */ uf7 b;
                public final /* synthetic */ j92 c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0763a(float f, uf7 uf7Var, j92 j92Var) {
                    super(1);
                    this.a = f;
                    this.b = uf7Var;
                    this.c = j92Var;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(lv2 lv2Var) {
                    invoke2(lv2Var);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza lv2 lv2Var) {
                    lv2Var.drawContent();
                    float f = this.a;
                    uf7 uf7Var = this.b;
                    j92 j92Var = this.c;
                    ph4 drawContext = lv2Var.getDrawContext();
                    long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
                    drawContext.getCanvas().save();
                    try {
                        hi4 transform = drawContext.getTransform();
                        hi4.translate$default(transform, f, 0.0f, 2, null);
                        transform.mo2192rotateUv8p0NA(45.0f, kib.b.m2915getZeroF1C5BW0());
                        wh4.m5060drawImagegbVJVH8$default(lv2Var, uf7Var, 0L, 0.0f, null, j92Var, 0, 46, null);
                    } finally {
                        drawContext.getCanvas().restore();
                        drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(1);
                this.a = j;
            }

            @Override // defpackage.gm6
            @dza
            public final vh4 invoke(@dza nk1 nk1Var) {
                float fM4818getWidthimpl = v3f.m4818getWidthimpl(nk1Var.m3422getSizeNHjbRc()) / 2.0f;
                return nk1Var.onDrawWithContent(new C0763a(fM4818getWidthimpl, bv.createHandleImage(nk1Var, fM4818getWidthimpl), j92.a.m2432tintxETnrds$default(j92.b, this.a, 0, 2, null)));
            }
        }

        public e() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-2126899193);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2126899193, i, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            long jM3222getHandleColor0d7_KjU = ((m6g) jm2Var.consume(n6g.getLocalTextSelectionColors())).m3222getHandleColor0d7_KjU();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
            boolean zChanged = jm2Var.changed(jM3222getHandleColor0d7_KjU);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(jM3222getHandleColor0d7_KjU);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            androidx.compose.ui.e eVarThen = eVar.then(androidx.compose.ui.draw.a.drawWithCache(aVar, (gm6) objRememberedValue));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    static {
        float fM5426constructorimpl = yf4.m5426constructorimpl(25);
        b = fM5426constructorimpl;
        c = yf4.m5426constructorimpl(yf4.m5426constructorimpl(fM5426constructorimpl * 2.0f) / 2.4142137f);
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    /* JADX INFO: renamed from: CursorHandle-USBMPiE, reason: not valid java name */
    public static final void m5127CursorHandleUSBMPiE(@dza sib sibVar, @dza androidx.compose.ui.e eVar, long j, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1776202187);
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
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && jm2VarStartRestartGroup.changed(j)) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            jm2VarStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !jm2VarStartRestartGroup.getDefaultsInvalid()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                j = dg4.b.m1342getUnspecifiedMYxV2XQ();
                i3 &= -897;
            }
            jm2VarStartRestartGroup.endDefaults();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1776202187, i3, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
            }
            int i4 = i3 & 14;
            boolean z = i4 == 4 || ((i3 & 8) != 0 && jm2VarStartRestartGroup.changedInstance(sibVar));
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new c(sibVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            bv.HandlePopup(sibVar, om.a.getTopCenter(), wk2.rememberComposableLambda(-1653527038, true, new a(j, pee.semantics$default(eVar, false, (gm6) objRememberedValue, 1, null)), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, i4 | 432);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        long j2 = j;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(sibVar, eVar, j2, i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void DefaultCursorHandle(androidx.compose.ui.e eVar, jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(694251107, i3, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            aaf.Spacer(drawCursorHandle(c0.m385sizeVpY3zN4(eVar, c, b)), jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(eVar, i, i2));
        }
    }

    private static final androidx.compose.ui.e drawCursorHandle(androidx.compose.ui.e eVar) {
        return androidx.compose.ui.c.composed$default(eVar, null, e.a, 1, null);
    }

    public static final float getCursorHandleHeight() {
        return b;
    }

    public static final float getCursorHandleWidth() {
        return c;
    }
}
