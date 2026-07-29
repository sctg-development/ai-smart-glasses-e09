package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public abstract class qt1 extends fx4 {
    public static final int b = 2;

    private static char[] growBuffer(char[] dest, int index, int size) {
        if (size < 0) {
            throw new AssertionError("Cannot increase internal buffer any further");
        }
        char[] cArr = new char[size];
        if (index > 0) {
            System.arraycopy(dest, 0, cArr, 0, index);
        }
        return cArr;
    }

    @tv1
    public abstract char[] a(char c);

    public final String b(String s, int index) {
        int length = s.length();
        char[] cArrA = rfc.a();
        int length2 = cArrA.length;
        int i = 0;
        int i2 = 0;
        while (index < length) {
            char[] cArrA2 = a(s.charAt(index));
            if (cArrA2 != null) {
                int length3 = cArrA2.length;
                int i3 = index - i;
                int i4 = i2 + i3;
                int i5 = i4 + length3;
                if (length2 < i5) {
                    length2 = ((length - index) * 2) + i5;
                    cArrA = growBuffer(cArrA, i2, length2);
                }
                if (i3 > 0) {
                    s.getChars(i, index, cArrA, i2);
                    i2 = i4;
                }
                if (length3 > 0) {
                    System.arraycopy(cArrA2, 0, cArrA, i2, length3);
                    i2 += length3;
                }
                i = index + 1;
            }
            index++;
        }
        int i6 = length - i;
        if (i6 > 0) {
            int i7 = i6 + i2;
            if (length2 < i7) {
                cArrA = growBuffer(cArrA, i2, i7);
            }
            s.getChars(i, length, cArrA, i2);
            i2 = i7;
        }
        return new String(cArrA, 0, i2);
    }

    @Override // defpackage.fx4
    public String escape(String string) {
        bqc.checkNotNull(string);
        int length = string.length();
        for (int i = 0; i < length; i++) {
            if (a(string.charAt(i)) != null) {
                return b(string, i);
            }
        }
        return string;
    }
}
