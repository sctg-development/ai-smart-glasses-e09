package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ldd<T> extends AtomicReference<T> implements o84 {
    private static final long serialVersionUID = 6537757548749041217L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ldd(T value) {
        super(value);
        Objects.requireNonNull(value, "value is null");
    }

    public abstract void a(@iya T value);

    @Override // defpackage.o84
    public final void dispose() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return get() == null;
    }
}
