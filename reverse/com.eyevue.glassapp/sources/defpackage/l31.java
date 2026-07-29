package defpackage;

import android.bluetooth.BluetoothAdapter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class l31 implements ad7 {
    public boolean a;
    public String b;
    public boolean c;

    public String getBleAddr() {
        return this.b;
    }

    public boolean isBLEToSppWay() {
        return this.c;
    }

    public boolean isBleOnly() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 7) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        setBleOnly(mj1.byteToInt(byteBufferWrap.get()) == 1);
        byte[] bArr2 = new byte[6];
        byteBufferWrap.get(bArr2);
        setBleAddr(mj1.hexDataCovetToAddress(bArr2));
        if (byteBufferWrap.hasRemaining()) {
            setBLEToSppWay(mj1.checkBitValue(byteBufferWrap.get(), 0));
        }
        return byteBufferWrap.position();
    }

    public l31 setBLEToSppWay(boolean z) {
        this.c = z;
        return this;
    }

    public l31 setBleAddr(String str) {
        this.b = str;
        return this;
    }

    public l31 setBleOnly(boolean z) {
        this.a = z;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (BluetoothAdapter.checkBluetoothAddress(this.b)) {
                byteArrayOutputStream.write(this.a ? 1 : 0);
                byteArrayOutputStream.write(mj1.addressCovertToByteArray(this.b));
                byteArrayOutputStream.write(mj1.setBitValue((byte) 0, 0, this.c));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "BleInfo{bleOnly=" + this.a + ", bleAddr='" + this.b + "', isBLEToSppWay=" + this.c + '}';
    }
}
