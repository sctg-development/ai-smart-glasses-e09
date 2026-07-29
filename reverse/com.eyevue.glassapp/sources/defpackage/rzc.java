package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class rzc implements ad7 {
    public int a;
    public String b;

    public int getVersionCode() {
        return this.a;
    }

    public String getVersionName() {
        return this.b;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b = bArr[0];
        this.a = mj1.byteToInt(b);
        this.b = oc2.formatString("%d.%d", Integer.valueOf((b >> 4) & 15), Integer.valueOf(b & 15));
        return 1;
    }

    public rzc setVersionCode(int i) {
        this.a = i;
        return this;
    }

    public rzc setVersionName(String str) {
        this.b = str;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        return new byte[]{mj1.intToByte(this.a)};
    }

    public String toString() {
        return "ProtocolVersion{versionCode=" + this.a + ", versionName='" + this.b + "'}";
    }
}
