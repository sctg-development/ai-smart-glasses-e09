package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class awc implements ad7 {
    public int a;
    public int b;
    public int c;

    public int getPid() {
        return this.b;
    }

    public int getUid() {
        return this.c;
    }

    public int getVid() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (bArr.length == 4) {
            setVid(m48.g).setUid(byteBufferWrap.getShort()).setPid(byteBufferWrap.getShort());
        } else {
            setVid(byteBufferWrap.getShort()).setPid(byteBufferWrap.getShort()).setUid(byteBufferWrap.getShort());
        }
        return byteBufferWrap.position();
    }

    public awc setPid(int i) {
        this.b = i;
        return this;
    }

    public awc setUid(int i) {
        this.c = i;
        return this;
    }

    public awc setVid(int i) {
        this.a = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(mj1.int2byte2(this.a));
            byteArrayOutputStream.write(mj1.int2byte2(this.b));
            byteArrayOutputStream.write(mj1.int2byte2(this.c));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ProductInfo{vid=" + this.a + ", pid=" + this.b + ", uid=" + this.c + '}';
    }
}
