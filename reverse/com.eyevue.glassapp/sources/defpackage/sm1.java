package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class sm1<T> extends fs1<T> {

    @dza
    public final wm6<yvc<? super T>, uy2<? super u1h>, Object> e;

    @si3(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", i = {0}, l = {330}, m = "collectTo", n = {"scope"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ sm1<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sm1<T> sm1Var, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.c = sm1Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.c(null, this);
        }
    }

    public /* synthetic */ sm1(wm6 wm6Var, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(wm6Var, (i2 & 2) != 0 ? tr4.a : y03Var, (i2 & 4) != 0 ? -2 : i, (i2 & 8) != 0 ? pe1.SUSPEND : pe1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.fs1, defpackage.es1
    @k1b
    public Object c(@dza yvc<? super T> yvcVar, @dza uy2<? super u1h> uy2Var) {
        a aVar;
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
            aVar.a = yvcVar;
            aVar.d = 1;
            if (super.c(yvcVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            yvcVar = (yvc) aVar.a;
            opd.throwOnFailure(obj);
        }
        if (yvcVar.isClosedForSend()) {
            return u1h.a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    @Override // defpackage.fs1, defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new sm1(this.e, y03Var, i, pe1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sm1(@dza wm6<? super yvc<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(wm6Var, y03Var, i, pe1Var);
        this.e = wm6Var;
    }
}
