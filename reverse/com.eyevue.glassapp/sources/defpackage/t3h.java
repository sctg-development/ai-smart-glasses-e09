package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class t3h<T> implements kk8<T>, Serializable {

    @k1b
    public dm6<? extends T> a;

    @k1b
    public Object b;

    public t3h(@dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "initializer");
        this.a = dm6Var;
        this.b = tyg.a;
    }

    private final Object writeReplace() {
        return new cp7(getValue());
    }

    @Override // defpackage.kk8
    public T getValue() {
        if (this.b == tyg.a) {
            dm6<? extends T> dm6Var = this.a;
            t08.checkNotNull(dm6Var);
            this.b = dm6Var.invoke();
            this.a = null;
        }
        return (T) this.b;
    }

    @Override // defpackage.kk8
    public boolean isInitialized() {
        return this.b != tyg.a;
    }

    @dza
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
