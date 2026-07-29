package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,157:1\n1223#2,6:158\n1223#2,6:164\n1223#2,6:170\n1223#2,6:179\n77#3:176\n77#3:177\n77#3:178\n81#4:185\n107#4,2:186\n*S KotlinDebug\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt\n*L\n50#1:158,6\n54#1:164,6\n96#1:170,6\n150#1:179,6\n98#1:176\n99#1:177\n100#1:178\n50#1:185\n50#1:186,2\n*E\n"})
public final class nde {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ wm6<jm2, Integer, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = wm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            nde.DisableSelection(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class b extends ah8 implements gm6<fde, u1h> {
        public final /* synthetic */ jqa<fde> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(jqa<fde> jqaVar) {
            super(1);
            this.a = jqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(fde fdeVar) {
            invoke2(fdeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b fde fdeVar) {
            nde.SelectionContainer$lambda$2(this.a, fdeVar);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(androidx.compose.ui.e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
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
            nde.SelectionContainer(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ eee a;
        public final /* synthetic */ androidx.compose.ui.e b;
        public final /* synthetic */ yde c;
        public final /* synthetic */ wm6<jm2, Integer, u1h> d;

        public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
            public final /* synthetic */ androidx.compose.ui.e a;
            public final /* synthetic */ yde b;
            public final /* synthetic */ wm6<jm2, Integer, u1h> c;

            /* JADX INFO: renamed from: nde$d$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nSelectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt$SelectionContainer$3$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,157:1\n33#2,4:158\n38#2:180\n1223#3,6:162\n1223#3,6:168\n1223#3,6:174\n*S KotlinDebug\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt$SelectionContainer$3$1$1\n*L\n115#1:158,4\n115#1:180\n116#1:162,6\n120#1:168,6\n139#1:174,6\n*E\n"})
            public static final class C0558a extends ah8 implements wm6<jm2, Integer, u1h> {
                public final /* synthetic */ wm6<jm2, Integer, u1h> a;
                public final /* synthetic */ yde b;

                /* JADX INFO: renamed from: nde$d$a$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1", f = "SelectionContainer.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0559a extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ x1g c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0559a(x1g x1gVar, uy2<? super C0559a> uy2Var) {
                        super(2, uy2Var);
                        this.c = x1gVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0559a c0559a = new C0559a(this.c, uy2Var);
                        c0559a.b = obj;
                        return c0559a;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0559a) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.a;
                        if (i == 0) {
                            opd.throwOnFailure(obj);
                            zkc zkcVar = (zkc) this.b;
                            x1g x1gVar = this.c;
                            this.a = 1;
                            if (h89.detectDownAndDragGesturesWithObserver(zkcVar, x1gVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            opd.throwOnFailure(obj);
                        }
                        return u1h.a;
                    }
                }

                /* JADX INFO: renamed from: nde$d$a$a$b */
                public static final class b extends ah8 implements dm6<kib> {
                    public final /* synthetic */ yde a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(yde ydeVar) {
                        super(0);
                        this.a = ydeVar;
                    }

                    @Override // defpackage.dm6
                    public /* bridge */ /* synthetic */ kib invoke() {
                        return kib.m2888boximpl(m3402invokeF1C5BW0());
                    }

                    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                    public final long m3402invokeF1C5BW0() {
                        kib kibVarM5414getStartHandlePosition_m7T9E = this.a.m5414getStartHandlePosition_m7T9E();
                        return kibVarM5414getStartHandlePosition_m7T9E != null ? kibVarM5414getStartHandlePosition_m7T9E.m2909unboximpl() : kib.b.m2914getUnspecifiedF1C5BW0();
                    }
                }

                /* JADX INFO: renamed from: nde$d$a$a$c */
                public static final class c extends ah8 implements dm6<kib> {
                    public final /* synthetic */ yde a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(yde ydeVar) {
                        super(0);
                        this.a = ydeVar;
                    }

                    @Override // defpackage.dm6
                    public /* bridge */ /* synthetic */ kib invoke() {
                        return kib.m2888boximpl(m3403invokeF1C5BW0());
                    }

                    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                    public final long m3403invokeF1C5BW0() {
                        kib kibVarM5413getEndHandlePosition_m7T9E = this.a.m5413getEndHandlePosition_m7T9E();
                        return kibVarM5413getEndHandlePosition_m7T9E != null ? kibVarM5413getEndHandlePosition_m7T9E.m2909unboximpl() : kib.b.m2914getUnspecifiedF1C5BW0();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0558a(wm6<? super jm2, ? super Integer, u1h> wm6Var, yde ydeVar) {
                    super(2);
                    this.a = wm6Var;
                    this.b = ydeVar;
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
                        qm2.traceEventStart(1375295262, i, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous>.<anonymous> (SelectionContainer.kt:108)");
                    }
                    this.a.invoke(jm2Var, 0);
                    if (this.b.isInTouchMode() && this.b.getHasFocus() && !this.b.isTriviallyCollapsedSelection$foundation_release()) {
                        jm2Var.startReplaceGroup(-882227523);
                        fde selection = this.b.getSelection();
                        if (selection == null) {
                            jm2Var.startReplaceGroup(-882188681);
                        } else {
                            jm2Var.startReplaceGroup(-882188680);
                            yde ydeVar = this.b;
                            jm2Var.startReplaceGroup(1495564482);
                            List listListOf = t82.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE});
                            int size = listListOf.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                boolean zBooleanValue = ((Boolean) listListOf.get(i2)).booleanValue();
                                boolean zChanged = jm2Var.changed(zBooleanValue);
                                Object objRememberedValue = jm2Var.rememberedValue();
                                if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                                    objRememberedValue = ydeVar.handleDragObserver(zBooleanValue);
                                    jm2Var.updateRememberedValue(objRememberedValue);
                                }
                                x1g x1gVar = (x1g) objRememberedValue;
                                boolean zChanged2 = jm2Var.changed(zBooleanValue);
                                Object objRememberedValue2 = jm2Var.rememberedValue();
                                if (zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                                    objRememberedValue2 = zBooleanValue ? new b(ydeVar) : new c(ydeVar);
                                    jm2Var.updateRememberedValue(objRememberedValue2);
                                }
                                dm6 dm6Var = (dm6) objRememberedValue2;
                                hnd direction = zBooleanValue ? selection.getStart().getDirection() : selection.getEnd().getDirection();
                                h hVar = new h(dm6Var);
                                boolean handlesCrossed = selection.getHandlesCrossed();
                                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.m0;
                                boolean zChangedInstance = jm2Var.changedInstance(x1gVar);
                                Object objRememberedValue3 = jm2Var.rememberedValue();
                                if (zChangedInstance || objRememberedValue3 == jm2.a.getEmpty()) {
                                    objRememberedValue3 = new C0559a(x1gVar, null);
                                    jm2Var.updateRememberedValue(objRememberedValue3);
                                }
                                bv.m951SelectionHandlepzduO1o(hVar, zBooleanValue, direction, handlesCrossed, 0L, zrf.pointerInput(aVar, x1gVar, (wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue3), jm2Var, 0, 16);
                            }
                            jm2Var.endReplaceGroup();
                        }
                        jm2Var.endReplaceGroup();
                        jm2Var.endReplaceGroup();
                    } else {
                        jm2Var.startReplaceGroup(-880741817);
                        jm2Var.endReplaceGroup();
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(androidx.compose.ui.e eVar, yde ydeVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
                super(2);
                this.a = eVar;
                this.b = ydeVar;
                this.c = wm6Var;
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
                    qm2.traceEventStart(935424596, i, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous>.<anonymous> (SelectionContainer.kt:107)");
                }
                twe.SimpleLayout(this.a.then(this.b.getModifier()), wk2.rememberComposableLambda(1375295262, true, new C0558a(this.c, this.b), jm2Var, 54), jm2Var, 48, 0);
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(eee eeeVar, androidx.compose.ui.e eVar, yde ydeVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(2);
            this.a = eeeVar;
            this.b = eVar;
            this.c = ydeVar;
            this.d = wm6Var;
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
                qm2.traceEventStart(-123806316, i, -1, "androidx.compose.foundation.text.selection.SelectionContainer.<anonymous> (SelectionContainer.kt:104)");
            }
            vn2.CompositionLocalProvider(fee.getLocalSelectionRegistrar().provides(this.a), wk2.rememberComposableLambda(935424596, true, new a(this.b, this.c, this.d), jm2Var, 54), jm2Var, yzc.i | 48);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    @p9f({"SMAP\nSelectionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt$SelectionContainer$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,157:1\n64#2,5:158\n*S KotlinDebug\n*F\n+ 1 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt$SelectionContainer$4$1\n*L\n151#1:158,5\n*E\n"})
    public static final class e extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ yde a;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SelectionContainer.kt\nandroidx/compose/foundation/text/selection/SelectionContainerKt$SelectionContainer$4$1\n*L\n1#1,497:1\n152#2,3:498\n*E\n"})
        public static final class a implements y84 {
            public final /* synthetic */ yde a;

            public a(yde ydeVar) {
                this.a = ydeVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.onRelease();
                this.a.setHasFocus(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(yde ydeVar) {
            super(1);
            this.a = ydeVar;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return new a(this.a);
        }
    }

    public static final class f extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ fde b;
        public final /* synthetic */ gm6<fde, u1h> c;
        public final /* synthetic */ wm6<jm2, Integer, u1h> d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(androidx.compose.ui.e eVar, fde fdeVar, gm6<? super fde, u1h> gm6Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = fdeVar;
            this.c = gm6Var;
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
            nde.SelectionContainer(this.a, this.b, this.c, this.d, jm2Var, oad.updateChangedFlags(this.e | 1), this.f);
        }
    }

    public static final class g extends ah8 implements dm6<eee> {
        public static final g a = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final eee invoke() {
            return new eee();
        }
    }

    public static final class h implements sib, wn6 {
        public final /* synthetic */ dm6 a;

        public h(dm6 dm6Var) {
            this.a = dm6Var;
        }

        public final boolean equals(@k1b Object obj) {
            if ((obj instanceof sib) && (obj instanceof wn6)) {
                return t08.areEqual(getFunctionDelegate(), ((wn6) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // defpackage.wn6
        @dza
        public final km6<?> getFunctionDelegate() {
            return this.a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // defpackage.sib
        /* JADX INFO: renamed from: provide-F1C5BW0 */
        public final /* synthetic */ long mo1740provideF1C5BW0() {
            return ((kib) this.a.invoke()).m2909unboximpl();
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void DisableSelection(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(336063542);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(wm6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(336063542, i2, -1, "androidx.compose.foundation.text.selection.DisableSelection (SelectionContainer.kt:67)");
            }
            vn2.CompositionLocalProvider(fee.getLocalSelectionRegistrar().provides(null), wm6Var, jm2VarStartRestartGroup, ((i2 << 3) & 112) | yzc.i);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(wm6Var, i));
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void SelectionContainer(@k1b androidx.compose.ui.e eVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1075498320);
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
                qm2.traceEventStart(-1075498320, i3, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:48)");
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = o7f.mutableStateOf$default(null, null, 2, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jqa jqaVar = (jqa) objRememberedValue;
            fde fdeVarSelectionContainer$lambda$1 = SelectionContainer$lambda$1(jqaVar);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new b(jqaVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            SelectionContainer(eVar, fdeVarSelectionContainer$lambda$1, (gm6) objRememberedValue2, wm6Var, jm2VarStartRestartGroup, (i3 & 14) | 384 | ((i3 << 6) & 7168), 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(eVar, wm6Var, i, i2));
        }
    }

    private static final fde SelectionContainer$lambda$1(jqa<fde> jqaVar) {
        return jqaVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectionContainer$lambda$2(jqa<fde> jqaVar, fde fdeVar) {
        jqaVar.setValue(fdeVar);
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void SelectionContainer(@k1b androidx.compose.ui.e eVar, @k1b fde fdeVar, @dza gm6<? super fde, u1h> gm6Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(2078139907);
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
            i3 |= jm2VarStartRestartGroup.changed(fdeVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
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
                eVar = androidx.compose.ui.e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(2078139907, i3, -1, "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:90)");
            }
            eee eeeVar = (eee) egd.rememberSaveable(new Object[0], (o3e) eee.o.getSaver(), (String) null, (dm6) g.a, jm2VarStartRestartGroup, gu1.l, 4);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new yde(eeeVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            yde ydeVar = (yde) objRememberedValue;
            ydeVar.setHapticFeedBack((d47) jm2VarStartRestartGroup.consume(yn2.getLocalHapticFeedback()));
            ydeVar.setClipboardManager((p22) jm2VarStartRestartGroup.consume(yn2.getLocalClipboardManager()));
            ydeVar.setTextToolbar((u6g) jm2VarStartRestartGroup.consume(yn2.getLocalTextToolbar()));
            ydeVar.setOnSelectionChange(gm6Var);
            ydeVar.setSelection(fdeVar);
            vx2.ContextMenuArea(ydeVar, wk2.rememberComposableLambda(-123806316, true, new d(eeeVar, eVar, ydeVar, wm6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, 48);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(ydeVar);
            Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new e(ydeVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            dp4.DisposableEffect(ydeVar, (gm6<? super z84, ? extends y84>) objRememberedValue2, jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        androidx.compose.ui.e eVar2 = eVar;
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new f(eVar2, fdeVar, gm6Var, wm6Var, i, i2));
        }
    }
}
