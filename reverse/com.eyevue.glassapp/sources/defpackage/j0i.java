package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class j0i {
    @k1b
    public static final Object yield(@dza uy2<? super u1h> uy2Var) {
        Object coroutine_suspended;
        y03 context = uy2Var.getContext();
        x68.ensureActive(context);
        uy2 uy2VarIntercepted = v08.intercepted(uy2Var);
        y74 y74Var = uy2VarIntercepted instanceof y74 ? (y74) uy2VarIntercepted : null;
        if (y74Var == null) {
            coroutine_suspended = u1h.a;
        } else {
            if (y74Var.d.isDispatchNeeded(context)) {
                y74Var.dispatchYield$kotlinx_coroutines_core(context, u1h.a);
            } else {
                i0i i0iVar = new i0i();
                y03 y03VarPlus = context.plus(i0iVar);
                u1h u1hVar = u1h.a;
                y74Var.dispatchYield$kotlinx_coroutines_core(y03VarPlus, u1hVar);
                coroutine_suspended = (!i0iVar.b || z74.yieldUndispatched(y74Var)) ? w08.getCOROUTINE_SUSPENDED() : u1hVar;
            }
            coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        }
        if (coroutine_suspended == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return coroutine_suspended == w08.getCOROUTINE_SUSPENDED() ? coroutine_suspended : u1h.a;
    }
}
