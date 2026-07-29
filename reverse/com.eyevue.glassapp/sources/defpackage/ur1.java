package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,256:1\n81#2:257\n107#2,2:258\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n*L\n210#1:257\n210#1:258,2\n*E\n"})
@edf
public final class ur1 {

    @k1b
    public final ur1 a;

    @dza
    public final jqa b;

    @si3(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", f = "PlatformTextInputModifierNode.kt", i = {}, l = {rb2.k}, m = "textInputSession", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return ur1.this.textInputSession(null, null, this);
        }
    }

    @si3(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<wgc, uy2<?>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<wgc, uy2<?>, Object> c;
        public final /* synthetic */ ur1 d;

        public static final class a implements wgc {
            public final /* synthetic */ wgc a;
            public final /* synthetic */ wgc b;
            public final /* synthetic */ AtomicReference<ome.a<Object>> c;
            public final /* synthetic */ ur1 d;

            /* JADX INFO: renamed from: ur1$b$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", i = {}, l = {239}, m = "startInputMethod", n = {}, s = {})
            public static final class C0719a extends xy2 {
                public /* synthetic */ Object a;
                public int c;

                public C0719a(uy2<? super C0719a> uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    this.a = obj;
                    this.c |= Integer.MIN_VALUE;
                    return a.this.startInputMethod(null, this);
                }
            }

            /* JADX INFO: renamed from: ur1$b$a$b, reason: collision with other inner class name */
            public static final class C0720b extends ah8 implements gm6<r13, u1h> {
                public static final C0720b a = new C0720b();

                public C0720b() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(r13 r13Var) {
                    invoke2(r13Var);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza r13 r13Var) {
                }
            }

            @si3(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", f = "PlatformTextInputModifierNode.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends yrf implements wm6<u1h, uy2<?>, Object> {
                public int a;
                public final /* synthetic */ ur1 b;
                public final /* synthetic */ rgc c;
                public final /* synthetic */ wgc d;

                /* JADX INFO: renamed from: ur1$b$a$c$a, reason: collision with other inner class name */
                public static final class C0721a extends ah8 implements dm6<qgc> {
                    public final /* synthetic */ ur1 a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0721a(ur1 ur1Var) {
                        super(0);
                        this.a = ur1Var;
                    }

                    @Override // defpackage.dm6
                    @dza
                    public final qgc invoke() {
                        return this.a.getInterceptor();
                    }
                }

                /* JADX INFO: renamed from: ur1$b$a$c$b, reason: collision with other inner class name */
                @si3(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0722b extends yrf implements wm6<qgc, uy2<? super u1h>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ rgc c;
                    public final /* synthetic */ wgc d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0722b(rgc rgcVar, wgc wgcVar, uy2<? super C0722b> uy2Var) {
                        super(2, uy2Var);
                        this.c = rgcVar;
                        this.d = wgcVar;
                    }

                    @Override // defpackage.wo0
                    @dza
                    public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                        C0722b c0722b = new C0722b(this.c, this.d, uy2Var);
                        c0722b.b = obj;
                        return c0722b;
                    }

                    @Override // defpackage.wm6
                    @k1b
                    public final Object invoke(@dza qgc qgcVar, @k1b uy2<? super u1h> uy2Var) {
                        return ((C0722b) create(qgcVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    @Override // defpackage.wo0
                    @k1b
                    public final Object invokeSuspend(@dza Object obj) {
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.a;
                        if (i == 0) {
                            opd.throwOnFailure(obj);
                            qgc qgcVar = (qgc) this.b;
                            rgc rgcVar = this.c;
                            wgc wgcVar = this.d;
                            this.a = 1;
                            if (qgcVar.interceptStartInputMethod(rgcVar, wgcVar, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ur1 ur1Var, rgc rgcVar, wgc wgcVar, uy2<? super c> uy2Var) {
                    super(2, uy2Var);
                    this.b = ur1Var;
                    this.c = rgcVar;
                    this.d = wgcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new c(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza u1h u1hVar, @k1b uy2<?> uy2Var) {
                    return ((c) create(u1hVar, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new C0721a(this.b));
                        C0722b c0722b = new C0722b(this.c, this.d, null);
                        this.a = 1;
                        if (mv5.collectLatest(iu5VarSnapshotFlow, c0722b, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("Interceptors flow should never terminate.");
                }
            }

            public a(wgc wgcVar, AtomicReference<ome.a<Object>> atomicReference, ur1 ur1Var) {
                this.b = wgcVar;
                this.c = atomicReference;
                this.d = ur1Var;
                this.a = wgcVar;
            }

            @Override // defpackage.r13
            @dza
            public y03 getCoroutineContext() {
                return this.a.getCoroutineContext();
            }

            @Override // defpackage.vgc
            @dza
            public View getView() {
                return this.a.getView();
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.vgc
            @k1b
            public Object startInputMethod(@dza rgc rgcVar, @dza uy2<?> uy2Var) {
                C0719a c0719a;
                if (uy2Var instanceof C0719a) {
                    c0719a = (C0719a) uy2Var;
                    int i = c0719a.c;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0719a.c = i - Integer.MIN_VALUE;
                    } else {
                        c0719a = new C0719a(uy2Var);
                    }
                } else {
                    c0719a = new C0719a(uy2Var);
                }
                Object obj = c0719a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0719a.c;
                if (i2 == 0) {
                    opd.throwOnFailure(obj);
                    AtomicReference<ome.a<Object>> atomicReference = this.c;
                    C0720b c0720b = C0720b.a;
                    c cVar = new c(this.d, rgcVar, this.b, null);
                    c0719a.c = 1;
                    if (ome.m3782withSessionCancellingPreviousimpl(atomicReference, c0720b, cVar, c0719a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                throw new bg8();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, ur1 ur1Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = ur1Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza wgc wgcVar, @k1b uy2<?> uy2Var) {
            return ((b) create(wgcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a((wgc) this.b, ome.m3775constructorimpl(), this.d);
                wm6<wgc, uy2<?>, Object> wm6Var = this.c;
                this.a = 1;
                if (wm6Var.invoke(aVar, this) == coroutine_suspended) {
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

    public ur1(@dza qgc qgcVar, @k1b ur1 ur1Var) {
        this.a = ur1Var;
        this.b = o7f.mutableStateOf$default(qgcVar, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final qgc getInterceptor() {
        return (qgc) this.b.getValue();
    }

    private final void setInterceptor(qgc qgcVar) {
        this.b.setValue(qgcVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object textInputSession(@dza gtb gtbVar, @dza wm6<? super wgc, ? super uy2<?>, ? extends Object> wm6Var, @dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            ur1 ur1Var = this.a;
            b bVar = new b(wm6Var, this, null);
            aVar.c = 1;
            if (tgc.interceptedTextInputSession(gtbVar, ur1Var, bVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    public final void updateInterceptor(@dza qgc qgcVar) {
        setInterceptor(qgcVar);
    }
}
