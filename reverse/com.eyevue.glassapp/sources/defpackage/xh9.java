package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xh9 implements w42 {
    public final char b;

    public xh9(char c) {
        this.b = c;
    }

    public static /* synthetic */ xh9 copy$default(xh9 xh9Var, char c, int i, Object obj) {
        if ((i & 1) != 0) {
            c = xh9Var.b;
        }
        return xh9Var.copy(c);
    }

    public final char component1() {
        return this.b;
    }

    @dza
    public final xh9 copy(char c) {
        return new xh9(c);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xh9) && this.b == ((xh9) obj).b;
    }

    public final char getCharacter() {
        return this.b;
    }

    public int hashCode() {
        return Character.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "MaskCodepointTransformation(character=" + this.b + ')';
    }

    @Override // defpackage.w42
    public int transform(int i, int i2) {
        return this.b;
    }
}
