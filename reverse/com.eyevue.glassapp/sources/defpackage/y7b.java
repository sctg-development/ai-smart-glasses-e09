package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class y7b<T> extends uq0 implements Serializable {
    static final long serialVersionUID = 1;
    public T b;

    public y7b(T t) {
        this.b = t;
    }

    @l1b
    public T get() {
        return this.b;
    }

    public void set(T t) {
        if (t != this.b) {
            this.b = t;
            notifyChange();
        }
    }

    public y7b() {
    }

    public y7b(a4b... a4bVarArr) {
        super(a4bVarArr);
    }
}
