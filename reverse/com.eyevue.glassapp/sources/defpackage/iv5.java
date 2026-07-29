package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class iv5<T> extends c8e<T> {
    public iv5(@dza y03 y03Var, @dza uy2<? super T> uy2Var) {
        super(y03Var, uy2Var);
    }

    @Override // defpackage.b78
    public boolean childCancelled(@dza Throwable th) {
        if (th instanceof qw1) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th);
    }
}
