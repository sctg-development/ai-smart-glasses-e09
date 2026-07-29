package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class yf2 extends he2 {
    public final sqf<? extends Throwable> a;

    public yf2(sqf<? extends Throwable> errorSupplier) {
        this.a = errorSupplier;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        try {
            Throwable th = this.a.get();
            Objects.requireNonNull(th, "The error returned is null");
            th = th;
        } catch (Throwable th2) {
            th = th2;
            fz4.throwIfFatal(th);
        }
        ur4.error(th, observer);
    }
}
