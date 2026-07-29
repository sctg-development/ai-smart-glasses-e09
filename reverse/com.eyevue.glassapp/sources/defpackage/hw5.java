package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n17#1:174\n19#1:178\n17#1:179\n19#1:183\n46#2:168\n51#2:170\n46#2:171\n51#2:173\n46#2:175\n51#2:177\n46#2:180\n51#2:182\n46#2:184\n51#2:186\n46#2:187\n51#2:189\n46#2:190\n51#2:192\n46#2:194\n51#2:196\n105#3:169\n105#3:172\n105#3:176\n105#3:181\n105#3:185\n105#3:188\n105#3:191\n105#3:193\n105#3:195\n105#3:197\n105#3:198\n105#3:200\n1#4:199\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n32#1:174\n32#1:178\n37#1:179\n37#1:183\n17#1:168\n17#1:170\n24#1:171\n24#1:173\n32#1:175\n32#1:177\n37#1:180\n37#1:182\n42#1:184\n42#1:186\n49#1:187\n49#1:189\n56#1:190\n56#1:192\n74#1:194\n74#1:196\n17#1:169\n24#1:172\n32#1:176\n37#1:181\n42#1:185\n49#1:188\n56#1:191\n64#1:193\n74#1:195\n101#1:197\n121#1:198\n152#1:200\n*E\n"})
public final /* synthetic */ class hw5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n153#2,12:109\n165#2:122\n1#3:121\n*E\n"})
    public static final class a<T> implements iu5<List<? extends T>> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ int b;

        /* JADX INFO: renamed from: hw5$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0}, l = {BuiltinOperator.RANK, 120}, m = "collect", n = {"$this$chunked_u24lambda_u2413", "result"}, s = {"L$0", "L$1"})
        public static final class C0412a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;

            public C0412a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(iu5 iu5Var, int i) {
            this.a = iu5Var;
            this.b = i;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super List<? extends T>> dv5Var, uy2<? super u1h> uy2Var) {
            C0412a c0412a;
            dv5 dv5Var2;
            gdd.h hVar;
            if (uy2Var instanceof C0412a) {
                c0412a = (C0412a) uy2Var;
                int i = c0412a.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0412a.b = i - Integer.MIN_VALUE;
                } else {
                    c0412a = new C0412a(uy2Var);
                }
            } else {
                c0412a = new C0412a(uy2Var);
            }
            Object obj = c0412a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0412a.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar = (gdd.h) c0412a.e;
                    dv5Var2 = (dv5) c0412a.d;
                    opd.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            iu5 iu5Var = this.a;
            b bVar = new b(hVar2, this.b, dv5Var);
            c0412a.d = dv5Var;
            c0412a.e = hVar2;
            c0412a.b = 1;
            if (iu5Var.collect(bVar, c0412a) == coroutine_suspended) {
                return coroutine_suspended;
            }
            dv5Var2 = dv5Var;
            hVar = hVar2;
            ArrayList arrayList = (ArrayList) hVar.a;
            if (arrayList != null) {
                c0412a.d = null;
                c0412a.e = null;
                c0412a.b = 2;
                if (dv5Var2.emit(arrayList, c0412a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    @p9f({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$chunked$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n1#2:168\n*E\n"})
    public static final class b<T> implements dv5 {
        public final /* synthetic */ gdd.h<ArrayList<T>> a;
        public final /* synthetic */ int b;
        public final /* synthetic */ dv5<List<? extends T>> c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$2$1", f = "Transform.kt", i = {0}, l = {159}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ b<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = bVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(gdd.h<ArrayList<T>> hVar, int i, dv5<? super List<? extends T>> dv5Var) {
            this.a = hVar;
            this.b = i;
            this.c = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [dv5, dv5<java.util.List<? extends T>>] */
        /* JADX WARN: Type inference failed for: r6v10 */
        /* JADX WARN: Type inference failed for: r6v11 */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, java.util.ArrayList] */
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
            ?? r6;
            b<T> bVar;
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
                boolean z = (T) ((ArrayList) ((ArrayList<T>) this.a.a));
                if (!z) {
                    r6 = z;
                    T t2 = (T) new ArrayList(this.b);
                    this.a.a = t2;
                    r6 = t2;
                }
                r6 = z;
                r6.add(t);
                if (r6.size() == this.b) {
                    dv5<List<? extends T>> dv5Var = this.c;
                    aVar.a = this;
                    aVar.d = 1;
                    if (dv5Var.emit(r6, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = this;
                }
                return u1h.a;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) aVar.a;
            opd.throwOnFailure(obj);
            bVar.a.a = null;
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class c<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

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
                return c.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2,2:50\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 50}, m = "emit", n = {"value", "$this$filter_u24lambda_u240"}, s = {"L$0", "L$1"})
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
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                a aVar;
                Object obj;
                dv5 dv5Var;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) aVar.e;
                        obj = aVar.d;
                        opd.throwOnFailure(obj2);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj2);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                aVar.d = t;
                aVar.e = dv5Var3;
                aVar.b = 1;
                Object objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = t;
                dv5Var = dv5Var3;
                obj2 = objInvoke;
                if (((Boolean) obj2).booleanValue()) {
                    aVar.d = null;
                    aVar.e = null;
                    aVar.b = 2;
                    if (dv5Var.emit(obj, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return u1h.a;
            }

            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                if (((Boolean) this.b.invoke(obj, uy2Var)).booleanValue()) {
                    wp7.mark(0);
                    dv5Var.emit(obj, uy2Var);
                    wp7.mark(1);
                }
                return u1h.a;
            }
        }

        public c(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new b(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            b bVar = new b(dv5Var, this.b);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements iu5<Object> {
        public final /* synthetic */ iu5 a;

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
                return d.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n32#2:51\n19#2:52\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$1$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;
                public Object d;

                public a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var) {
                this.a = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                a aVar;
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
                    dv5 dv5Var = this.a;
                    t08.reifiedOperationMarker(3, "R");
                    if (obj != null) {
                        aVar.b = 1;
                        if (dv5Var.emit(obj, aVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj2);
                }
                return u1h.a;
            }

            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                t08.reifiedOperationMarker(3, "R");
                if (obj != null) {
                    wp7.mark(0);
                    dv5Var.emit(obj, uy2Var);
                    wp7.mark(1);
                }
                return u1h.a;
            }
        }

        public d(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super Object> dv5Var, uy2 uy2Var) {
            iu5 iu5Var = this.a;
            t08.needClassReification();
            Object objCollect = iu5Var.collect(new b(dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            t08.needClassReification();
            b bVar = new b(dv5Var);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class e implements iu5<Object> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wb8 b;

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n18#2:50\n37#2:51\n19#2:52\n*E\n"})
        public static final class a<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wb8 b;

            /* JADX INFO: renamed from: hw5$e$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C0413a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;
                public Object d;

                public C0413a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(dv5 dv5Var, wb8 wb8Var) {
                this.a = dv5Var;
                this.b = wb8Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                C0413a c0413a;
                if (uy2Var instanceof C0413a) {
                    c0413a = (C0413a) uy2Var;
                    int i = c0413a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0413a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0413a = new C0413a(uy2Var);
                    }
                } else {
                    c0413a = new C0413a(uy2Var);
                }
                Object obj2 = c0413a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0413a.b;
                if (i2 == 0) {
                    opd.throwOnFailure(obj2);
                    dv5 dv5Var = this.a;
                    if (this.b.isInstance(obj)) {
                        c0413a.b = 1;
                        if (dv5Var.emit(obj, c0413a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj2);
                }
                return u1h.a;
            }
        }

        public e(iu5 iu5Var, wb8 wb8Var) {
            this.a = iu5Var;
            this.b = wb8Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super Object> dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new a(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class f<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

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
                return f.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n25#2,2:50\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 50}, m = "emit", n = {"value", "$this$filterNot_u24lambda_u241"}, s = {"L$0", "L$1"})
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
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                a aVar;
                Object obj;
                dv5 dv5Var;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) aVar.e;
                        obj = aVar.d;
                        opd.throwOnFailure(obj2);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj2);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                aVar.d = t;
                aVar.e = dv5Var3;
                aVar.b = 1;
                Object objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = t;
                dv5Var = dv5Var3;
                obj2 = objInvoke;
                if (!((Boolean) obj2).booleanValue()) {
                    aVar.d = null;
                    aVar.e = null;
                    aVar.b = 2;
                    if (dv5Var.emit(obj, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return u1h.a;
            }

            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                if (!((Boolean) this.b.invoke(obj, uy2Var)).booleanValue()) {
                    wp7.mark(0);
                    dv5Var.emit(obj, uy2Var);
                    wp7.mark(1);
                }
                return u1h.a;
            }
        }

        public f(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new b(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            b bVar = new b(dv5Var, this.b);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class g<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n43#2,2:50\n*E\n"})
        public static final class a<T> implements dv5 {
            public final /* synthetic */ dv5 a;

            /* JADX INFO: renamed from: hw5$g$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C0414a extends xy2 {
                public /* synthetic */ Object a;
                public int b;

                public C0414a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(dv5 dv5Var) {
                this.a = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                C0414a c0414a;
                if (uy2Var instanceof C0414a) {
                    c0414a = (C0414a) uy2Var;
                    int i = c0414a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0414a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0414a = new C0414a(uy2Var);
                    }
                } else {
                    c0414a = new C0414a(uy2Var);
                }
                Object obj = c0414a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0414a.b;
                if (i2 == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = this.a;
                    if (t != null) {
                        c0414a.b = 1;
                        if (dv5Var.emit(t, c0414a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        public g(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new a(dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class h<R> implements iu5<R> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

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
                return h.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n50#2:50\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {50, 50}, m = "emit", n = {}, s = {})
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
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                a aVar;
                dv5 dv5Var;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) aVar.d;
                        opd.throwOnFailure(obj);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                aVar.d = dv5Var3;
                aVar.b = 1;
                Object objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                dv5Var = dv5Var3;
                aVar.d = null;
                aVar.b = 2;
                if (dv5Var.emit(obj, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                Object objInvoke = this.b.invoke(obj, uy2Var);
                wp7.mark(0);
                dv5Var.emit(objInvoke, uy2Var);
                wp7.mark(1);
                return u1h.a;
            }
        }

        public h(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new b(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            b bVar = new b(dv5Var, this.b);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class i<R> implements iu5<R> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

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
                return i.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n57#2,2:50\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0}, l = {50, 51}, m = "emit", n = {"$this$mapNotNull_u24lambda_u246"}, s = {"L$0"})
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
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                a aVar;
                dv5 dv5Var;
                dv5 dv5Var2;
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
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5Var2 = (dv5) aVar.d;
                        opd.throwOnFailure(obj);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    dv5Var = dv5Var2;
                    dv5Var = dv5Var2;
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                aVar.d = dv5Var3;
                aVar.b = 1;
                Object objInvoke = wm6Var.invoke(t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                dv5Var = dv5Var3;
                if (obj != null) {
                    aVar.d = null;
                    aVar.b = 2;
                    if (dv5Var.emit(obj, aVar) == coroutine_suspended) {
                        dv5Var = dv5Var2;
                        return coroutine_suspended;
                    }
                }
                dv5Var = dv5Var2;
                dv5Var = dv5Var2;
                return u1h.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                Object objInvoke = this.b.invoke(obj, uy2Var);
                if (objInvoke != null) {
                    wp7.mark(0);
                    dv5Var.emit(objInvoke, uy2Var);
                    wp7.mark(1);
                }
                return u1h.a;
            }
        }

        public i(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new b(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            b bVar = new b(dv5Var, this.b);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class j<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ wm6 b;

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n75#2,2:50\n*E\n"})
        public static final class a<T> implements dv5 {
            public final /* synthetic */ dv5 a;
            public final /* synthetic */ wm6 b;

            /* JADX INFO: renamed from: hw5$j$a$a, reason: collision with other inner class name */
            @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 51}, m = "emit", n = {"value", "$this$onEach_u24lambda_u248"}, s = {"L$0", "L$1"})
            public static final class C0415a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object d;
                public Object e;

                public C0415a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(dv5 dv5Var, wm6 wm6Var) {
                this.a = dv5Var;
                this.b = wm6Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.dv5
            public final Object emit(T t, uy2<? super u1h> uy2Var) {
                C0415a c0415a;
                Object obj;
                dv5 dv5Var;
                if (uy2Var instanceof C0415a) {
                    c0415a = (C0415a) uy2Var;
                    int i = c0415a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0415a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0415a = new C0415a(uy2Var);
                    }
                } else {
                    c0415a = new C0415a(uy2Var);
                }
                Object obj2 = c0415a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0415a.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        dv5 dv5Var2 = (dv5) c0415a.e;
                        obj = c0415a.d;
                        opd.throwOnFailure(obj2);
                        dv5Var = dv5Var2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj2);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj2);
                dv5 dv5Var3 = this.a;
                wm6 wm6Var = this.b;
                c0415a.d = t;
                c0415a.e = dv5Var3;
                c0415a.b = 1;
                wp7.mark(6);
                Object objInvoke = wm6Var.invoke(t, c0415a);
                wp7.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = t;
                dv5Var = dv5Var3;
                c0415a.d = null;
                c0415a.e = null;
                c0415a.b = 2;
                if (dv5Var.emit(obj, c0415a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return u1h.a;
            }
        }

        public j(iu5 iu5Var, wm6 wm6Var) {
            this.a = iu5Var;
            this.b = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            Object objCollect = this.a.collect(new a(dv5Var, this.b), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n102#2,7:109\n*E\n"})
    public static final class k<R> implements iu5<R> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ iu5 b;
        public final /* synthetic */ an6 c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0, 0}, l = {BuiltinOperator.RANK, 111}, m = "collect", n = {"this", "$this$runningFold_u24lambda_u249", "accumulator"}, s = {"L$0", "L$1", "L$2"})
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
                return k.this.collect(null, this);
            }
        }

        public k(Object obj, iu5 iu5Var, an6 an6Var) {
            this.a = obj;
            this.b = iu5Var;
            this.c = an6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            k<R> kVar;
            dv5 dv5Var2;
            gdd.h hVar;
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
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar = (gdd.h) aVar.f;
                    dv5 dv5Var3 = (dv5) aVar.e;
                    kVar = (k) aVar.d;
                    opd.throwOnFailure(obj);
                    dv5Var2 = dv5Var3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            gdd.h hVar2 = new gdd.h();
            ?? r2 = this.a;
            hVar2.a = r2;
            aVar.d = this;
            aVar.e = dv5Var;
            aVar.f = hVar2;
            aVar.b = 1;
            if (dv5Var.emit(r2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            kVar = this;
            dv5Var2 = dv5Var;
            hVar = hVar2;
            iu5 iu5Var = kVar.b;
            l lVar = new l(hVar, kVar.c, dv5Var2);
            aVar.d = null;
            aVar.e = null;
            aVar.f = null;
            aVar.b = 2;
            if (iu5Var.collect(lVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    public static final class l<T> implements dv5 {
        public final /* synthetic */ gdd.h<R> a;
        public final /* synthetic */ an6<R, T, uy2<? super R>, Object> b;
        public final /* synthetic */ dv5<R> c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", i = {0}, l = {105, 106}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ l<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(l<? super T> lVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.d = lVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return this.d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public l(gdd.h<R> hVar, an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var, dv5<? super R> dv5Var) {
            this.a = hVar;
            this.b = an6Var;
            this.c = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            a aVar;
            l<T> lVar;
            gdd.h hVar;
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
            Object obj = aVar.c;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.e;
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar = (gdd.h) aVar.b;
                    lVar = (l) aVar.a;
                    opd.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            gdd.h hVar2 = this.a;
            an6<R, T, uy2<? super R>, Object> an6Var = this.b;
            T t2 = hVar2.a;
            aVar.a = this;
            aVar.b = hVar2;
            aVar.e = 1;
            Object objInvoke = an6Var.invoke((R) t2, t, aVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            lVar = this;
            obj = (T) objInvoke;
            hVar = hVar2;
            hVar.a = (T) obj;
            dv5<R> dv5Var = lVar.c;
            T t3 = lVar.a.a;
            aVar.a = null;
            aVar.b = null;
            aVar.e = 2;
            if (dv5Var.emit((R) t3, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n122#2,10:109\n*E\n"})
    public static final class m<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ an6 b;

        public m(iu5 iu5Var, an6 an6Var) {
            this.a = iu5Var;
            this.b = an6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            gdd.h hVar = new gdd.h();
            hVar.a = (T) d1b.a;
            Object objCollect = this.a.collect(new n(hVar, this.b, dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    public static final class n<T> implements dv5 {
        public final /* synthetic */ gdd.h<Object> a;
        public final /* synthetic */ an6<T, T, uy2<? super T>, Object> b;
        public final /* synthetic */ dv5<T> c;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$1$1", f = "Transform.kt", i = {0}, l = {127, 129}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ n<T> d;
            public int e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(n<? super T> nVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.d = nVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.e |= Integer.MIN_VALUE;
                return this.d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public n(gdd.h<Object> hVar, an6<? super T, ? super T, ? super uy2<? super T>, ? extends Object> an6Var, dv5<? super T> dv5Var) {
            this.a = hVar;
            this.b = an6Var;
            this.c = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0078 A[RETURN] */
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
            n<T> nVar;
            gdd.h<Object> hVar2;
            dv5<T> dv5Var;
            T t2;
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
            Object obj = aVar.c;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.e;
            if (i2 != 0) {
                if (i2 == 1) {
                    hVar2 = (gdd.h) aVar.b;
                    nVar = (n) aVar.a;
                    opd.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            hVar = this.a;
            Object obj2 = hVar.a;
            if (obj2 == d1b.a) {
                nVar = this;
            } else {
                an6<T, T, uy2<? super T>, Object> an6Var = this.b;
                aVar.a = this;
                aVar.b = hVar;
                aVar.e = 1;
                Object objInvoke = an6Var.invoke((T) obj2, t, aVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                nVar = this;
                obj = objInvoke;
                hVar2 = hVar;
            }
            hVar.a = t;
            dv5Var = nVar.c;
            t2 = nVar.a.a;
            aVar.a = null;
            aVar.b = null;
            aVar.e = 2;
            if (dv5Var.emit(t2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
            Object obj3 = obj;
            hVar = hVar2;
            t = (T) obj3;
            hVar.a = t;
            dv5Var = nVar.c;
            t2 = nVar.a.a;
            aVar.a = null;
            aVar.b = null;
            aVar.e = 2;
            if (dv5Var.emit(t2, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n65#2,5:109\n*E\n"})
    public static final class o<T> implements iu5<zn7<? extends T>> {
        public final /* synthetic */ iu5 a;

        public o(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super zn7<? extends T>> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCollect = this.a.collect(new p(dv5Var, new gdd.f()), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }
    }

    @p9f({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,167:1\n29#2,4:168\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n67#1:168,4\n*E\n"})
    public static final class p<T> implements dv5 {
        public final /* synthetic */ dv5<zn7<? extends T>> a;
        public final /* synthetic */ gdd.f b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", i = {}, l = {67}, m = "emit", n = {}, s = {})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ p<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(p<? super T> pVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.b = pVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public p(dv5<? super zn7<? extends T>> dv5Var, gdd.f fVar) {
            this.a = dv5Var;
            this.b = fVar;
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
                dv5<zn7<? extends T>> dv5Var = this.a;
                gdd.f fVar = this.b;
                int i3 = fVar.a;
                fVar.a = i3 + 1;
                if (i3 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                zn7<? extends T> zn7Var = new zn7<>(i3, t);
                aVar.c = 1;
                if (dv5Var.emit(zn7Var, aVar) == coroutine_suspended) {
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

    @q55
    @dza
    public static final <T> iu5<List<T>> chunked(@dza iu5<? extends T> iu5Var, int i2) {
        if (i2 >= 1) {
            return new a(iu5Var, i2);
        }
        throw new IllegalArgumentException(("Expected positive chunk size, but got " + i2).toString());
    }

    @dza
    public static final <T> iu5<T> filter(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return new c(iu5Var, wm6Var);
    }

    public static final /* synthetic */ <R> iu5<R> filterIsInstance(iu5<?> iu5Var) {
        t08.needClassReification();
        return new d(iu5Var);
    }

    @dza
    public static final <T> iu5<T> filterNot(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
        return new f(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> filterNotNull(@dza iu5<? extends T> iu5Var) {
        return new g(iu5Var);
    }

    @dza
    public static final <T, R> iu5<R> map(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return new h(iu5Var, wm6Var);
    }

    @dza
    public static final <T, R> iu5<R> mapNotNull(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super R>, ? extends Object> wm6Var) {
        return new i(iu5Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> onEach(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new j(iu5Var, wm6Var);
    }

    @dza
    public static final <T, R> iu5<R> runningFold(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        return new k(r, iu5Var, an6Var);
    }

    @dza
    public static final <T> iu5<T> runningReduce(@dza iu5<? extends T> iu5Var, @dza an6<? super T, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        return new m(iu5Var, an6Var);
    }

    @dza
    public static final <T, R> iu5<R> scan(@dza iu5<? extends T> iu5Var, R r, @lf1 @dza an6<? super R, ? super T, ? super uy2<? super R>, ? extends Object> an6Var) {
        return mv5.runningFold(iu5Var, r, an6Var);
    }

    @dza
    public static final <T> iu5<zn7<T>> withIndex(@dza iu5<? extends T> iu5Var) {
        return new o(iu5Var);
    }

    @dza
    public static final <R> iu5<R> filterIsInstance(@dza iu5<?> iu5Var, @dza wb8<R> wb8Var) {
        return new e(iu5Var, wb8Var);
    }
}
