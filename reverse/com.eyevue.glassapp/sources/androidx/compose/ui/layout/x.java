package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.dof;
import defpackage.dp4;
import defpackage.dza;
import defpackage.hm2;
import defpackage.i8e;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.ll2;
import defpackage.nl2;
import defpackage.oad;
import defpackage.p9f;
import defpackage.qj8;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.rzg;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.wn2;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1013:1\n1223#2,6:1014\n1223#2,6:1037\n289#3,9:1020\n298#3,2:1035\n4032#4,6:1029\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutKt\n*L\n81#1:1014,6\n131#1:1037,6\n118#1:1020,9\n118#1:1035,2\n127#1:1029,6\n*E\n"})
public final class x {

    @dza
    public static final a a = new a();

    public static final class a {
        @dza
        public String toString() {
            return "ReusedSlotId";
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ wm6<dof, ku2, jy9> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(androidx.compose.ui.e eVar, wm6<? super dof, ? super ku2, ? extends jy9> wm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = wm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            x.SubcomposeLayout(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ y a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(y yVar) {
            super(0);
            this.a = yVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.forceRecomposeChildren$ui_release();
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ y a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ wm6<dof, ku2, jy9> c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(y yVar, androidx.compose.ui.e eVar, wm6<? super dof, ? super ku2, ? extends jy9> wm6Var, int i, int i2) {
            super(2);
            this.a = yVar;
            this.b = eVar;
            this.c = wm6Var;
            this.d = i;
            this.e = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            x.SubcomposeLayout(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1), this.e);
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void SubcomposeLayout(@k1b androidx.compose.ui.e eVar, @dza wm6<? super dof, ? super ku2, ? extends jy9> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1298353104);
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
        if ((i3 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1298353104, i3, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:78)");
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new y();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SubcomposeLayout((y) objRememberedValue, eVar, wm6Var, jm2VarStartRestartGroup, (i3 << 3) & 1008, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(eVar, wm6Var, i, i2));
        }
    }

    @dza
    public static final z SubcomposeSlotReusePolicy(int i) {
        return new e(i);
    }

    @rzg
    @rk2
    public static final void SubcomposeLayout(@dza y yVar, @k1b androidx.compose.ui.e eVar, @dza wm6<? super dof, ? super ku2, ? extends jy9> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-511989831);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(yVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 256 : 128;
        }
        if ((i3 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-511989831, i3, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:112)");
            }
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            jn2 jn2VarRememberCompositionContext = nl2.rememberCompositionContext(jm2VarStartRestartGroup, 0);
            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            dm6<qj8> constructor$ui_release = qj8.A1.getConstructor$ui_release();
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
            j5h.m2427setimpl(jm2VarM2420constructorimpl, yVar, yVar.getSetRoot$ui_release());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, jn2VarRememberCompositionContext, yVar.getSetCompositionContext$ui_release());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, wm6Var, yVar.getSetMeasurePolicy$ui_release());
            hm2.a aVar = hm2.p;
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            jm2VarStartRestartGroup.endNode();
            if (!jm2VarStartRestartGroup.getSkipping()) {
                jm2VarStartRestartGroup.startReplaceGroup(-26580342);
                boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(yVar);
                Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = new c(yVar);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                dp4.SideEffect((dm6) objRememberedValue, jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(-26502501);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(yVar, eVar2, wm6Var, i, i2));
        }
    }
}
