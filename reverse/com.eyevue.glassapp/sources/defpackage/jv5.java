package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFlowCoroutine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,59:1\n105#2:60\n*S KotlinDebug\n*F\n+ 1 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n*L\n46#1:60\n*E\n"})
public final class jv5 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 FlowCoroutine.kt\nkotlinx/coroutines/flow/internal/FlowCoroutineKt\n*L\n1#1,108:1\n47#2,2:109\n*E\n"})
    public static final class a<R> implements iu5<R> {
        public final /* synthetic */ an6 a;

        public a(an6 an6Var) {
            this.a = an6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super R> dv5Var, uy2<? super u1h> uy2Var) {
            Object objFlowScope = jv5.flowScope(new b(this.a, dv5Var, null), uy2Var);
            return objFlowScope == w08.getCOROUTINE_SUSPENDED() ? objFlowScope : u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", f = "FlowCoroutine.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ an6<r13, dv5<? super R>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ dv5<R> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(an6<? super r13, ? super dv5<? super R>, ? super uy2<? super u1h>, ? extends Object> an6Var, dv5<? super R> dv5Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = an6Var;
            this.d = dv5Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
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
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                an6<r13, dv5<? super R>, uy2<? super u1h>, Object> an6Var = this.c;
                Object obj2 = this.d;
                this.a = 1;
                if (an6Var.invoke(r13Var, obj2, this) == coroutine_suspended) {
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

    @k1b
    public static final <R> Object flowScope(@lf1 @dza wm6<? super r13, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        iv5 iv5Var = new iv5(uy2Var.getContext(), uy2Var);
        Object objStartUndispatchedOrReturn = y0h.startUndispatchedOrReturn(iv5Var, iv5Var, wm6Var);
        if (objStartUndispatchedOrReturn == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return objStartUndispatchedOrReturn;
    }

    @dza
    public static final <R> iu5<R> scopedFlow(@lf1 @dza an6<? super r13, ? super dv5<? super R>, ? super uy2<? super u1h>, ? extends Object> an6Var) {
        return new a(an6Var);
    }
}
