package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public abstract class j1h extends fx4 {
    public static final int b = 32;

    public static int a(CharSequence seq, int index, int end) {
        bqc.checkNotNull(seq);
        if (index >= end) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i = index + 1;
        char cCharAt = seq.charAt(index);
        if (cCharAt < 55296 || cCharAt > 57343) {
            return cCharAt;
        }
        if (cCharAt > 56319) {
            throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt + "' with value " + ((int) cCharAt) + " at index " + index + " in '" + ((Object) seq) + "'");
        }
        if (i == end) {
            return -cCharAt;
        }
        char cCharAt2 = seq.charAt(i);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i + " in '" + ((Object) seq) + "'");
    }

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
    public abstract char[] b(int cp);

    public final String c(String s, int index) {
        int length = s.length();
        char[] cArrA = rfc.a();
        int i = 0;
        int length2 = 0;
        while (index < length) {
            int iA = a(s, index, length);
            if (iA < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] cArrB = b(iA);
            int i2 = (Character.isSupplementaryCodePoint(iA) ? 2 : 1) + index;
            if (cArrB != null) {
                int i3 = index - i;
                int i4 = length2 + i3;
                int length3 = cArrB.length + i4;
                if (cArrA.length < length3) {
                    cArrA = growBuffer(cArrA, length2, length3 + (length - index) + 32);
                }
                if (i3 > 0) {
                    s.getChars(i, index, cArrA, length2);
                    length2 = i4;
                }
                if (cArrB.length > 0) {
                    System.arraycopy(cArrB, 0, cArrA, length2, cArrB.length);
                    length2 += cArrB.length;
                }
                i = i2;
            }
            index = d(s, i2, length);
        }
        int i5 = length - i;
        if (i5 > 0) {
            int i6 = i5 + length2;
            if (cArrA.length < i6) {
                cArrA = growBuffer(cArrA, length2, i6);
            }
            s.getChars(i, length, cArrA, length2);
            length2 = i6;
        }
        return new String(cArrA, 0, length2);
    }

    public int d(CharSequence csq, int start, int end) {
        while (start < end) {
            int iA = a(csq, start, end);
            if (iA < 0 || b(iA) != null) {
                break;
            }
            start += Character.isSupplementaryCodePoint(iA) ? 2 : 1;
        }
        return start;
    }

    @Override // defpackage.fx4
    public String escape(String string) {
        bqc.checkNotNull(string);
        int length = string.length();
        int iD = d(string, 0, length);
        return iD == length ? string : c(string, iD);
    }
}
