package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class cp7<T> implements kk8<T>, Serializable {
    public final T a;

    public cp7(T t) {
        this.a = t;
    }

    @Override // defpackage.kk8
    public T getValue() {
        return this.a;
    }

    @Override // defpackage.kk8
    public boolean isInitialized() {
        return true;
    }

    @dza
    public String toString() {
        return String.valueOf(getValue());
    }
}
