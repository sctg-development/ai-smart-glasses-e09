package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class mdd<T> extends AtomicReference<T> implements p84 {
    private static final long serialVersionUID = 6537757548749041217L;

    public mdd(T t) {
        super(d3b.requireNonNull(t, "value is null"));
    }

    public abstract void a(@hya T t);

    @Override // defpackage.p84
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return get() == null;
    }
}
