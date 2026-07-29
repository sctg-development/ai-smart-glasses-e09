package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public class ae<E> extends cs1<E> implements ce<E> {
    public ae(@dza y03 y03Var, @dza zr1<E> zr1Var, boolean z) {
        super(y03Var, zr1Var, false, z);
        i((s68) y03Var.get(s68.y));
    }

    @Override // defpackage.b78
    public boolean h(@dza Throwable th) {
        k13.handleCoroutineException(getContext(), th);
        return true;
    }

    @Override // defpackage.b78
    public void k(@k1b Throwable th) {
        zr1<E> zr1VarQ = q();
        CancellationException CancellationException = null;
        if (th != null) {
            CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (CancellationException == null) {
                CancellationException = pz4.CancellationException(aj3.getClassSimpleName(this) + " was cancelled", th);
            }
        }
        zr1VarQ.cancel(CancellationException);
    }
}
