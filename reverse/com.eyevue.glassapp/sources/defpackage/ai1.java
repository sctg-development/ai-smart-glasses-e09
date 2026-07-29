package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public class ai1 implements w8d {
    public final ByteBuffer a;

    public ai1(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    @Override // defpackage.k8d
    public byte[] data() {
        return this.a.array();
    }

    @Override // defpackage.k8d
    public byte get(int i) {
        return this.a.get(i);
    }

    @Override // defpackage.k8d
    public boolean getBoolean(int i) {
        return get(i) != 0;
    }

    @Override // defpackage.k8d
    public double getDouble(int i) {
        return this.a.getDouble(i);
    }

    @Override // defpackage.k8d
    public float getFloat(int i) {
        return this.a.getFloat(i);
    }

    @Override // defpackage.k8d
    public int getInt(int i) {
        return this.a.getInt(i);
    }

    @Override // defpackage.k8d
    public long getLong(int i) {
        return this.a.getLong(i);
    }

    @Override // defpackage.k8d
    public short getShort(int i) {
        return this.a.getShort(i);
    }

    @Override // defpackage.k8d
    public String getString(int i, int i2) {
        return e8h.decodeUtf8Buffer(this.a, i, i2);
    }

    @Override // defpackage.w8d, defpackage.k8d
    public int limit() {
        return this.a.limit();
    }

    @Override // defpackage.w8d
    public void put(byte[] bArr, int i, int i2) {
        this.a.put(bArr, i, i2);
    }

    @Override // defpackage.w8d
    public void putBoolean(boolean z) {
        this.a.put(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.w8d
    public void putDouble(double d) {
        this.a.putDouble(d);
    }

    @Override // defpackage.w8d
    public void putFloat(float f) {
        this.a.putFloat(f);
    }

    @Override // defpackage.w8d
    public void putInt(int i) {
        this.a.putInt(i);
    }

    @Override // defpackage.w8d
    public void putLong(long j) {
        this.a.putLong(j);
    }

    @Override // defpackage.w8d
    public void putShort(short s) {
        this.a.putShort(s);
    }

    @Override // defpackage.w8d
    public boolean requestCapacity(int i) {
        return i <= this.a.limit();
    }

    @Override // defpackage.w8d
    public void set(int i, byte b) {
        requestCapacity(i + 1);
        this.a.put(i, b);
    }

    @Override // defpackage.w8d
    public void setBoolean(int i, boolean z) {
        set(i, z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.w8d
    public void setDouble(int i, double d) {
        requestCapacity(i + 8);
        this.a.putDouble(i, d);
    }

    @Override // defpackage.w8d
    public void setFloat(int i, float f) {
        requestCapacity(i + 4);
        this.a.putFloat(i, f);
    }

    @Override // defpackage.w8d
    public void setInt(int i, int i2) {
        requestCapacity(i + 4);
        this.a.putInt(i, i2);
    }

    @Override // defpackage.w8d
    public void setLong(int i, long j) {
        requestCapacity(i + 8);
        this.a.putLong(i, j);
    }

    @Override // defpackage.w8d
    public void setShort(int i, short s) {
        requestCapacity(i + 2);
        this.a.putShort(i, s);
    }

    @Override // defpackage.w8d
    public int writePosition() {
        return this.a.position();
    }

    @Override // defpackage.w8d
    public void put(byte b) {
        this.a.put(b);
    }

    @Override // defpackage.w8d
    public void set(int i, byte[] bArr, int i2, int i3) {
        requestCapacity((i3 - i2) + i);
        int iPosition = this.a.position();
        this.a.position(i);
        this.a.put(bArr, i2, i3);
        this.a.position(iPosition);
    }
}
