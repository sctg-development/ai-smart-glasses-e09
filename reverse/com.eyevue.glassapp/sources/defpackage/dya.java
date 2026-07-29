package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public final class dya implements b94, sw1 {

    @dza
    public static final dya a = new dya();

    private dya() {
    }

    @Override // defpackage.sw1
    public boolean childCancelled(@dza Throwable th) {
        return false;
    }

    @Override // defpackage.b94
    public void dispose() {
    }

    @Override // defpackage.sw1
    @k1b
    public s68 getParent() {
        return null;
    }

    @dza
    public String toString() {
        return "NonDisposableHandle";
    }
}
