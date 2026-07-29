package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class igg {
    public static final String f = "TrackEncryptionBox";
    public final boolean a;

    @l1b
    public final String b;
    public final rgg.a c;
    public final int d;

    @l1b
    public final byte[] e;

    public igg(boolean z, @l1b String str, int i, byte[] bArr, int i2, int i3, @l1b byte[] bArr2) {
        r80.checkArgument((bArr2 == null) ^ (i == 0));
        this.a = z;
        this.b = str;
        this.d = i;
        this.e = bArr2;
        this.c = new rgg.a(schemeToCryptoMode(str), bArr, i2, i3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int schemeToCryptoMode(@l1b String str) {
        if (str == null) {
            return 1;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case 3046605:
                if (str.equals(ij1.h2)) {
                    b = 0;
                }
                break;
            case 3046671:
                if (str.equals(ij1.j2)) {
                    b = 1;
                }
                break;
            case 3049879:
                if (str.equals("cenc")) {
                    b = 2;
                }
                break;
            case 3049895:
                if (str.equals(ij1.i2)) {
                    b = 3;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
                return 2;
            default:
                q49.w(f, "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
            case 2:
            case 3:
                return 1;
        }
    }
}
