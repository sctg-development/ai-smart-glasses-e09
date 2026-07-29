package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class nt0<T> extends AtomicInteger implements j4d<T> {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // defpackage.exe
    public final boolean offer(T e) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // defpackage.exe
    public final boolean offer(T v1, T v2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
