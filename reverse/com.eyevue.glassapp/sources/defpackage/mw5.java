package defpackage;

import androidx.lifecycle.q;
import java.time.Duration;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "FlowLiveDataConversions")
public final class mw5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", i = {0, 1}, l = {BuiltinOperator.GATHER_ND, 112, 114}, m = "invokeSuspend", n = {"observer", "observer"}, s = {"L$0", "L$0"})
    public static final class a<T> extends yrf implements wm6<yvc<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ q<T> c;

        /* JADX INFO: renamed from: mw5$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0545a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ q<T> b;
            public final /* synthetic */ xgb<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0545a(q<T> qVar, xgb<T> xgbVar, uy2<? super C0545a> uy2Var) {
                super(2, uy2Var);
                this.b = qVar;
                this.c = xgbVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0545a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0545a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.b.observeForever((xgb<? super T>) this.c);
                return u1h.a;
            }
        }

        @si3(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ q<T> b;
            public final /* synthetic */ xgb<T> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(q<T> qVar, xgb<T> xgbVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = qVar;
                this.c = xgbVar;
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

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.b.removeObserver((xgb<? super T>) this.c);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(q<T> qVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = qVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yvc<? super T> yvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [xgb] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            xgb xgbVar;
            xgb xgbVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            ?? r1 = this.a;
            try {
                if (r1 != 0) {
                    if (r1 == 1) {
                        xgb xgbVar3 = (xgb) this.b;
                        opd.throwOnFailure(obj);
                        xgbVar2 = xgbVar3;
                    } else {
                        if (r1 != 2) {
                            if (r1 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Throwable th = (Throwable) this.b;
                            opd.throwOnFailure(obj);
                            throw th;
                        }
                        xgb xgbVar4 = (xgb) this.b;
                        opd.throwOnFailure(obj);
                        r1 = xgbVar4;
                    }
                    throw new bg8();
                }
                opd.throwOnFailure(obj);
                final yvc yvcVar = (yvc) this.b;
                xgbVar = new xgb() { // from class: lw5
                    @Override // defpackage.xgb
                    public final void onChanged(Object obj2) {
                        yvcVar.mo1088trySendJP2dKIU(obj2);
                    }
                };
                wd9 immediate = g84.getMain().getImmediate();
                C0545a c0545a = new C0545a(this.c, xgbVar, null);
                this.b = xgbVar;
                this.a = 1;
                if (mf1.withContext(immediate, c0545a, this) == coroutine_suspended) {
                    xgbVar2 = xgbVar;
                    return coroutine_suspended;
                }
                xgbVar2 = xgbVar;
                this.b = xgbVar2;
                this.a = 2;
                r1 = xgbVar2;
                if (qw3.awaitCancellation(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new bg8();
            } catch (Throwable th2) {
                y03 y03VarPlus = g84.getMain().getImmediate().plus(cya.b);
                b bVar = new b(this.c, r1, null);
                this.b = th2;
                this.a = 3;
                if (mf1.withContext(y03VarPlus, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    public static final class b<T> extends yrf implements wm6<ky8<T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T> c;

        public static final class a<T> implements dv5 {
            public final /* synthetic */ ky8<T> a;

            public a(ky8<T> ky8Var) {
                this.a = ky8Var;
            }

            @Override // defpackage.dv5
            @k1b
            public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                Object objEmit = this.a.emit(t, uy2Var);
                return objEmit == w08.getCOROUTINE_SUSPENDED() ? objEmit : u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(iu5<? extends T> iu5Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = iu5Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ky8<T> ky8Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(ky8Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ky8 ky8Var = (ky8) this.b;
                iu5<T> iu5Var = this.c;
                a aVar = new a(ky8Var);
                this.a = 1;
                if (iu5Var.collect(aVar, this) == coroutine_suspended) {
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
    public static final <T> iu5<T> asFlow(@dza q<T> qVar) {
        t08.checkNotNullParameter(qVar, "<this>");
        return mv5.conflate(mv5.callbackFlow(new a(qVar, null)));
    }

    @gb8
    @dza
    public static final <T> q<T> asLiveData(@dza iu5<? extends T> iu5Var) {
        t08.checkNotNullParameter(iu5Var, "<this>");
        return asLiveData$default(iu5Var, (y03) null, 0L, 3, (Object) null);
    }

    public static /* synthetic */ q asLiveData$default(iu5 iu5Var, y03 y03Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return asLiveData(iu5Var, y03Var, j);
    }

    @gb8
    @dza
    public static final <T> q<T> asLiveData(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        t08.checkNotNullParameter(iu5Var, "<this>");
        t08.checkNotNullParameter(y03Var, "context");
        return asLiveData$default(iu5Var, y03Var, 0L, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @gb8
    @dza
    public static final <T> q<T> asLiveData(@dza iu5<? extends T> iu5Var, @dza y03 y03Var, long j) {
        t08.checkNotNullParameter(iu5Var, "<this>");
        t08.checkNotNullParameter(y03Var, "context");
        vo2.a aVar = (q<T>) n13.liveData(y03Var, j, new b(iu5Var, null));
        if (iu5Var instanceof eff) {
            if (w40.getInstance().isMainThread()) {
                aVar.setValue(((eff) iu5Var).getValue());
            } else {
                aVar.postValue(((eff) iu5Var).getValue());
            }
        }
        return aVar;
    }

    public static /* synthetic */ q asLiveData$default(iu5 iu5Var, Duration duration, y03 y03Var, int i, Object obj) {
        if ((i & 2) != 0) {
            y03Var = tr4.a;
        }
        return asLiveData(iu5Var, duration, y03Var);
    }

    @smd(26)
    @dza
    public static final <T> q<T> asLiveData(@dza iu5<? extends T> iu5Var, @dza Duration duration, @dza y03 y03Var) {
        t08.checkNotNullParameter(iu5Var, "<this>");
        t08.checkNotNullParameter(duration, p02.g.b);
        t08.checkNotNullParameter(y03Var, "context");
        return asLiveData(iu5Var, y03Var, k00.a.toMillis(duration));
    }
}
