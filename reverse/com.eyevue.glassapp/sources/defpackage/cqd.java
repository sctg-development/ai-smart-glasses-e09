package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class cqd {
    private cqd() {
    }

    public static <TInput, TResult, TException extends Throwable> TResult retry(int i, TInput tinput, xm6<TInput, TResult, TException> xm6Var, oqd<TInput, TResult> oqdVar) throws Throwable {
        TResult tresultApply;
        if (i < 1) {
            return xm6Var.apply(tinput);
        }
        do {
            tresultApply = xm6Var.apply(tinput);
            tinput = oqdVar.shouldRetry(tinput, tresultApply);
            if (tinput == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return tresultApply;
    }
}
