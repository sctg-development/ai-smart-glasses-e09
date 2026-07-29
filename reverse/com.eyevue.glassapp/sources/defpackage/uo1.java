package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class uo1<T> extends f1<T> {
    public volatile boolean a;

    @Override // defpackage.f1, defpackage.vof
    public void cancel() {
        this.a = true;
    }

    @Override // defpackage.f1, defpackage.o84
    public void dispose() {
        this.a = true;
    }

    @Override // defpackage.f1, defpackage.o84
    public boolean isDisposed() {
        return this.a;
    }
}
