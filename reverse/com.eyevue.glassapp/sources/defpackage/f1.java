package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f1<T> implements r5d<T>, j4d<T> {
    @Override // defpackage.vof
    public void cancel() {
    }

    @Override // defpackage.exe
    public final void clear() {
    }

    @Override // defpackage.o84
    public void dispose() {
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return false;
    }

    @Override // defpackage.exe
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.exe
    public final boolean offer(@iya T value) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.exe
    public final T poll() throws Throwable {
        return null;
    }

    @Override // defpackage.vof
    public final void request(long n) {
    }

    @Override // defpackage.l5d
    public final int requestFusion(int mode) {
        return mode & 2;
    }

    @Override // defpackage.exe
    public final boolean offer(@iya T v1, @iya T v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
