package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class wi2 implements uy2<Object> {

    @dza
    public static final wi2 a = new wi2();

    private wi2() {
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    @dza
    public String toString() {
        return "This continuation is already complete";
    }
}
