package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class is1<S, T> extends es1<T> {

    @dza
    @cb8
    public final iu5<S> d;

    @si3(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<dv5<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ is1<S, T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(is1<S, T> is1Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = is1Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            return ((a) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                dv5<? super T> dv5Var = (dv5) this.b;
                is1<S, T> is1Var = this.c;
                this.a = 1;
                if (is1Var.g(dv5Var, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public is1(@dza iu5<? extends S> iu5Var, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(y03Var, i, pe1Var);
        this.d = iu5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object collectWithContextUndispatched(dv5<? super T> dv5Var, y03 y03Var, uy2<? super u1h> uy2Var) {
        return gs1.withContextUndispatched$default(y03Var, gs1.withUndispatchedContextCollector(dv5Var, uy2Var.getContext()), null, new a(this, null), uy2Var, 4, null);
    }

    public static /* synthetic */ <S, T> Object e(is1<S, T> is1Var, dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
        if (is1Var.b == -3) {
            y03 context = uy2Var.getContext();
            y03 y03VarNewCoroutineContext = d13.newCoroutineContext(context, is1Var.a);
            if (t08.areEqual(y03VarNewCoroutineContext, context)) {
                Object objG = is1Var.g(dv5Var, uy2Var);
                return objG == w08.getCOROUTINE_SUSPENDED() ? objG : u1h.a;
            }
            yy2.b bVar = yy2.s;
            if (t08.areEqual(y03VarNewCoroutineContext.get(bVar), context.get(bVar))) {
                Object objCollectWithContextUndispatched = is1Var.collectWithContextUndispatched(dv5Var, y03VarNewCoroutineContext, uy2Var);
                return objCollectWithContextUndispatched == w08.getCOROUTINE_SUSPENDED() ? objCollectWithContextUndispatched : u1h.a;
            }
        }
        Object objCollect = super.collect(dv5Var, uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    public static /* synthetic */ <S, T> Object f(is1<S, T> is1Var, yvc<? super T> yvcVar, uy2<? super u1h> uy2Var) {
        Object objG = is1Var.g(new wfe(yvcVar), uy2Var);
        return objG == w08.getCOROUTINE_SUSPENDED() ? objG : u1h.a;
    }

    @Override // defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        return f(this, yvcVar, uy2Var);
    }

    @Override // defpackage.es1, defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        return e(this, dv5Var, uy2Var);
    }

    @k1b
    public abstract Object g(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var);

    @Override // defpackage.es1
    @dza
    public String toString() {
        return this.d + " -> " + super.toString();
    }
}
