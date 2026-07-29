package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.x;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,124:1\n1223#2,6:125\n*S KotlinDebug\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt\n*L\n67#1:125,6\n*E\n"})
public final class cb1 {

    @p9f({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsKt$BoxWithConstraints$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
    public static final class a extends ah8 implements wm6<dof, ku2, jy9> {
        public final /* synthetic */ iy9 a;
        public final /* synthetic */ an6<db1, jm2, Integer, u1h> b;

        /* JADX INFO: renamed from: cb1$a$a, reason: collision with other inner class name */
        public static final class C0218a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ an6<db1, jm2, Integer, u1h> a;
            public final /* synthetic */ eb1 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0218a(an6<? super db1, ? super jm2, ? super Integer, u1h> an6Var, eb1 eb1Var) {
                super(2);
                this.a = an6Var;
                this.b = eb1Var;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
                invoke(jm2Var, num.intValue());
                return u1h.a;
            }

            @rk2
            public final void invoke(@k1b jm2 jm2Var, int i) {
                if ((i & 3) == 2 && jm2Var.getSkipping()) {
                    jm2Var.skipToGroupEnd();
                    return;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1945019079, i, -1, "androidx.compose.foundation.layout.BoxWithConstraints.<anonymous>.<anonymous>.<anonymous> (BoxWithConstraints.kt:68)");
                }
                this.a.invoke(this.b, jm2Var, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(iy9 iy9Var, an6<? super db1, ? super jm2, ? super Integer, u1h> an6Var) {
            super(2);
            this.a = iy9Var;
            this.b = an6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ jy9 invoke(dof dofVar, ku2 ku2Var) {
            return m1012invoke0kLqBqw(dofVar, ku2Var.m2968unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final jy9 m1012invoke0kLqBqw(@dza dof dofVar, long j) {
            return this.a.mo188measure3p2s80s(dofVar, dofVar.subcompose(u1h.a, wk2.composableLambdaInstance(-1945019079, true, new C0218a(this.b, new eb1(dofVar, j, null)))), j);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ e a;
        public final /* synthetic */ om b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ an6<db1, jm2, Integer, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(e eVar, om omVar, boolean z, an6<? super db1, ? super jm2, ? super Integer, u1h> an6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = omVar;
            this.c = z;
            this.d = an6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            cb1.BoxWithConstraints(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    @rzg
    @rk2
    public static final void BoxWithConstraints(@k1b e eVar, @k1b om omVar, boolean z, @dza an6<? super db1, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1781813501);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(omVar) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(an6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = e.m0;
            }
            if (i5 != 0) {
                omVar = om.a.getTopStart();
            }
            if (i6 != 0) {
                z = false;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1781813501, i3, -1, "androidx.compose.foundation.layout.BoxWithConstraints (BoxWithConstraints.kt:64)");
            }
            iy9 iy9VarMaybeCachedBoxMeasurePolicy = wa1.maybeCachedBoxMeasurePolicy(omVar, z);
            boolean zChanged = ((i3 & 7168) == 2048) | jm2VarStartRestartGroup.changed(iy9VarMaybeCachedBoxMeasurePolicy);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(iy9VarMaybeCachedBoxMeasurePolicy, an6Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            x.SubcomposeLayout(eVar, (wm6) objRememberedValue, jm2VarStartRestartGroup, i3 & 14, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        e eVar2 = eVar;
        om omVar2 = omVar;
        boolean z2 = z;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(eVar2, omVar2, z2, an6Var, i, i2));
        }
    }
}
