package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class f9d {
    public static final int a = 16384;
    public static final int b = 128;

    @dza
    public static final e9d ReaderJsonLexer(@dza j78 j78Var, @dza fy7 fy7Var, @dza char[] cArr) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(cArr, "buffer");
        return !j78Var.getConfiguration().getAllowComments() ? new e9d(fy7Var, cArr) : new g9d(fy7Var, cArr);
    }

    public static /* synthetic */ e9d ReaderJsonLexer$default(j78 j78Var, fy7 fy7Var, char[] cArr, int i, Object obj) {
        if ((i & 4) != 0) {
            cArr = it1.c.take();
        }
        return ReaderJsonLexer(j78Var, fy7Var, cArr);
    }
}
