package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ych implements ad7 {
    public String a;
    public int b;

    public int getVersionCode() {
        return this.b;
    }

    public String getVersionName() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        short s = byteBufferWrap.getShort();
        this.b = s;
        this.a = oc2.formatString("%d.%d.%d.%d", Integer.valueOf((s >> 12) & 15), Integer.valueOf((s >> 8) & 15), Integer.valueOf((s >> 4) & 15), Integer.valueOf(s & 15));
        return byteBufferWrap.position();
    }

    public ych setVersionCode(int i) {
        this.b = i;
        return this;
    }

    public ych setVersionName(String str) {
        this.a = str;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        return mj1.int2byte2(this.b);
    }

    public String toString() {
        return "Version{versionName='" + this.a + "', versionCode=" + this.b + '}';
    }
}
