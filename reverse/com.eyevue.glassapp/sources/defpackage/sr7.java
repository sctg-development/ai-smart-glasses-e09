package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class sr7 extends ar0 {
    public byte[] c;

    public sr7(byte[] bArr) {
        setUpdateFileFlagData(bArr);
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return this.c;
    }

    public byte[] getUpdateFileFlagData() {
        return this.c;
    }

    public void setUpdateFileFlagData(byte[] bArr) {
        this.c = bArr;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "InquireUpdateParam{updateFileFlagData=" + mj1.byte2HexStr(this.c) + '}';
    }

    public sr7() {
        this(new byte[0]);
    }
}
