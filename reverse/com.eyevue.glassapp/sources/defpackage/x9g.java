package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class x9g {
    private x9g() {
    }

    private static <T extends Throwable> void rethrow(Throwable th) throws Throwable {
        throw th;
    }

    public static Exception rethrowAsException(Throwable th) throws Exception {
        rethrow(th);
        return null;
    }
}
