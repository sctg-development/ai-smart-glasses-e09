package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class kuf implements ad7 {
    public int a;
    public int b;
    public int c;
    public boolean d = false;
    public int e = 30;

    public int getLowPowerLimit() {
        return this.e;
    }

    public int getMaxVol() {
        return this.c;
    }

    public int getQuantity() {
        return this.a;
    }

    public int getVolume() {
        return this.b;
    }

    public boolean isSupportVolumeSync() {
        return this.d;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a = mj1.byteToInt(byteBufferWrap.get());
        this.b = mj1.byteToInt(byteBufferWrap.get());
        this.c = mj1.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.remaining() > 0) {
            this.d = mj1.checkBitValue(byteBufferWrap.get(), 0);
        }
        if (byteBufferWrap.remaining() > 0) {
            this.e = mj1.byteToInt(byteBufferWrap.get());
        }
        return byteBufferWrap.position();
    }

    public kuf setLowPowerLimit(int i) {
        this.e = i;
        return this;
    }

    public kuf setMaxVol(int i) {
        this.c = i;
        return this;
    }

    public kuf setQuantity(int i) {
        this.a = i;
        return this;
    }

    public kuf setSupportVolumeSync(boolean z) {
        this.d = z;
        return this;
    }

    public kuf setVolume(int i) {
        this.b = i;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.a);
        byteArrayOutputStream.write(this.b);
        byteArrayOutputStream.write(this.c);
        byteArrayOutputStream.write(mj1.setBitValue((byte) 0, 0, this.d));
        byteArrayOutputStream.write(this.e);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "SystemInfo{quantity=" + this.a + ", volume=" + this.b + ", maxVol=" + this.c + ", supportVolumeSync=" + this.d + ", lowPowerLimit=" + this.e + '}';
    }
}
