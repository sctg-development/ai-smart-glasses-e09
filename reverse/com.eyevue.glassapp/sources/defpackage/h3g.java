package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class h3g {

    @p9f({"SMAP\nTextFieldPressGestureFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n*L\n1#1,85:1\n488#2:86\n487#2,4:87\n491#2,2:94\n495#2:100\n1223#3,3:91\n1226#3,3:97\n1223#3,6:101\n1223#3,6:107\n1223#3,6:113\n487#4:96\n*S KotlinDebug\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1\n*L\n41#1:86\n41#1:87,4\n41#1:94,2\n41#1:100\n41#1:91,3\n41#1:97,3\n42#1:101,6\n44#1:107,6\n53#1:113,6\n41#1:96\n*E\n"})
    public static final class a extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ gm6<kib, u1h> a;
        public final /* synthetic */ voa b;

        /* JADX INFO: renamed from: h3g$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nTextFieldPressGestureFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$1$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,85:1\n64#2,5:86\n*S KotlinDebug\n*F\n+ 1 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$1$1\n*L\n45#1:86,5\n*E\n"})
        public static final class C0386a extends ah8 implements gm6<z84, y84> {
            public final /* synthetic */ jqa<xsc.b> a;
            public final /* synthetic */ voa b;

            /* JADX INFO: renamed from: h3g$a$a$a, reason: collision with other inner class name */
            @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 TextFieldPressGestureFilter.kt\nandroidx/compose/foundation/text/TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$1$1\n*L\n1#1,497:1\n46#2,6:498\n*E\n"})
            public static final class C0387a implements y84 {
                public final /* synthetic */ jqa a;
                public final /* synthetic */ voa b;

                public C0387a(jqa jqaVar, voa voaVar) {
                    this.a = jqaVar;
                    this.b = voaVar;
                }

                @Override // defpackage.y84
                public void dispose() {
                    xsc.b bVar = (xsc.b) this.a.getValue();
                    if (bVar != null) {
                        xsc.a aVar = new xsc.a(bVar);
                        voa voaVar = this.b;
                        if (voaVar != null) {
                            voaVar.tryEmit(aVar);
                        }
                        this.a.setValue(null);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0386a(jqa<xsc.b> jqaVar, voa voaVar) {
                super(1);
                this.a = jqaVar;
                this.b = voaVar;
            }

            @Override // defpackage.gm6
            @dza
            public final y84 invoke(@dza z84 z84Var) {
                return new C0387a(this.a, this.b);
            }
        }

        @si3(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ r13 c;
            public final /* synthetic */ jqa<xsc.b> d;
            public final /* synthetic */ voa e;
            public final /* synthetic */ bff<gm6<kib, u1h>> f;

            /* JADX INFO: renamed from: h3g$a$b$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", f = "TextFieldPressGestureFilter.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0388a extends yrf implements an6<vsc, kib, uy2<? super u1h>, Object> {
                public int a;
                public /* synthetic */ Object b;
                public /* synthetic */ long c;
                public final /* synthetic */ r13 d;
                public final /* synthetic */ jqa<xsc.b> e;
                public final /* synthetic */ voa f;

                /* JADX INFO: renamed from: h3g$a$b$a$a, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", f = "TextFieldPressGestureFilter.kt", i = {1}, l = {60, 64}, m = "invokeSuspend", n = {"interaction"}, s = {"L$0"})
                public static final class C0389a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public Object a;
                    public int b;
                    public final /* synthetic */ jqa<xsc.b> c;
                    public final /* synthetic */ long d;
                    public final /* synthetic */ voa e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0389a(jqa<xsc.b> jqaVar, long j, voa voaVar, uy2<? super C0389a> uy2Var) {
                        super(2, uy2Var);
                        this.c = jqaVar;
                        this.d = j;
                        this.e = voaVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new C0389a(this.c, this.d, this.e, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0389a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:24:0x0064 A[RETURN] */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        jqa<xsc.b> jqaVar;
                        jqa<xsc.b> jqaVar2;
                        xsc.b bVar;
                        voa voaVar;
                        xsc.b bVar2;
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.b;
                        if (i != 0) {
                            if (i == 1) {
                                jqaVar2 = (jqa) this.a;
                                opd.throwOnFailure(obj);
                            } else {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                bVar2 = (xsc.b) this.a;
                                opd.throwOnFailure(obj);
                            }
                            bVar = bVar2;
                            this.c.setValue(bVar);
                            return u1h.a;
                        }
                        opd.throwOnFailure(obj);
                        xsc.b value = this.c.getValue();
                        if (value != null) {
                            voa voaVar2 = this.e;
                            jqaVar = this.c;
                            xsc.a aVar = new xsc.a(value);
                            if (voaVar2 != null) {
                                this.a = jqaVar;
                                this.b = 1;
                                if (voaVar2.emit(aVar, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                jqaVar2 = jqaVar;
                            }
                            jqaVar.setValue(null);
                            bVar = new xsc.b(this.d, null);
                            voaVar = this.e;
                            if (voaVar != null) {
                                this.a = bVar;
                                this.b = 2;
                                if (voaVar.emit(bVar, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                bVar2 = bVar;
                                bVar = bVar2;
                            }
                        } else {
                            bVar = new xsc.b(this.d, null);
                            voaVar = this.e;
                            if (voaVar != null) {
                                this.a = bVar;
                                this.b = 2;
                                if (voaVar.emit(bVar, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                bVar2 = bVar;
                                bVar = bVar2;
                            }
                        }
                        this.c.setValue(bVar);
                        return u1h.a;
                        jqaVar = jqaVar2;
                        jqaVar.setValue(null);
                        bVar = new xsc.b(this.d, null);
                        voaVar = this.e;
                        if (voaVar != null) {
                            this.a = bVar;
                            this.b = 2;
                            if (voaVar.emit(bVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bVar2 = bVar;
                            bVar = bVar2;
                        }
                        this.c.setValue(bVar);
                        return u1h.a;
                    }
                }

                /* JADX INFO: renamed from: h3g$a$b$a$b, reason: collision with other inner class name */
                @si3(c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", f = "TextFieldPressGestureFilter.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0390b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                    public Object a;
                    public int b;
                    public final /* synthetic */ jqa<xsc.b> c;
                    public final /* synthetic */ boolean d;
                    public final /* synthetic */ voa e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0390b(jqa<xsc.b> jqaVar, boolean z, voa voaVar, uy2<? super C0390b> uy2Var) {
                        super(2, uy2Var);
                        this.c = jqaVar;
                        this.d = z;
                        this.e = voaVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        return new C0390b(this.c, this.d, this.e, uy2Var);
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0390b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        jqa<xsc.b> jqaVar;
                        jqa<xsc.b> jqaVar2;
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.b;
                        if (i == 0) {
                            opd.throwOnFailure(obj);
                            xsc.b value = this.c.getValue();
                            if (value != null) {
                                boolean z = this.d;
                                voa voaVar = this.e;
                                jqaVar = this.c;
                                vw7 cVar = z ? new xsc.c(value) : new xsc.a(value);
                                if (voaVar != null) {
                                    this.a = jqaVar;
                                    this.b = 1;
                                    if (voaVar.emit(cVar, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    jqaVar2 = jqaVar;
                                }
                                jqaVar.setValue(null);
                            }
                            return u1h.a;
                        }
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        jqaVar2 = (jqa) this.a;
                        opd.throwOnFailure(obj);
                        jqaVar = jqaVar2;
                        jqaVar.setValue(null);
                        return u1h.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0388a(r13 r13Var, jqa<xsc.b> jqaVar, voa voaVar, uy2<? super C0388a> uy2Var) {
                    super(3, uy2Var);
                    this.d = r13Var;
                    this.e = jqaVar;
                    this.f = voaVar;
                }

                @Override // defpackage.an6
                public /* bridge */ /* synthetic */ Object invoke(vsc vscVar, kib kibVar, uy2<? super u1h> uy2Var) {
                    return m2129invoked4ec7I(vscVar, kibVar.m2909unboximpl(), uy2Var);
                }

                @k1b
                /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
                public final Object m2129invoked4ec7I(@dza vsc vscVar, long j, @k1b uy2<? super u1h> uy2Var) {
                    C0388a c0388a = new C0388a(this.d, this.e, this.f, uy2Var);
                    c0388a.b = vscVar;
                    c0388a.c = j;
                    return c0388a.invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        vsc vscVar = (vsc) this.b;
                        of1.launch$default(this.d, null, null, new C0389a(this.e, this.c, this.f, null), 3, null);
                        this.a = 1;
                        obj = vscVar.tryAwaitRelease(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    of1.launch$default(this.d, null, null, new C0390b(this.e, ((Boolean) obj).booleanValue(), this.f, null), 3, null);
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: h3g$a$b$b, reason: collision with other inner class name */
            public static final class C0391b extends ah8 implements gm6<kib, u1h> {
                public final /* synthetic */ bff<gm6<kib, u1h>> a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0391b(bff<? extends gm6<? super kib, u1h>> bffVar) {
                    super(1);
                    this.a = bffVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
                    m2130invokek4lQ0M(kibVar.m2909unboximpl());
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m2130invokek4lQ0M(long j) {
                    this.a.getValue().invoke(kib.m2888boximpl(j));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(r13 r13Var, jqa<xsc.b> jqaVar, voa voaVar, bff<? extends gm6<? super kib, u1h>> bffVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = r13Var;
                this.d = jqaVar;
                this.e = voaVar;
                this.f = bffVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                b bVar = new b(this.c, this.d, this.e, this.f, uy2Var);
                bVar.b = obj;
                return bVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    zkc zkcVar = (zkc) this.b;
                    C0388a c0388a = new C0388a(this.c, this.d, this.e, null);
                    C0391b c0391b = new C0391b(this.f);
                    this.a = 1;
                    if (exf.detectTapAndPress(zkcVar, c0388a, c0391b, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super kib, u1h> gm6Var, voa voaVar) {
            super(3);
            this.a = gm6Var;
            this.b = voaVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-102778667);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-102778667, i, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                Object do2Var = new do2(dp4.createCompositionCoroutineScope(tr4.a, jm2Var));
                jm2Var.updateRememberedValue(do2Var);
                objRememberedValue = do2Var;
            }
            r13 coroutineScope = ((do2) objRememberedValue).getCoroutineScope();
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = o7f.mutableStateOf$default(null, null, 2, null);
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            jqa jqaVar = (jqa) objRememberedValue2;
            bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(this.a, jm2Var, 0);
            voa voaVar = this.b;
            boolean zChanged = jm2Var.changed(this.b);
            voa voaVar2 = this.b;
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue3 == aVar.getEmpty()) {
                objRememberedValue3 = new C0386a(jqaVar, voaVar2);
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            dp4.DisposableEffect(voaVar, (gm6<? super z84, ? extends y84>) objRememberedValue3, jm2Var, 0);
            e.a aVar2 = e.m0;
            voa voaVar3 = this.b;
            boolean zChangedInstance = jm2Var.changedInstance(coroutineScope) | jm2Var.changed(this.b) | jm2Var.changed(bffVarRememberUpdatedState);
            voa voaVar4 = this.b;
            Object objRememberedValue4 = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == aVar.getEmpty()) {
                Object bVar = new b(coroutineScope, jqaVar, voaVar4, bffVarRememberUpdatedState, null);
                jm2Var.updateRememberedValue(bVar);
                objRememberedValue4 = bVar;
            }
            e eVarPointerInput = zrf.pointerInput(aVar2, voaVar3, (wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue4);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarPointerInput;
        }
    }

    @dza
    public static final e tapPressTextFieldModifier(@dza e eVar, @k1b voa voaVar, boolean z, @dza gm6<? super kib, u1h> gm6Var) {
        return z ? c.composed$default(eVar, null, new a(gm6Var, voaVar), 1, null) : eVar;
    }

    public static /* synthetic */ e tapPressTextFieldModifier$default(e eVar, voa voaVar, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return tapPressTextFieldModifier(eVar, voaVar, z, gm6Var);
    }
}
