package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes6.dex */
public final class vcf extends tf6 {
    public final cca.b a;
    public boolean b;

    public vcf(cca.b bVar) {
        this.a = bVar;
    }

    @Override // defpackage.tf6
    public cca.b a() {
        return this.a;
    }

    @Override // defpackage.tf6, cca.b
    public void deframeFailed(Throwable th) {
        this.b = true;
        super.deframeFailed(th);
    }

    @Override // defpackage.tf6, cca.b
    public void deframerClosed(boolean z) {
        this.b = true;
        super.deframerClosed(z);
    }

    @Override // defpackage.tf6, cca.b
    public void messagesAvailable(pif.a aVar) {
        if (!this.b) {
            super.messagesAvailable(aVar);
        } else if (aVar instanceof Closeable) {
            b07.closeQuietly((Closeable) aVar);
        }
    }
}
