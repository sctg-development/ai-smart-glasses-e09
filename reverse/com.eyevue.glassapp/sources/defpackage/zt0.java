package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zt0<T> extends AtomicLong implements r5d<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // defpackage.exe
    public final boolean offer(T e) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.exe
    public final boolean offer(T v1, T v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
