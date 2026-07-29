package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class aee {

    @p9f({"SMAP\nSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$contextMenuBuilder$1\n+ 2 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt\n*L\n1#1,89:1\n99#2,5:90\n99#2,5:95\n*S KotlinDebug\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$contextMenuBuilder$1\n*L\n77#1:90,5\n82#1:95,5\n*E\n"})
    public static final class a extends ah8 implements gm6<qx2, u1h> {
        public final /* synthetic */ sx2 a;
        public final /* synthetic */ yde b;

        /* JADX INFO: renamed from: aee$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nContextMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt$TextItem$2\n+ 2 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$contextMenuBuilder$1\n*L\n1#1,104:1\n81#2:105\n*E\n"})
        public static final class C0007a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ sx2 a;
            public final /* synthetic */ yde b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0007a(sx2 sx2Var, yde ydeVar) {
                super(0);
                this.a = sx2Var;
                this.b = ydeVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.b.copy$foundation_release();
                tx2.close(this.a);
            }
        }

        @p9f({"SMAP\nContextMenu.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenu.android.kt\nandroidx/compose/foundation/text/ContextMenu_androidKt$TextItem$2\n+ 2 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$contextMenuBuilder$1\n*L\n1#1,104:1\n86#2:105\n*E\n"})
        public static final class b extends ah8 implements dm6<u1h> {
            public final /* synthetic */ sx2 a;
            public final /* synthetic */ yde b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(sx2 sx2Var, yde ydeVar) {
                super(0);
                this.a = sx2Var;
                this.b = ydeVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.b.selectAll$foundation_release();
                tx2.close(this.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sx2 sx2Var, yde ydeVar) {
            super(1);
            this.a = sx2Var;
            this.b = ydeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qx2 qx2Var) {
            invoke2(qx2Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qx2 qx2Var) {
            sx2 sx2Var = this.a;
            qx2.item$default(qx2Var, new vx2.g(n1g.Copy), null, this.b.isNonEmptySelection$foundation_release(), null, new C0007a(sx2Var, this.b), 10, null);
            u1h u1hVar = u1h.a;
            sx2 sx2Var2 = this.a;
            qx2.item$default(qx2Var, new vx2.g(n1g.SelectAll), null, !this.b.isEntireContainerSelected$foundation_release(), null, new b(sx2Var2, this.b), 10, null);
            t82.listOf((Object[]) new u1h[]{u1hVar, u1hVar});
        }
    }

    @p9f({"SMAP\nSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$selectionMagnifier$1\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,89:1\n77#2:90\n1223#3,6:91\n1223#3,6:97\n1223#3,6:103\n81#4:109\n107#4,2:110\n*S KotlinDebug\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt$selectionMagnifier$1\n*L\n50#1:90\n51#1:91,6\n53#1:97,6\n56#1:103,6\n51#1:109\n51#1:110,2\n*E\n"})
    public static final class b extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ yde a;

        public static final class a extends ah8 implements dm6<kib> {
            public final /* synthetic */ yde a;
            public final /* synthetic */ jqa<xu7> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(yde ydeVar, jqa<xu7> jqaVar) {
                super(0);
                this.a = ydeVar;
                this.b = jqaVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ kib invoke() {
                return kib.m2888boximpl(m117invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m117invokeF1C5BW0() {
                return zde.m5609calculateSelectionMagnifierCenterAndroidO0kMr_c(this.a, b.invoke$lambda$1(this.b));
            }
        }

        /* JADX INFO: renamed from: aee$b$b, reason: collision with other inner class name */
        public static final class C0008b extends ah8 implements gm6<dm6<? extends kib>, e> {
            public final /* synthetic */ cz3 a;
            public final /* synthetic */ jqa<xu7> b;

            /* JADX INFO: renamed from: aee$b$b$a */
            public static final class a extends ah8 implements gm6<cz3, kib> {
                public final /* synthetic */ dm6<kib> a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(dm6<kib> dm6Var) {
                    super(1);
                    this.a = dm6Var;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ kib invoke(cz3 cz3Var) {
                    return kib.m2888boximpl(m118invoketuRUvjQ(cz3Var));
                }

                /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
                public final long m118invoketuRUvjQ(@dza cz3 cz3Var) {
                    return this.a.invoke().m2909unboximpl();
                }
            }

            /* JADX INFO: renamed from: aee$b$b$b, reason: collision with other inner class name */
            public static final class C0009b extends ah8 implements gm6<dg4, u1h> {
                public final /* synthetic */ cz3 a;
                public final /* synthetic */ jqa<xu7> b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0009b(cz3 cz3Var, jqa<xu7> jqaVar) {
                    super(1);
                    this.a = cz3Var;
                    this.b = jqaVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(dg4 dg4Var) {
                    m119invokeEaSLcWc(dg4Var.m1341unboximpl());
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
                public final void m119invokeEaSLcWc(long j) {
                    jqa<xu7> jqaVar = this.b;
                    cz3 cz3Var = this.a;
                    b.invoke$lambda$2(jqaVar, yu7.IntSize(cz3Var.mo642roundToPx0680j_4(dg4.m1333getWidthD9Ej5fM(j)), cz3Var.mo642roundToPx0680j_4(dg4.m1331getHeightD9Ej5fM(j))));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0008b(cz3 cz3Var, jqa<xu7> jqaVar) {
                super(1);
                this.a = cz3Var;
                this.b = jqaVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ e invoke(dm6<? extends kib> dm6Var) {
                return invoke2((dm6<kib>) dm6Var);
            }

            @dza
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final e invoke2(@dza dm6<kib> dm6Var) {
                return nd9.m3401magnifierjPUL71Q$default(e.m0, new a(dm6Var), null, new C0009b(this.a, this.b), 0.0f, true, 0L, 0.0f, 0.0f, false, hgc.a.getForCurrentPlatform(), 490, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(yde ydeVar) {
            super(3);
            this.a = ydeVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$1(jqa<xu7> jqaVar) {
            return jqaVar.getValue().m5252unboximpl();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(jqa<xu7> jqaVar, long j) {
            jqaVar.setValue(xu7.m5240boximpl(j));
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1914520728);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1914520728, i, -1, "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:49)");
            }
            cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = o7f.mutableStateOf$default(xu7.m5240boximpl(xu7.b.m5253getZeroYbymL2g()), null, 2, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            jqa jqaVar = (jqa) objRememberedValue;
            boolean zChangedInstance = jm2Var.changedInstance(this.a);
            yde ydeVar = this.a;
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new a(ydeVar, jqaVar);
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            dm6 dm6Var = (dm6) objRememberedValue2;
            boolean zChanged = jm2Var.changed(cz3Var);
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue3 == aVar.getEmpty()) {
                objRememberedValue3 = new C0008b(cz3Var, jqaVar);
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            e eVarAnimatedSelectionMagnifier = xde.animatedSelectionMagnifier(eVar, dm6Var, (gm6) objRememberedValue3);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarAnimatedSelectionMagnifier;
        }
    }

    @dza
    public static final gm6<qx2, u1h> contextMenuBuilder(@dza yde ydeVar, @dza sx2 sx2Var) {
        return new a(sx2Var, ydeVar);
    }

    /* JADX INFO: renamed from: isCopyKeyEvent-ZmokQxo, reason: not valid java name */
    public static final boolean m116isCopyKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return je8.getPlatformDefaultKeyMapping().mo2168mapZmokQxo(keyEvent) == pd8.COPY;
    }

    @dza
    public static final e selectionMagnifier(@dza e eVar, @dza yde ydeVar) {
        return !nd9.isPlatformMagnifierSupported$default(0, 1, null) ? eVar : c.composed$default(eVar, null, new b(ydeVar), 1, null);
    }
}
