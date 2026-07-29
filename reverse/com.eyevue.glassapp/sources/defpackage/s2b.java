package defpackage;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class s2b implements ad7 {
    public boolean a;
    public boolean b;
    public int c;
    public boolean d;

    public int getSingleBackupOtaWay() {
        return this.c;
    }

    public boolean isNeedBootLoader() {
        return this.b;
    }

    public boolean isSupportDoubleBackup() {
        return this.a;
    }

    public boolean isSupportReuseSpaceOTA() {
        return this.d;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                setSupportDoubleBackup(byteBufferWrap.get() == 1);
                if (byteBufferWrap.hasRemaining()) {
                    setNeedBootLoader(byteBufferWrap.get() == 1);
                }
                if (byteBufferWrap.hasRemaining()) {
                    setSingleBackupOtaWay(mj1.byteToInt(byteBufferWrap.get()));
                }
                if (byteBufferWrap.hasRemaining()) {
                    setSupportReuseSpaceOTA(mj1.checkBitValue(byteBufferWrap.get(), 0));
                }
                return byteBufferWrap.position();
            }
        }
        return 0;
    }

    public void setNeedBootLoader(boolean z) {
        this.b = z;
    }

    public void setSingleBackupOtaWay(int i) {
        this.c = i;
    }

    public void setSupportDoubleBackup(boolean z) {
        this.a = z;
    }

    public void setSupportReuseSpaceOTA(boolean z) {
        this.d = z;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.a ? 1 : 0);
        byteArrayOutputStream.write(this.b ? 1 : 0);
        byteArrayOutputStream.write(this.c);
        byteArrayOutputStream.write(mj1.setBitValue((byte) 0, 0, this.d));
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "OTASettings{isSupportDoubleBackup=" + this.a + ", isNeedBootLoader=" + this.b + ", singleBackupOtaWay=" + this.c + ", isSupportReuseSpaceOTA=" + this.d + '}';
    }
}
