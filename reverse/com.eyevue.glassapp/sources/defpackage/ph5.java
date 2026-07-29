package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ph5 implements ad7 {
    public boolean a;
    public boolean b;
    public boolean c;

    public boolean isGetFileByNameWithDev() {
        return this.b;
    }

    public boolean isSupportPackageCrc16() {
        return this.a;
    }

    public boolean isSupportSmallFileTransfer() {
        return this.c;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        byte b = bArr[0];
        setSupportPackageCrc16(mj1.checkBitValue(b, 0)).setGetFileByNameWithDev(mj1.checkBitValue(b, 1)).setSupportSmallFileTransfer(mj1.checkBitValue(b, 2));
        return 4;
    }

    public ph5 setGetFileByNameWithDev(boolean z) {
        this.b = z;
        return this;
    }

    public ph5 setSupportPackageCrc16(boolean z) {
        this.a = z;
        return this;
    }

    public ph5 setSupportSmallFileTransfer(boolean z) {
        this.c = z;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[4];
            bArr[0] = mj1.setBitValue(mj1.setBitValue(mj1.setBitValue((byte) 0, 0, this.a), 1, this.b), 2, this.c);
            byteArrayOutputStream.write(bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "FileConfiguration{supportPackageCrc16=" + this.a + ", getFileByNameWithDev=" + this.b + ", isSupportSmallFileTransfer=" + this.c + '}';
    }
}
