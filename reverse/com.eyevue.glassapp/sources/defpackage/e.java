package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class e implements ad7 {
    public int a;
    public String b;

    public String getLicense() {
        return this.b;
    }

    public int getPlatform() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a = mj1.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.hasRemaining()) {
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            try {
                this.b = new String(bArr2);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return bArr.length;
    }

    public e setLicense(String str) {
        this.b = str;
        return this;
    }

    public e setPlatform(int i) {
        this.a = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.a);
            String str = this.b;
            if (str != null) {
                byteArrayOutputStream.write(str.getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "AIPlatform{platform=" + this.a + ", license='" + this.b + "'}";
    }
}
