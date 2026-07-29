package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class a0h<R> extends b0h<R> {

    @dza
    public final mo1<R> C;

    @si3(c = "kotlinx.coroutines.selects.UnbiasedSelectBuilderImpl$initSelectResult$1", f = "SelectOld.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ a0h<R> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(a0h<R> a0hVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = a0hVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new a(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    a0h<R> a0hVar = this.b;
                    this.a = 1;
                    obj = a0hVar.doSelect(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                vce.resumeUndispatched(this.b.C, obj);
                return u1h.a;
            } catch (Throwable th) {
                vce.resumeUndispatchedWithException(this.b.C, th);
                return u1h.a;
            }
        }
    }

    public a0h(@dza uy2<? super R> uy2Var) {
        super(uy2Var.getContext());
        this.C = new mo1<>(v08.intercepted(uy2Var), 1);
    }

    @o1d
    public final void handleBuilderException(@dza Throwable th) {
        mo1<R> mo1Var = this.C;
        lpd.a aVar = lpd.b;
        mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
    }

    @k1b
    @o1d
    public final Object initSelectResult() {
        if (this.C.isCompleted()) {
            return this.C.getResult();
        }
        of1.launch$default(s13.CoroutineScope(getContext()), null, v13.UNDISPATCHED, new a(this, null), 1, null);
        return this.C.getResult();
    }
}
