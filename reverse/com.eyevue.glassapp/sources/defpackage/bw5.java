package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,138:1\n1#2:139\n105#3:140\n105#3:141\n105#3:142\n105#3:143\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n18#1:140\n29#1:141\n48#1:142\n80#1:143\n*E\n"})
public final /* synthetic */ class bw5 {

    @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {133}, m = "collectWhile", n = {"collector"}, s = {"L$0"})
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
            return bw5.collectWhile(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements dv5<T> {
        public final /* synthetic */ wm6<T, uy2<? super Boolean>, Object> a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", f = "Limit.kt", i = {0}, l = {127}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public int d;

            public a(uy2<? super a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
            this.a = wm6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            b<T> bVar;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.d;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.d = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(uy2Var);
                }
            } else {
                aVar = new a(uy2Var);
            }
            Object objInvoke = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.d;
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                wm6<T, uy2<? super Boolean>, Object> wm6Var = this.a;
                aVar.a = this;
                aVar.d = 1;
                objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (b) aVar.a;
                opd.throwOnFailure(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                return u1h.a;
            }
            throw new defpackage.l(bVar);
        }

        public Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            if (((Boolean) this.a.invoke(t, uy2Var)).booleanValue()) {
                return u1h.a;
            }
            throw new defpackage.l(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n19#2,5:109\n*E\n"})
    public static final class c<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ int b;

        public c(iu5 iu5Var, int i) {
            this.a = iu5Var;
            this.b = i;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCollect = this.a.collect(new d(new gdd.f(), this.b, dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    public static final class d<T> implements dv5 {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ int b;
        public final /* synthetic */ dv5<T> c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", i = {}, l = {21}, m = "emit", n = {}, s = {})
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
        public d(gdd.f fVar, int i, dv5<? super T> dv5Var) {
            this.a = fVar;
            this.b = i;
            this.c = dv5Var;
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
                gdd.f fVar = this.a;
                int i3 = fVar.a;
                if (i3 < this.b) {
                    fVar.a = i3 + 1;
                    return u1h.a;
                }
                dv5<T> dv5Var = this.c;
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
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n30#2,10:109\n*E\n"})
    public static final class e<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        public e(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCollect = this.a.collect(new f(new gdd.a(), dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    public static final class f<T> implements dv5 {
        public final /* synthetic */ gdd.a a;
        public final /* synthetic */ dv5<T> b;
        public final /* synthetic */ wm6<T, uy2<? super Boolean>, Object> c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", i = {1, 1}, l = {33, 34, 36}, m = "emit", n = {"this", "value"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public Object a;
            public Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ f<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(f<? super T> fVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.d = fVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return this.d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(gdd.a aVar, dv5<? super T> dv5Var, wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
            this.a = aVar;
            this.b = dv5Var;
            this.c = wm6Var;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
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
            f<T> fVar;
            dv5<T> dv5Var;
            if (uy2Var instanceof a) {
                aVar = (a) uy2Var;
                int i = aVar.e;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.e = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, uy2Var);
                }
            } else {
                aVar = new a(this, uy2Var);
            }
            Object objInvoke = aVar.c;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.e;
            if (i2 == 0) {
                opd.throwOnFailure(objInvoke);
                if (this.a.a) {
                    dv5<T> dv5Var2 = this.b;
                    aVar.e = 1;
                    if (dv5Var2.emit(t, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return u1h.a;
                }
                wm6<T, uy2<? super Boolean>, Object> wm6Var = this.c;
                aVar.a = this;
                aVar.b = t;
                aVar.e = 2;
                objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fVar = this;
                if (!((Boolean) objInvoke).booleanValue()) {
                    return u1h.a;
                }
                fVar.a.a = true;
                dv5Var = fVar.b;
                aVar.a = null;
                aVar.b = null;
                aVar.e = 3;
                if (dv5Var.emit(t, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 == 1) {
                    opd.throwOnFailure(objInvoke);
                    return u1h.a;
                }
                if (i2 == 2) {
                    t = (T) aVar.b;
                    fVar = (f) aVar.a;
                    opd.throwOnFailure(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return u1h.a;
                    }
                    fVar.a.a = true;
                    dv5Var = fVar.b;
                    aVar.a = null;
                    aVar.b = null;
                    aVar.e = 3;
                    if (dv5Var.emit(t, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objInvoke);
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt", f = "Limit.kt", i = {0}, l = {70}, m = "emitAbort$FlowKt__LimitKt", n = {"ownershipMarker"}, s = {"L$0"})
    public static final class g<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public g(uy2<? super g> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return bw5.emitAbort$FlowKt__LimitKt(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n49#2,4:109\n63#2,4:113\n*E\n"})
    public static final class h<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ int b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {112}, m = "collect", n = {"ownershipMarker"}, s = {"L$0"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return h.this.collect(null, this);
            }
        }

        public h(iu5 iu5Var, int i) {
            this.a = iu5Var;
            this.b = i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            defpackage.l e;
            Object obj;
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
            Object obj2 = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.b;
            if (i2 == 0) {
                opd.throwOnFailure(obj2);
                Object obj3 = new Object();
                gdd.f fVar = new gdd.f();
                try {
                    iu5 iu5Var = this.a;
                    i iVar = new i(fVar, this.b, dv5Var, obj3);
                    aVar.d = obj3;
                    aVar.b = 1;
                    if (iu5Var.collect(iVar, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (defpackage.l e2) {
                    e = e2;
                    obj = obj3;
                    kv5.checkOwnership(e, obj);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.d;
                try {
                    opd.throwOnFailure(obj2);
                } catch (defpackage.l e3) {
                    e = e3;
                    kv5.checkOwnership(e, obj);
                }
            }
            return u1h.a;
        }
    }

    public static final class i<T> implements dv5 {
        public final /* synthetic */ gdd.f a;
        public final /* synthetic */ int b;
        public final /* synthetic */ dv5<T> c;
        public final /* synthetic */ Object d;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", i = {}, l = {58, 60}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ i<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(i<? super T> iVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.b = iVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public i(gdd.f fVar, int i, dv5<? super T> dv5Var, Object obj) {
            this.a = fVar;
            this.b = i;
            this.c = dv5Var;
            this.d = obj;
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
            if (i2 != 0) {
                if (i2 == 1) {
                    opd.throwOnFailure(obj);
                    return u1h.a;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            gdd.f fVar = this.a;
            int i3 = fVar.a + 1;
            fVar.a = i3;
            if (i3 < this.b) {
                dv5<T> dv5Var = this.c;
                aVar.c = 1;
                if (dv5Var.emit(t, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
            dv5<T> dv5Var2 = this.c;
            Object obj2 = this.d;
            aVar.c = 2;
            if (bw5.emitAbort$FlowKt__LimitKt(dv5Var2, t, obj2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,108:1\n82#2:109\n123#2,15:110\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n82#1:110,15\n*E\n"})
    public static final class j<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", i = {0}, l = {120}, m = "collect", n = {"collector$iv"}, s = {"L$0"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return j.this.collect(null, this);
            }
        }

        public j(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            k kVar;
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
                iu5 iu5Var = this.a;
                k kVar2 = new k(this.b, dv5Var);
                try {
                    aVar.d = kVar2;
                    aVar.b = 1;
                    if (iu5Var.collect(kVar2, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (defpackage.l e) {
                    e = e;
                    kVar = kVar2;
                    kv5.checkOwnership(e, kVar);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kVar = (k) aVar.d;
                try {
                    opd.throwOnFailure(obj);
                } catch (defpackage.l e2) {
                    e = e2;
                    kv5.checkOwnership(e, kVar);
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,130:1\n83#2,6:131\n*E\n"})
    public static final class k<T> implements dv5<T> {
        public final /* synthetic */ wm6 a;
        public final /* synthetic */ dv5 b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", i = {0, 0, 1}, l = {131, 132}, m = "emit", n = {"this", "value", "this"}, s = {"L$0", "L$1", "L$0"})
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
                return k.this.emit(null, this);
            }
        }

        public k(wm6 wm6Var, dv5 dv5Var) {
            this.a = wm6Var;
            this.b = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            Object obj;
            Object obj2;
            k<T> kVar;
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
            Object obj3 = aVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.c;
            boolean z = true;
            if (i2 != 0) {
                if (i2 == 1) {
                    Object obj4 = aVar.e;
                    k<T> kVar2 = (k) aVar.a;
                    opd.throwOnFailure(obj3);
                    obj2 = obj4;
                    kVar = kVar2;
                    obj = obj3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kVar = (k) aVar.a;
                    opd.throwOnFailure(obj3);
                }
                if (z) {
                    return u1h.a;
                }
                throw new defpackage.l(kVar);
            }
            opd.throwOnFailure(obj3);
            wm6 wm6Var = this.a;
            aVar.a = this;
            aVar.e = t;
            aVar.c = 1;
            wp7.mark(6);
            Object objInvoke = wm6Var.invoke(t, aVar);
            wp7.mark(7);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objInvoke;
            obj2 = t;
            kVar = this;
            if (((Boolean) obj).booleanValue()) {
                dv5 dv5Var = kVar.b;
                aVar.a = kVar;
                aVar.e = null;
                aVar.c = 2;
                if (dv5Var.emit(obj2, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                z = false;
            }
            if (z) {
                return u1h.a;
            }
            throw new defpackage.l(kVar);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,138:1\n123#2,15:139\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n116#1:139,15\n*E\n"})
    @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", f = "Limit.kt", i = {0}, l = {149}, m = "invokeSuspend", n = {"collector$iv"}, s = {"L$0"})
    public static final class l<R> extends yrf implements wm6<dv5<? super R>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ iu5<T> c;
        public final /* synthetic */ an6<dv5<? super R>, T, uy2<? super Boolean>, Object> d;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @p9f({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n1#1,130:1\n117#2:131\n*E\n"})
        public static final class a<T> implements dv5<T> {
            public final /* synthetic */ an6 a;
            public final /* synthetic */ dv5 b;

            /* JADX INFO: renamed from: bw5$l$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", i = {0}, l = {131}, m = "emit", n = {"this"}, s = {"L$0"})
            public static final class C0213a extends xy2 {
                public Object a;
                public /* synthetic */ Object b;
                public int c;

                public C0213a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.b = obj;
                    this.c |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(an6 an6Var, dv5 dv5Var) {
                this.a = an6Var;
                this.b = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public Object emit(T t, uy2<? super u1h> uy2Var) {
                C0213a c0213a;
                a<T> aVar;
                if (uy2Var instanceof C0213a) {
                    c0213a = (C0213a) uy2Var;
                    int i = c0213a.c;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0213a.c = i - Integer.MIN_VALUE;
                    } else {
                        c0213a = new C0213a(uy2Var);
                    }
                } else {
                    c0213a = new C0213a(uy2Var);
                }
                Object objInvoke = c0213a.b;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0213a.c;
                if (i2 == 0) {
                    opd.throwOnFailure(objInvoke);
                    an6 an6Var = this.a;
                    dv5 dv5Var = this.b;
                    c0213a.a = this;
                    c0213a.c = 1;
                    wp7.mark(6);
                    objInvoke = an6Var.invoke(dv5Var, t, c0213a);
                    wp7.mark(7);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aVar = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) c0213a.a;
                    opd.throwOnFailure(objInvoke);
                }
                if (((Boolean) objInvoke).booleanValue()) {
                    return u1h.a;
                }
                throw new defpackage.l(aVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(iu5<? extends T> iu5Var, an6<? super dv5<? super R>, ? super T, ? super uy2<? super Boolean>, ? extends Object> an6Var, uy2<? super l> uy2Var) {
            super(2, uy2Var);
            this.c = iu5Var;
            this.d = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            l lVar = new l(this.c, this.d, uy2Var);
            lVar.b = obj;
            return lVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            return ((l) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to bw5$l<R> for r5v1 'this'  uy2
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
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r0 = r5.b
                bw5$l$a r0 = (bw5.l.a) r0
                defpackage.opd.throwOnFailure(r6)     // Catch: defpackage.l -> L13
                goto L3d
            L13:
                r6 = move-exception
                goto L3a
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1d:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                dv5 r6 = (defpackage.dv5) r6
                iu5<T> r1 = r5.c
                an6<dv5<? super R>, T, uy2<? super java.lang.Boolean>, java.lang.Object> r3 = r5.d
                bw5$l$a r4 = new bw5$l$a
                r4.<init>(r3, r6)
                r5.b = r4     // Catch: defpackage.l -> L38
                r5.a = r2     // Catch: defpackage.l -> L38
                java.lang.Object r6 = r1.collect(r4, r5)     // Catch: defpackage.l -> L38
                if (r6 != r0) goto L3d
                return r0
            L38:
                r6 = move-exception
                r0 = r4
            L3a:
                defpackage.kv5.checkOwnership(r6, r0)
            L3d:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: bw5.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object collectWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        dv5<? super Object> dv5Var;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i2 = aVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = aVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj);
            dv5<? super Object> bVar = new b<>(wm6Var);
            try {
                aVar.a = bVar;
                aVar.c = 1;
                if (iu5Var.collect(bVar, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (defpackage.l e2) {
                e = e2;
                dv5Var = bVar;
                kv5.checkOwnership(e, dv5Var);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dv5Var = (b) aVar.a;
            try {
                opd.throwOnFailure(obj);
            } catch (defpackage.l e3) {
                e = e3;
                kv5.checkOwnership(e, dv5Var);
            }
        }
        return u1h.a;
    }

    private static final <T> Object collectWhile$$forInline(iu5<? extends T> iu5Var, wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super u1h> uy2Var) {
        b bVar = new b(wm6Var);
        try {
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
        } catch (defpackage.l e2) {
            kv5.checkOwnership(e2, bVar);
        }
        return u1h.a;
    }

    @dza
    public static final <T> iu5<T> drop(@dza iu5<? extends T> iu5Var, int i2) {
        if (i2 >= 0) {
            return new c(iu5Var, i2);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i2).toString());
    }

    @dza
    public static final <T> iu5<T> dropWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return new e(iu5Var, wm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object emitAbort$FlowKt__LimitKt(dv5<? super T> dv5Var, T t, Object obj, uy2<? super u1h> uy2Var) {
        g gVar;
        if (uy2Var instanceof g) {
            gVar = (g) uy2Var;
            int i2 = gVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.c = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(uy2Var);
            }
        } else {
            gVar = new g(uy2Var);
        }
        Object obj2 = gVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = gVar.c;
        if (i3 == 0) {
            opd.throwOnFailure(obj2);
            gVar.a = obj;
            gVar.c = 1;
            if (dv5Var.emit(t, gVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = gVar.a;
            opd.throwOnFailure(obj2);
        }
        throw new defpackage.l(obj);
    }

    @dza
    public static final <T> iu5<T> take(@dza iu5<? extends T> iu5Var, int i2) {
        if (i2 > 0) {
            return new h(iu5Var, i2);
        }
        throw new IllegalArgumentException(("Requested element count " + i2 + " should be positive").toString());
    }

    @dza
    public static final <T> iu5<T> takeWhile(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return new j(iu5Var, wm6Var);
    }

    @dza
    public static final <T, R> iu5<R> transformWhile(@dza iu5<? extends T> iu5Var, @lf1 @dza an6<? super dv5<? super R>, ? super T, ? super uy2<? super Boolean>, ? extends Object> an6Var) {
        return mv5.flow(new l(iu5Var, an6Var, null));
    }
}
