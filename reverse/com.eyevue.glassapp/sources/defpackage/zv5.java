package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,218:1\n105#2:219\n105#2:220\n105#2:221\n105#2:222\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n46#1:219\n72#1:220\n142#1:221\n177#1:222\n*E\n"})
public final /* synthetic */ class zv5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", i = {0}, l = {rb2.p}, m = "invokeSafely$FlowKt__EmittersKt", n = {"cause"}, s = {"L$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return zv5.invokeSafely$FlowKt__EmittersKt(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n143#2,13:109\n156#2,6:123\n326#3:122\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n155#1:122\n*E\n"})
    public static final class b<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ an6 b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 1, 2}, l = {BuiltinOperator.RANK, 117, 124}, m = "collect", n = {"this", "$this$onCompletion_u24lambda_u242", "e", "sc"}, s = {"L$0", "L$1", "L$0", "L$0"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        public b(iu5 iu5Var, an6 an6Var) {
            this.a = iu5Var;
            this.b = an6Var;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0087  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ab A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) throws Throwable {
            a aVar;
            b<T> bVar;
            y9g y9gVar;
            an6 an6Var;
            y1e y1eVar;
            Throwable th;
            y1e y1eVar2;
            Object objInvoke;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.b = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(uy2Var);
                }
            } else {
                aVar = new a(uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.b;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                try {
                    iu5 iu5Var = this.a;
                    aVar.d = this;
                    aVar.e = dv5Var;
                    aVar.b = 1;
                    if (iu5Var.collect(dv5Var, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = this;
                    y1eVar = new y1e(dv5Var, aVar.getContext());
                    an6 an6Var2 = bVar.b;
                    aVar.d = y1eVar;
                    aVar.e = null;
                    aVar.b = 3;
                    wp7.mark(6);
                    objInvoke = an6Var2.invoke(y1eVar, null, aVar);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    y1eVar2 = y1eVar;
                    y1eVar2.releaseIntercepted();
                    return u1h.a;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    y9gVar = new y9g(th);
                    an6Var = bVar.b;
                    aVar.d = th;
                    aVar.e = null;
                    aVar.b = 2;
                    if (zv5.invokeSafely$FlowKt__EmittersKt(y9gVar, an6Var, th, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    Throwable th3 = (Throwable) aVar.d;
                    opd.throwOnFailure(obj);
                    throw th3;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y1eVar2 = (y1e) aVar.d;
                try {
                    opd.throwOnFailure(obj);
                    y1eVar2.releaseIntercepted();
                    return u1h.a;
                } catch (Throwable th4) {
                    th = th4;
                    y1eVar2.releaseIntercepted();
                    throw th;
                }
            }
            dv5Var = (dv5) aVar.e;
            bVar = (b) aVar.d;
            try {
                opd.throwOnFailure(obj);
                y1eVar = new y1e(dv5Var, aVar.getContext());
                try {
                    an6 an6Var3 = bVar.b;
                    aVar.d = y1eVar;
                    aVar.e = null;
                    aVar.b = 3;
                    wp7.mark(6);
                    objInvoke = an6Var3.invoke(y1eVar, null, aVar);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    y1eVar2 = y1eVar;
                    y1eVar2.releaseIntercepted();
                    return u1h.a;
                } catch (Throwable th5) {
                    th = th5;
                    y1eVar2 = y1eVar;
                    y1eVar2.releaseIntercepted();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                y9gVar = new y9g(th);
                an6Var = bVar.b;
                aVar.d = th;
                aVar.e = null;
                aVar.b = 2;
                if (zv5.invokeSafely$FlowKt__EmittersKt(y9gVar, an6Var, th, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n178#2,7:109\n185#2,7:117\n326#3:116\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n184#1:116\n*E\n"})
    public static final class c<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0, 1}, l = {BuiltinOperator.RANK, 118}, m = "collect", n = {"this", "$this$onEmpty_u24lambda_u243", "isEmpty", "collector"}, s = {"L$0", "L$1", "L$2", "L$0"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public Object f;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [dv5] */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference failed for: r7v0, types: [dv5, dv5<? super T>, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1, types: [y1e] */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v7, types: [y1e] */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            c<T> cVar;
            ?? r2;
            gdd.a aVar2;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.b = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(uy2Var);
                }
            } else {
                aVar = new a(uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.b;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        aVar2 = (gdd.a) aVar.f;
                        dv5 dv5Var2 = (dv5) aVar.e;
                        cVar = (c) aVar.d;
                        opd.throwOnFailure(obj);
                        r2 = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y1e y1eVar = (y1e) aVar.d;
                        opd.throwOnFailure(obj);
                        dv5Var = y1eVar;
                    }
                    ((y1e) dv5Var).releaseIntercepted();
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                gdd.a aVar3 = new gdd.a();
                aVar3.a = true;
                iu5 iu5Var = this.a;
                d dVar = new d(aVar3, dv5Var);
                aVar.d = this;
                aVar.e = dv5Var;
                aVar.f = aVar3;
                aVar.b = 1;
                if (iu5Var.collect(dVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cVar = this;
                r2 = dv5Var;
                aVar2 = aVar3;
                if (aVar2.a) {
                    y1e y1eVar2 = new y1e(r2, aVar.getContext());
                    wm6 wm6Var = cVar.b;
                    aVar.d = y1eVar2;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.b = 2;
                    wp7.mark(6);
                    Object objInvoke = wm6Var.invoke(y1eVar2, aVar);
                    wp7.mark(7);
                    dv5Var = y1eVar2;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ((y1e) dv5Var).releaseIntercepted();
                }
                return u1h.a;
            } catch (Throwable th) {
                dv5Var.releaseIntercepted();
                throw th;
            }
        }
    }

    public static final class d<T> implements dv5 {
        public final /* synthetic */ gdd.a a;
        public final /* synthetic */ dv5<T> b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$1$1", f = "Emitters.kt", i = {}, l = {181}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ d<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(d<? super T> dVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.b = dVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(gdd.a aVar, dv5<? super T> dv5Var) {
            this.a = aVar;
            this.b = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.c = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                this.a.a = false;
                dv5<T> dv5Var = this.b;
                aVar.c = 1;
                if (dv5Var.emit(t, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,108:1\n73#2:109\n74#2,7:111\n326#3:110\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n73#1:110\n*E\n"})
    public static final class e<T> implements iu5<T> {
        public final /* synthetic */ wm6 a;
        public final /* synthetic */ iu5 b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0}, l = {112, 116}, m = "collect", n = {"this", "$this$onStart_u24lambda_u241", "safeCollector"}, s = {"L$0", "L$1", "L$2"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public Object f;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return e.this.collect(null, this);
            }
        }

        public e(wm6 wm6Var, iu5 iu5Var) {
            this.a = wm6Var;
            this.b = iu5Var;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0082 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) throws Throwable {
            a aVar;
            Throwable th;
            y1e y1eVar;
            e<T> eVar;
            dv5<? super T> dv5Var2;
            iu5 iu5Var;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.b = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(uy2Var);
                }
            } else {
                aVar = new a(uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.b;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                y1e y1eVar2 = new y1e(dv5Var, aVar.getContext());
                try {
                    wm6 wm6Var = this.a;
                    aVar.d = this;
                    aVar.e = dv5Var;
                    aVar.f = y1eVar2;
                    aVar.b = 1;
                    wp7.mark(6);
                    Object objInvoke = wm6Var.invoke(y1eVar2, aVar);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    eVar = this;
                    dv5Var2 = dv5Var;
                    y1eVar = y1eVar2;
                    y1eVar.releaseIntercepted();
                    iu5Var = eVar.b;
                    aVar.d = null;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.b = 2;
                    if (iu5Var.collect(dv5Var2, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    y1eVar = y1eVar2;
                    y1eVar.releaseIntercepted();
                    throw th;
                }
            } else if (i2 == 1) {
                y1eVar = (y1e) aVar.f;
                dv5Var2 = (dv5) aVar.e;
                eVar = (e) aVar.d;
                try {
                    opd.throwOnFailure(obj);
                    y1eVar.releaseIntercepted();
                    iu5Var = eVar.b;
                    aVar.d = null;
                    aVar.e = null;
                    aVar.f = null;
                    aVar.b = 2;
                    if (iu5Var.collect(dv5Var2, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    y1eVar.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1", f = "Emitters.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    public static final class f<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T> c;
        public final /* synthetic */ an6<dv5<? super R>, T, uy2<? super u1h>, Object> d;

        public static final class a<T> implements dv5 {
            public final /* synthetic */ an6<dv5<? super R>, T, uy2<? super u1h>, Object> a;
            public final /* synthetic */ dv5<R> b;

            /* JADX INFO: renamed from: zv5$f$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$1", f = "Emitters.kt", i = {}, l = {38}, m = "emit", n = {}, s = {})
            public static final class C0825a extends xy2 {
                public /* synthetic */ Object a;
                public final /* synthetic */ a<T> b;
                public int c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0825a(a<? super T> aVar, uy2<? super C0825a> uy2Var) {
                    super(uy2Var);
                    this.b = aVar;
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.c |= Integer.MIN_VALUE;
                    return this.b.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, dv5<? super R> dv5Var) {
                this.a = an6Var;
                this.b = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                C0825a c0825a;
                if (uy2Var instanceof C0825a) {
                    c0825a = (C0825a) uy2Var;
                    int i = c0825a.c;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0825a.c = i - Integer.MIN_VALUE;
                    } else {
                        c0825a = new C0825a(this, uy2Var);
                    }
                } else {
                    c0825a = new C0825a(this, uy2Var);
                }
                Object obj = c0825a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0825a.c;
                if (i2 == 0) {
                    opd.throwOnFailure(obj);
                    an6<dv5<? super R>, T, uy2<? super u1h>, Object> an6Var = this.a;
                    dv5<R> dv5Var = this.b;
                    c0825a.c = 1;
                    if (an6Var.invoke((dv5<? super R>) dv5Var, t, c0825a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            public final Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
                wp7.mark(4);
                new C0825a(this, uy2Var);
                wp7.mark(5);
                this.a.invoke((dv5<? super R>) this.b, t, uy2Var);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(iu5<? extends T> iu5Var, an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = iu5Var;
            this.d = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            f fVar = new f(this.c, this.d, uy2Var);
            fVar.b = obj;
            return fVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((f) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to zv5$f<R> for r5v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L30
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                dv5 r6 = (defpackage.dv5) r6
                iu5<T> r1 = r5.c
                zv5$f$a r3 = new zv5$f$a
                an6<dv5<? super R>, T, uy2<? super u1h>, java.lang.Object> r4 = r5.d
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.collect(r3, r5)
                if (r6 != r0) goto L30
                return r0
            L30:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: zv5.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to zv5$f<R> for r3v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        public final java.lang.Object invokeSuspend$$forInline(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r4 = r3.b
                dv5 r4 = (defpackage.dv5) r4
                iu5<T> r0 = r3.c
                zv5$f$a r1 = new zv5$f$a
                an6<dv5<? super R>, T, uy2<? super u1h>, java.lang.Object> r2 = r3.d
                r1.<init>(r2, r4)
                r4 = 0
                defpackage.wp7.mark(r4)
                r0.collect(r1, r3)
                r4 = 1
                defpackage.wp7.mark(r4)
                u1h r4 = defpackage.u1h.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: zv5.f.invokeSuspend$$forInline(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g<R> implements iu5<R> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ an6 b;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return g.this.collect(null, this);
            }
        }

        public g(iu5 iu5Var, an6 an6Var) {
            this.a = iu5Var;
            this.b = an6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCollect = this.a.collect(new h(this.b, dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            h hVar = new h(this.b, dv5Var);
            wp7.mark(0);
            iu5Var.collect(hVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    public static final class h<T> implements dv5 {
        public final /* synthetic */ an6<dv5<? super R>, T, uy2<? super u1h>, Object> a;
        public final /* synthetic */ dv5<R> b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$1$1", f = "Emitters.kt", i = {}, l = {49}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ h<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(h<? super T> hVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.b = hVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public h(an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, dv5<? super R> dv5Var) {
            this.a = an6Var;
            this.b = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.c = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object obj = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                an6<dv5<? super R>, T, uy2<? super u1h>, Object> an6Var = this.a;
                Object obj2 = this.b;
                aVar.c = 1;
                if (an6Var.invoke(obj2, t, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new a(this, uy2Var);
            wp7.mark(5);
            this.a.invoke(this.b, t, uy2Var);
            return u1h.a;
        }
    }

    public static final void ensureActive(@dza dv5<?> dv5Var) {
        if (dv5Var instanceof y9g) {
            throw ((y9g) dv5Var).a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object invokeSafely$FlowKt__EmittersKt(dv5<? super T> dv5Var, an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var, Throwable th, uy2<? super u1h> uy2Var) throws IllegalAccessException, InvocationTargetException {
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
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                aVar.a = th;
                aVar.c = 1;
                if (an6Var.invoke(dv5Var, th, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.a;
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                rz4.addSuppressed(th2, th);
            }
            throw th2;
        }
    }

    @dza
    public static final <T> iu5<T> onCompletion(@dza iu5<? extends T> iu5Var, @dza an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return new b(iu5Var, an6Var);
    }

    @dza
    public static final <T> iu5<T> onEmpty(@dza iu5<? extends T> iu5Var, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new c(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> onStart(@dza iu5<? extends T> iu5Var, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new e(wm6Var, iu5Var);
    }

    @dza
    public static final <T, R> iu5<R> transform(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return mv5.flow(new f(iu5Var, an6Var, null));
    }

    @dza
    @o1d
    public static final <T, R> iu5<R> unsafeTransform(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return new g(iu5Var, an6Var);
    }
}
