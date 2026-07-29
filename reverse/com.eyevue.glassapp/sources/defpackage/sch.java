package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class sch extends otg {
    public static final int c = 0;

    @dza
    public final String b;

    public sch(@dza String str) {
        super(null);
        this.b = str;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sch) && t08.areEqual(this.b, ((sch) obj).b);
    }

    @dza
    public final String getVerbatim() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.b + ')';
    }
}
