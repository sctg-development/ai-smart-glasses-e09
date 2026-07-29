package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ag3 extends ar0 {
    public final byte[] c;

    public ag3(byte[] bArr) {
        this.c = bArr;
    }

    public byte[] getData() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        byte[] bArr = this.c;
        return bArr == null ? new byte[0] : bArr;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "DataParam{data=" + mj1.byte2HexStr(this.c) + '}';
    }
}
