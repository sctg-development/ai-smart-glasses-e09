package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class yud implements uy2<u1h> {

    @k1b
    public lpd<u1h> a;

    public final void await() {
        synchronized (this) {
            while (true) {
                try {
                    lpd<u1h> lpdVar = this.a;
                    if (lpdVar == null) {
                        t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                        wait();
                    } else {
                        opd.throwOnFailure(lpdVar.m3134unboximpl());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return tr4.a;
    }

    @k1b
    /* JADX INFO: renamed from: getResult-xLWZpok, reason: not valid java name */
    public final lpd<u1h> m5560getResultxLWZpok() {
        return this.a;
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        synchronized (this) {
            this.a = lpd.m3124boximpl(obj);
            t08.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            u1h u1hVar = u1h.a;
        }
    }

    public final void setResult(@k1b lpd<u1h> lpdVar) {
        this.a = lpdVar;
    }
}
