package defpackage;

import android.os.OutcomeReceiver;
import java.lang.Throwable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class az2<R, E extends Throwable> extends AtomicBoolean implements OutcomeReceiver {

    @dza
    public final uy2<R> a;

    /* JADX WARN: Multi-variable type inference failed */
    public az2(@dza uy2<? super R> uy2Var) {
        super(false);
        this.a = uy2Var;
    }

    public void onError(@dza E e) {
        if (compareAndSet(false, true)) {
            uy2<R> uy2Var = this.a;
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(e)));
        }
    }

    public void onResult(R r) {
        if (compareAndSet(false, true)) {
            uy2<R> uy2Var = this.a;
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(r));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @dza
    public String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
