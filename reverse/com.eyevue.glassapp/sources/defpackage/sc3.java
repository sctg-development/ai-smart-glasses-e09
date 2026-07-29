package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class sc3 extends ar0 {
    public byte[] c;

    public sc3(byte[] bArr) {
        setData(bArr);
    }

    public byte[] getData() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        byte[] bArr = this.c;
        return bArr == null ? new byte[0] : bArr;
    }

    public void setData(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        this.c = bArr;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "CustomParam{data=" + mj1.byte2HexStr(this.c) + '}';
    }

    public sc3() {
        this(new byte[0]);
    }
}
