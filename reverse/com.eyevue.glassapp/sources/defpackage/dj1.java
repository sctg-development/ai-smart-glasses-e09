package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class dj1 implements jnd<byte[]> {
    public final byte[] a;

    public dj1(byte[] bArr) {
        this.a = (byte[]) zpc.checkNotNull(bArr);
    }

    @Override // defpackage.jnd
    @kya
    public Class<byte[]> getResourceClass() {
        return byte[].class;
    }

    @Override // defpackage.jnd
    public int getSize() {
        return this.a.length;
    }

    @Override // defpackage.jnd
    public void recycle() {
    }

    @Override // defpackage.jnd
    @kya
    public byte[] get() {
        return this.a;
    }
}
