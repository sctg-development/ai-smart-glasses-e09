package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class t2b implements ad7 {
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    public static final int g = 3;
    public int a;
    public int b;
    public int c;

    public int getExpandMode() {
        return this.c;
    }

    public int getMandatoryUpgradeFlag() {
        return this.a;
    }

    public int getRequestOtaFlag() {
        return this.b;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a = mj1.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.hasRemaining()) {
            this.b = mj1.byteToInt(byteBufferWrap.get());
        }
        if (byteBufferWrap.hasRemaining()) {
            this.c = mj1.byteToInt(byteBufferWrap.get());
        }
        return byteBufferWrap.position();
    }

    public t2b setExpandMode(int i) {
        this.c = i;
        return this;
    }

    public t2b setMandatoryUpgradeFlag(int i) {
        this.a = i;
        return this;
    }

    public t2b setRequestOtaFlag(int i) {
        this.b = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.a);
        byteArrayOutputStream.write(this.b);
        byteArrayOutputStream.write(this.c);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "OTAState{mandatoryUpgradeFlag=" + this.a + ", requestOtaFlag=" + this.b + ", expandMode=" + this.c + '}';
    }
}
