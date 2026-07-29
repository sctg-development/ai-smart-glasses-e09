package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ji9 {

    @dza
    public final String a;

    @dza
    public final lu7 b;

    public ji9(@dza String str, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(str, "value");
        t08.checkNotNullParameter(lu7Var, "range");
        this.a = str;
        this.b = lu7Var;
    }

    public static /* synthetic */ ji9 copy$default(ji9 ji9Var, String str, lu7 lu7Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ji9Var.a;
        }
        if ((i & 2) != 0) {
            lu7Var = ji9Var.b;
        }
        return ji9Var.copy(str, lu7Var);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final lu7 component2() {
        return this.b;
    }

    @dza
    public final ji9 copy(@dza String str, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(str, "value");
        t08.checkNotNullParameter(lu7Var, "range");
        return new ji9(str, lu7Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji9)) {
            return false;
        }
        ji9 ji9Var = (ji9) obj;
        return t08.areEqual(this.a, ji9Var.a) && t08.areEqual(this.b, ji9Var.b);
    }

    @dza
    public final lu7 getRange() {
        return this.b;
    }

    @dza
    public final String getValue() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ')';
    }
}
