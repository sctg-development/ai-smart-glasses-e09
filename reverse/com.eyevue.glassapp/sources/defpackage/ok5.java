package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ok5<T> extends zef<T> {

    @dza
    public final Throwable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok5(@dza Throwable th) {
        super(Integer.MAX_VALUE, null);
        t08.checkNotNullParameter(th, "finalException");
        this.b = th;
    }

    @dza
    public final Throwable getFinalException() {
        return this.b;
    }
}
