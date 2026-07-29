package defpackage;

import defpackage.km6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class e6<T extends km6<? extends Boolean>> {
    public static final int c = 0;

    @k1b
    public final String a;

    @k1b
    public final T b;

    public e6(@k1b String str, @k1b T t) {
        this.a = str;
        this.b = t;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6)) {
            return false;
        }
        e6 e6Var = (e6) obj;
        return t08.areEqual(this.a, e6Var.a) && t08.areEqual(this.b, e6Var.b);
    }

    @k1b
    public final T getAction() {
        return this.b;
    }

    @k1b
    public final String getLabel() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t = this.b;
        return iHashCode + (t != null ? t.hashCode() : 0);
    }

    @dza
    public String toString() {
        return "AccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
