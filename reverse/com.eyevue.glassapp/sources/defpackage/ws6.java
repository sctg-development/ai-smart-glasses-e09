package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ws6 extends ar0 {
    public int c;
    public byte d;

    public ws6(int i) {
        this.c = i;
        setPlatform((byte) 0);
    }

    public int getMask() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(mj1.intToBigBytes(this.c));
            byteArrayOutputStream.write(this.d);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte getPlatform() {
        return this.d;
    }

    public ws6 setMask(int i) {
        this.c = i;
        return this;
    }

    public ws6 setPlatform(byte b) {
        this.d = b;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "GetTargetInfoParam{mask=" + this.c + ", platform=" + ((int) this.d) + '}';
    }
}
