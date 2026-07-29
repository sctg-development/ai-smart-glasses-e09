package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class fq5 extends nc2 {
    public byte[] c;

    public byte[] getFirmwareUpdateBlockData() {
        return this.c;
    }

    public fq5 setFirmwareUpdateBlockData(byte[] bArr) {
        this.c = bArr;
        return this;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "FirmwareUpdateBlockResponse{firmwareUpdateBlockData=" + mj1.byte2HexStr(this.c) + '}';
    }
}
