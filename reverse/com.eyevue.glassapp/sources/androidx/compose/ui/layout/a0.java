package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fpd;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.hm2;
import defpackage.i8e;
import defpackage.iy9;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.nl2;
import defpackage.oad;
import defpackage.p9f;
import defpackage.qj8;
import defpackage.qm2;
import defpackage.qz3;
import defpackage.rk2;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uz3;
import defpackage.wm6;
import defpackage.yzf;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTestModifierUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,65:1\n254#2,9:66\n263#2,2:81\n4032#3,6:75\n*S KotlinDebug\n*F\n+ 1 TestModifierUpdater.kt\nandroidx/compose/ui/layout/TestModifierUpdaterKt\n*L\n55#1:66,9\n55#1:81,2\n60#1:75,6\n*E\n"})
public final class a0 {

    public static final class a extends ah8 implements gm6<qj8, u1h> {
        public final /* synthetic */ gm6<yzf, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super yzf, u1h> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qj8 qj8Var) {
            invoke2(qj8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qj8 qj8Var) {
            this.a.invoke(new yzf(qj8Var));
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<yzf, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super yzf, u1h> gm6Var, int i) {
            super(2);
            this.a = gm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            a0.TestModifierUpdaterLayout(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class c implements iy9 {
        public static final c a = new c();

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            return n.layout$default(nVar, ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j), null, a.a, 4, null);
        }
    }

    @qz3(level = uz3.ERROR, message = "It is a test API, do not use it in the real applications")
    @fpd({fpd.a.LIBRARY})
    @rk2
    public static final void TestModifierUpdaterLayout(@dza gm6<? super yzf, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1673066036);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(gm6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1673066036, i2, -1, "androidx.compose.ui.layout.TestModifierUpdaterLayout (TestModifierUpdater.kt:49)");
            }
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            c cVar = c.a;
            dm6<qj8> constructor$ui_release = qj8.A1.getConstructor$ui_release();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor$ui_release);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            hm2.a aVar = hm2.p;
            j5h.m2427setimpl(jm2VarM2420constructorimpl, cVar, aVar.getSetMeasurePolicy());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2424initimpl(jm2VarM2420constructorimpl, new a(gm6Var));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(gm6Var, i));
        }
    }
}
