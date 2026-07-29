package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class lz1 implements ad7 {
    public String a;
    public int b = 0;
    public int c = 0;

    public String getEdrAddr() {
        return this.a;
    }

    public int getEdrProfile() {
        return this.b;
    }

    public int getEdrStatus() {
        return this.c;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[6];
        byteBufferWrap.get(bArr2);
        setEdrAddr(mj1.hexDataCovetToAddress(bArr2)).setEdrProfile(mj1.byteToInt(byteBufferWrap.get())).setEdrStatus(mj1.byteToInt(byteBufferWrap.get()));
        return byteBufferWrap.position();
    }

    public lz1 setEdrAddr(String str) {
        this.a = str;
        return this;
    }

    public lz1 setEdrProfile(int i) {
        this.b = i;
        return this;
    }

    public lz1 setEdrStatus(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (mj1.checkBluetoothAddress(this.a)) {
                byteArrayOutputStream.write(mj1.addressCovertToByteArray(this.a));
                byteArrayOutputStream.write(this.b);
                byteArrayOutputStream.write(this.c);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "ClassicBtInfo{edrAddr='" + this.a + "', edrProfile=" + this.b + ", edrStatus=" + this.c + '}';
    }
}
