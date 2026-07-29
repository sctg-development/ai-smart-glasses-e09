package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class f2b {
    public static int bytesToInt(byte[] bArr) {
        int iPow = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            iPow = (int) (((double) iPow) + (((double) bArr[length]) * Math.pow(255.0d, (bArr.length - length) - 1)));
        }
        return iPow;
    }
}
