package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.k;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,415:1\n85#2:416\n82#2,6:417\n88#2:451\n92#2:455\n78#3,6:423\n85#3,4:438\n89#3,2:448\n93#3:454\n78#3,6:465\n85#3,4:480\n89#3,2:490\n78#3,6:501\n85#3,4:516\n89#3,2:526\n93#3:532\n93#3:536\n368#4,9:429\n377#4:450\n378#4,2:452\n368#4,9:471\n377#4:492\n368#4,9:507\n377#4:528\n378#4,2:530\n378#4,2:534\n4032#5,6:442\n4032#5,6:484\n4032#5,6:520\n1223#6,6:456\n1223#6,6:540\n98#7,3:462\n101#7:493\n105#7:537\n71#8:494\n68#8,6:495\n74#8:529\n78#8:533\n77#9:538\n77#9:539\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt\n*L\n146#1:416\n146#1:417,6\n146#1:451\n146#1:455\n146#1:423,6\n146#1:438,4\n146#1:448,2\n146#1:454\n183#1:465,6\n183#1:480,4\n183#1:490,2\n205#1:501,6\n205#1:516,4\n205#1:526,2\n205#1:532\n183#1:536\n146#1:429,9\n146#1:450\n146#1:452,2\n183#1:471,9\n183#1:492\n205#1:507,9\n205#1:528\n205#1:530,2\n183#1:534,2\n146#1:442,6\n183#1:484,6\n205#1:520,6\n190#1:456,6\n357#1:540,6\n183#1:462,3\n183#1:493\n183#1:537\n205#1:494\n205#1:495,6\n205#1:529\n205#1:533\n356#1:538\n357#1:539\n*E\n"})
public final class ux2 {

    @dza
    public static final fnc a = new fnc(true, false, false, false, 14, (oo3) null);
    public static final float b = 0.38f;

