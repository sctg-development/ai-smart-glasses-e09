package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfoKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,80:1\n77#2:81\n1223#3,6:82\n*S KotlinDebug\n*F\n+ 1 WindowInfo.kt\nandroidx/compose/ui/platform/WindowInfoKt\n*L\n54#1:81\n56#1:82,6\n*E\n"})
public final class xsh {

    @si3(c = "androidx.compose.ui.platform.WindowInfoKt$WindowFocusObserver$1$1", f = "WindowInfo.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ vsh b;
        public final /* synthetic */ bff<gm6<Boolean, u1h>> c;

        /* JADX INFO: renamed from: xsh$a$a, reason: collision with other inner class name */
        public static final class C0781a extends ah8 implements dm6<Boolean> {
            public final /* synthetic */ vsh a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0781a(vsh vshVar) {
                super(0);
                this.a = vshVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Boolean invoke() {
                return Boolean.valueOf(this.a.isWindowFocused());
            }
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ bff<gm6<Boolean, u1h>> a;

            /* JADX WARN: Multi-variable type inference failed */
            public b(bff<? extends gm6<? super Boolean, u1h>> bffVar) {
                this.a = bffVar;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit(((Boolean) obj).booleanValue(), (uy2<? super u1h>) uy2Var);
            }

            @k1b
            public final Object emit(boolean z, @dza uy2<? super u1h> uy2Var) {
                this.a.getValue().invoke(fb1.boxBoolean(z));
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(vsh vshVar, bff<? extends gm6<? super Boolean, u1h>> bffVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = vshVar;
            this.c = bffVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new C0781a(this.b));
                b bVar = new b(this.c);
                this.a = 1;
                if (iu5VarSnapshotFlow.collect(bVar, this) == coroutine_suspended) {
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

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ gm6<Boolean, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super Boolean, u1h> gm6Var, int i) {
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
            xsh.WindowFocusObserver(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    @rk2
    public static final void WindowFocusObserver(@dza gm6<? super Boolean, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(127829799);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(gm6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(127829799, i2, -1, "androidx.compose.ui.platform.WindowFocusObserver (WindowInfo.kt:52)");
            }
            vsh vshVar = (vsh) jm2VarStartRestartGroup.consume(yn2.getLocalWindowInfo());
            bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2VarStartRestartGroup, i2 & 14);
            boolean zChanged = jm2VarStartRestartGroup.changed(vshVar) | jm2VarStartRestartGroup.changed(bffVarRememberUpdatedState);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new a(vshVar, bffVarRememberUpdatedState, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            dp4.LaunchedEffect(vshVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue, jm2VarStartRestartGroup, 0);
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
