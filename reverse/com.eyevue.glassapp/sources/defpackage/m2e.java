package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public final class m2e<T> implements kk8<T>, Serializable {

    @dza
    public static final a d = new a(null);
    public static final AtomicReferenceFieldUpdater<m2e<?>, Object> e = AtomicReferenceFieldUpdater.newUpdater(m2e.class, Object.class, tqh.r);

    @k1b
    public volatile dm6<? extends T> a;

    @k1b
    public volatile Object b;

    @dza
    public final Object c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public m2e(@dza dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "initializer");
        this.a = dm6Var;
        tyg tygVar = tyg.a;
        this.b = tygVar;
        this.c = tygVar;
    }

    private static /* synthetic */ void getFinal$annotations() {
    }

    private final Object writeReplace() {
        return new cp7(getValue());
    }

    @Override // defpackage.kk8
    public T getValue() {
        T t = (T) this.b;
        tyg tygVar = tyg.a;
        if (t != tygVar) {
            return t;
        }
        dm6<? extends T> dm6Var = this.a;
        if (dm6Var != null) {
            T tInvoke = dm6Var.invoke();
            if (j4.a(e, this, tygVar, tInvoke)) {
                this.a = null;
                return tInvoke;
            }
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
