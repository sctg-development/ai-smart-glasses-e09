package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class yn6 implements ad7 {
    public int a;
    public int b;
    public boolean c;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;
    public boolean g;

    public int getCurFunction() {
        return this.b;
    }

    public int getFunctionMask() {
        return this.a;
    }

    public boolean isHideNetRadio() {
        return this.g;
    }

    public boolean isSupportOfflineShow() {
        return this.c;
    }

    public boolean isSupportSd0() {
        return this.e;
    }

    public boolean isSupportSd1() {
        return this.f;
    }

    public boolean isSupportUsb() {
        return this.d;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setFunctionMask(byteBufferWrap.getInt()).setCurFunction(mj1.byteToInt(byteBufferWrap.get()));
        if (byteBufferWrap.hasRemaining()) {
            byte b = byteBufferWrap.get();
            setSupportOfflineShow(mj1.checkBitValue(b, 0)).setSupportUsb(mj1.checkBitValue(b, 1)).setSupportSd0(mj1.checkBitValue(b, 2)).setSupportSd1(mj1.checkBitValue(b, 3)).setHideNetRadio(mj1.checkBitValue(b, 4));
        }
        return byteBufferWrap.position();
    }

    public yn6 setCurFunction(int i) {
        this.b = i;
        return this;
    }

    public yn6 setFunctionMask(int i) {
        this.a = i;
        return this;
    }

    public yn6 setHideNetRadio(boolean z) {
        this.g = z;
        return this;
    }

    public yn6 setSupportOfflineShow(boolean z) {
        this.c = z;
        return this;
    }

    public yn6 setSupportSd0(boolean z) {
        this.e = z;
        return this;
    }

    public yn6 setSupportSd1(boolean z) {
        this.f = z;
        return this;
    }

    public yn6 setSupportUsb(boolean z) {
        this.d = z;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(mj1.intToBigBytes(this.a));
            byteArrayOutputStream.write(this.b);
            byteArrayOutputStream.write(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue(mj1.setBitValue((byte) 0, 0, this.c), 1, this.d), 2, this.e), 3, this.f), 4, this.g));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "FunctionConfiguration{functionMask=" + this.a + ", curFunction=" + this.b + ", supportOfflineShow=" + this.c + ", supportUsb=" + this.d + ", supportSd0=" + this.e + ", supportSd1=" + this.f + ", hideNetRadio=" + this.g + '}';
    }
}
