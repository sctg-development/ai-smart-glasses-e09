package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ip4
public final class w0c {
    public final String a;
    public final int b;

    private w0c(String rawValue, int radix) {
        this.a = rawValue;
        this.b = radix;
    }

    public static w0c a(String stringValue) {
        if (stringValue.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        char cCharAt = stringValue.charAt(0);
        int i = 16;
        if (stringValue.startsWith("0x") || stringValue.startsWith("0X")) {
            stringValue = stringValue.substring(2);
        } else if (cCharAt == '#') {
            stringValue = stringValue.substring(1);
        } else if (cCharAt != '0' || stringValue.length() <= 1) {
            i = 10;
        } else {
            stringValue = stringValue.substring(1);
            i = 8;
        }
        return new w0c(stringValue, i);
    }
}
