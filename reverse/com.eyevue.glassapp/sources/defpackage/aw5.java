package defpackage;

import java.util.concurrent.CancellationException;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,220:1\n105#2:221\n105#2:223\n1#3:222\n159#4:224\n*S KotlinDebug\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n54#1:221\n128#1:223\n217#1:224\n*E\n"})
public final /* synthetic */ class aw5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n55#2,3:109\n*E\n"})
    public static final class a<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;
        public final /* synthetic */ an6 b;

        /* JADX INFO: renamed from: aw5$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0}, l = {109, BuiltinOperator.RANK}, m = "collect", n = {"this", "$this$catch_u24lambda_u240"}, s = {"L$0", "L$1"})
        public static final class C0194a extends xy2 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public Object e;

            public C0194a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(iu5 iu5Var, an6 an6Var) {
            this.a = iu5Var;
            this.b = an6Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) throws Throwable {
            C0194a c0194a;
            a<T> aVar;
            if (uy2Var instanceof C0194a) {
                c0194a = (C0194a) uy2Var;
                int i = c0194a.b;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0194a.b = i - Integer.MIN_VALUE;
                } else {
                    c0194a = new C0194a(uy2Var);
                }
            } else {
                c0194a = new C0194a(uy2Var);
            }
            Object objCatchImpl = c0194a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0194a.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    dv5Var = (dv5) c0194a.e;
                    aVar = (a) c0194a.d;
                    opd.throwOnFailure(objCatchImpl);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(objCatchImpl);
                }
                return u1h.a;
            }
            opd.throwOnFailure(objCatchImpl);
            iu5 iu5Var = this.a;
            c0194a.d = this;
            c0194a.e = dv5Var;
            c0194a.b = 1;
            objCatchImpl = mv5.catchImpl(iu5Var, dv5Var, c0194a);
            if (objCatchImpl == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = this;
            Throwable th = (Throwable) objCatchImpl;
            if (th != null) {
                an6 an6Var = aVar.b;
                c0194a.d = null;
                c0194a.e = null;
                c0194a.b = 2;
                wp7.mark(6);
                Object objInvoke = an6Var.invoke(dv5Var, th, c0194a);
                wp7.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {152}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
    public static final class b<T> extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int c;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return mv5.catchImpl(null, null, this);
        }
    }

    public static final class c<T> implements dv5 {
        public final /* synthetic */ dv5<T> a;
        public final /* synthetic */ gdd.h<Throwable> b;

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", i = {0}, l = {154}, m = "emit", n = {"this"}, s = {"L$0"})
        public static final class a extends xy2 {
            public Object a;
            public /* synthetic */ Object b;
            public final /* synthetic */ c<T> c;
            public int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(c<? super T> cVar, uy2<? super a> uy2Var) {
                super(uy2Var);
                this.c = cVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.b = obj;
                this.d |= Integer.MIN_VALUE;
                return this.c.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(dv5<? super T> dv5Var, gdd.h<Throwable> hVar) {
            this.a = dv5Var;
            this.b = hVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) throws Throwable {
            a aVar;
            c<T> cVar;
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
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.a;
                try {
                    opd.throwOnFailure(obj);
                    return u1h.a;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:297)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof aw5.c.a
                    if (r0 == 0) goto L13
                    r0 = r6
                    aw5$c$a r0 = (aw5.c.a) r0
                    int r1 = r0.d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.d = r1
                    goto L18
                L13:
                    aw5$c$a r0 = new aw5$c$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.b
                    java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r2 = r0.d
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.a
                    aw5$c r5 = (aw5.c) r5
                    defpackage.opd.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2d
                    goto L47
                L2d:
                    r6 = move-exception
                    goto L4c
                L2f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L37:
                    defpackage.opd.throwOnFailure(r6)
                    dv5<T> r6 = r4.a     // Catch: java.lang.Throwable -> L4a
                    r0.a = r4     // Catch: java.lang.Throwable -> L4a
                    r0.d = r3     // Catch: java.lang.Throwable -> L4a
                    java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L4a
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    u1h r5 = defpackage.u1h.a
                    return r5
                L4a:
                    r6 = move-exception
                    r5 = r4
                L4c:
                    gdd$h<java.lang.Throwable> r5 = r5.b
                    r5.a = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: aw5.c.emit(java.lang.Object, uy2):java.lang.Object");
            }
        }

        @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$1", f = "Errors.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends yrf implements wm6<Throwable, uy2<? super Boolean>, Object> {
            public int a;

            public d(uy2<? super d> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new d(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return fb1.boxBoolean(true);
            }

            @Override // defpackage.wm6
            public final Object invoke(Throwable th, uy2<? super Boolean> uy2Var) {
                return ((d) create(th, uy2Var)).invokeSuspend(u1h.a);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
        public static final class e<T> extends yrf implements en6<dv5<? super T>, Throwable, Long, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ long c;
            public final /* synthetic */ long d;
            public final /* synthetic */ wm6<Throwable, uy2<? super Boolean>, Object> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(long j, wm6<? super Throwable, ? super uy2<? super Boolean>, ? extends Object> wm6Var, uy2<? super e> uy2Var) {
                super(4, uy2Var);
                this.d = j;
                this.e = wm6Var;
            }

            public final Object invoke(dv5<? super T> dv5Var, Throwable th, long j, uy2<? super Boolean> uy2Var) {
                e eVar = new e(this.d, this.e, uy2Var);
                eVar.b = th;
                eVar.c = j;
                return eVar.invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x003a  */
            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    Throwable th = (Throwable) this.b;
                    if (this.c < this.d) {
                        wm6<Throwable, uy2<? super Boolean>, Object> wm6Var = this.e;
                        this.a = 1;
                        obj = wm6Var.invoke(th, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return fb1.boxBoolean(z);
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                boolean z = ((Boolean) obj).booleanValue();
                return fb1.boxBoolean(z);
            }

            @Override // defpackage.en6
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th, Long l, uy2<? super Boolean> uy2Var) {
                return invoke((dv5) obj, th, l.longValue(), uy2Var);
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n129#2,15:109\n*E\n"})
        public static final class f<T> implements iu5<T> {
            public final /* synthetic */ iu5 a;
            public final /* synthetic */ en6 b;

            @si3(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {113, BuiltinOperator.MATRIX_SET_DIAG}, m = "collect", n = {"this", "$this$retryWhen_u24lambda_u242", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u242", "cause", "attempt"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
            public static final class a extends xy2 {
                public int C;
                public /* synthetic */ Object a;
                public int b;
                public Object d;
                public Object e;
                public Object f;
                public long m;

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

            public f(iu5 iu5Var, en6 en6Var) {
                this.a = iu5Var;
                this.b = en6Var;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x006e A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:20:0x006f  */
            /* JADX WARN: Code duplicated, block: B:23:0x0078  */
            /* JADX WARN: Code duplicated, block: B:25:0x0096 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:26:0x0097  */
            /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.iu5
            public java.lang.Object collect(defpackage.dv5<? super T> r12, defpackage.uy2<? super defpackage.u1h> r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof aw5.f.a
                    if (r0 == 0) goto L13
                    r0 = r13
                    aw5$f$a r0 = (aw5.f.a) r0
                    int r1 = r0.b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.b = r1
                    goto L18
                L13:
                    aw5$f$a r0 = new aw5$f$a
                    r0.<init>(r13)
                L18:
                    java.lang.Object r13 = r0.a
                    java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r2 = r0.b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L52
                    if (r2 == r4) goto L42
                    if (r2 != r3) goto L3a
                    long r5 = r0.m
                    java.lang.Object r12 = r0.f
                    java.lang.Throwable r12 = (java.lang.Throwable) r12
                    java.lang.Object r2 = r0.e
                    dv5 r2 = (defpackage.dv5) r2
                    java.lang.Object r7 = r0.d
                    aw5$f r7 = (aw5.f) r7
                    defpackage.opd.throwOnFailure(r13)
                    goto L9a
                L3a:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L42:
                    int r12 = r0.C
                    long r5 = r0.m
                    java.lang.Object r2 = r0.e
                    dv5 r2 = (defpackage.dv5) r2
                    java.lang.Object r7 = r0.d
                    aw5$f r7 = (aw5.f) r7
                    defpackage.opd.throwOnFailure(r13)
                    goto L74
                L52:
                    defpackage.opd.throwOnFailure(r13)
                    r5 = 0
                    r13 = r11
                L58:
                    iu5 r2 = r13.a
                    r0.d = r13
                    r0.e = r12
                    r7 = 0
                    r0.f = r7
                    r0.m = r5
                    r7 = 0
                    r0.C = r7
                    r0.b = r4
                    java.lang.Object r2 = defpackage.mv5.catchImpl(r2, r12, r0)
                    if (r2 != r1) goto L6f
                    return r1
                L6f:
                    r10 = r2
                    r2 = r12
                    r12 = r7
                    r7 = r13
                    r13 = r10
                L74:
                    java.lang.Throwable r13 = (java.lang.Throwable) r13
                    if (r13 == 0) goto La6
                    en6 r12 = r7.b
                    java.lang.Long r8 = defpackage.fb1.boxLong(r5)
                    r0.d = r7
                    r0.e = r2
                    r0.f = r13
                    r0.m = r5
                    r0.b = r3
                    r9 = 6
                    defpackage.wp7.mark(r9)
                    java.lang.Object r12 = r12.invoke(r2, r13, r8, r0)
                    r8 = 7
                    defpackage.wp7.mark(r8)
                    if (r12 != r1) goto L97
                    return r1
                L97:
                    r10 = r13
                    r13 = r12
                    r12 = r10
                L9a:
                    java.lang.Boolean r13 = (java.lang.Boolean) r13
                    boolean r13 = r13.booleanValue()
                    if (r13 == 0) goto La8
                    r12 = 1
                    long r5 = r5 + r12
                    r12 = r4
                La6:
                    r13 = r7
                    goto La9
                La8:
                    throw r12
                La9:
                    if (r12 != 0) goto Lae
                    u1h r12 = defpackage.u1h.a
                    return r12
                Lae:
                    r12 = r2
                    goto L58
                */
                throw new UnsupportedOperationException("Method not decompiled: aw5.f.collect(dv5, uy2):java.lang.Object");
            }
        }

        @dza
        /* JADX INFO: renamed from: catch, reason: not valid java name */
        public static final <T> iu5<T> m794catch(@dza iu5<? extends T> iu5Var, @dza an6<? super dv5<? super T>, ? super Throwable, ? super uy2<? super u1h>, ? extends Object> an6Var) {
            return new a(iu5Var, an6Var);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @k1b
        public static final <T> Object catchImpl(@dza iu5<? extends T> iu5Var, @dza dv5<? super T> dv5Var, @dza uy2<? super Throwable> uy2Var) throws Throwable {
            b bVar;
            gdd.h hVar;
            if (uy2Var instanceof b) {
                bVar = (b) uy2Var;
                int i = bVar.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    bVar.c = i - Integer.MIN_VALUE;
                } else {
                    bVar = new b(uy2Var);
                }
            } else {
                bVar = new b(uy2Var);
            }
            Object obj = bVar.b;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = bVar.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                gdd.h hVar2 = new gdd.h();
                try {
                    dv5<? super Object> cVar = new c<>(dv5Var, hVar2);
                    bVar.a = hVar2;
                    bVar.c = 1;
                    if (iu5Var.collect(cVar, bVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    hVar = hVar2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (gdd.h) bVar.a;
                try {
                    opd.throwOnFailure(obj);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Throwable th3 = (Throwable) hVar.a;
            if (isSameExceptionAs$FlowKt__ErrorsKt(th, th3) || isCancellationCause$FlowKt__ErrorsKt(th, bVar.getContext())) {
                throw th;
            }
            if (th3 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                rz4.addSuppressed(th3, th);
                throw th3;
            }
            rz4.addSuppressed(th, th3);
            throw th;
        }

        private static final boolean isCancellationCause$FlowKt__ErrorsKt(Throwable th, y03 y03Var) {
            s68 s68Var = (s68) y03Var.get(s68.y);
            if (s68Var == null || !s68Var.isCancelled()) {
                return false;
            }
            return isSameExceptionAs$FlowKt__ErrorsKt(th, s68Var.getCancellationException());
        }

        private static final boolean isSameExceptionAs$FlowKt__ErrorsKt(Throwable th, Throwable th2) {
            return th2 != null && t08.areEqual(th2, th);
        }

        @dza
        public static final <T> iu5<T> retry(@dza iu5<? extends T> iu5Var, long j, @dza wm6<? super Throwable, ? super uy2<? super Boolean>, ? extends Object> wm6Var) {
            if (j > 0) {
                return mv5.retryWhen(iu5Var, new e(j, wm6Var, null));
            }
            throw new IllegalArgumentException(("Expected positive amount of retries, but had " + j).toString());
        }

        public static /* synthetic */ iu5 retry$default(iu5 iu5Var, long j, wm6 wm6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                j = Long.MAX_VALUE;
            }
            if ((i & 2) != 0) {
                wm6Var = new d(null);
            }
            return mv5.retry(iu5Var, j, wm6Var);
        }

        @dza
        public static final <T> iu5<T> retryWhen(@dza iu5<? extends T> iu5Var, @dza en6<? super dv5<? super T>, ? super Throwable, ? super Long, ? super uy2<? super Boolean>, ? extends Object> en6Var) {
            return new f(iu5Var, en6Var);
        }
    }
