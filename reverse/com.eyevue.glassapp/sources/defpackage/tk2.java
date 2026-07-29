package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class tk2 {
    public static final int e = 0;
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;

    public tk2(boolean z, int i, int i2, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static /* synthetic */ tk2 copy$default(tk2 tk2Var, boolean z, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = tk2Var.a;
        }
        if ((i4 & 2) != 0) {
            i = tk2Var.b;
        }
        if ((i4 & 4) != 0) {
            i2 = tk2Var.c;
        }
        if ((i4 & 8) != 0) {
            i3 = tk2Var.d;
        }
        return tk2Var.copy(z, i, i2, i3);
    }

    public final boolean component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    @dza
    public final tk2 copy(boolean z, int i, int i2, int i3) {
        return new tk2(z, i, i2, i3);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tk2)) {
            return false;
        }
        tk2 tk2Var = (tk2) obj;
        return this.a == tk2Var.a && this.b == tk2Var.b && this.c == tk2Var.c && this.d == tk2Var.d;
    }

    public final int getChangedParams() {
        return this.c;
    }

    public final int getDefaultParams() {
        return this.d;
    }

    public final int getRealParamsCount() {
        return this.b;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d);
    }

    public final boolean isComposable() {
        return this.a;
    }

    @dza
    public String toString() {
        return "ComposableInfo(isComposable=" + this.a + ", realParamsCount=" + this.b + ", changedParams=" + this.c + ", defaultParams=" + this.d + ')';
    }
}
