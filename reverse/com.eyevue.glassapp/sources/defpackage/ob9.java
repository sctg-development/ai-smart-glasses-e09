package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ob9<V> {

    @l1b
    public final V a;

    @l1b
    public final Throwable b;

    public ob9(V v) {
        this.a = v;
        this.b = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ob9)) {
            return false;
        }
        ob9 ob9Var = (ob9) obj;
        if (getValue() != null && getValue().equals(ob9Var.getValue())) {
            return true;
        }
        if (getException() == null || ob9Var.getException() == null) {
            return false;
        }
        return getException().toString().equals(getException().toString());
    }

    @l1b
    public Throwable getException() {
        return this.b;
    }

    @l1b
    public V getValue() {
        return this.a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{getValue(), getException()});
    }

    public ob9(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
