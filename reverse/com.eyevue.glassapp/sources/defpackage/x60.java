package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class x60 implements w8d {
    public byte[] a;
    public int b;

    public x60() {
        this(10);
    }

    @Override // defpackage.k8d
    public byte[] data() {
        return this.a;
    }

    @Override // defpackage.k8d
    public byte get(int i) {
        return this.a[i];
    }

    @Override // defpackage.k8d
    public boolean getBoolean(int i) {
        return this.a[i] != 0;
    }

    @Override // defpackage.k8d
    public double getDouble(int i) {
        return Double.longBitsToDouble(getLong(i));
    }

    @Override // defpackage.k8d
    public float getFloat(int i) {
        return Float.intBitsToFloat(getInt(i));
    }

    @Override // defpackage.k8d
    public int getInt(int i) {
        byte[] bArr = this.a;
        return (bArr[i] & 255) | (bArr[i + 3] << 24) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
    }

    @Override // defpackage.k8d
    public long getLong(int i) {
        byte[] bArr = this.a;
        int i2 = i + 6;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i2]) & 255) << 48) | (((long) bArr[i + 7]) << 56);
    }

    @Override // defpackage.k8d
    public short getShort(int i) {
        byte[] bArr = this.a;
        return (short) ((bArr[i] & 255) | (bArr[i + 1] << 8));
    }

    @Override // defpackage.k8d
    public String getString(int i, int i2) {
        return e8h.decodeUtf8Array(this.a, i, i2);
    }

    @Override // defpackage.w8d, defpackage.k8d
    public int limit() {
        return this.b;
    }

    @Override // defpackage.w8d
    public void put(byte[] bArr, int i, int i2) {
        set(this.b, bArr, i, i2);
        this.b += i2;
    }

    @Override // defpackage.w8d
    public void putBoolean(boolean z) {
        setBoolean(this.b, z);
        this.b++;
    }

    @Override // defpackage.w8d
    public void putDouble(double d) {
        setDouble(this.b, d);
        this.b += 8;
    }

    @Override // defpackage.w8d
    public void putFloat(float f) {
        setFloat(this.b, f);
        this.b += 4;
    }

    @Override // defpackage.w8d
    public void putInt(int i) {
        setInt(this.b, i);
        this.b += 4;
    }

    @Override // defpackage.w8d
    public void putLong(long j) {
        setLong(this.b, j);
        this.b += 8;
    }

    @Override // defpackage.w8d
    public void putShort(short s) {
        setShort(this.b, s);
        this.b += 2;
    }

    @Override // defpackage.w8d
    public boolean requestCapacity(int i) {
        byte[] bArr = this.a;
        if (bArr.length > i) {
            return true;
        }
        int length = bArr.length;
        this.a = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    @Override // defpackage.w8d
    public void set(int i, byte b) {
        requestCapacity(i + 1);
        this.a[i] = b;
    }

    @Override // defpackage.w8d
    public void setBoolean(int i, boolean z) {
        set(i, z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.w8d
    public void setDouble(int i, double d) {
        requestCapacity(i + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        int i2 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.a;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
        int i3 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i + 4] = (byte) (i3 & 255);
        bArr[i + 5] = (byte) ((i3 >> 8) & 255);
        bArr[i + 6] = (byte) ((i3 >> 16) & 255);
        bArr[i + 7] = (byte) ((i3 >> 24) & 255);
    }

    @Override // defpackage.w8d
    public void setFloat(int i, float f) {
        requestCapacity(i + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        byte[] bArr = this.a;
        bArr[i] = (byte) (iFloatToRawIntBits & 255);
        bArr[i + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // defpackage.w8d
    public void setInt(int i, int i2) {
        requestCapacity(i + 4);
        byte[] bArr = this.a;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
    }

    @Override // defpackage.w8d
    public void setLong(int i, long j) {
        requestCapacity(i + 8);
        int i2 = (int) j;
        byte[] bArr = this.a;
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >> 8) & 255);
        bArr[i + 2] = (byte) ((i2 >> 16) & 255);
        bArr[i + 3] = (byte) ((i2 >> 24) & 255);
        int i3 = (int) (j >> 32);
        bArr[i + 4] = (byte) (i3 & 255);
        bArr[i + 5] = (byte) ((i3 >> 8) & 255);
        bArr[i + 6] = (byte) ((i3 >> 16) & 255);
        bArr[i + 7] = (byte) ((i3 >> 24) & 255);
    }

    @Override // defpackage.w8d
    public void setShort(int i, short s) {
        requestCapacity(i + 2);
        byte[] bArr = this.a;
        bArr[i] = (byte) (s & 255);
        bArr[i + 1] = (byte) ((s >> 8) & 255);
    }

    @Override // defpackage.w8d
    public int writePosition() {
        return this.b;
    }

    public x60(int i) {
        this(new byte[i]);
    }

    public x60(byte[] bArr) {
        this.a = bArr;
        this.b = 0;
    }

    @Override // defpackage.w8d
    public void put(byte b) {
        set(this.b, b);
        this.b++;
    }

    @Override // defpackage.w8d
    public void set(int i, byte[] bArr, int i2, int i3) {
        requestCapacity((i3 - i2) + i);
        System.arraycopy(bArr, i2, this.a, i, i3);
    }

    public x60(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }
}
