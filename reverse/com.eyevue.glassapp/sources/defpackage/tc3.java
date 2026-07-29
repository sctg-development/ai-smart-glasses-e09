package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class tc3 extends nc2 {
    public byte[] c;

    public tc3(byte[] bArr) {
        this.c = bArr;
    }

    public byte[] getData() {
        return this.c;
    }

    public tc3 setData(byte[] bArr) {
        this.c = bArr;
        return this;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "CustomResponse{data=" + mj1.byte2HexStr(this.c) + '}';
    }

    public tc3() {
        this(new byte[0]);
    }
}
