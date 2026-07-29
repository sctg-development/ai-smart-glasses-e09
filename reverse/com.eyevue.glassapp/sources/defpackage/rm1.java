package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class rm1 extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    public rm1(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
