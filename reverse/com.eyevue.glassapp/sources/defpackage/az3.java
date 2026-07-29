package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class az3 {
    public static final int b = 8;
    public int a;

    public az3() {
        this(0, 1, null);
    }

    public static /* synthetic */ az3 copy$default(az3 az3Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = az3Var.a;
        }
        return az3Var.copy(i);
    }

    public final int component1() {
        return this.a;
    }

    @dza
    public final az3 copy(int i) {
        return new az3(i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof az3) && this.a == ((az3) obj).a;
    }

    public final int getCount() {
        return this.a;
    }

    public int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final void plusAssign(int i) {
        this.a += i;
    }

    public final void setCount(int i) {
        this.a = i;
    }

    @dza
    public String toString() {
        return "DeltaCounter(count=" + this.a + ')';
    }

    public az3(int i) {
        this.a = i;
    }

    public /* synthetic */ az3(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
