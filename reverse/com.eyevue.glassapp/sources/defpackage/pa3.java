package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class pa3 {
    public static final int c = 0;

    @dza
    public final String a;

    @dza
    public final dm6<Boolean> b;

    public pa3(@dza String str, @dza dm6<Boolean> dm6Var) {
        this.a = str;
        this.b = dm6Var;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa3)) {
            return false;
        }
        pa3 pa3Var = (pa3) obj;
        return t08.areEqual(this.a, pa3Var.a) && this.b == pa3Var.b;
    }

    @dza
    public final dm6<Boolean> getAction() {
        return this.b;
    }

    @dza
    public final String getLabel() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "CustomAccessibilityAction(label=" + this.a + ", action=" + this.b + ')';
    }
}
