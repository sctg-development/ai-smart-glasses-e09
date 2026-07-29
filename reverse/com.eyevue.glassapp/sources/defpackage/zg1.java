package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class zg1 implements g50<byte[]> {
    public static final String a = "ByteArrayPool";

    @Override // defpackage.g50
    public int getElementSizeInBytes() {
        return 1;
    }

    @Override // defpackage.g50
    public String getTag() {
        return a;
    }

    @Override // defpackage.g50
    public int getArrayLength(byte[] bArr) {
        return bArr.length;
    }

    @Override // defpackage.g50
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
