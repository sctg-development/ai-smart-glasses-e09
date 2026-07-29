package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDispatchedTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,208:1\n1#2:209\n103#3,10:210\n114#3,2:224\n206#4:220\n207#4:223\n57#5,2:221\n*S KotlinDebug\n*F\n+ 1 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTask\n*L\n83#1:210,10\n83#1:224,2\n96#1:220\n96#1:223\n96#1:221,2\n*E\n"})
public abstract class b84<T> extends nyf {

    @cb8
    public int c;

    public b84(int i) {
        this.c = i;
    }

    public void cancelCompletedResult$kotlinx_coroutines_core(@k1b Object obj, @dza Throwable th) {
    }

    @dza
    public abstract uy2<T> getDelegate$kotlinx_coroutines_core();

    @k1b
    public Throwable getExceptionalResult$kotlinx_coroutines_core(@k1b Object obj) {
        xi2 xi2Var = obj instanceof xi2 ? (xi2) obj : null;
        if (xi2Var != null) {
            return xi2Var.a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@k1b Object obj) {
        return obj;
    }

    public final void handleFatalException$kotlinx_coroutines_core(@dza Throwable th) {
        k13.handleCoroutineException(getDelegate$kotlinx_coroutines_core().getContext(), new w13("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            uy2<T> delegate$kotlinx_coroutines_core = getDelegate$kotlinx_coroutines_core();
            t08.checkNotNull(delegate$kotlinx_coroutines_core, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            y74 y74Var = (y74) delegate$kotlinx_coroutines_core;
            uy2<T> uy2Var = y74Var.e;
            Object obj = y74Var.m;
            y03 context = uy2Var.getContext();
            Object objUpdateThreadContext = m8g.updateThreadContext(context, obj);
            s68 s68Var = null;
            x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var, context, objUpdateThreadContext) : null;
            try {
                y03 context2 = uy2Var.getContext();
                Object objTakeState$kotlinx_coroutines_core = takeState$kotlinx_coroutines_core();
                Throwable exceptionalResult$kotlinx_coroutines_core = getExceptionalResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core);
                if (exceptionalResult$kotlinx_coroutines_core == null && c84.isCancellableMode(this.c)) {
                    s68Var = (s68) context2.get(s68.y);
                }
                if (s68Var != null && !s68Var.isActive()) {
                    CancellationException cancellationException = s68Var.getCancellationException();
                    cancelCompletedResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core, cancellationException);
                    lpd.a aVar = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(cancellationException)));
                } else if (exceptionalResult$kotlinx_coroutines_core != null) {
                    lpd.a aVar2 = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(exceptionalResult$kotlinx_coroutines_core)));
                } else {
                    lpd.a aVar3 = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(getSuccessfulResult$kotlinx_coroutines_core(objTakeState$kotlinx_coroutines_core)));
                }
                u1h u1hVar = u1h.a;
            } finally {
                if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                    m8g.restoreThreadContext(context, objUpdateThreadContext);
                }
            }
        } catch (Throwable th) {
            handleFatalException$kotlinx_coroutines_core(th);
        }
    }

    @k1b
    public abstract Object takeState$kotlinx_coroutines_core();
}
