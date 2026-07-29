package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class gq5 extends eq5 {
    public byte[] e;

    public gq5(byte[] bArr) {
        this.e = bArr;
    }

    public byte[] getBlockData() {
        return this.e;
    }

    @Override // defpackage.eq5, defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return this.e;
    }

    public void setBlockData(byte[] bArr) {
        this.e = bArr;
    }

    @Override // defpackage.eq5, defpackage.ar0
    public String toString() {
        return "FirmwareUpdateBlockResponseParam{blockData=" + mj1.byte2HexStr(this.e) + '}';
    }
}
