package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class uf5 {
    public static final String b = "uf5";
    public b a = b.Original;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.Original.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.Maximal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum b {
        Original,
        Music,
        People,
        Maximal
    }

    public uf5(b bVar) {
    }

    private byte[] doFftMaximal(double[] dArr) {
        byte[] softBytes = xi1.toSoftBytes(dArr);
        int length = softBytes.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < softBytes.length; i++) {
            if (isSimpleData(softBytes, i)) {
                bArr[i] = softBytes[i];
            } else {
                bArr[Math.max(i - 1, 0)] = (byte) (softBytes[i] / 2);
                bArr[Math.min(i + 1, length - 1)] = (byte) (softBytes[i] / 2);
            }
        }
        return bArr;
    }

    private boolean isSimpleData(byte[] bArr, int i) {
        int iMin = Math.min(bArr.length, i + 5);
        byte b2 = 127;
        byte b3 = 0;
        for (int iMax = Math.max(0, i - 5); iMax < iMin; iMax++) {
            byte b4 = bArr[iMax];
            if (b4 > b3) {
                b3 = b4;
            }
            if (b4 < b2) {
                b2 = b4;
            }
        }
        byte b5 = bArr[i];
        return b5 == b2 || b5 == b3;
    }

    public byte[] makeFftData(byte[] bArr) {
        if (bArr.length < 1024) {
            a69.d(b, "makeFftData", new Object[0]);
            return null;
        }
        double[] dArrFft = ed5.fft(xi1.toHardDouble(xi1.toShorts(bArr)), 0);
        return a.a[this.a.ordinal()] != 1 ? xi1.toHardBytes(dArrFft) : xi1.toSoftBytes(dArrFft);
    }
}
