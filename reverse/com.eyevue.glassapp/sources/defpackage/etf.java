package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class etf<T> implements kk8<T>, Serializable {

    @k1b
    public dm6<? extends T> a;

    @k1b
    public volatile Object b;

    @dza
    public final Object c;

    public etf(@dza dm6<? extends T> dm6Var, @k1b Object obj) {
        t08.checkNotNullParameter(dm6Var, "initializer");
        this.a = dm6Var;
        this.b = tyg.a;
        this.c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new cp7(getValue());
    }

    @Override // defpackage.kk8
    public T getValue() {
        T tInvoke;
        T t = (T) this.b;
        tyg tygVar = tyg.a;
        if (t != tygVar) {
            return t;
        }
        synchronized (this.c) {
            tInvoke = (T) this.b;
            if (tInvoke == tygVar) {
                dm6<? extends T> dm6Var = this.a;
                t08.checkNotNull(dm6Var);
                tInvoke = dm6Var.invoke();
                this.b = tInvoke;
                this.a = null;
            }
        }
        return tInvoke;
    }

    @Override // defpackage.kk8
    public boolean isInitialized() {
        return this.b != tyg.a;
    }

    @dza
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ etf(dm6 dm6Var, Object obj, int i, oo3 oo3Var) {
        this(dm6Var, (i & 2) != 0 ? null : obj);
    }
}
