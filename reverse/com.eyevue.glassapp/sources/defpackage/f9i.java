package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class f9i extends b9i {
    public final /* synthetic */ z1i m;

    public f9i(z1i z1iVar) {
        this.m = z1iVar;
    }

    @Override // defpackage.b9i
    public final void b() {
        synchronized (this.m.f) {
            try {
                if (this.m.l.get() > 0 && this.m.l.decrementAndGet() > 0) {
                    this.m.b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                z1i z1iVar = this.m;
                if (z1iVar.n != null) {
                    z1iVar.b.d("Unbind from service.", new Object[0]);
                    z1i z1iVar2 = this.m;
                    z1iVar2.a.unbindService(z1iVar2.m);
                    this.m.g = false;
                    this.m.n = null;
                    this.m.m = null;
                }
                this.m.x();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
