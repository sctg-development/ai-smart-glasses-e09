package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class mt1 {
    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    private static final char Char(int i) {
        if (i >= 0 && i <= 65535) {
            return (char) i;
        }
        throw new IllegalArgumentException("Invalid Char code: " + i);
    }

    private static final int getCode(char c) {
        return c;
    }

    @bq7
    @j08
    @noh(markerClass = {l65.class})
    @nxe(version = "1.5")
    public static /* synthetic */ void getCode$annotations(char c) {
    }
}
