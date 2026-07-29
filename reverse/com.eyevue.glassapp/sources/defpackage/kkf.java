package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class kkf {
    @dza
    public static final jkf StringJsonLexer(@dza j78 j78Var, @dza String str) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(str, "source");
        return !j78Var.getConfiguration().getAllowComments() ? new jkf(str) : new lkf(str);
    }
}
