package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n204#1,4:270\n225#1:274\n204#1,4:275\n225#1:279\n*S KotlinDebug\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n130#1:270,4\n130#1:274\n165#1:275,4\n165#1:279\n*E\n"})
public class v08 {

    public static final class a extends ipd {
        public int a;
        public final /* synthetic */ gm6<uy2<? super T>, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(uy2<? super T> uy2Var, gm6<? super uy2<? super T>, ? extends Object> gm6Var) {
            super(uy2Var);
            this.b = gm6Var;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to v08$a for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public java.lang.Object invokeSuspend(java.lang.Object r3) {
            /*
                r2 = this;
                int r0 = r2.a
                r1 = 1
                if (r0 == 0) goto L16
                if (r0 != r1) goto Le
                r0 = 2
                r2.a = r0
                defpackage.opd.throwOnFailure(r3)
                goto L21
            Le:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "This coroutine had already completed"
                r3.<init>(r0)
                throw r3
            L16:
                r2.a = r1
                defpackage.opd.throwOnFailure(r3)
                gm6<uy2<? super T>, java.lang.Object> r3 = r2.b
                java.lang.Object r3 = r3.invoke(r2)
            L21:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: v08.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends xy2 {
        public int a;
        public final /* synthetic */ gm6<uy2<? super T>, Object> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(uy2<? super T> uy2Var, y03 y03Var, gm6<? super uy2<? super T>, ? extends Object> gm6Var) {
            super(uy2Var, y03Var);
            this.b = gm6Var;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to v08$b for r2v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public java.lang.Object invokeSuspend(java.lang.Object r3) {
            /*
                r2 = this;
                int r0 = r2.a
                r1 = 1
                if (r0 == 0) goto L16
                if (r0 != r1) goto Le
                r0 = 2
                r2.a = r0
                defpackage.opd.throwOnFailure(r3)
                goto L21
            Le:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r0 = "This coroutine had already completed"
                r3.<init>(r0)
                throw r3
            L16:
                r2.a = r1
                defpackage.opd.throwOnFailure(r3)
                gm6<uy2<? super T>, java.lang.Object> r3 = r2.b
                java.lang.Object r3 = r3.invoke(r2)
            L21:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: v08.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @p9f({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,222:1\n131#2:223\n*E\n"})
    public static final class c extends ipd {
        public int a;
        public final /* synthetic */ gm6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(uy2 uy2Var, gm6 gm6Var) {
            super(uy2Var);
            this.b = gm6Var;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                opd.throwOnFailure(obj);
                t08.checkNotNull(this.b, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((gm6) kug.beforeCheckcastToFunctionOfArity(this.b, 1)).invoke(this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.a = 2;
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    @p9f({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,240:1\n131#2:241\n*E\n"})
    public static final class d extends xy2 {
        public int a;
        public final /* synthetic */ gm6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(uy2 uy2Var, y03 y03Var, gm6 gm6Var) {
            super(uy2Var, y03Var);
            this.b = gm6Var;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                opd.throwOnFailure(obj);
                t08.checkNotNull(this.b, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((gm6) kug.beforeCheckcastToFunctionOfArity(this.b, 1)).invoke(this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.a = 2;
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    @p9f({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,222:1\n166#2:223\n*E\n"})
    public static final class e extends ipd {
        public int a;
        public final /* synthetic */ wm6 b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(uy2 uy2Var, wm6 wm6Var, Object obj) {
            super(uy2Var);
            this.b = wm6Var;
            this.c = obj;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                opd.throwOnFailure(obj);
                t08.checkNotNull(this.b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((wm6) kug.beforeCheckcastToFunctionOfArity(this.b, 2)).invoke(this.c, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.a = 2;
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    @p9f({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,240:1\n166#2:241\n*E\n"})
    public static final class f extends xy2 {
        public int a;
        public final /* synthetic */ wm6 b;
        public final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(uy2 uy2Var, y03 y03Var, wm6 wm6Var, Object obj) {
            super(uy2Var, y03Var);
            this.b = wm6Var;
            this.c = obj;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            int i = this.a;
            if (i == 0) {
                this.a = 1;
                opd.throwOnFailure(obj);
                t08.checkNotNull(this.b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((wm6) kug.beforeCheckcastToFunctionOfArity(this.b, 2)).invoke(this.c, this);
            }
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.a = 2;
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    public static final class g extends ipd {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(uy2<? super T> uy2Var) {
            super(uy2Var);
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    public static final class h extends xy2 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(uy2<? super T> uy2Var, y03 y03Var) {
            super(uy2Var, y03Var);
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // defpackage.wo0
        public Object invokeSuspend(Object obj) {
            opd.throwOnFailure(obj);
            return obj;
        }
    }

    @nxe(version = "1.3")
    private static final <T> uy2<u1h> createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(uy2<? super T> uy2Var, gm6<? super uy2<? super T>, ? extends Object> gm6Var) {
        y03 context = uy2Var.getContext();
        return context == tr4.a ? new a(uy2Var, gm6Var) : new b(uy2Var, context, gm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.3")
    public static <T> uy2<u1h> createCoroutineUnintercepted(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(gm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        uy2<?> uy2VarProbeCoroutineCreated = zi3.probeCoroutineCreated(uy2Var);
        if (gm6Var instanceof wo0) {
            return ((wo0) gm6Var).create(uy2VarProbeCoroutineCreated);
        }
        y03 context = uy2VarProbeCoroutineCreated.getContext();
        return context == tr4.a ? new c(uy2VarProbeCoroutineCreated, gm6Var) : new d(uy2VarProbeCoroutineCreated, context, gm6Var);
    }

    private static final <T> uy2<T> createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(uy2<? super T> uy2Var) {
        y03 context = uy2Var.getContext();
        return context == tr4.a ? new g(uy2Var) : new h(uy2Var, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.3")
    public static <T> uy2<T> intercepted(@dza uy2<? super T> uy2Var) {
        uy2<T> uy2Var2;
        t08.checkNotNullParameter(uy2Var, "<this>");
        xy2 xy2Var = uy2Var instanceof xy2 ? (xy2) uy2Var : null;
        return (xy2Var == null || (uy2Var2 = (uy2<T>) xy2Var.intercepted()) == null) ? uy2Var : uy2Var2;
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> Object startCoroutineUninterceptedOrReturn(gm6<? super uy2<? super T>, ? extends Object> gm6Var, uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(gm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return !(gm6Var instanceof wo0) ? wrapWithContinuationImpl(gm6Var, uy2Var) : ((gm6) kug.beforeCheckcastToFunctionOfArity(gm6Var, 1)).invoke(uy2Var);
    }

    @k1b
    @o1d
    public static final <T> Object wrapWithContinuationImpl(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(gm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return ((gm6) kug.beforeCheckcastToFunctionOfArity(gm6Var, 1)).invoke(createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(zi3.probeCoroutineCreated(uy2Var)));
    }

    @bq7
    @nxe(version = "1.3")
    private static final <R, T> Object startCoroutineUninterceptedOrReturn(wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(wm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return !(wm6Var instanceof wo0) ? wrapWithContinuationImpl(wm6Var, r, uy2Var) : ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(r, uy2Var);
    }

    @k1b
    @o1d
    public static <R, T> Object wrapWithContinuationImpl(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(wm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(r, createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(zi3.probeCoroutineCreated(uy2Var)));
    }

    @bq7
    private static final <R, P, T> Object startCoroutineUninterceptedOrReturn(an6<? super R, ? super P, ? super uy2<? super T>, ? extends Object> an6Var, R r, P p, uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(an6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return !(an6Var instanceof wo0) ? wrapWithContinuationImpl(an6Var, r, p, uy2Var) : ((an6) kug.beforeCheckcastToFunctionOfArity(an6Var, 3)).invoke(r, p, uy2Var);
    }

    @k1b
    @o1d
    public static <R, P, T> Object wrapWithContinuationImpl(@dza an6<? super R, ? super P, ? super uy2<? super T>, ? extends Object> an6Var, R r, P p, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(an6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        return ((an6) kug.beforeCheckcastToFunctionOfArity(an6Var, 3)).invoke(r, p, createSimpleCoroutineForSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt(zi3.probeCoroutineCreated(uy2Var)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.3")
    public static <R, T> uy2<u1h> createCoroutineUnintercepted(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        t08.checkNotNullParameter(wm6Var, "<this>");
        t08.checkNotNullParameter(uy2Var, "completion");
        uy2<?> uy2VarProbeCoroutineCreated = zi3.probeCoroutineCreated(uy2Var);
        if (wm6Var instanceof wo0) {
            return ((wo0) wm6Var).create(r, uy2VarProbeCoroutineCreated);
        }
        y03 context = uy2VarProbeCoroutineCreated.getContext();
        if (context == tr4.a) {
            return new e(uy2VarProbeCoroutineCreated, wm6Var, r);
        }
        return new f(uy2VarProbeCoroutineCreated, context, wm6Var, r);
    }
}
