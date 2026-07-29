package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class quc extends rbf {
    public final long a;
    public final long b;
    public final byte[] c;

    private quc(long j, byte[] bArr, long j2) {
        this.a = j2;
        this.b = j;
        this.c = bArr;
    }

    public static quc a(o0c o0cVar, int i, long j) {
        long unsignedInt = o0cVar.readUnsignedInt();
        int i2 = i - 4;
        byte[] bArr = new byte[i2];
        o0cVar.readBytes(bArr, 0, i2);
        return new quc(unsignedInt, bArr, j);
    }

    @Override // defpackage.rbf
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.a + ", identifier= " + this.b + " }";
    }
}
