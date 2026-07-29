package defpackage;

import java.io.DataInput;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public interface ch1 extends DataInput {
    @Override // java.io.DataInput
    @vn1
    boolean readBoolean();

    @Override // java.io.DataInput
    @vn1
    byte readByte();

    @Override // java.io.DataInput
    @vn1
    char readChar();

    @Override // java.io.DataInput
    @vn1
    double readDouble();

    @Override // java.io.DataInput
    @vn1
    float readFloat();

    @Override // java.io.DataInput
    void readFully(byte[] b);

    @Override // java.io.DataInput
    void readFully(byte[] b, int off, int len);

    @Override // java.io.DataInput
    @vn1
    int readInt();

    @Override // java.io.DataInput
    @vn1
    @tv1
    String readLine();

    @Override // java.io.DataInput
    @vn1
    long readLong();

    @Override // java.io.DataInput
    @vn1
    short readShort();

    @Override // java.io.DataInput
    @vn1
    String readUTF();

    @Override // java.io.DataInput
    @vn1
    int readUnsignedByte();

    @Override // java.io.DataInput
    @vn1
    int readUnsignedShort();

    @Override // java.io.DataInput
    int skipBytes(int n);
}
