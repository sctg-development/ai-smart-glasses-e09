package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g13 extends x0 implements yy2 {

    @dza
    public static final a b = new a(null);

    @l65
    public static final class a extends y0<yy2, g13> {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g13 _init_$lambda$0(y03.b bVar) {
            if (bVar instanceof g13) {
                return (g13) bVar;
            }
            return null;
        }

        private a() {
            super(yy2.s, new gm6() { // from class: f13
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return g13.a._init_$lambda$0((y03.b) obj);
                }
            });
        }
    }

    public g13() {
        super(yy2.s);
    }

    public static /* synthetic */ g13 limitedParallelism$default(g13 g13Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return g13Var.limitedParallelism(i, str);
    }

    /* JADX INFO: renamed from: dispatch */
    public abstract void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable);

    @sx7
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        mo4859dispatch(y03Var, runnable);
    }

    @Override // defpackage.x0, y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) yy2.a.get(this, cVar);
    }

    @Override // defpackage.yy2
    @dza
    public final <T> uy2<T> interceptContinuation(@dza uy2<? super T> uy2Var) {
        return new y74(this, uy2Var);
    }

    public boolean isDispatchNeeded(@dza y03 y03Var) {
        return true;
    }

    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return new et8(this, i, str);
    }

    @Override // defpackage.x0, y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return yy2.a.minusKey(this, cVar);
    }

    @qz3(level = uz3.ERROR, message = "Operator '+' on two CoroutineDispatcher objects is meaningless. CoroutineDispatcher is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The dispatcher to the right of `+` just replaces the dispatcher to the left.")
    @dza
    public final g13 plus(@dza g13 g13Var) {
        return g13Var;
    }

    @Override // defpackage.yy2
    public final void releaseInterceptedContinuation(@dza uy2<?> uy2Var) {
        t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((y74) uy2Var).release$kotlinx_coroutines_core();
    }

    @dza
    public String toString() {
        return aj3.getClassSimpleName(this) + '@' + aj3.getHexAddress(this);
    }

    @qz3(level = uz3.HIDDEN, message = "Deprecated for good. Override 'limitedParallelism(parallelism: Int, name: String?)' instead", replaceWith = @bkd(expression = "limitedParallelism(parallelism, null)", imports = {}))
    public /* synthetic */ g13 limitedParallelism(int i) {
        return limitedParallelism(i, null);
    }
}
