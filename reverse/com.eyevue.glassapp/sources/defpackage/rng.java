package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class rng {
    public static final int c = 8;

    @dza
    public final iz a;

    @dza
    public final pib b;

    public rng(@dza iz izVar, @dza pib pibVar) {
        this.a = izVar;
        this.b = pibVar;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rng)) {
            return false;
        }
        rng rngVar = (rng) obj;
        return t08.areEqual(this.a, rngVar.a) && t08.areEqual(this.b, rngVar.b);
    }

    @dza
    public final pib getOffsetMapping() {
        return this.b;
    }

    @dza
    public final iz getText() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ')';
    }
}
