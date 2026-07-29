package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m8d<T> extends zef<T> {

    @dza
    public final Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8d(@dza Throwable th, int i) {
        super(i, null);
        t08.checkNotNullParameter(th, "readException");
        this.b = th;
    }

    @dza
    public final Throwable getReadException() {
        return this.b;
    }
}
