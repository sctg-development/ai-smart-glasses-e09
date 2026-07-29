package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLegacyPlatformTextInputServiceAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidLegacyPlatformTextInputServiceAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,429:1\n1#2:430\n*E\n"})
public final class jt extends xq8 {
    public static final int f = 8;

    @k1b
    public s68 c;

    @k1b
    public er8 d;

    @k1b
    public fqa<u1h> e;

    public static final class a extends ah8 implements gm6<er8, u1h> {
        public final /* synthetic */ v3g a;
        public final /* synthetic */ jt b;
        public final /* synthetic */ tj7 c;
        public final /* synthetic */ gm6<List<? extends go4>, u1h> d;
        public final /* synthetic */ gm6<sj7, u1h> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(v3g v3gVar, jt jtVar, tj7 tj7Var, gm6<? super List<? extends go4>, u1h> gm6Var, gm6<? super sj7, u1h> gm6Var2) {
            super(1);
            this.a = v3gVar;
            this.b = jtVar;
            this.c = tj7Var;
            this.d = gm6Var;
            this.e = gm6Var2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(er8 er8Var) {
            invoke2(er8Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza er8 er8Var) {
            er8Var.startInput(this.a, this.b.a(), this.c, this.d, this.e);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<vgc, uy2<?>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ gm6<er8, u1h> c;
        public final /* synthetic */ jt d;
        public final /* synthetic */ xq8.a e;

        @si3(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<?>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ vgc c;
            public final /* synthetic */ gm6<er8, u1h> d;
            public final /* synthetic */ jt e;
            public final /* synthetic */ xq8.a f;

            /* JADX INFO: renamed from: jt$b$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", f = "LegacyPlatformTextInputServiceAdapter.android.kt", i = {}, l = {137, 138}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0453a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ jt b;
                public final /* synthetic */ dr7 c;

                /* JADX INFO: renamed from: jt$b$a$a$a, reason: collision with other inner class name */
                public static final class C0454a extends ah8 implements gm6<Long, u1h> {
                    public static final C0454a a = new C0454a();

                    public C0454a() {
                        super(1);
                    }

                    @Override // defpackage.gm6
                    public /* bridge */ /* synthetic */ u1h invoke(Long l) {
                        invoke(l.longValue());
                        return u1h.a;
                    }

                    public final void invoke(long j) {
                    }
                }

                /* JADX INFO: renamed from: jt$b$a$a$b, reason: collision with other inner class name */
                public static final class C0455b<T> implements dv5 {
                    public final /* synthetic */ dr7 a;

                    public C0455b(dr7 dr7Var) {
                        this.a = dr7Var;
                    }

                    @Override // defpackage.dv5
                    public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                        return emit((u1h) obj, (uy2<? super u1h>) uy2Var);
                    }

                    @k1b
                    public final Object emit(@dza u1h u1hVar, @dza uy2<? super u1h> uy2Var) {
                        this.a.startStylusHandwriting();
                        return u1h.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0453a(jt jtVar, dr7 dr7Var, uy2<? super C0453a> uy2Var) {
                    super(2, uy2Var);
                    this.b = jtVar;
                    this.c = dr7Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0453a(this.b, this.c, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0453a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i != 0) {
                        if (i == 1) {
                            opd.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            opd.throwOnFailure(obj);
                        }
                        throw new bg8();
                    }
                    opd.throwOnFailure(obj);
                    C0454a c0454a = C0454a.a;
                    this.a = 1;
                    if (gia.withFrameMillis(c0454a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    fqa stylusHandwritingTrigger = this.b.getStylusHandwritingTrigger();
                    if (stylusHandwritingTrigger == null) {
                        return u1h.a;
                    }
                    C0455b c0455b = new C0455b(this.c);
                    this.a = 2;
                    if (stylusHandwritingTrigger.collect(c0455b, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw new bg8();
                }
            }

            /* JADX INFO: renamed from: jt$b$a$b, reason: collision with other inner class name */
            public /* synthetic */ class C0456b extends eo6 implements gm6<nq9, u1h> {
                public final /* synthetic */ xq8.a a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0456b(xq8.a aVar) {
                    super(1, t08.a.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.a = aVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(nq9 nq9Var) {
                    m2490invoke58bKbWc(nq9Var.m3460unboximpl());
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
                public final void m2490invoke58bKbWc(@dza float[] fArr) {
                    jt.startInput$localToScreen(this.a, fArr);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(vgc vgcVar, gm6<? super er8, u1h> gm6Var, jt jtVar, xq8.a aVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = vgcVar;
                this.d = gm6Var;
                this.e = jtVar;
                this.f = aVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, this.e, this.f, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<?> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                try {
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        r13 r13Var = (r13) this.b;
                        dr7 dr7VarInvoke = yq8.getInputMethodManagerFactory().invoke(this.c.getView());
                        er8 er8Var = new er8(this.c.getView(), new C0456b(this.f), dr7VarInvoke);
                        if (unf.isStylusHandwritingSupported()) {
                            of1.launch$default(r13Var, null, null, new C0453a(this.e, dr7VarInvoke, null), 3, null);
                        }
                        gm6<er8, u1h> gm6Var = this.d;
                        if (gm6Var != null) {
                            gm6Var.invoke(er8Var);
                        }
                        this.e.d = er8Var;
                        vgc vgcVar = this.c;
                        this.a = 1;
                        if (vgcVar.startInputMethod(er8Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    throw new bg8();
                } catch (Throwable th) {
                    this.e.d = null;
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super er8, u1h> gm6Var, jt jtVar, xq8.a aVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
            this.d = jtVar;
            this.e = aVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, this.e, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza vgc vgcVar, @k1b uy2<?> uy2Var) {
            return ((b) create(vgcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a((vgc) this.b, this.c, this.d, this.e, null);
                this.a = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fqa<u1h> getStylusHandwritingTrigger() {
        fqa<u1h> fqaVar = this.e;
        if (fqaVar != null) {
            return fqaVar;
        }
        if (!unf.isStylusHandwritingSupported()) {
            return null;
        }
        fqa<u1h> fqaVarMutableSharedFlow$default = vqe.MutableSharedFlow$default(1, 0, pe1.DROP_LATEST, 2, null);
        this.e = fqaVarMutableSharedFlow$default;
        return fqaVarMutableSharedFlow$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startInput$localToScreen(xq8.a aVar, float[] fArr) {
        ri8 layoutCoordinates = aVar.getLayoutCoordinates();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates == null) {
                return;
            }
            layoutCoordinates.mo1634transformToScreen58bKbWc(fArr);
        }
    }

    @Override // defpackage.ugc
    public void notifyFocusedRect(@dza ocd ocdVar) {
        er8 er8Var = this.d;
        if (er8Var != null) {
            er8Var.notifyFocusedRect(ocdVar);
        }
    }

    @Override // defpackage.ugc
    public void startInput(@dza v3g v3gVar, @dza tj7 tj7Var, @dza gm6<? super List<? extends go4>, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
        startInput(new a(v3gVar, this, tj7Var, gm6Var, gm6Var2));
    }

    @Override // defpackage.xq8
    public void startStylusHandwriting() {
        fqa<u1h> stylusHandwritingTrigger = getStylusHandwritingTrigger();
        if (stylusHandwritingTrigger != null) {
            stylusHandwritingTrigger.tryEmit(u1h.a);
        }
    }

    @Override // defpackage.ugc
    public void stopInput() {
        s68 s68Var = this.c;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.c = null;
        fqa<u1h> stylusHandwritingTrigger = getStylusHandwritingTrigger();
        if (stylusHandwritingTrigger != null) {
            stylusHandwritingTrigger.resetReplayCache();
        }
    }

    @Override // defpackage.ugc
    public void updateState(@k1b v3g v3gVar, @dza v3g v3gVar2) {
        er8 er8Var = this.d;
        if (er8Var != null) {
            er8Var.updateState(v3gVar, v3gVar2);
        }
    }

    @Override // defpackage.ugc
    public void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza gm6<? super nq9, u1h> gm6Var, @dza ocd ocdVar, @dza ocd ocdVar2) {
        er8 er8Var = this.d;
        if (er8Var != null) {
            er8Var.updateTextLayoutResult(v3gVar, pibVar, d5gVar, ocdVar, ocdVar2);
        }
    }

    @Override // defpackage.ugc
    public void startInput() {
        startInput(null);
    }

    private final void startInput(gm6<? super er8, u1h> gm6Var) {
        xq8.a aVarA = a();
        if (aVarA == null) {
            return;
        }
        this.c = aVarA.launchTextInputSession(new b(gm6Var, this, aVarA, null));
    }
}
