package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,168:1\n123#2,15:169\n123#2,15:184\n123#2,15:199\n123#2,15:214\n123#2,15:229\n*S KotlinDebug\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n68#1:169,15\n88#1:184,15\n102#1:199,15\n120#1:214,15\n133#1:229,15\n*E\n"})
public final /* synthetic */ class fw5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n89#2,2:131\n*E\n"})
    public static final class a<T> implements dv5<T> {
        public final /* synthetic */ gdd.h a;

        public a(gdd.h hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.a = t;
            throw new defpackage.l(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n103#2,6:131\n*E\n"})
    public static final class b<T> implements dv5<T> {
        public final /* synthetic */ wm6 a;
        public final /* synthetic */ gdd.h b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {131}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public int c;
            public Object e;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.c |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        public b(wm6 wm6Var, gdd.h hVar) {
            this.a = wm6Var;
            this.b = hVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            b<T> bVar;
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
            Object objInvoke = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                wm6 wm6Var = this.a;
                aVar.a = this;
                aVar.e = t;
                aVar.c = 1;
                wp7.mark(6);
                objInvoke = wm6Var.invoke(t, aVar);
                wp7.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) aVar.e;
                bVar = (b) aVar.a;
                opd.throwOnFailure(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return u1h.a;
            }
            bVar.b.a = t;
            throw new defpackage.l(bVar);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {179}, m = "first", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class c<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return mv5.first(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0, 0}, l = {179}, m = "first", n = {"predicate", "result", "collector$iv"}, s = {"L$0", "L$1", "L$2"})
    public static final class d<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return mv5.first(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n121#2,2:131\n*E\n"})
    public static final class e<T> implements dv5<T> {
        public final /* synthetic */ gdd.h a;

        public e(gdd.h hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.a = t;
            throw new defpackage.l(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n134#2,6:131\n*E\n"})
    public static final class f<T> implements dv5<T> {
        public final /* synthetic */ wm6 a;
        public final /* synthetic */ gdd.h b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", f = "Reduce.kt", i = {0, 0}, l = {131}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public int c;
            public Object e;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.c |= Integer.MIN_VALUE;
                return f.this.emit(null, this);
            }
        }

        public f(wm6 wm6Var, gdd.h hVar) {
            this.a = wm6Var;
            this.b = hVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            f<T> fVar;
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
            Object objInvoke = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                wm6 wm6Var = this.a;
                aVar.a = this;
                aVar.e = t;
                aVar.c = 1;
                wp7.mark(6);
                objInvoke = wm6Var.invoke(t, aVar);
                wp7.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) aVar.e;
                fVar = (f) aVar.a;
                opd.throwOnFailure(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return u1h.a;
            }
            fVar.b.a = t;
            throw new defpackage.l(fVar);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {179}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class g<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public g(uy2<? super g> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return mv5.firstOrNull(null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {179}, m = "firstOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class h<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public h(uy2<? super h> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return mv5.firstOrNull(null, null, this);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {40}, m = "fold", n = {"accumulator"}, s = {"L$0"})
    public static final class i<T, R> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public i(uy2<? super i> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return fw5.fold(null, null, null, this);
        }
    }

    public static final class j<T> implements dv5 {
        public final /* synthetic */ gdd.h<R> a;
        public final /* synthetic */ an6<R, T, uy2<? super R>, Object> b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", f = "Reduce.kt", i = {}, l = {41}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ j<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(j<? super T> jVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = jVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(gdd.h<R> hVar, an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
            this.a = hVar;
            this.b = an6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            gdd.h hVar;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.d = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object obj = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.d;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                gdd.h hVar2 = this.a;
                an6<R, T, uy2<? super R>, Object> an6Var = this.b;
                T t2 = hVar2.a;
                aVar.a = hVar2;
                aVar.d = 1;
                Object objInvoke = an6Var.invoke((R) t2, t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = (T) objInvoke;
                hVar = hVar2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (gdd.h) aVar.a;
                opd.throwOnFailure(obj);
            }
            hVar.a = (T) obj;
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new a(this, uy2Var);
            wp7.mark(5);
            gdd.h<R> hVar = this.a;
            hVar.a = (T) this.b.invoke((R) hVar.a, t, (uy2<? super R>) uy2Var);
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {151}, m = "last", n = {"result"}, s = {"L$0"})
    public static final class k<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public k(uy2<? super k> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.last(null, this);
        }
    }

    public static final class l<T> implements dv5 {
        public final /* synthetic */ gdd.h<Object> a;

        public l(gdd.h<Object> hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.a = t;
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {uq9.t1}, m = "lastOrNull", n = {"result"}, s = {"L$0"})
    public static final class m<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public m(uy2<? super m> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.lastOrNull(null, this);
        }
    }

    public static final class n<T> implements dv5 {
        public final /* synthetic */ gdd.h<T> a;

        public n(gdd.h<T> hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            this.a.a = t;
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {18}, m = "reduce", n = {"accumulator"}, s = {"L$0"})
    public static final class o<S, T extends S> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public o(uy2<? super o> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.reduce(null, null, this);
        }
    }

    public static final class p<T> implements dv5 {
        public final /* synthetic */ gdd.h<Object> a;
        public final /* synthetic */ an6<S, T, uy2<? super S>, Object> b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$2", f = "Reduce.kt", i = {}, l = {21}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ p<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(p<? super T> pVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = pVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public p(gdd.h<Object> hVar, an6<? super S, ? super T, ? super uy2<? super S>, ? extends Object> an6Var) {
            this.a = hVar;
            this.b = an6Var;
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
            gdd.h<Object> hVar;
            gdd.h<Object> hVar2;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.d = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object obj = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.d;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                hVar = this.a;
                Object obj2 = hVar.a;
                if (obj2 != d1b.a) {
                    an6<S, T, uy2<? super S>, Object> an6Var = this.b;
                    aVar.a = hVar;
                    aVar.d = 1;
                    Object objInvoke = an6Var.invoke((S) obj2, t, aVar);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objInvoke;
                    hVar2 = hVar;
                }
                hVar.a = t;
                return u1h.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar2 = (gdd.h) aVar.a;
            opd.throwOnFailure(obj);
            Object obj3 = obj;
            hVar = hVar2;
            t = (T) obj3;
            hVar.a = t;
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0}, l = {53}, m = "single", n = {"result"}, s = {"L$0"})
    public static final class q<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public q(uy2<? super q> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.single(null, this);
        }
    }

    @p9f({"SMAP\nReduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt$single$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    public static final class r<T> implements dv5 {
        public final /* synthetic */ gdd.h<Object> a;

        public r(gdd.h<Object> hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            gdd.h<Object> hVar = this.a;
            if (hVar.a != d1b.a) {
                throw new IllegalArgumentException("Flow has more than one element");
            }
            hVar.a = t;
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Reduce.kt\nkotlinx/coroutines/flow/FlowKt__ReduceKt\n*L\n1#1,130:1\n70#2,8:131\n*E\n"})
    public static final class s<T> implements dv5<T> {
        public final /* synthetic */ gdd.h a;

        public s(gdd.h hVar) {
            this.a = hVar;
        }

        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            gdd.h hVar = this.a;
            T t2 = hVar.a;
            T t3 = (T) d1b.a;
            if (t2 == t3) {
                hVar.a = t;
                return u1h.a;
            }
            hVar.a = t3;
            throw new defpackage.l(this);
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", i = {0, 0}, l = {179}, m = "singleOrNull", n = {"result", "collector$iv"}, s = {"L$0", "L$1"})
    public static final class t<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public t(uy2<? super t> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return mv5.singleOrNull(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object first(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        c cVar;
        gdd.h hVar;
        defpackage.l e2;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i2 = cVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = cVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = (T) d1b.a;
            dv5<? super Object> aVar = new a<>(hVar2);
            try {
                cVar.a = hVar2;
                cVar.b = aVar;
                cVar.d = 1;
                if (iu5Var.collect(aVar, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar = hVar2;
            } catch (defpackage.l e3) {
                hVar = hVar2;
                e2 = e3;
                dv5Var = aVar;
                kv5.checkOwnership(e2, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (a) cVar.b;
            hVar = (gdd.h) cVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e4) {
                e2 = e4;
                kv5.checkOwnership(e2, dv5Var);
            }
        }
        T t2 = hVar.a;
        if (t2 != d1b.a) {
            return t2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object firstOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        g gVar;
        gdd.h hVar;
        defpackage.l e2;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof g) {
            gVar = (g) uy2Var;
            int i2 = gVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.d = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(uy2Var);
            }
        } else {
            gVar = new g(uy2Var);
        }
        Object obj = gVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = gVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            dv5<? super Object> eVar = new e<>(hVar2);
            try {
                gVar.a = hVar2;
                gVar.b = eVar;
                gVar.d = 1;
                if (iu5Var.collect(eVar, gVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar = hVar2;
            } catch (defpackage.l e3) {
                hVar = hVar2;
                e2 = e3;
                dv5Var = eVar;
                kv5.checkOwnership(e2, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (e) gVar.b;
            hVar = (gdd.h) gVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e4) {
                e2 = e4;
                kv5.checkOwnership(e2, dv5Var);
            }
        }
        return hVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public static final <T, R> Object fold(@dza iu5<? extends T> iu5Var, R r2, @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var, @dza uy2<? super R> uy2Var) {
        i iVar;
        gdd.h hVar;
        if (uy2Var instanceof i) {
            iVar = (i) uy2Var;
            int i2 = iVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.c = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(uy2Var);
            }
        } else {
            iVar = new i(uy2Var);
        }
        Object obj = iVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = iVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = r2;
            dv5<? super Object> jVar = new j<>(hVar2, an6Var);
            iVar.a = hVar2;
            iVar.c = 1;
            if (iu5Var.collect(jVar, iVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) iVar.a;
            opd.throwOnFailure(obj);
        }
        return hVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T, R> Object fold$$forInline(iu5<? extends T> iu5Var, R r2, an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var, uy2<? super R> uy2Var) {
        gdd.h hVar = new gdd.h();
        hVar.a = r2;
        j jVar = new j(hVar, an6Var);
        wp7.mark(0);
        iu5Var.collect(jVar, uy2Var);
        wp7.mark(1);
        return hVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object last(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        k kVar;
        gdd.h hVar;
        if (uy2Var instanceof k) {
            kVar = (k) uy2Var;
            int i2 = kVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.c = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(uy2Var);
            }
        } else {
            kVar = new k(uy2Var);
        }
        Object obj = kVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = kVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = (T) d1b.a;
            dv5<? super Object> lVar = new l<>(hVar2);
            kVar.a = hVar2;
            kVar.c = 1;
            if (iu5Var.collect(lVar, kVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) kVar.a;
            opd.throwOnFailure(obj);
        }
        T t2 = hVar.a;
        if (t2 != d1b.a) {
            return t2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object lastOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        m mVar;
        gdd.h hVar;
        if (uy2Var instanceof m) {
            mVar = (m) uy2Var;
            int i2 = mVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.c = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(uy2Var);
            }
        } else {
            mVar = new m(uy2Var);
        }
        Object obj = mVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = mVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            dv5<? super Object> nVar = new n<>(hVar2);
            mVar.a = hVar2;
            mVar.c = 1;
            if (iu5Var.collect(nVar, mVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) mVar.a;
            opd.throwOnFailure(obj);
        }
        return hVar.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, usf] */
    @k1b
    public static final <S, T extends S> Object reduce(@dza iu5<? extends T> iu5Var, @dza an6<? super S, ? super T, ? super uy2<? super S>, ? extends Object> an6Var, @dza uy2<? super S> uy2Var) {
        o oVar;
        gdd.h hVar;
        if (uy2Var instanceof o) {
            oVar = (o) uy2Var;
            int i2 = oVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.c = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(uy2Var);
            }
        } else {
            oVar = new o(uy2Var);
        }
        Object obj = oVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = oVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = d1b.a;
            dv5<? super Object> pVar = new p<>(hVar2, an6Var);
            oVar.a = hVar2;
            oVar.c = 1;
            if (iu5Var.collect(pVar, oVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) oVar.a;
            opd.throwOnFailure(obj);
        }
        T t2 = hVar.a;
        if (t2 != d1b.a) {
            return t2;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object single(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        q qVar;
        gdd.h hVar;
        if (uy2Var instanceof q) {
            qVar = (q) uy2Var;
            int i2 = qVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qVar.c = i2 - Integer.MIN_VALUE;
            } else {
                qVar = new q(uy2Var);
            }
        } else {
            qVar = new q(uy2Var);
        }
        Object obj = qVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = qVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = (T) d1b.a;
            dv5<? super Object> rVar = new r<>(hVar2);
            qVar.a = hVar2;
            qVar.c = 1;
            if (iu5Var.collect(rVar, qVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            hVar = hVar2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) qVar.a;
            opd.throwOnFailure(obj);
        }
        T t2 = hVar.a;
        if (t2 != d1b.a) {
            return t2;
        }
        throw new NoSuchElementException("Flow is empty");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object singleOrNull(@dza iu5<? extends T> iu5Var, @dza uy2<? super T> uy2Var) {
        t tVar;
        gdd.h hVar;
        defpackage.l e2;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof t) {
            tVar = (t) uy2Var;
            int i2 = tVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tVar.d = i2 - Integer.MIN_VALUE;
            } else {
                tVar = new t(uy2Var);
            }
        } else {
            tVar = new t(uy2Var);
        }
        Object obj = tVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = tVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = (T) d1b.a;
            dv5<? super Object> sVar = new s<>(hVar2);
            try {
                tVar.a = hVar2;
                tVar.b = sVar;
                tVar.d = 1;
                if (iu5Var.collect(sVar, tVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar = hVar2;
            } catch (defpackage.l e3) {
                hVar = hVar2;
                e2 = e3;
                dv5Var = sVar;
                kv5.checkOwnership(e2, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (s) tVar.b;
            hVar = (gdd.h) tVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e4) {
                e2 = e4;
                kv5.checkOwnership(e2, dv5Var);
            }
        }
        T t2 = hVar.a;
        if (t2 == d1b.a) {
            return null;
        }
        return t2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object first(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        d dVar;
        wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var2;
        gdd.h hVar;
        defpackage.l e2;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i2 = dVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        Object obj = dVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = dVar.e;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            hVar2.a = (T) d1b.a;
            dv5<? super Object> bVar = new b<>(wm6Var, hVar2);
            try {
                dVar.a = wm6Var;
                dVar.b = hVar2;
                dVar.c = bVar;
                dVar.e = 1;
                if (iu5Var.collect(bVar, dVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                wm6Var2 = wm6Var;
                hVar = hVar2;
            } catch (defpackage.l e3) {
                wm6Var2 = wm6Var;
                hVar = hVar2;
                e2 = e3;
                dv5Var = bVar;
                kv5.checkOwnership(e2, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (b) dVar.c;
            hVar = (gdd.h) dVar.b;
            wm6Var2 = (wm6) dVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e4) {
                e2 = e4;
                kv5.checkOwnership(e2, dv5Var);
            }
        }
        T t2 = hVar.a;
        if (t2 != d1b.a) {
            return t2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + wm6Var2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object firstOrNull(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        h hVar;
        gdd.h hVar2;
        defpackage.l e2;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof h) {
            hVar = (h) uy2Var;
            int i2 = hVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.d = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(uy2Var);
            }
        } else {
            hVar = new h(uy2Var);
        }
        Object obj = hVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = hVar.d;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            gdd.h hVar3 = new gdd.h();
            dv5<? super Object> fVar = new f<>(wm6Var, hVar3);
            try {
                hVar.a = hVar3;
                hVar.b = fVar;
                hVar.d = 1;
                if (iu5Var.collect(fVar, hVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hVar2 = hVar3;
            } catch (defpackage.l e3) {
                hVar2 = hVar3;
                e2 = e3;
                dv5Var = fVar;
                kv5.checkOwnership(e2, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (f) hVar.b;
            hVar2 = (gdd.h) hVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e4) {
                e2 = e4;
                kv5.checkOwnership(e2, dv5Var);
            }
        }
        return hVar2.a;
    }
}
