package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mkd {

    public static final class a extends ah8 implements dm6<Boolean> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(2);
            this.a = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            mkd.ReportDrawn(jm2Var, this.a | 1);
        }
    }

    @p9f({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnAfter$1\n+ 2 FullyDrawnReporter.kt\nandroidx/activity/FullyDrawnReporterKt\n*L\n1#1,176:1\n180#2,10:177\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnAfter$1\n*L\n173#1:177,10\n*E\n"})
    @si3(c = "androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1", f = "ReportDrawn.kt", i = {0}, l = {l17.r}, m = "invokeSuspend", n = {"$this$reportWhenComplete$iv"}, s = {"L$0"})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ wl6 c;
        public final /* synthetic */ gm6<uy2<? super u1h>, Object> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(wl6 wl6Var, gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = wl6Var;
            this.d = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new c(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            wl6 wl6Var;
            Throwable th;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                wl6 wl6Var2 = this.c;
                gm6<uy2<? super u1h>, Object> gm6Var = this.d;
                wl6Var2.addReporter();
                if (!wl6Var2.isFullyDrawnReported()) {
                    try {
                        this.a = wl6Var2;
                        this.b = 1;
                        if (gm6Var.invoke(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        wl6Var = wl6Var2;
                        wl6Var.removeReporter();
                    } catch (Throwable th2) {
                        wl6Var = wl6Var2;
                        th = th2;
                        wl6Var.removeReporter();
                        throw th;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wl6Var = (wl6) this.a;
                try {
                    opd.throwOnFailure(obj);
                    wl6Var.removeReporter();
                } catch (Throwable th3) {
                    th = th3;
                    wl6Var.removeReporter();
                    throw th;
                }
            }
            return u1h.a;
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<uy2<? super u1h>, Object> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, int i) {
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
            mkd.ReportDrawnAfter(this.a, jm2Var, this.b | 1);
        }
    }

    public static final class e extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<uy2<? super u1h>, Object> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, int i) {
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
            mkd.ReportDrawnAfter(this.a, jm2Var, this.b | 1);
        }
    }

    @p9f({"SMAP\nReportDrawn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnWhen$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,176:1\n62#2,5:177\n62#2,5:182\n*S KotlinDebug\n*F\n+ 1 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnWhen$1\n*L\n135#1:177,5\n138#1:182,5\n*E\n"})
    public static final class f extends ah8 implements gm6<z84, y84> {
        public final /* synthetic */ wl6 a;
        public final /* synthetic */ dm6<Boolean> b;

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnWhen$1\n*L\n1#1,483:1\n135#2:484\n*E\n"})
        public static final class a implements y84 {
            @Override // defpackage.y84
            public void dispose() {
            }
        }

        @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 ReportDrawn.kt\nandroidx/activity/compose/ReportDrawnKt$ReportDrawnWhen$1\n*L\n1#1,483:1\n139#2,2:484\n*E\n"})
        public static final class b implements y84 {
            public final /* synthetic */ lkd a;

            public b(lkd lkdVar) {
                this.a = lkdVar;
            }

            @Override // defpackage.y84
            public void dispose() {
                this.a.removeReporter();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(wl6 wl6Var, dm6<Boolean> dm6Var) {
            super(1);
            this.a = wl6Var;
            this.b = dm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final y84 invoke(@dza z84 z84Var) {
            return this.a.isFullyDrawnReported() ? new a() : new b(new lkd(this.a, this.b));
        }
    }

    public static final class g extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ dm6<Boolean> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(dm6<Boolean> dm6Var, int i) {
            super(2);
            this.a = dm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            mkd.ReportDrawnWhen(this.a, jm2Var, this.b | 1);
        }
    }

    public static final class h extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ dm6<Boolean> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(dm6<Boolean> dm6Var, int i) {
            super(2);
            this.a = dm6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            mkd.ReportDrawnWhen(this.a, jm2Var, this.b | 1);
        }
    }

    @rk2
    public static final void ReportDrawn(@k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1357012904);
        if (i == 0 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            ReportDrawnWhen(a.a, jm2VarStartRestartGroup, 6);
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup == null) {
            return;
        }
        i8eVarEndRestartGroup.updateScope(new b(i));
    }

    @rk2
    public static final void ReportDrawnAfter(@dza gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, @k1b jm2 jm2Var, int i) {
        wl6 fullyDrawnReporter;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(945311272);
        yl6 current = f09.a.getCurrent(jm2VarStartRestartGroup, 6);
        if (current == null || (fullyDrawnReporter = current.getFullyDrawnReporter()) == null) {
            i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup == null) {
                return;
            }
            i8eVarEndRestartGroup.updateScope(new e(gm6Var, i));
            return;
        }
        dp4.LaunchedEffect(gm6Var, fullyDrawnReporter, new c(fullyDrawnReporter, gm6Var, null), jm2VarStartRestartGroup, 584);
        i8e i8eVarEndRestartGroup2 = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup2 == null) {
            return;
        }
        i8eVarEndRestartGroup2.updateScope(new d(gm6Var, i));
    }

    @rk2
    public static final void ReportDrawnWhen(@dza dm6<Boolean> dm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        wl6 fullyDrawnReporter;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2047119994);
        if ((i & 14) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(dm6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            yl6 current = f09.a.getCurrent(jm2VarStartRestartGroup, 6);
            if (current == null || (fullyDrawnReporter = current.getFullyDrawnReporter()) == null) {
                i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup == null) {
                    return;
                }
                i8eVarEndRestartGroup.updateScope(new h(dm6Var, i));
                return;
            }
            dp4.DisposableEffect(fullyDrawnReporter, dm6Var, new f(fullyDrawnReporter, dm6Var), jm2VarStartRestartGroup, ((i2 << 3) & 112) | 8);
        }
        i8e i8eVarEndRestartGroup2 = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup2 == null) {
            return;
        }
        i8eVarEndRestartGroup2.updateScope(new g(dm6Var, i));
    }
}
