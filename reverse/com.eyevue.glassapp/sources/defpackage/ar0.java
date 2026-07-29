package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ar0 implements ld7 {
    public int a = -1;
    public byte[] b;

    @Override // defpackage.ld7
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = this.a;
        if (i != -1) {
            byteArrayOutputStream.write(i);
        }
        byte[] bArr = this.b;
        if (bArr != null && bArr.length > 0) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getXmOpCode() {
        return this.a;
    }

    public ar0 setParamData(byte[] bArr) {
        this.b = bArr;
        return this;
    }

    public ar0 setXmOpCode(int i) {
        this.a = i;
        return this;
    }

    public String toString() {
        return "BaseParameter{xmOpCode=" + this.a + '}';
    }
}
