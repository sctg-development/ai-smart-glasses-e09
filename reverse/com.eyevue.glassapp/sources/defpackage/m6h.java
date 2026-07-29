package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@qz3(message = "Use LinkAnnotatation.Url(url) instead", replaceWith = @bkd(expression = "LinkAnnotation.Url(url)", imports = {}))
@n65
public final class m6h {
    public static final int b = 0;

    @dza
    public final String a;

    public m6h(@dza String str) {
        this.a = str;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m6h) && t08.areEqual(this.a, ((m6h) obj).a);
    }

    @dza
    public final String getUrl() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @dza
    public String toString() {
        return "UrlAnnotation(url=" + this.a + ')';
    }
}
