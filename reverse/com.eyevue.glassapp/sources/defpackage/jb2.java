package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,140:1\n105#2:141\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n83#1:141\n*E\n"})
public final class jb2 {

    @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {51, 73, 76}, m = "invokeSuspend", n = {"latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public final /* synthetic */ dm6<T[]> C;
        public final /* synthetic */ an6<dv5<? super R>, T[], uy2<? super u1h>, Object> F;
        public final /* synthetic */ dv5<R> H;
        public Object a;
        public Object b;
        public int c;
        public int d;
        public int e;
        public /* synthetic */ Object f;
        public final /* synthetic */ iu5<T>[] m;

        /* JADX INFO: renamed from: jb2$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0440a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ iu5<T>[] b;
            public final /* synthetic */ int c;
            public final /* synthetic */ AtomicInteger d;
            public final /* synthetic */ zr1<zn7<Object>> e;

            /* JADX INFO: renamed from: jb2$a$a$a, reason: collision with other inner class name */
            public static final class C0441a<T> implements dv5 {
                public final /* synthetic */ zr1<zn7<Object>> a;
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: jb2$a$a$a$a, reason: collision with other inner class name */
                @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", i = {}, l = {29, 30}, m = "emit", n = {}, s = {})
                public static final class C0442a extends xy2 {
                    public /* synthetic */ Object a;
                    public final /* synthetic */ C0441a<T> b;
                    public int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0442a(C0441a<? super T> c0441a, uy2<? super C0442a> uy2Var) {
                        super(uy2Var);
                        this.b = c0441a;
                    }

                    @Override // defpackage.wo0
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= Integer.MIN_VALUE;
                        return this.b.emit(null, this);
                    }
                }

                public C0441a(zr1<zn7<Object>> zr1Var, int i) {
                    this.a = zr1Var;
                    this.b = i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.dv5
                public final Object emit(T t, uy2<? super u1h> uy2Var) {
                    C0442a c0442a;
                    if (uy2Var instanceof C0442a) {
                        c0442a = (C0442a) uy2Var;
                        int i = c0442a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0442a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0442a = new C0442a(this, uy2Var);
                        }
                    } else {
                        c0442a = new C0442a(this, uy2Var);
                    }
                    Object obj = c0442a.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0442a.c;
                    if (i2 != 0) {
                        if (i2 == 1) {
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
                    zr1<zn7<Object>> zr1Var = this.a;
                    zn7<Object> zn7Var = new zn7<>(this.b, t);
                    c0442a.c = 1;
                    if (zr1Var.send(zn7Var, c0442a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c0442a.c = 2;
                    if (j0i.yield(c0442a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0440a(iu5<? extends T>[] iu5VarArr, int i, AtomicInteger atomicInteger, zr1<zn7<Object>> zr1Var, uy2<? super C0440a> uy2Var) {
                super(2, uy2Var);
                this.b = iu5VarArr;
                this.c = i;
                this.d = atomicInteger;
                this.e = zr1Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new C0440a(this.b, this.c, this.d, this.e, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((C0440a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                try {
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        iu5[] iu5VarArr = this.b;
                        int i2 = this.c;
                        iu5 iu5Var = iu5VarArr[i2];
                        C0441a c0441a = new C0441a(this.e, i2);
                        this.a = 1;
                        if (iu5Var.collect(c0441a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    if (this.d.decrementAndGet() == 0) {
                        pfe.a.close$default(this.e, null, 1, null);
                    }
                    return u1h.a;
                } catch (Throwable th) {
                    if (this.d.decrementAndGet() == 0) {
                        pfe.a.close$default(this.e, null, 1, null);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(iu5<? extends T>[] iu5VarArr, dm6<T[]> dm6Var, an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, dv5<? super R> dv5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.m = iu5VarArr;
            this.C = dm6Var;
            this.F = an6Var;
            this.H = dv5Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.m, this.C, this.F, this.H, uy2Var);
            aVar.f = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00be  */
        /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ca A[LOOP:0: B:28:0x00ca->B:48:?, LOOP_START, PHI: r6 r10
          0x00ca: PHI (r6v6 int) = (r6v5 int), (r6v7 int) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]
          0x00ca: PHI (r10v8 zn7) = (r10v7 zn7), (r10v21 zn7) binds: [B:25:0x00c5, B:48:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00da  */
        /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:40:0x0111 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x0112  */
        /* JADX WARN: Code duplicated, block: B:43:0x0134 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef A[EDGE_INSN: B:46:0x00ef->B:35:0x00ef BREAK  A[LOOP:0: B:28:0x00ca->B:48:?], SYNTHETIC] */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0135 -> B:45:0x0137). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 314
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: jb2.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt\n*L\n1#1,108:1\n84#2:109\n139#2:110\n*E\n"})
    public static final class b<R> implements iu5<R> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ iu5 b;
        public final /* synthetic */ an6 c;

        public b(iu5 iu5Var, iu5 iu5Var2, an6 an6Var) {
            this.a = iu5Var;
            this.b = iu5Var2;
            this.c = an6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            Object objCoroutineScope = s13.coroutineScope(new c(this.a, this.b, dv5Var, this.c, null), uy2Var);
            return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", i = {0, 0}, l = {123}, m = "invokeSuspend", n = {"second", "collectJob"}, s = {"L$0", "L$1"})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ iu5<T2> d;
        public final /* synthetic */ iu5<T1> e;
        public final /* synthetic */ dv5<R> f;
        public final /* synthetic */ an6<T1, T2, uy2<? super R>, Object> m;

        public static final class a implements gm6<Throwable, u1h> {
            public final /* synthetic */ tg2 a;

            public a(tg2 tg2Var) {
                this.a = tg2Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
                invoke2(th);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (this.a.isActive()) {
                    this.a.cancel((CancellationException) new l(this.a));
                }
            }
        }

        @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<u1h, uy2<? super u1h>, Object> {
            public final /* synthetic */ tg2 C;
            public int a;
            public final /* synthetic */ iu5<T1> b;
            public final /* synthetic */ y03 c;
            public final /* synthetic */ Object d;
            public final /* synthetic */ bad<Object> e;
            public final /* synthetic */ dv5<R> f;
            public final /* synthetic */ an6<T1, T2, uy2<? super R>, Object> m;

            public static final class a<T> implements dv5 {
                public final /* synthetic */ y03 a;
                public final /* synthetic */ Object b;
                public final /* synthetic */ bad<Object> c;
                public final /* synthetic */ dv5<R> d;
                public final /* synthetic */ an6<T1, T2, uy2<? super R>, Object> e;
                public final /* synthetic */ tg2 f;

                /* JADX INFO: renamed from: jb2$c$b$a$a, reason: collision with other inner class name */
                @p9f({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,140:1\n516#2:141\n14#3:142\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n126#1:141\n129#1:142\n*E\n"})
                @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", i = {}, l = {126, 129, 129}, m = "invokeSuspend", n = {}, s = {})
                public static final class C0443a extends yrf implements wm6<u1h, uy2<? super u1h>, Object> {
                    public Object a;
                    public int b;
                    public final /* synthetic */ bad<Object> c;
                    public final /* synthetic */ dv5<R> d;
                    public final /* synthetic */ an6<T1, T2, uy2<? super R>, Object> e;
                    public final /* synthetic */ T1 f;
                    public final /* synthetic */ tg2 m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0443a(bad<? extends Object> badVar, dv5<? super R> dv5Var, an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var, T1 t1, tg2 tg2Var, uy2<? super C0443a> uy2Var) {
                        super(2, uy2Var);
                        this.c = badVar;
                        this.d = dv5Var;
                        this.e = an6Var;
                        this.f = t1;
                        this.m = tg2Var;
                    }

                    @Override // defpackage.wo0
                    public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                        return new C0443a(this.c, this.d, this.e, this.f, this.m, uy2Var);
                    }

                    @Override // defpackage.wm6
                    public final Object invoke(u1h u1hVar, uy2<? super u1h> uy2Var) {
                        return ((C0443a) create(u1hVar, uy2Var)).invokeSuspend(u1h.a);
                    }

                    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[RETURN] */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v3, types: [dv5] */
                    /* JADX WARN: Type inference failed for: r1v6 */
                    /* JADX WARN: Type inference failed for: r1v7 */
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
                    @Override // defpackage.wo0
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objMo877receiveCatchingJP2dKIU;
                        ?? r1;
                        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                        int i = this.b;
                        if (i != 0) {
                            if (i == 1) {
                                opd.throwOnFailure(obj);
                                objMo877receiveCatchingJP2dKIU = ((ts1) obj).m4523unboximpl();
                            } else if (i == 2) {
                                dv5 dv5Var = (dv5) this.a;
                                opd.throwOnFailure(obj);
                                r1 = dv5Var;
                                this.a = null;
                                this.b = 3;
                                if (r1.emit(obj, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                opd.throwOnFailure(obj);
                            }
                            return u1h.a;
                        }
                        opd.throwOnFailure(obj);
                        bad<Object> badVar = this.c;
                        this.b = 1;
                        objMo877receiveCatchingJP2dKIU = badVar.mo877receiveCatchingJP2dKIU(this);
                        if (objMo877receiveCatchingJP2dKIU == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tg2 tg2Var = this.m;
                        if (objMo877receiveCatchingJP2dKIU instanceof ts1.c) {
                            Throwable thM4515exceptionOrNullimpl = ts1.m4515exceptionOrNullimpl(objMo877receiveCatchingJP2dKIU);
                            if (thM4515exceptionOrNullimpl == null) {
                                throw new l(tg2Var);
                            }
                            throw thM4515exceptionOrNullimpl;
                        }
                        Object obj2 = this.d;
                        an6 an6Var = this.e;
                        Object obj3 = this.f;
                        if (objMo877receiveCatchingJP2dKIU == d1b.a) {
                            objMo877receiveCatchingJP2dKIU = null;
                        }
                        this.a = obj2;
                        this.b = 2;
                        obj = an6Var.invoke(obj3, objMo877receiveCatchingJP2dKIU, this);
                        r1 = obj2;
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.a = null;
                        this.b = 3;
                        if (r1.emit(obj, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return u1h.a;
                    }
                }

                /* JADX INFO: renamed from: jb2$c$b$a$b, reason: collision with other inner class name */
                @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1", f = "Combine.kt", i = {}, l = {125}, m = "emit", n = {}, s = {})
                public static final class C0444b extends xy2 {
                    public /* synthetic */ Object a;
                    public final /* synthetic */ a<T> b;
                    public int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0444b(a<? super T> aVar, uy2<? super C0444b> uy2Var) {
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
                public a(y03 y03Var, Object obj, bad<? extends Object> badVar, dv5<? super R> dv5Var, an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var, tg2 tg2Var) {
                    this.a = y03Var;
                    this.b = obj;
                    this.c = badVar;
                    this.d = dv5Var;
                    this.e = an6Var;
                    this.f = tg2Var;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.dv5
                public final Object emit(T1 t1, uy2<? super u1h> uy2Var) {
                    C0444b c0444b;
                    if (uy2Var instanceof C0444b) {
                        c0444b = (C0444b) uy2Var;
                        int i = c0444b.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0444b.c = i - Integer.MIN_VALUE;
                        } else {
                            c0444b = new C0444b(this, uy2Var);
                        }
                    } else {
                        c0444b = new C0444b(this, uy2Var);
                    }
                    Object obj = c0444b.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0444b.c;
                    if (i2 == 0) {
                        opd.throwOnFailure(obj);
                        y03 y03Var = this.a;
                        u1h u1hVar = u1h.a;
                        Object obj2 = this.b;
                        C0443a c0443a = new C0443a(this.c, this.d, this.e, t1, this.f, null);
                        c0444b.c = 1;
                        if (gs1.withContextUndispatched(y03Var, u1hVar, obj2, c0443a, c0444b) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(iu5<? extends T1> iu5Var, y03 y03Var, Object obj, bad<? extends Object> badVar, dv5<? super R> dv5Var, an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var, tg2 tg2Var, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = iu5Var;
                this.c = y03Var;
                this.d = obj;
                this.e = badVar;
                this.f = dv5Var;
                this.m = an6Var;
                this.C = tg2Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new b(this.b, this.c, this.d, this.e, this.f, this.m, this.C, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(u1h u1hVar, uy2<? super u1h> uy2Var) {
                return ((b) create(u1hVar, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to jb2$c$b for r10v1 'this'  uy2
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r10.a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r11)
                    goto L37
                Lf:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L17:
                    defpackage.opd.throwOnFailure(r11)
                    iu5<T1> r11 = r10.b
                    jb2$c$b$a r1 = new jb2$c$b$a
                    y03 r4 = r10.c
                    java.lang.Object r5 = r10.d
                    bad<java.lang.Object> r6 = r10.e
                    dv5<R> r7 = r10.f
                    an6<T1, T2, uy2<? super R>, java.lang.Object> r8 = r10.m
                    tg2 r9 = r10.C
                    r3 = r1
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r10.a = r2
                    java.lang.Object r11 = r11.collect(r1, r10)
                    if (r11 != r0) goto L37
                    return r0
                L37:
                    u1h r11 = defpackage.u1h.a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: jb2.c.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: jb2$c$c, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0445c extends yrf implements wm6<yvc<? super Object>, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ iu5<T2> c;

            /* JADX INFO: renamed from: jb2$c$c$a */
            public static final class a<T> implements dv5 {
                public final /* synthetic */ yvc<Object> a;

                /* JADX INFO: renamed from: jb2$c$c$a$a, reason: collision with other inner class name */
                @si3(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1", f = "Combine.kt", i = {}, l = {87}, m = "emit", n = {}, s = {})
                public static final class C0446a extends xy2 {
                    public /* synthetic */ Object a;
                    public final /* synthetic */ a<T> b;
                    public int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0446a(a<? super T> aVar, uy2<? super C0446a> uy2Var) {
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

                public a(yvc<Object> yvcVar) {
                    this.a = yvcVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // defpackage.dv5
                public final Object emit(T2 t2, uy2<? super u1h> uy2Var) {
                    C0446a c0446a;
                    Object obj;
                    if (uy2Var instanceof C0446a) {
                        c0446a = (C0446a) uy2Var;
                        int i = c0446a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0446a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0446a = new C0446a(this, uy2Var);
                        }
                    } else {
                        c0446a = new C0446a(this, uy2Var);
                    }
                    Object obj2 = c0446a.a;
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i2 = c0446a.c;
                    if (i2 == 0) {
                        opd.throwOnFailure(obj2);
                        pfe<Object> channel = this.a.getChannel();
                        if (t2 == 0) {
                            obj = t2;
                            obj = d1b.a;
                        }
                        obj = t2;
                        c0446a.c = 1;
                        if (channel.send(obj, c0446a) == coroutine_suspended) {
                            return coroutine_suspended;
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0445c(iu5<? extends T2> iu5Var, uy2<? super C0445c> uy2Var) {
                super(2, uy2Var);
                this.c = iu5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                C0445c c0445c = new C0445c(this.c, uy2Var);
                c0445c.b = obj;
                return c0445c;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(yvc<Object> yvcVar, uy2<? super u1h> uy2Var) {
                return ((C0445c) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to jb2$c$c for r4v1 'this'  uy2
                	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                */
            @Override // defpackage.wo0
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r4.a
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    defpackage.opd.throwOnFailure(r5)
                    goto L2e
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L17:
                    defpackage.opd.throwOnFailure(r5)
                    java.lang.Object r5 = r4.b
                    yvc r5 = (defpackage.yvc) r5
                    iu5<T2> r1 = r4.c
                    jb2$c$c$a r3 = new jb2$c$c$a
                    r3.<init>(r5)
                    r4.a = r2
                    java.lang.Object r5 = r1.collect(r3, r4)
                    if (r5 != r0) goto L2e
                    return r0
                L2e:
                    u1h r5 = defpackage.u1h.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: jb2.c.C0445c.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(yvc<? super Object> yvcVar, uy2<? super u1h> uy2Var) {
                return invoke2((yvc<Object>) yvcVar, uy2Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(iu5<? extends T2> iu5Var, iu5<? extends T1> iu5Var2, dv5<? super R> dv5Var, an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.d = iu5Var;
            this.e = iu5Var2;
            this.f = dv5Var;
            this.m = an6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            c cVar = new c(this.d, this.e, this.f, this.m, uy2Var);
            cVar.c = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) throws Throwable {
            bad badVar;
            bad badVar2;
            tg2 tg2Var;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.c;
                bad badVarProduce$default = uvc.produce$default(r13Var, null, 0, new C0445c(this.d, null), 3, null);
                tg2 tg2VarM5607Job$default = z68.m5607Job$default((s68) null, 1, (Object) null);
                t08.checkNotNull(badVarProduce$default, "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
                ((pfe) badVarProduce$default).invokeOnClose(new a(tg2VarM5607Job$default));
                try {
                    y03 coroutineContext = r13Var.getCoroutineContext();
                    Object objThreadContextElements = m8g.threadContextElements(coroutineContext);
                    y03 y03VarPlus = r13Var.getCoroutineContext().plus(tg2VarM5607Job$default);
                    u1h u1hVar = u1h.a;
                    b bVar = new b(this.e, coroutineContext, objThreadContextElements, badVarProduce$default, this.f, this.m, tg2VarM5607Job$default, null);
                    this.c = badVarProduce$default;
                    this.a = tg2VarM5607Job$default;
                    this.b = 1;
                    badVar = badVarProduce$default;
                    try {
                        if (gs1.withContextUndispatched$default(y03VarPlus, u1hVar, null, bVar, this, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        badVar2 = badVar;
                    } catch (l e) {
                        e = e;
                        badVar2 = badVar;
                        tg2Var = tg2VarM5607Job$default;
                        kv5.checkOwnership(e, tg2Var);
                    } catch (Throwable th) {
                        th = th;
                        badVar2 = badVar;
                        bad.a.cancel$default(badVar2, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                } catch (l e2) {
                    e = e2;
                    badVar = badVarProduce$default;
                } catch (Throwable th2) {
                    th = th2;
                    badVar = badVarProduce$default;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tg2Var = (tg2) this.a;
                badVar2 = (bad) this.c;
                try {
                    try {
                        opd.throwOnFailure(obj);
                    } catch (l e3) {
                        e = e3;
                        kv5.checkOwnership(e, tg2Var);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bad.a.cancel$default(badVar2, (CancellationException) null, 1, (Object) null);
                    throw th;
                }
            }
            bad.a.cancel$default(badVar2, (CancellationException) null, 1, (Object) null);
            return u1h.a;
        }
    }

    @k1b
    @o1d
    public static final <R, T> Object combineInternal(@dza dv5<? super R> dv5Var, @dza iu5<? extends T>[] iu5VarArr, @dza dm6<T[]> dm6Var, @dza an6<? super dv5<? super R>, ? super T[], ? super uy2<? super u1h>, ? extends Object> an6Var, @dza uy2<? super u1h> uy2Var) {
        Object objFlowScope = jv5.flowScope(new a(iu5VarArr, dm6Var, an6Var, dv5Var, null), uy2Var);
        return objFlowScope == w08.getCOROUTINE_SUSPENDED() ? objFlowScope : u1h.a;
    }

    @dza
    public static final <T1, T2, R> iu5<R> zipImpl(@dza iu5<? extends T1> iu5Var, @dza iu5<? extends T2> iu5Var2, @dza an6<? super T1, ? super T2, ? super uy2<? super R>, ? extends Object> an6Var) {
        return new b(iu5Var2, iu5Var, an6Var);
    }
}
