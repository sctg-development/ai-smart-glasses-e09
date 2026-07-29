package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.an6;
import defpackage.dm6;
import defpackage.dza;
import defpackage.e99;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.i8e;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ku2;
import defpackage.nl2;
import defpackage.oad;
import defpackage.p40;
import defpackage.p9f;
import defpackage.qj8;
import defpackage.qm2;
import defpackage.ri8;
import defpackage.rk2;
import defpackage.rzg;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.xu7;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLookaheadScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadScope.kt\nandroidx/compose/ui/layout/LookaheadScopeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,284:1\n1223#2,6:285\n368#3,12:291\n*S KotlinDebug\n*F\n+ 1 LookaheadScope.kt\nandroidx/compose/ui/layout/LookaheadScopeKt\n*L\n52#1:285,6\n53#1:291,12\n*E\n"})
public final class m {

    @dza
    public static final wm6<t.a, ri8, Boolean> a = e.a;

    public static final class a extends ah8 implements dm6<qj8> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final qj8 invoke() {
            return new qj8(true, 0, 2, null);
        }
    }

    public static final class b extends ah8 implements gm6<qj8, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            qj8Var.setVirtualLookaheadRoot$ui_release(true);
        }
    }

    public static final class c extends ah8 implements wm6<qj8, l, u1h> {
        public static final c a = new c();

        public static final class a extends ah8 implements dm6<ri8> {
            public final /* synthetic */ qj8 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(qj8 qj8Var) {
                super(0);
                this.a = qj8Var;
            }

            @Override // defpackage.dm6
            @dza
            public final ri8 invoke() {
                qj8 parent$ui_release = this.a.getParent$ui_release();
                t08.checkNotNull(parent$ui_release);
                return parent$ui_release.getInnerCoordinator$ui_release().getCoordinates();
            }
        }

        public c() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var, l lVar) {
            invoke2(qj8Var, lVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var, @dza l lVar) {
            lVar.setScopeCoordinates(new a(qj8Var));
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an6<k, jm2, Integer, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(an6<? super k, ? super jm2, ? super Integer, u1h> an6Var, int i) {
            super(2);
            this.a = an6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            m.LookaheadScope(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class e extends ah8 implements wm6<t.a, ri8, Boolean> {
        public static final e a = new e();

        public e() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Boolean invoke(@dza t.a aVar, @dza ri8 ri8Var) {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @rzg
    @rk2
    public static final void LookaheadScope(@dza an6<? super k, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1078066484);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(an6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1078066484, i2, -1, "androidx.compose.ui.layout.LookaheadScope (LookaheadScope.kt:50)");
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new l(null, 1, 0 == true ? 1 : 0);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            l lVar = (l) objRememberedValue;
            a aVar = a.a;
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(aVar);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2424initimpl(jm2VarM2420constructorimpl, b.a);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, lVar, c.a);
            an6Var.invoke(lVar, jm2VarStartRestartGroup, Integer.valueOf((i2 << 3) & 112));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(an6Var, i));
        }
    }

    @dza
    public static final androidx.compose.ui.e approachLayout(@dza androidx.compose.ui.e eVar, @dza gm6<? super xu7, Boolean> gm6Var, @dza wm6<? super t.a, ? super ri8, Boolean> wm6Var, @dza an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        return eVar.then(new ApproachLayoutElement(an6Var, gm6Var, wm6Var));
    }

    public static /* synthetic */ androidx.compose.ui.e approachLayout$default(androidx.compose.ui.e eVar, gm6 gm6Var, wm6 wm6Var, an6 an6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            wm6Var = a;
        }
        return approachLayout(eVar, gm6Var, wm6Var, an6Var);
    }

    /* JADX INFO: renamed from: localLookaheadPositionOf-Fgt4K4Q, reason: not valid java name */
    public static final long m656localLookaheadPositionOfFgt4K4Q(@dza k kVar, @dza ri8 ri8Var, @dza ri8 ri8Var2, long j, boolean z) {
        ri8 lookaheadCoordinates = kVar.toLookaheadCoordinates(ri8Var);
        ri8 lookaheadCoordinates2 = kVar.toLookaheadCoordinates(ri8Var2);
        if (lookaheadCoordinates instanceof e99) {
            return lookaheadCoordinates.mo1628localPositionOfS_NoaFU(lookaheadCoordinates2, j, z);
        }
        return lookaheadCoordinates2 instanceof e99 ? kib.m2908unaryMinusF1C5BW0(lookaheadCoordinates2.mo1628localPositionOfS_NoaFU(lookaheadCoordinates, j, z)) : lookaheadCoordinates.mo1628localPositionOfS_NoaFU(lookaheadCoordinates, j, z);
    }
}
