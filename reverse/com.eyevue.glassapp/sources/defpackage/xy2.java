package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContinuationImpl.kt\nkotlin/coroutines/jvm/internal/ContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
@nxe(version = "1.3")
public abstract class xy2 extends wo0 {

    @k1b
    private final y03 _context;

    @k1b
    private transient uy2<Object> intercepted;

    public xy2(@k1b uy2<Object> uy2Var, @k1b y03 y03Var) {
        super(uy2Var);
        this._context = y03Var;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        y03 y03Var = this._context;
        t08.checkNotNull(y03Var);
        return y03Var;
    }

    @dza
    public final uy2<Object> intercepted() {
        uy2<Object> uy2VarInterceptContinuation = this.intercepted;
        if (uy2VarInterceptContinuation == null) {
            yy2 yy2Var = (yy2) getContext().get(yy2.s);
            if (yy2Var == null || (uy2VarInterceptContinuation = yy2Var.interceptContinuation(this)) == null) {
                uy2VarInterceptContinuation = this;
            }
            this.intercepted = uy2VarInterceptContinuation;
        }
        return uy2VarInterceptContinuation;
    }

    @Override // defpackage.wo0
    public void releaseIntercepted() {
        uy2<?> uy2Var = this.intercepted;
        if (uy2Var != null && uy2Var != this) {
            y03.b bVar = getContext().get(yy2.s);
            t08.checkNotNull(bVar);
            ((yy2) bVar).releaseInterceptedContinuation(uy2Var);
        }
        this.intercepted = wi2.a;
    }

    public xy2(@k1b uy2<Object> uy2Var) {
        this(uy2Var, uy2Var != null ? uy2Var.getContext() : null);
    }
}
