package defpackage;

import androidx.lifecycle.j;
import androidx.lifecycle.v;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,181:1\n74#2:182\n74#2:183\n1116#3,6:184\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/lifecycle/compose/FlowExtKt\n*L\n58#1:182\n131#1:183\n171#1:184,6\n*E\n"})
public final class lv5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {ftg.N}, m = "invokeSuspend", n = {}, s = {})
    public static final class a<T> extends yrf implements wm6<vvc<T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ j c;
        public final /* synthetic */ j.b d;
        public final /* synthetic */ y03 e;
        public final /* synthetic */ iu5<T> f;

        /* JADX INFO: renamed from: lv5$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", f = "FlowExt.kt", i = {}, l = {uq9.D1, HideBottomViewOnScrollBehavior.p}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0512a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ y03 b;
            public final /* synthetic */ iu5<T> c;
            public final /* synthetic */ vvc<T> d;

            /* JADX INFO: renamed from: lv5$a$a$a, reason: collision with other inner class name */
            public static final class C0513a<T> implements dv5 {
                public final /* synthetic */ vvc<T> a;

                public C0513a(vvc<T> vvcVar) {
                    this.a = vvcVar;
                }

                @Override // defpackage.dv5
                @k1b
                public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                    this.a.setValue(t);
                    return u1h.a;
                }
            }

            /* JADX INFO: renamed from: lv5$a$a$b */
            @si3(c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", f = "FlowExt.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ iu5<T> b;
                public final /* synthetic */ vvc<T> c;

                /* JADX INFO: renamed from: lv5$a$a$b$a, reason: collision with other inner class name */
                public static final class C0514a<T> implements dv5 {
                    public final /* synthetic */ vvc<T> a;

                    public C0514a(vvc<T> vvcVar) {
                        this.a = vvcVar;
                    }

                    @Override // defpackage.dv5
                    @k1b
                    public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                        this.a.setValue(t);
                        return u1h.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(iu5<? extends T> iu5Var, vvc<T> vvcVar, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.b = iu5Var;
                    this.c = vvcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new b(this.b, this.c, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        iu5<T> iu5Var = this.b;
                        C0514a c0514a = new C0514a(this.c);
                        this.a = 1;
                        if (iu5Var.collect(c0514a, this) == coroutine_suspended) {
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
            public C0512a(y03 y03Var, iu5<? extends T> iu5Var, vvc<T> vvcVar, uy2<? super C0512a> uy2Var) {
                super(2, uy2Var);
                this.b = y03Var;
                this.c = iu5Var;
                this.d = vvcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0512a(this.b, this.c, this.d, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0512a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (t08.areEqual(this.b, tr4.a)) {
                        iu5<T> iu5Var = this.c;
                        C0513a c0513a = new C0513a(this.d);
                        this.a = 1;
                        if (iu5Var.collect(c0513a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        y03 y03Var = this.b;
                        b bVar = new b(this.c, this.d, null);
                        this.a = 2;
                        if (mf1.withContext(y03Var, bVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(j jVar, j.b bVar, y03 y03Var, iu5<? extends T> iu5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = jVar;
            this.d = bVar;
            this.e = y03Var;
            this.f = iu5Var;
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
        public final Object invoke(@dza vvc<T> vvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(vvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                vvc vvcVar = (vvc) this.b;
                j jVar = this.c;
                j.b bVar = this.d;
                C0512a c0512a = new C0512a(this.e, this.f, vvcVar, null);
                this.a = 1;
                if (v.repeatOnLifecycle(jVar, bVar, c0512a, this) == coroutine_suspended) {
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

    @dza
    @rk2
    public static final <T> bff<T> collectAsStateWithLifecycle(@dza eff<? extends T> effVar, @k1b js8 js8Var, @k1b j.b bVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(743249048);
        if ((i2 & 1) != 0) {
            js8Var = (js8) jm2Var.consume(g09.getLocalLifecycleOwner());
        }
        if ((i2 & 2) != 0) {
            bVar = j.b.STARTED;
        }
        j.b bVar2 = bVar;
        if ((i2 & 4) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(743249048, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:60)");
        }
        int i3 = i << 3;
        bff<T> bffVarCollectAsStateWithLifecycle = collectAsStateWithLifecycle(effVar, effVar.getValue(), js8Var.getLifecycle(), bVar2, y03Var2, jm2Var, (i & 14) | (i3 & 7168) | (i3 & 57344), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return bffVarCollectAsStateWithLifecycle;
    }

    @dza
    @rk2
    public static final <T> bff<T> collectAsStateWithLifecycle(@dza eff<? extends T> effVar, @dza j jVar, @k1b j.b bVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(-1858162195);
        if ((i2 & 2) != 0) {
            bVar = j.b.STARTED;
        }
        j.b bVar2 = bVar;
        if ((i2 & 4) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1858162195, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:95)");
        }
        int i3 = i << 3;
        bff<T> bffVarCollectAsStateWithLifecycle = collectAsStateWithLifecycle(effVar, effVar.getValue(), jVar, bVar2, y03Var2, jm2Var, (i & 14) | (i3 & androidx.mediarouter.media.j.b) | (i3 & 7168) | (i3 & 57344), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return bffVarCollectAsStateWithLifecycle;
    }

    @dza
    @rk2
    public static final <T> bff<T> collectAsStateWithLifecycle(@dza iu5<? extends T> iu5Var, T t, @k1b js8 js8Var, @k1b j.b bVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(-1485997211);
        js8 js8Var2 = (i2 & 2) != 0 ? (js8) jm2Var.consume(g09.getLocalLifecycleOwner()) : js8Var;
        j.b bVar2 = (i2 & 4) != 0 ? j.b.STARTED : bVar;
        y03 y03Var2 = (i2 & 8) != 0 ? tr4.a : y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1485997211, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:133)");
        }
        bff<T> bffVarCollectAsStateWithLifecycle = collectAsStateWithLifecycle(iu5Var, t, js8Var2.getLifecycle(), bVar2, y03Var2, jm2Var, (i & 14) | (((i >> 3) & 8) << 3) | (i & 112) | (i & 7168) | (i & 57344), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return bffVarCollectAsStateWithLifecycle;
    }

    @dza
    @rk2
    public static final <T> bff<T> collectAsStateWithLifecycle(@dza iu5<? extends T> iu5Var, T t, @dza j jVar, @k1b j.b bVar, @k1b y03 y03Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(1977777920);
        if ((i2 & 4) != 0) {
            bVar = j.b.STARTED;
        }
        j.b bVar2 = bVar;
        if ((i2 & 8) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1977777920, i, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:169)");
        }
        Object[] objArr = {iu5Var, jVar, bVar2, y03Var2};
        jm2Var.startReplaceableGroup(710004817);
        boolean zChangedInstance = jm2Var.changedInstance(jVar) | ((((i & 7168) ^ gu1.l) > 2048 && jm2Var.changed(bVar2)) || (i & gu1.l) == 2048) | jm2Var.changedInstance(y03Var2) | jm2Var.changedInstance(iu5Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(jVar, bVar2, y03Var2, iu5Var, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jm2Var.endReplaceableGroup();
        bff<T> bffVarProduceState = j7f.produceState((Object) t, objArr, (wm6) objRememberedValue, jm2Var, (i >> 3) & 14);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return bffVarProduceState;
    }
}
