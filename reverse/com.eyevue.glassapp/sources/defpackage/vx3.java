package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vx3 extends ixe {
    public final xpf p;

    public vx3(String str, xpf xpfVar) {
        super(str);
        this.p = xpfVar;
    }

    @Override // defpackage.ixe
    public npf m(byte[] bArr, int i, boolean z) {
        if (z) {
            this.p.reset();
        }
        return this.p.parseToLegacySubtitle(bArr, 0, i);
    }
}