    @dza
    public static final lx2 c;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ lx2 a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ an6<gb2, jm2, Integer, u1h> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(lx2 lx2Var, androidx.compose.ui.e eVar, an6<? super gb2, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = lx2Var;
            this.b = eVar;
            this.c = an6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ux2.ContextMenuColumn(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ dm6<u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, dm6<u1h> dm6Var) {
            super(0);
            this.a = z;
            this.b = dm6Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.a) {
                this.b.invoke();
            }
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ String a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ lx2 c;
        public final /* synthetic */ androidx.compose.ui.e d;
        public final /* synthetic */ an6<e92, jm2, Integer, u1h> e;
        public final /* synthetic */ dm6<u1h> f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, boolean z, lx2 lx2Var, androidx.compose.ui.e eVar, an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var, dm6<u1h> dm6Var, int i, int i2) {
            super(2);
            this.a = str;
            this.b = z;
            this.c = lx2Var;
            this.d = eVar;
            this.e = an6Var;
            this.f = dm6Var;
            this.m = i;
            this.C = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ux2.ContextMenuItem(this.a, this.b, this.c, this.d, this.e, this.f, jm2Var, oad.updateChangedFlags(this.m | 1), this.C);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ enc a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ gm6<qx2, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(enc encVar, dm6<u1h> dm6Var, androidx.compose.ui.e eVar, gm6<? super qx2, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = encVar;
            this.b = dm6Var;
            this.c = eVar;
            this.d = gm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ux2.ContextMenuPopup(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ lx2 a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ gm6<qx2, u1h> c;

        @p9f({"SMAP\nContextMenuUi.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuPopup$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,415:1\n1223#2,6:416\n*S KotlinDebug\n*F\n+ 1 ContextMenuUi.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuUi_androidKt$ContextMenuPopup$2$1\n*L\n129#1:416,6\n*E\n"})
        public static final class a extends ah8 implements an6<gb2, jm2, Integer, u1h> {
            public final /* synthetic */ gm6<qx2, u1h> a;
            public final /* synthetic */ lx2 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(gm6<? super qx2, u1h> gm6Var, lx2 lx2Var) {
                super(3);
                this.a = gm6Var;
                this.b = lx2Var;
            }

            @Override // defpackage.an6
            public /* bridge */ /* synthetic */ u1h invoke(gb2 gb2Var, jm2 jm2Var, Integer num) {
                invoke(gb2Var, jm2Var, num.intValue());
                return u1h.a;
            }

            @ll2(applier = "androidx.compose.ui.UiComposable")
            @rk2
            public final void invoke(@dza gb2 gb2Var, @k1b jm2 jm2Var, int i) {
                if ((i & 17) == 16 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1156688164, i, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                }
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = new qx2();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                qx2 qx2Var = (qx2) objRememberedValue;
                gm6<qx2, u1h> gm6Var = this.a;
                lx2 lx2Var = this.b;
                qx2Var.clear$foundation_release();
                gm6Var.invoke(qx2Var);
                qx2Var.Content$foundation_release(lx2Var, jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(lx2 lx2Var, androidx.compose.ui.e eVar, gm6<? super qx2, u1h> gm6Var) {
            super(2);
            this.a = lx2Var;
            this.b = eVar;
            this.c = gm6Var;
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
                qm2.traceEventStart(795909757, i, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
            }
            lx2 lx2Var = this.a;
            ux2.ContextMenuColumn(lx2Var, this.b, wk2.rememberComposableLambda(1156688164, true, new a(this.c, lx2Var), jm2Var, 54), jm2Var, 384, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ enc a;
        public final /* synthetic */ dm6<u1h> b;
        public final /* synthetic */ androidx.compose.ui.e c;
        public final /* synthetic */ lx2 d;
        public final /* synthetic */ gm6<qx2, u1h> e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(enc encVar, dm6<u1h> dm6Var, androidx.compose.ui.e eVar, lx2 lx2Var, gm6<? super qx2, u1h> gm6Var, int i, int i2) {
            super(2);
            this.a = encVar;
            this.b = dm6Var;
            this.c = eVar;
            this.d = lx2Var;
            this.e = gm6Var;
            this.f = i;
            this.m = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ux2.ContextMenuPopup(this.a, this.b, this.c, this.d, this.e, jm2Var, oad.updateChangedFlags(this.f | 1), this.m);
        }
    }

    static {
        e92.a aVar = e92.b;
        c = new lx2(aVar.m1621getWhite0d7_KjU(), aVar.m1610getBlack0d7_KjU(), aVar.m1610getBlack0d7_KjU(), e92.m1583copywmQWz5c$default(aVar.m1610getBlack0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), e92.m1583copywmQWz5c$default(aVar.m1610getBlack0d7_KjU(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:52:0x0109  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:57:0x0136  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    @mkh
    public static final void ContextMenuColumn(@dza lx2 lx2Var, @k1b androidx.compose.ui.e eVar, @dza an6<? super gb2, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        androidx.compose.ui.e eVar3;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-921259293);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(lx2Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & BuiltinOperator.BUCKETIZE) == 146 || !jm2VarStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-921259293, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
                }
                rx2 rx2Var = rx2.a;
                androidx.compose.ui.e eVarVerticalScroll$default = k.verticalScroll$default(y.m429paddingVpY3zN4$default(w.width(androidx.compose.foundation.a.m251backgroundbw27NRU$default(gpe.m1991shadows4CzXII$default(eVar3, rx2Var.m4245getMenuContainerElevationD9Ej5fM(), mtd.m3304RoundedCornerShape0680j_4(rx2Var.m4237getCornerRadiusD9Ej5fM()), false, 0L, 0L, 28, null), lx2Var.m3183getBackgroundColor0d7_KjU(), null, 2, null), p08.Max), 0.0f, rx2Var.m4246getVerticalPaddingD9Ej5fM(), 1, null), k.rememberScrollState(0, jm2VarStartRestartGroup, 0, 1), false, null, false, 14, null);
                int i6 = (i3 << 3) & 7168;
                iy9 iy9VarColumnMeasurePolicy = androidx.compose.foundation.layout.f.columnMeasurePolicy(androidx.compose.foundation.layout.c.a.getTop(), om.a.getStart(), jm2VarStartRestartGroup, 0);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarVerticalScroll$default);
                hm2.a aVar = hm2.p;
                constructor = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarColumnMeasurePolicy, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                an6Var.invoke(hb2.a, jm2VarStartRestartGroup, Integer.valueOf(((i6 >> 6) & 112) | 6));
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            } else {
                jm2VarStartRestartGroup.skipToGroupEnd();
                eVar3 = eVar2;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(lx2Var, eVar3, an6Var, i, i2));
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146) {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-921259293, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            rx2 rx2Var2 = rx2.a;
            androidx.compose.ui.e eVarVerticalScroll$default2 = k.verticalScroll$default(y.m429paddingVpY3zN4$default(w.width(androidx.compose.foundation.a.m251backgroundbw27NRU$default(gpe.m1991shadows4CzXII$default(eVar3, rx2Var2.m4245getMenuContainerElevationD9Ej5fM(), mtd.m3304RoundedCornerShape0680j_4(rx2Var2.m4237getCornerRadiusD9Ej5fM()), false, 0L, 0L, 28, null), lx2Var.m3183getBackgroundColor0d7_KjU(), null, 2, null), p08.Max), 0.0f, rx2Var2.m4246getVerticalPaddingD9Ej5fM(), 1, null), k.rememberScrollState(0, jm2VarStartRestartGroup, 0, 1), false, null, false, 14, null);
            int i7 = (i3 << 3) & 7168;
            iy9 iy9VarColumnMeasurePolicy2 = androidx.compose.foundation.layout.f.columnMeasurePolicy(androidx.compose.foundation.layout.c.a.getTop(), om.a.getStart(), jm2VarStartRestartGroup, 0);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarVerticalScroll$default2);
            hm2.a aVar2 = hm2.p;
            constructor = aVar2.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarColumnMeasurePolicy2, aVar2.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar2.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar2.getSetModifier());
            an6Var.invoke(hb2.a, jm2VarStartRestartGroup, Integer.valueOf(((i7 >> 6) & 112) | 6));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        } else {
            if (i5 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-921259293, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            rx2 rx2Var3 = rx2.a;
            androidx.compose.ui.e eVarVerticalScroll$default3 = k.verticalScroll$default(y.m429paddingVpY3zN4$default(w.width(androidx.compose.foundation.a.m251backgroundbw27NRU$default(gpe.m1991shadows4CzXII$default(eVar3, rx2Var3.m4245getMenuContainerElevationD9Ej5fM(), mtd.m3304RoundedCornerShape0680j_4(rx2Var3.m4237getCornerRadiusD9Ej5fM()), false, 0L, 0L, 28, null), lx2Var.m3183getBackgroundColor0d7_KjU(), null, 2, null), p08.Max), 0.0f, rx2Var3.m4246getVerticalPaddingD9Ej5fM(), 1, null), k.rememberScrollState(0, jm2VarStartRestartGroup, 0, 1), false, null, false, 14, null);
            int i8 = (i3 << 3) & 7168;
            iy9 iy9VarColumnMeasurePolicy3 = androidx.compose.foundation.layout.f.columnMeasurePolicy(androidx.compose.foundation.layout.c.a.getTop(), om.a.getStart(), jm2VarStartRestartGroup, 0);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarVerticalScroll$default3);
            hm2.a aVar3 = hm2.p;
            constructor = aVar3.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarColumnMeasurePolicy3, aVar3.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar3.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar3.getSetModifier());
            an6Var.invoke(hb2.a, jm2VarStartRestartGroup, Integer.valueOf(((i8 >> 6) & 112) | 6));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(lx2Var, eVar3, an6Var, i, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:109:0x01da  */
    /* JADX WARN: Code duplicated, block: B:111:0x0218  */
    /* JADX WARN: Code duplicated, block: B:114:0x0224  */
    /* JADX WARN: Code duplicated, block: B:115:0x0228  */
    /* JADX WARN: Code duplicated, block: B:118:0x0247  */
    /* JADX WARN: Code duplicated, block: B:120:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x026e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0273  */
    /* JADX WARN: Code duplicated, block: B:127:0x028a  */
    /* JADX WARN: Code duplicated, block: B:128:0x028f  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0179  */
    /* JADX WARN: Code duplicated, block: B:98:0x0185  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    @mkh
    @nrf({"ComposableLambdaParameterPosition"})
    public static final void ContextMenuItem(@dza String str, boolean z, @dza lx2 lx2Var, @k1b androidx.compose.ui.e eVar, @k1b an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var, @dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var2;
        int i5;
        int i6;
        int i7;
        androidx.compose.ui.e eVar3;
        rx2 rx2Var;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue;
        an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var3;
        int currentCompositeKeyHash;
        hm2.a aVar;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        int currentCompositeKeyHash2;
        dm6<hm2> constructor2;
        jm2 jm2VarM2420constructorimpl2;
        wm6<hm2, Integer, u1h> setCompositeKeyHash2;
        long jM3184getDisabledIconColor0d7_KjU;
        long jM3185getDisabledTextColor0d7_KjU;
        jm2 jm2Var2;
        an6<? super e92, ? super jm2, ? super Integer, u1h> an6Var4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(791018367);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(str) ? 4 : 2) | i;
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
            i3 |= jm2VarStartRestartGroup.changed(lx2Var) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & gu1.l) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & CpioConstants.C_ISBLK) == 0) {
                    an6Var2 = an6Var;
                    if (jm2VarStartRestartGroup.changedInstance(an6Var2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.d.c.k;
                } else if ((i & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(dm6Var)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                }
                i7 = i3;
                if ((74899 & i7) == 74898 || !jm2VarStartRestartGroup.getSkipping()) {
                    if (i8 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        an6Var2 = null;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                    }
                    rx2Var = rx2.a;
                    om.c labelVerticalTextAlignment = rx2Var.getLabelVerticalTextAlignment();
                    androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
                    if ((i7 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((458752 & i7) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z4 || objRememberedValue == jm2.a.getEmpty()) {
                        objRememberedValue = new b(z, dm6Var);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    an6Var3 = an6Var2;
                    androidx.compose.ui.e eVarM429paddingVpY3zN4$default = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
                    iy9 iy9VarRowMeasurePolicy = z.rowMeasurePolicy(fVarM350spacedBy0680j_4, labelVerticalTextAlignment, jm2VarStartRestartGroup, 54);
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default);
                    aVar = hm2.p;
                    constructor = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                    ytd ytdVar = ytd.a;
                    if (an6Var3 == null) {
                        jm2VarStartRestartGroup.startReplaceGroup(554568909);
                    } else {
                        jm2VarStartRestartGroup.startReplaceGroup(554568910);
                        androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                        iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                        currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default);
                        constructor2 = aVar.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor2);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy, aVar.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap2, aVar.getSetResolvedCompositionLocals());
                        setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl2.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                            jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier2, aVar.getSetModifier());
                        androidx.compose.foundation.layout.e eVar4 = androidx.compose.foundation.layout.e.a;
                        if (z) {
                            jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                        } else {
                            jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                        }
                        an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                    }
                    jm2VarStartRestartGroup.endReplaceGroup();
                    if (z) {
                        jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
                    } else {
                        jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
                    }
                    jm2Var2 = jm2VarStartRestartGroup;
                    fu0.m1901BasicTextVhcvRP8(str, ytdVar.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
                    jm2Var2.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    an6Var4 = an6Var3;
                    eVar2 = eVar3;
                } else {
                    jm2VarStartRestartGroup.skipToGroupEnd();
                    an6Var4 = an6Var2;
                    jm2Var2 = jm2VarStartRestartGroup;
                }
                i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(str, z, lx2Var, eVar2, an6Var4, dm6Var, i, i2));
                }
            }
            i3 |= CpioConstants.C_ISBLK;
            an6Var2 = an6Var;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.d.c.k;
            } else if ((i & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(dm6Var)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            i7 = i3;
            if ((74899 & i7) == 74898) {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    an6Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                rx2Var = rx2.a;
                om.c labelVerticalTextAlignment2 = rx2Var.getLabelVerticalTextAlignment();
                androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_5 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
                if ((i7 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & i7) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                an6Var3 = an6Var2;
                androidx.compose.ui.e eVarM429paddingVpY3zN4$default2 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
                iy9 iy9VarRowMeasurePolicy2 = z.rowMeasurePolicy(fVarM350spacedBy0680j_5, labelVerticalTextAlignment2, jm2VarStartRestartGroup, 54);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default2);
                aVar = hm2.p;
                constructor = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy2, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar.getSetModifier());
                ytd ytdVar2 = ytd.a;
                if (an6Var3 == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(554568909);
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(554568910);
                    androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default2 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy2 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default2);
                    constructor2 = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy2, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap4, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl2.getInserting()) {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier4, aVar.getSetModifier());
                    androidx.compose.foundation.layout.e eVar5 = androidx.compose.foundation.layout.e.a;
                    if (z) {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                    } else {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                    }
                    an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                if (z) {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
                } else {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
                }
                jm2Var2 = jm2VarStartRestartGroup;
                fu0.m1901BasicTextVhcvRP8(str, ytdVar2.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
                jm2Var2.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                an6Var4 = an6Var3;
                eVar2 = eVar3;
            } else {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    an6Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                rx2Var = rx2.a;
                om.c labelVerticalTextAlignment3 = rx2Var.getLabelVerticalTextAlignment();
                androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_6 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
                if ((i7 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & i7) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                an6Var3 = an6Var2;
                androidx.compose.ui.e eVarM429paddingVpY3zN4$default3 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
                iy9 iy9VarRowMeasurePolicy3 = z.rowMeasurePolicy(fVarM350spacedBy0680j_6, labelVerticalTextAlignment3, jm2VarStartRestartGroup, 54);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default3);
                aVar = hm2.p;
                constructor = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy3, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar.getSetModifier());
                ytd ytdVar3 = ytd.a;
                if (an6Var3 == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(554568909);
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(554568910);
                    androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default3 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy3 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default3);
                    constructor2 = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy3, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap6, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl2.getInserting()) {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier6, aVar.getSetModifier());
                    androidx.compose.foundation.layout.e eVar6 = androidx.compose.foundation.layout.e.a;
                    if (z) {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                    } else {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                    }
                    an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                if (z) {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
                } else {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
                }
                jm2Var2 = jm2VarStartRestartGroup;
                fu0.m1901BasicTextVhcvRP8(str, ytdVar3.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
                jm2Var2.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                an6Var4 = an6Var3;
                eVar2 = eVar3;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(str, z, lx2Var, eVar2, an6Var4, dm6Var, i, i2));
            }
        }
        i3 |= gu1.l;
        eVar2 = eVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                an6Var2 = an6Var;
                if (jm2VarStartRestartGroup.changedInstance(an6Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.d.c.k;
            } else if ((i & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(dm6Var)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            i7 = i3;
            if ((74899 & i7) == 74898) {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    an6Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                rx2Var = rx2.a;
                om.c labelVerticalTextAlignment4 = rx2Var.getLabelVerticalTextAlignment();
                androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_7 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
                if ((i7 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & i7) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                an6Var3 = an6Var2;
                androidx.compose.ui.e eVarM429paddingVpY3zN4$default4 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
                iy9 iy9VarRowMeasurePolicy4 = z.rowMeasurePolicy(fVarM350spacedBy0680j_7, labelVerticalTextAlignment4, jm2VarStartRestartGroup, 54);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default4);
                aVar = hm2.p;
                constructor = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy4, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar.getSetModifier());
                ytd ytdVar4 = ytd.a;
                if (an6Var3 == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(554568909);
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(554568910);
                    androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default4 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy4 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier8 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default4);
                    constructor2 = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy4, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap8, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl2.getInserting()) {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier8, aVar.getSetModifier());
                    androidx.compose.foundation.layout.e eVar7 = androidx.compose.foundation.layout.e.a;
                    if (z) {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                    } else {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                    }
                    an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                if (z) {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
                } else {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
                }
                jm2Var2 = jm2VarStartRestartGroup;
                fu0.m1901BasicTextVhcvRP8(str, ytdVar4.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
                jm2Var2.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                an6Var4 = an6Var3;
                eVar2 = eVar3;
            } else {
                if (i8 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    an6Var2 = null;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                rx2Var = rx2.a;
                om.c labelVerticalTextAlignment5 = rx2Var.getLabelVerticalTextAlignment();
                androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_8 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
                if ((i7 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((458752 & i7) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3;
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new b(z, dm6Var);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                an6Var3 = an6Var2;
                androidx.compose.ui.e eVarM429paddingVpY3zN4$default5 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
                iy9 iy9VarRowMeasurePolicy5 = z.rowMeasurePolicy(fVarM350spacedBy0680j_8, labelVerticalTextAlignment5, jm2VarStartRestartGroup, 54);
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier9 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default5);
                aVar = hm2.p;
                constructor = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy5, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier9, aVar.getSetModifier());
                ytd ytdVar5 = ytd.a;
                if (an6Var3 == null) {
                    jm2VarStartRestartGroup.startReplaceGroup(554568909);
                } else {
                    jm2VarStartRestartGroup.startReplaceGroup(554568910);
                    androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default5 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                    iy9 iy9VarMaybeCachedBoxMeasurePolicy5 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                    currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier10 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default5);
                    constructor2 = aVar.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor2);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy5, aVar.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap10, aVar.getSetResolvedCompositionLocals());
                    setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl2.getInserting()) {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    } else {
                        jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier10, aVar.getSetModifier());
                    androidx.compose.foundation.layout.e eVar8 = androidx.compose.foundation.layout.e.a;
                    if (z) {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                    } else {
                        jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                    }
                    an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                }
                jm2VarStartRestartGroup.endReplaceGroup();
                if (z) {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
                } else {
                    jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
                }
                jm2Var2 = jm2VarStartRestartGroup;
                fu0.m1901BasicTextVhcvRP8(str, ytdVar5.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
                jm2Var2.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                an6Var4 = an6Var3;
                eVar2 = eVar3;
            }
            i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(str, z, lx2Var, eVar2, an6Var4, dm6Var, i, i2));
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        an6Var2 = an6Var;
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.d.c.k;
        } else if ((i & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(dm6Var)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        }
        i7 = i3;
        if ((74899 & i7) == 74898) {
            if (i8 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                an6Var2 = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            rx2Var = rx2.a;
            om.c labelVerticalTextAlignment6 = rx2Var.getLabelVerticalTextAlignment();
            androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_9 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
            if ((i7 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((458752 & i7) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new b(z, dm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new b(z, dm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            an6Var3 = an6Var2;
            androidx.compose.ui.e eVarM429paddingVpY3zN4$default6 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
            iy9 iy9VarRowMeasurePolicy6 = z.rowMeasurePolicy(fVarM350spacedBy0680j_9, labelVerticalTextAlignment6, jm2VarStartRestartGroup, 54);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier11 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default6);
            aVar = hm2.p;
            constructor = aVar.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy6, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier11, aVar.getSetModifier());
            ytd ytdVar6 = ytd.a;
            if (an6Var3 == null) {
                jm2VarStartRestartGroup.startReplaceGroup(554568909);
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(554568910);
                androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default6 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                iy9 iy9VarMaybeCachedBoxMeasurePolicy6 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier12 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default6);
                constructor2 = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor2);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy6, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap12, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl2.getInserting()) {
                    jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier12, aVar.getSetModifier());
                androidx.compose.foundation.layout.e eVar9 = androidx.compose.foundation.layout.e.a;
                if (z) {
                    jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                } else {
                    jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                }
                an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
            }
            jm2VarStartRestartGroup.endReplaceGroup();
            if (z) {
                jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
            } else {
                jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
            }
            jm2Var2 = jm2VarStartRestartGroup;
            fu0.m1901BasicTextVhcvRP8(str, ytdVar6.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
            jm2Var2.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            an6Var4 = an6Var3;
            eVar2 = eVar3;
        } else {
            if (i8 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                an6Var2 = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(791018367, i7, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            rx2Var = rx2.a;
            om.c labelVerticalTextAlignment7 = rx2Var.getLabelVerticalTextAlignment();
            androidx.compose.foundation.layout.c.f fVarM350spacedBy0680j_10 = androidx.compose.foundation.layout.c.a.m350spacedBy0680j_4(rx2Var.m4239getHorizontalPaddingD9Ej5fM());
            if ((i7 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((458752 & i7) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3;
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue = new b(z, dm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new b(z, dm6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            an6Var3 = an6Var2;
            androidx.compose.ui.e eVarM429paddingVpY3zN4$default7 = y.m429paddingVpY3zN4$default(c0.m386sizeInqDBjuR0(c0.fillMaxWidth$default(androidx.compose.foundation.d.m261clickableXHw0xAI$default(eVar3, z, str, null, (dm6) objRememberedValue, 4, null), 0.0f, 1, null), rx2Var.m4236getContainerWidthMinD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM(), rx2Var.m4235getContainerWidthMaxD9Ej5fM(), rx2Var.m4244getListItemHeightD9Ej5fM()), rx2Var.m4239getHorizontalPaddingD9Ej5fM(), 0.0f, 2, null);
            iy9 iy9VarRowMeasurePolicy7 = z.rowMeasurePolicy(fVarM350spacedBy0680j_10, labelVerticalTextAlignment7, jm2VarStartRestartGroup, 54);
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier13 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM429paddingVpY3zN4$default7);
            aVar = hm2.p;
            constructor = aVar.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9VarRowMeasurePolicy7, aVar.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier13, aVar.getSetModifier());
            ytd ytdVar7 = ytd.a;
            if (an6Var3 == null) {
                jm2VarStartRestartGroup.startReplaceGroup(554568909);
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(554568910);
                androidx.compose.ui.e eVarM379requiredSizeInqDBjuR0$default7 = c0.m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e.m0, rx2Var.m4240getIconSizeD9Ej5fM(), 0.0f, rx2Var.m4240getIconSizeD9Ej5fM(), rx2Var.m4240getIconSizeD9Ej5fM(), 2, null);
                iy9 iy9VarMaybeCachedBoxMeasurePolicy7 = wa1.maybeCachedBoxMeasurePolicy(om.a.getTopStart(), false);
                currentCompositeKeyHash2 = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier14 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVarM379requiredSizeInqDBjuR0$default7);
                constructor2 = aVar.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor2);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl2 = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, iy9VarMaybeCachedBoxMeasurePolicy7, aVar.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, currentCompositionLocalMap14, aVar.getSetResolvedCompositionLocals());
                setCompositeKeyHash2 = aVar.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl2.getInserting()) {
                    jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                } else {
                    jm2VarM2420constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    jm2VarM2420constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl2, eVarMaterializeModifier14, aVar.getSetModifier());
                androidx.compose.foundation.layout.e eVar10 = androidx.compose.foundation.layout.e.a;
                if (z) {
                    jM3184getDisabledIconColor0d7_KjU = lx2Var.m3186getIconColor0d7_KjU();
                } else {
                    jM3184getDisabledIconColor0d7_KjU = lx2Var.m3184getDisabledIconColor0d7_KjU();
                }
                an6Var3.invoke(e92.m1574boximpl(jM3184getDisabledIconColor0d7_KjU), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
            }
            jm2VarStartRestartGroup.endReplaceGroup();
            if (z) {
                jM3185getDisabledTextColor0d7_KjU = lx2Var.m3187getTextColor0d7_KjU();
            } else {
                jM3185getDisabledTextColor0d7_KjU = lx2Var.m3185getDisabledTextColor0d7_KjU();
            }
            jm2Var2 = jm2VarStartRestartGroup;
            fu0.m1901BasicTextVhcvRP8(str, ytdVar7.weight(androidx.compose.ui.e.m0, 1.0f, true), rx2Var.m4247textStyle8_81llA(jM3185getDisabledTextColor0d7_KjU), (gm6<? super d5g, u1h>) null, 0, false, 1, 0, (z92) null, jm2Var2, (i7 & 14) | 1572864, 440);
            jm2Var2.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            an6Var4 = an6Var3;
            eVar2 = eVar3;
        }
        i8eVarEndRestartGroup = jm2Var2.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(str, z, lx2Var, eVar2, an6Var4, dm6Var, i, i2));
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void ContextMenuPopup(@dza enc encVar, @dza dm6<u1h> dm6Var, @k1b androidx.compose.ui.e eVar, @dza gm6<? super qx2, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(712057293);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(encVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(712057293, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:103)");
            }
            ContextMenuPopup(encVar, dm6Var, eVar, computeContextMenuColors(0, 0, jm2VarStartRestartGroup, 0, 3), gm6Var, jm2VarStartRestartGroup, (i3 & zn.b0) | ((i3 << 3) & 57344), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(encVar, dm6Var, eVar2, gm6Var, i, i2));
        }
    }

    @dza
    @rk2
    @mkh
    public static final lx2 computeContextMenuColors(@qnf int i, @qnf int i2, @k1b jm2 jm2Var, int i3, int i4) {
        int i5 = (i4 & 1) != 0 ? R.style.Widget.PopupMenu : i;
        int i6 = (i4 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i2;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1689505294, i3, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:354)");
        }
        Context context = (Context) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        boolean zChanged = jm2Var.changed((Configuration) jm2Var.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())) | jm2Var.changed(context);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            lx2 lx2Var = c;
            long jM4770resolveColorg2O1Hgs = m4770resolveColorg2O1Hgs(context, i5, R.attr.colorBackground, lx2Var.m3183getBackgroundColor0d7_KjU());
            ColorStateList colorStateListResolveColorStateList = resolveColorStateList(context, i6, R.attr.textColorPrimary);
            long jM4769enabledColor4WTKRHQ = m4769enabledColor4WTKRHQ(colorStateListResolveColorStateList, lx2Var.m3187getTextColor0d7_KjU());
            long jM4768disabledColor4WTKRHQ = m4768disabledColor4WTKRHQ(colorStateListResolveColorStateList, lx2Var.m3185getDisabledTextColor0d7_KjU());
            objRememberedValue = new lx2(jM4770resolveColorg2O1Hgs, jM4769enabledColor4WTKRHQ, jM4769enabledColor4WTKRHQ, jM4768disabledColor4WTKRHQ, jM4768disabledColor4WTKRHQ, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        lx2 lx2Var2 = (lx2) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lx2Var2;
    }

    /* JADX INFO: renamed from: disabledColor-4WTKRHQ, reason: not valid java name */
    private static final long m4768disabledColor4WTKRHQ(ColorStateList colorStateList, long j) {
        int iM3839toArgb8_81llA = p92.m3839toArgb8_81llA(j);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iM3839toArgb8_81llA)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM3839toArgb8_81llA) ? j : p92.Color(numValueOf.intValue());
    }

    /* JADX INFO: renamed from: enabledColor-4WTKRHQ, reason: not valid java name */
    private static final long m4769enabledColor4WTKRHQ(ColorStateList colorStateList, long j) {
        int iM3839toArgb8_81llA = p92.m3839toArgb8_81llA(j);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{16842910}, iM3839toArgb8_81llA)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM3839toArgb8_81llA) ? j : p92.Color(numValueOf.intValue());
    }

    @dza
    public static final lx2 getDefaultContextMenuColors() {
        return c;
    }

    @mkh
    public static /* synthetic */ void getDefaultContextMenuColors$annotations() {
    }

    /* JADX INFO: renamed from: resolveColor-g2O1Hgs, reason: not valid java name */
    private static final long m4770resolveColorg2O1Hgs(Context context, @qnf int i, @qb0 int i2, long j) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
        int iM3839toArgb8_81llA = p92.m3839toArgb8_81llA(j);
        int color = typedArrayObtainStyledAttributes.getColor(0, iM3839toArgb8_81llA);
        typedArrayObtainStyledAttributes.recycle();
        return color == iM3839toArgb8_81llA ? j : p92.Color(color);
    }

    private static final ColorStateList resolveColorStateList(Context context, @qnf int i, @qb0 int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, new int[]{i2});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    @mkh
    public static final void ContextMenuPopup(@dza enc encVar, @dza dm6<u1h> dm6Var, @k1b androidx.compose.ui.e eVar, @dza lx2 lx2Var, @dza gm6<? super qx2, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        int i5;
        androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVar4;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1447189339);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(encVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(dm6Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= jm2VarStartRestartGroup.changed(eVar2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= gu1.l;
            } else if ((i & gu1.l) == 0) {
                if (jm2VarStartRestartGroup.changed(lx2Var)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i2 & 16) != 0) {
                i3 |= CpioConstants.C_ISBLK;
            } else if ((i & CpioConstants.C_ISBLK) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362 && jm2VarStartRestartGroup.getSkipping()) {
                jm2VarStartRestartGroup.skipToGroupEnd();
                eVar4 = eVar2;
            } else {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar2;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(1447189339, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
                }
                mu.Popup(encVar, dm6Var, a, wk2.rememberComposableLambda(795909757, true, new e(lx2Var, eVar3, gm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i3 & 14) | 3456 | (i3 & 112), 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new f(encVar, dm6Var, eVar4, lx2Var, gm6Var, i, i2));
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            if (jm2VarStartRestartGroup.changed(lx2Var)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i2 & 16) != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((i & CpioConstants.C_ISBLK) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(gm6Var)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((i3 & 9363) != 9362) {
            if (i6 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1447189339, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            mu.Popup(encVar, dm6Var, a, wk2.rememberComposableLambda(795909757, true, new e(lx2Var, eVar3, gm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i3 & 14) | 3456 | (i3 & 112), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
        } else {
            if (i6 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar2;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1447189339, i3, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            mu.Popup(encVar, dm6Var, a, wk2.rememberComposableLambda(795909757, true, new e(lx2Var, eVar3, gm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, (i3 & 14) | 3456 | (i3 & 112), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(encVar, dm6Var, eVar4, lx2Var, gm6Var, i, i2));
        }
    }
}
