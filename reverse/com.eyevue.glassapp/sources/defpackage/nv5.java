package defpackage;

import java.util.Iterator;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,350:1\n105#2:351\n105#2:352\n105#2:353\n105#2:354\n105#2:355\n105#2:356\n105#2:357\n105#2:358\n105#2:359\n105#2:360\n105#2:361\n105#2:362\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n64#1:351\n78#1:352\n85#1:353\n94#1:354\n103#1:355\n118#1:356\n127#1:357\n149#1:358\n160#1:359\n171#1:360\n180#1:361\n189#1:362\n*E\n"})
public final /* synthetic */ class nv5 {

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n190#2:109\n191#2,2:111\n193#2:114\n1863#3:110\n1864#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n190#1:110\n190#1:113\n*E\n"})
    public static final class a implements iu5<Long> {
        public final /* synthetic */ l89 a;

        /* JADX INFO: renamed from: nv5$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10", f = "Builders.kt", i = {0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u2419"}, s = {"L$0"})
        public static final class C0567a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;

            public C0567a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(l89 l89Var) {
            this.a = l89Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super Long> dv5Var, uy2<? super u1h> uy2Var) {
            C0567a c0567a;
            dv5 dv5Var2;
            Iterator<Long> it;
            if (uy2Var instanceof C0567a) {
                c0567a = (C0567a) uy2Var;
                int i = c0567a.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0567a.b = i - Integer.MIN_VALUE;
                } else {
                    c0567a = new C0567a(uy2Var);
                }
            } else {
                c0567a = new C0567a(uy2Var);
            }
            Object obj = c0567a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0567a.b;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var;
                it = this.a.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) c0567a.e;
                dv5 dv5Var3 = (dv5) c0567a.d;
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            }
            while (it.hasNext()) {
                Long lBoxLong = fb1.boxLong(((x79) it).nextLong());
                c0567a.d = dv5Var2;
                c0567a.e = it;
                c0567a.b = 1;
                if (dv5Var2.emit(lBoxLong, c0567a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,108:1\n65#2,2:109\n*E\n"})
    public static final class b<T> implements iu5<T> {
        public final /* synthetic */ dm6 a;

        public b(dm6 dm6Var) {
            this.a = dm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objEmit = dv5Var.emit((Object) this.a.invoke(), uy2Var);
            return objEmit == w08.getCOROUTINE_SUSPENDED() ? objEmit : u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,108:1\n79#2,2:109\n*E\n"})
    public static final class c<T> implements iu5<T> {
        public final /* synthetic */ gm6 a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2", f = "Builders.kt", i = {}, l = {109, 109}, m = "collect", n = {}, s = {})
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
                return c.this.collect(null, this);
            }
        }

        public c(gm6 gm6Var) {
            this.a = gm6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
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
            Object objInvoke = aVar.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = aVar.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    dv5Var = (dv5) aVar.d;
                    opd.throwOnFailure(objInvoke);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objInvoke);
                }
                return u1h.a;
            }
            opd.throwOnFailure(objInvoke);
            gm6 gm6Var = this.a;
            aVar.d = dv5Var;
            aVar.b = 1;
            wp7.mark(6);
            objInvoke = gm6Var.invoke(aVar);
            wp7.mark(7);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar.d = null;
            aVar.b = 2;
            if (dv5Var.emit(objInvoke, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n86#2:109\n87#2,2:111\n89#2:114\n1863#3:110\n1864#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n86#1:110\n86#1:113\n*E\n"})
    public static final class d<T> implements iu5<T> {
        public final /* synthetic */ Iterable a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", f = "Builders.kt", i = {0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u243"}, s = {"L$0"})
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
                return d.this.collect(null, this);
            }
        }

        public d(Iterable iterable) {
            this.a = iterable;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            dv5 dv5Var2;
            Iterator<T> it;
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
                dv5Var2 = dv5Var;
                it = this.a.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) aVar.e;
                dv5 dv5Var3 = (dv5) aVar.d;
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            }
            while (it.hasNext()) {
                T next = it.next();
                aVar.d = dv5Var2;
                aVar.e = it;
                aVar.b = 1;
                if (dv5Var2.emit(next, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,108:1\n95#2:109\n96#2,2:111\n98#2:114\n32#3:110\n33#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n95#1:110\n95#1:113\n*E\n"})
    public static final class e<T> implements iu5<T> {
        public final /* synthetic */ Iterator a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4", f = "Builders.kt", i = {0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u245"}, s = {"L$0"})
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
                return e.this.collect(null, this);
            }
        }

        public e(Iterator it) {
            this.a = it;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            dv5 dv5Var2;
            Iterator it;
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
                dv5Var2 = dv5Var;
                it = this.a;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) aVar.e;
                dv5 dv5Var3 = (dv5) aVar.d;
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            }
            while (it.hasNext()) {
                Object next = it.next();
                aVar.d = dv5Var2;
                aVar.e = it;
                aVar.b = 1;
                if (dv5Var2.emit(next, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,108:1\n104#2:109\n105#2,2:111\n107#2:114\n1317#3:110\n1318#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n104#1:110\n104#1:113\n*E\n"})
    public static final class f<T> implements iu5<T> {
        public final /* synthetic */ yfe a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5", f = "Builders.kt", i = {0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u247"}, s = {"L$0"})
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
                return f.this.collect(null, this);
            }
        }

        public f(yfe yfeVar) {
            this.a = yfeVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            dv5 dv5Var2;
            Iterator<T> it;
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
                dv5Var2 = dv5Var;
                it = this.a.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) aVar.e;
                dv5 dv5Var3 = (dv5) aVar.d;
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            }
            while (it.hasNext()) {
                T next = it.next();
                aVar.d = dv5Var2;
                aVar.e = it;
                aVar.b = 1;
                if (dv5Var2.emit(next, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,108:1\n150#2:109\n151#2,2:111\n153#2:114\n13346#3:110\n13347#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n150#1:110\n150#1:113\n*E\n"})
    public static final class g<T> implements iu5<T> {
        public final /* synthetic */ Object[] a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6", f = "Builders.kt", i = {0, 0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u2411", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public int f;
            public int m;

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

        public g(Object[] objArr) {
            this.a = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:18:0x005e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [dv5, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v5 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005c -> B:19:0x005f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.iu5
        public java.lang.Object collect(defpackage.dv5<? super T> r8, defpackage.uy2<? super defpackage.u1h> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof nv5.g.a
                if (r0 == 0) goto L13
                r0 = r9
                nv5$g$a r0 = (nv5.g.a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                nv5$g$a r0 = new nv5$g$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.a
                java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r2 = r0.b
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r8 = r0.m
                int r2 = r0.f
                java.lang.Object r4 = r0.e
                java.lang.Object[] r4 = (java.lang.Object[]) r4
                java.lang.Object r5 = r0.d
                dv5 r5 = (defpackage.dv5) r5
                defpackage.opd.throwOnFailure(r9)
                r9 = r5
                goto L5f
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                defpackage.opd.throwOnFailure(r9)
                java.lang.Object[] r9 = r7.a
                int r2 = r9.length
                r4 = 0
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r4
                r4 = r6
            L4a:
                if (r2 >= r8) goto L61
                r5 = r4[r2]
                r0.d = r9
                r0.e = r4
                r0.f = r2
                r0.m = r8
                r0.b = r3
                java.lang.Object r5 = r9.emit(r5, r0)
                if (r5 != r1) goto L5f
                return r1
            L5f:
                int r2 = r2 + r3
                goto L4a
            L61:
                u1h r8 = defpackage.u1h.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: nv5.g.collect(dv5, uy2):java.lang.Object");
        }
    }

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,108:1\n161#2:109\n162#2,2:111\n164#2:114\n13367#3:110\n13368#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n161#1:110\n161#1:113\n*E\n"})
    public static final class h implements iu5<Integer> {
        public final /* synthetic */ int[] a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7", f = "Builders.kt", i = {0, 0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u2413", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public int f;
            public int m;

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

        public h(int[] iArr) {
            this.a = iArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.iu5
        public java.lang.Object collect(defpackage.dv5<? super java.lang.Integer> r8, defpackage.uy2<? super defpackage.u1h> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof nv5.h.a
                if (r0 == 0) goto L13
                r0 = r9
                nv5$h$a r0 = (nv5.h.a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                nv5$h$a r0 = new nv5$h$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.a
                java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r2 = r0.b
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r8 = r0.m
                int r2 = r0.f
                java.lang.Object r4 = r0.e
                int[] r4 = (int[]) r4
                java.lang.Object r5 = r0.d
                dv5 r5 = (defpackage.dv5) r5
                defpackage.opd.throwOnFailure(r9)
                r9 = r5
                goto L63
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                defpackage.opd.throwOnFailure(r9)
                int[] r9 = r7.a
                int r2 = r9.length
                r4 = 0
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r4
                r4 = r6
            L4a:
                if (r2 >= r8) goto L65
                r5 = r4[r2]
                java.lang.Integer r5 = defpackage.fb1.boxInt(r5)
                r0.d = r9
                r0.e = r4
                r0.f = r2
                r0.m = r8
                r0.b = r3
                java.lang.Object r5 = r9.emit(r5, r0)
                if (r5 != r1) goto L63
                return r1
            L63:
                int r2 = r2 + r3
                goto L4a
            L65:
                u1h r8 = defpackage.u1h.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: nv5.h.collect(dv5, uy2):java.lang.Object");
        }
    }

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,108:1\n172#2:109\n173#2,2:111\n175#2:114\n13374#3:110\n13375#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n172#1:110\n172#1:113\n*E\n"})
    public static final class i implements iu5<Long> {
        public final /* synthetic */ long[] a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8", f = "Builders.kt", i = {0, 0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u2415", "$this$forEach$iv"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public int f;
            public int m;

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

        public i(long[] jArr) {
            this.a = jArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004c  */
        /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.iu5
        public java.lang.Object collect(defpackage.dv5<? super java.lang.Long> r9, defpackage.uy2<? super defpackage.u1h> r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof nv5.i.a
                if (r0 == 0) goto L13
                r0 = r10
                nv5$i$a r0 = (nv5.i.a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                nv5$i$a r0 = new nv5$i$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.a
                java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r2 = r0.b
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r9 = r0.m
                int r2 = r0.f
                java.lang.Object r4 = r0.e
                long[] r4 = (long[]) r4
                java.lang.Object r5 = r0.d
                dv5 r5 = (defpackage.dv5) r5
                defpackage.opd.throwOnFailure(r10)
                r10 = r5
                goto L63
            L36:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3e:
                defpackage.opd.throwOnFailure(r10)
                long[] r10 = r8.a
                int r2 = r10.length
                r4 = 0
                r7 = r10
                r10 = r9
                r9 = r2
                r2 = r4
                r4 = r7
            L4a:
                if (r2 >= r9) goto L65
                r5 = r4[r2]
                java.lang.Long r5 = defpackage.fb1.boxLong(r5)
                r0.d = r10
                r0.e = r4
                r0.f = r2
                r0.m = r9
                r0.b = r3
                java.lang.Object r5 = r10.emit(r5, r0)
                if (r5 != r1) goto L63
                return r1
            L63:
                int r2 = r2 + r3
                goto L4a
            L65:
                u1h r9 = defpackage.u1h.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: nv5.i.collect(dv5, uy2):java.lang.Object");
        }
    }

    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n181#2:109\n182#2,2:111\n184#2:114\n1863#3:110\n1864#3:113\n*S KotlinDebug\n*F\n+ 1 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n181#1:110\n181#1:113\n*E\n"})
    public static final class j implements iu5<Integer> {
        public final /* synthetic */ lu7 a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9", f = "Builders.kt", i = {0}, l = {111}, m = "collect", n = {"$this$asFlow_u24lambda_u2417"}, s = {"L$0"})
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
                return j.this.collect(null, this);
            }
        }

        public j(lu7 lu7Var) {
            this.a = lu7Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super Integer> dv5Var, uy2<? super u1h> uy2Var) {
            a aVar;
            dv5 dv5Var2;
            Iterator<Integer> it;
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
                dv5Var2 = dv5Var;
                it = this.a.iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) aVar.e;
                dv5 dv5Var3 = (dv5) aVar.d;
                opd.throwOnFailure(obj);
                dv5Var2 = dv5Var3;
            }
            while (it.hasNext()) {
                Integer numBoxInt = fb1.boxInt(((ut7) it).nextInt());
                aVar.d = dv5Var2;
                aVar.e = it;
                aVar.b = 1;
                if (dv5Var2.emit(numBoxInt, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,108:1\n119#2,4:109\n*E\n"})
    public static final class k<T> implements iu5<T> {
        public final /* synthetic */ Object[] a;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", i = {0, 0}, l = {BuiltinOperator.RANK}, m = "collect", n = {"this", "$this$flowOf_u24lambda_u248"}, s = {"L$0", "L$1"})
        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;
            public int f;
            public int m;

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

        public k(Object[] objArr) {
            this.a = objArr;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x005f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v10 */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [dv5, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v8 */
        /* JADX WARN: Type inference failed for: r9v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005d -> B:19:0x0060). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.iu5
        public java.lang.Object collect(defpackage.dv5<? super T> r8, defpackage.uy2<? super defpackage.u1h> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof nv5.k.a
                if (r0 == 0) goto L13
                r0 = r9
                nv5$k$a r0 = (nv5.k.a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                nv5$k$a r0 = new nv5$k$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.a
                java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r2 = r0.b
                r3 = 1
                if (r2 == 0) goto L3e
                if (r2 != r3) goto L36
                int r8 = r0.m
                int r2 = r0.f
                java.lang.Object r4 = r0.e
                dv5 r4 = (defpackage.dv5) r4
                java.lang.Object r5 = r0.d
                nv5$k r5 = (nv5.k) r5
                defpackage.opd.throwOnFailure(r9)
                r9 = r4
                goto L60
            L36:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3e:
                defpackage.opd.throwOnFailure(r9)
                java.lang.Object[] r9 = r7.a
                int r9 = r9.length
                r2 = 0
                r5 = r7
                r6 = r9
                r9 = r8
                r8 = r6
            L49:
                if (r2 >= r8) goto L62
                java.lang.Object[] r4 = r5.a
                r4 = r4[r2]
                r0.d = r5
                r0.e = r9
                r0.f = r2
                r0.m = r8
                r0.b = r3
                java.lang.Object r4 = r9.emit(r4, r0)
                if (r4 != r1) goto L60
                return r1
            L60:
                int r2 = r2 + r3
                goto L49
            L62:
                u1h r8 = defpackage.u1h.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: nv5.k.collect(dv5, uy2):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Builders.kt\nkotlinx/coroutines/flow/FlowKt__BuildersKt\n*L\n1#1,108:1\n132#2,2:109\n*E\n"})
    public static final class l<T> implements iu5<T> {
        public final /* synthetic */ Object a;

        public l(Object obj) {
            this.a = obj;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objEmit = dv5Var.emit((Object) this.a, uy2Var);
            return objEmit == w08.getCOROUTINE_SUSPENDED() ? objEmit : u1h.a;
        }
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza dm6<? extends T> dm6Var) {
        return new b(dm6Var);
    }

    @dza
    public static final <T> iu5<T> callbackFlow(@lf1 @dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new sm1(wm6Var, null, 0, null, 14, null);
    }

    @dza
    public static final <T> iu5<T> channelFlow(@lf1 @dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new fs1(wm6Var, null, 0, null, 14, null);
    }

    @dza
    public static final <T> iu5<T> emptyFlow() {
        return wr4.a;
    }

    @dza
    public static final <T> iu5<T> flow(@lf1 @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new f2e(wm6Var);
    }

    @dza
    public static final <T> iu5<T> flowOf(@dza T... tArr) {
        return new k(tArr);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var) {
        return new c(gm6Var);
    }

    @dza
    public static final <T> iu5<T> flowOf(T t) {
        return new l(t);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza Iterable<? extends T> iterable) {
        return new d(iterable);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza Iterator<? extends T> it) {
        return new e(it);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza yfe<? extends T> yfeVar) {
        return new f(yfeVar);
    }

    @dza
    public static final <T> iu5<T> asFlow(@dza T[] tArr) {
        return new g(tArr);
    }

    @dza
    public static final iu5<Integer> asFlow(@dza int[] iArr) {
        return new h(iArr);
    }

    @dza
    public static final iu5<Long> asFlow(@dza long[] jArr) {
        return new i(jArr);
    }

    @dza
    public static final iu5<Integer> asFlow(@dza lu7 lu7Var) {
        return new j(lu7Var);
    }

    @dza
    public static final iu5<Long> asFlow(@dza l89 l89Var) {
        return new a(l89Var);
    }
}
