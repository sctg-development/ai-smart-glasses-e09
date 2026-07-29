package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.x;
import androidx.compose.ui.layout.y;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,158:1\n1223#2,6:159\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt\n*L\n55#1:159,6\n*E\n"})
public final class dn8 {
    public static final int a = 7;

    public static final class a extends ah8 implements dm6<an8> {
        public final /* synthetic */ an8 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(an8 an8Var) {
            super(0);
            this.a = an8Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final an8 invoke() {
            return this.a;
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an8 a;
        public final /* synthetic */ e b;
        public final /* synthetic */ nn8 c;
        public final /* synthetic */ wm6<en8, ku2, jy9> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(an8 an8Var, e eVar, nn8 nn8Var, wm6<? super en8, ? super ku2, ? extends jy9> wm6Var, int i, int i2) {
            super(2);
            this.a = an8Var;
            this.b = eVar;
            this.c = nn8Var;
            this.d = wm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            dn8.LazyLayout(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    @p9f({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$3\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,158:1\n1223#2,6:159\n1223#2,6:165\n1223#2,6:171\n1223#2,6:177\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$3\n*L\n83#1:159,6\n86#1:165,6\n96#1:171,6\n111#1:177,6\n*E\n"})
    public static final class c extends ah8 implements an6<a3e, jm2, Integer, u1h> {
        public final /* synthetic */ nn8 a;
        public final /* synthetic */ e b;
        public final /* synthetic */ wm6<en8, ku2, jy9> c;
        public final /* synthetic */ bff<dm6<an8>> d;

        @p9f({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$3$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,158:1\n64#2,5:159\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$3$1$1\n*L\n102#1:159,5\n*E\n"})
        public static final class a extends ah8 implements gm6<z84, y84> {
            public final /* synthetic */ nn8 a;
            public final /* synthetic */ ym8 b;
            public final /* synthetic */ y c;
            public final /* synthetic */ yrc d;

            /* JADX INFO: renamed from: dn8$c$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt$LazyLayout$3$1$1\n*L\n1#1,497:1\n103#2,2:498\n*E\n"})
            public static final class C0323a implements y84 {
                public final /* synthetic */ nn8 a;

                public C0323a(nn8 nn8Var) {
                    this.a = nn8Var;
                }

                @Override // defpackage.y84
                public void dispose() {
                    this.a.setPrefetchHandleProvider$foundation_release(null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(nn8 nn8Var, ym8 ym8Var, y yVar, yrc yrcVar) {
                super(1);
                this.a = nn8Var;
                this.b = ym8Var;
                this.c = yVar;
                this.d = yrcVar;
            }

            @Override // defpackage.gm6
            @dza
            public final y84 invoke(@dza z84 z84Var) {
                this.a.setPrefetchHandleProvider$foundation_release(new urc(this.b, this.c, this.d));
                return new C0323a(this.a);
            }
        }

        public static final class b extends ah8 implements wm6<dof, ku2, jy9> {
            public final /* synthetic */ ym8 a;
            public final /* synthetic */ wm6<en8, ku2, jy9> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(ym8 ym8Var, wm6<? super en8, ? super ku2, ? extends jy9> wm6Var) {
                super(2);
                this.a = ym8Var;
                this.b = wm6Var;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ jy9 invoke(dof dofVar, ku2 ku2Var) {
                return m1458invoke0kLqBqw(dofVar, ku2Var.m2968unboximpl());
            }

            @dza
            /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
            public final jy9 m1458invoke0kLqBqw(@dza dof dofVar, long j) {
                return this.b.invoke(new fn8(this.a, dofVar), ku2.m2950boximpl(j));
            }
        }

        /* JADX INFO: renamed from: dn8$c$c, reason: collision with other inner class name */
        public static final class C0324c extends ah8 implements dm6<an8> {
            public final /* synthetic */ bff<dm6<an8>> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0324c(bff<? extends dm6<? extends an8>> bffVar) {
                super(0);
                this.a = bffVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final an8 invoke() {
                return this.a.getValue().invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(nn8 nn8Var, e eVar, wm6<? super en8, ? super ku2, ? extends jy9> wm6Var, bff<? extends dm6<? extends an8>> bffVar) {
            super(3);
            this.a = nn8Var;
            this.b = eVar;
            this.c = wm6Var;
            this.d = bffVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(a3e a3eVar, jm2 jm2Var, Integer num) {
            invoke(a3eVar, jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@dza a3e a3eVar, @k1b jm2 jm2Var, int i) {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1488997347, i, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:82)");
            }
            bff<dm6<an8>> bffVar = this.d;
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new ym8(a3eVar, new C0324c(bffVar));
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            ym8 ym8Var = (ym8) objRememberedValue;
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new y(new cn8(ym8Var));
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            y yVar = (y) objRememberedValue2;
            if (this.a != null) {
                jm2Var.startReplaceGroup(205264983);
                yrc prefetchScheduler$foundation_release = this.a.getPrefetchScheduler$foundation_release();
                if (prefetchScheduler$foundation_release == null) {
                    jm2Var.startReplaceGroup(6622915);
                    prefetchScheduler$foundation_release = zrc.rememberDefaultPrefetchScheduler(jm2Var, 0);
                } else {
                    jm2Var.startReplaceGroup(6621830);
                }
                jm2Var.endReplaceGroup();
                Object[] objArr = {this.a, ym8Var, yVar, prefetchScheduler$foundation_release};
                boolean zChanged = jm2Var.changed(this.a) | jm2Var.changedInstance(ym8Var) | jm2Var.changedInstance(yVar) | jm2Var.changedInstance(prefetchScheduler$foundation_release);
                nn8 nn8Var = this.a;
                Object objRememberedValue3 = jm2Var.rememberedValue();
                if (zChanged || objRememberedValue3 == aVar.getEmpty()) {
                    objRememberedValue3 = new a(nn8Var, ym8Var, yVar, prefetchScheduler$foundation_release);
                    jm2Var.updateRememberedValue(objRememberedValue3);
                }
                dp4.DisposableEffect(objArr, (gm6<? super z84, ? extends y84>) objRememberedValue3, jm2Var, 0);
                jm2Var.endReplaceGroup();
            } else {
                jm2Var.startReplaceGroup(205858881);
                jm2Var.endReplaceGroup();
            }
            e eVarTraversablePrefetchState = androidx.compose.foundation.lazy.layout.c.traversablePrefetchState(this.b, this.a);
            boolean zChanged2 = jm2Var.changed(ym8Var) | jm2Var.changed(this.c);
            wm6<en8, ku2, jy9> wm6Var = this.c;
            Object objRememberedValue4 = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue4 == aVar.getEmpty()) {
                objRememberedValue4 = new b(ym8Var, wm6Var);
                jm2Var.updateRememberedValue(objRememberedValue4);
            }
            x.SubcomposeLayout(yVar, eVarTraversablePrefetchState, (wm6) objRememberedValue4, jm2Var, y.f, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ dm6<an8> a;
        public final /* synthetic */ e b;
        public final /* synthetic */ nn8 c;
        public final /* synthetic */ wm6<en8, ku2, jy9> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(dm6<? extends an8> dm6Var, e eVar, nn8 nn8Var, wm6<? super en8, ? super ku2, ? extends jy9> wm6Var, int i, int i2) {
            super(2);
            this.a = dm6Var;
            this.b = eVar;
            this.c = nn8Var;
            this.d = wm6Var;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            dn8.LazyLayout(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    @qz3(message = "Use an overload accepting a lambda prodicing an item provider instead", replaceWith = @bkd(expression = "LazyLayout({ itemProvider }, modifier, prefetchState, measurePolicy)", imports = {}))
    @sk2(scheme = "[androidx.compose.ui.UiComposable[_]]")
    @rk2
    @u55
    public static final void LazyLayout(@dza an8 an8Var, @k1b e eVar, @k1b nn8 nn8Var, @dza wm6<? super en8, ? super ku2, ? extends jy9> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(852831187);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(an8Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(nn8Var) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = e.m0;
            }
            if (i5 != 0) {
                nn8Var = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(852831187, i3, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:53)");
            }
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(an8Var);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            LazyLayout((dm6<? extends an8>) objRememberedValue, eVar, nn8Var, wm6Var, jm2VarStartRestartGroup, i3 & 8176, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        e eVar2 = eVar;
        nn8 nn8Var2 = nn8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(an8Var, eVar2, nn8Var2, wm6Var, i, i2));
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable:[androidx.compose.ui.UiComposable]]]")
    @rk2
    @u55
    public static final void LazyLayout(@dza dm6<? extends an8> dm6Var, @k1b e eVar, @k1b nn8 nn8Var, @dza wm6<? super en8, ? super ku2, ? extends jy9> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2002163445);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changedInstance(dm6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(eVar) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changed(nn8Var) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= gu1.l;
        } else if ((i & gu1.l) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = e.m0;
            }
            if (i5 != 0) {
                nn8Var = null;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2002163445, i3, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:78)");
            }
            wo8.LazySaveableStateHolderProvider(wk2.rememberComposableLambda(-1488997347, true, new c(nn8Var, eVar, wm6Var, j7f.rememberUpdatedState(dm6Var, jm2VarStartRestartGroup, i3 & 14)), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        e eVar2 = eVar;
        nn8 nn8Var2 = nn8Var;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(dm6Var, eVar2, nn8Var2, wm6Var, i, i2));
        }
    }
}
