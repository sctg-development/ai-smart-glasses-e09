package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class u1c implements rkh {
    public static final int c = 0;
    public final char b;

    public u1c() {
        this((char) 0, 1, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u1c) && this.b == ((u1c) obj).b;
    }

    @Override // defpackage.rkh
    @dza
    public rng filter(@dza iz izVar) {
        return new rng(new iz(ulf.repeat(String.valueOf(this.b), izVar.getText().length()), null, null, 6, null), pib.a.getIdentity());
    }

    public final char getMask() {
        return this.b;
    }

    public int hashCode() {
        return Character.hashCode(this.b);
    }

    public u1c(char c2) {
        this.b = c2;
    }

    public /* synthetic */ u1c(char c2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? (char) 8226 : c2);
    }
}
