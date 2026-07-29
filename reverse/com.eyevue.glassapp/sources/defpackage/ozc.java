package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ozc implements ad7 {
    public int a = 530;
    public int b = 530;

    public int getReceiveMtu() {
        return this.b;
    }

    public int getSendMtu() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (bArr.length == 2) {
            short s = byteBufferWrap.getShort();
            setSendMtu(s).setReceiveMtu(s);
        } else {
            setSendMtu(byteBufferWrap.getShort()).setReceiveMtu(byteBufferWrap.getShort());
        }
        return byteBufferWrap.position();
    }

    public ozc setReceiveMtu(int i) {
        this.b = i;
        return this;
    }

    public ozc setSendMtu(int i) {
        this.a = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(mj1.int2byte2(this.a));
            byteArrayOutputStream.write(mj1.int2byte2(this.b));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ProtocolMTU{sendMtu=" + this.a + ", receiveMtu=" + this.b + '}';
    }
}
