package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nShare.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,425:1\n326#2:426\n*S KotlinDebug\n*F\n+ 1 Share.kt\nkotlinx/coroutines/flow/SubscribedFlowCollector\n*L\n416#1:426\n*E\n"})
public final class iof<T> implements dv5<T> {

    @dza
    public final dv5<T> a;

    @dza
    public final wm6<dv5<? super T>, uy2<? super u1h>, Object> b;

    @si3(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", i = {0, 0}, l = {418, svg.c.t}, m = "onSubscription", n = {"this", "safeCollector"}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ iof<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(iof<T> iofVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.d = iofVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.onSubscription(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public iof(@dza dv5<? super T> dv5Var, @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.a = dv5Var;
        this.b = wm6Var;
    }

    @Override // defpackage.dv5
    @k1b
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        return this.a.emit(t, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [y1e] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    @k1b
    public final Object onSubscription(@dza uy2<? super u1h> uy2Var) {
        a aVar;
        y1e y1eVar;
        iof<T> iofVar;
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
        ?? r2 = aVar.e;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    y1eVar = (y1e) aVar.b;
                    iofVar = (iof) aVar.a;
                    opd.throwOnFailure(obj);
                } else {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            y1eVar = new y1e(this.a, aVar.getContext());
            wm6<dv5<? super T>, uy2<? super u1h>, Object> wm6Var = this.b;
            aVar.a = this;
            aVar.b = y1eVar;
            aVar.e = 1;
            if (wm6Var.invoke(y1eVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iofVar = this;
            y1eVar.releaseIntercepted();
            dv5<T> dv5Var = iofVar.a;
            r2 = dv5Var instanceof iof;
            if (r2 == 0) {
                return u1h.a;
            }
            aVar.a = null;
            aVar.b = null;
            aVar.e = 2;
            if (((iof) dv5Var).onSubscription(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        } catch (Throwable th) {
            r2.releaseIntercepted();
            throw th;
        }
    }
}
