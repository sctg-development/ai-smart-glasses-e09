package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class am2 extends IllegalStateException {
    public static final int b = 0;

    @dza
    public final String a;

    public am2(@dza String str) {
        this.a = str;
    }

    @Override // java.lang.Throwable
    @dza
    public String getMessage() {
        return this.a;
    }
}
