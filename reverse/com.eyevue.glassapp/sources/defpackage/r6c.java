package defpackage;

import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes5.dex */
@d17
@hp4
public final class r6c extends j1h {
    public static final char[] e = {'+'};
    public static final char[] f = "0123456789ABCDEF".toCharArray();
    public final boolean c;
    public final boolean[] d;

    public r6c(String safeChars, boolean plusForSpace) {
        bqc.checkNotNull(safeChars);
        if (safeChars.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        String str = safeChars + "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        if (plusForSpace && str.contains(f.z)) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        this.c = plusForSpace;
        this.d = createSafeOctets(str);
    }

    private static boolean[] createSafeOctets(String safeChars) {
        char[] charArray = safeChars.toCharArray();
        int iMax = -1;
        for (char c : charArray) {
            iMax = Math.max((int) c, iMax);
        }
        boolean[] zArr = new boolean[iMax + 1];
        for (char c2 : charArray) {
            zArr[c2] = true;
        }
        return zArr;
    }

    @Override // defpackage.j1h
    @tv1
    public char[] b(int cp) {
        boolean[] zArr = this.d;
        if (cp < zArr.length && zArr[cp]) {
            return null;
        }
        if (cp == 32 && this.c) {
            return e;
        }
        if (cp <= 127) {
            char[] cArr = f;
            return new char[]{'%', cArr[cp >>> 4], cArr[cp & 15]};
        }
        if (cp <= 2047) {
            char[] cArr2 = f;
            return new char[]{'%', cArr2[(cp >>> 10) | 12], cArr2[(cp >>> 6) & 15], '%', cArr2[((cp >>> 4) & 3) | 8], cArr2[cp & 15]};
        }
        if (cp <= 65535) {
            char[] cArr3 = f;
            return new char[]{'%', 'E', cArr3[cp >>> 12], '%', cArr3[((cp >>> 10) & 3) | 8], cArr3[(cp >>> 6) & 15], '%', cArr3[((cp >>> 4) & 3) | 8], cArr3[cp & 15]};
        }
        if (cp <= 1114111) {
            char[] cArr4 = f;
            return new char[]{'%', 'F', cArr4[(cp >>> 18) & 7], '%', cArr4[((cp >>> 16) & 3) | 8], cArr4[(cp >>> 12) & 15], '%', cArr4[((cp >>> 10) & 3) | 8], cArr4[(cp >>> 6) & 15], '%', cArr4[((cp >>> 4) & 3) | 8], cArr4[cp & 15]};
        }
        throw new IllegalArgumentException("Invalid unicode character value " + cp);
    }

    @Override // defpackage.j1h
    public int d(CharSequence csq, int index, int end) {
        bqc.checkNotNull(csq);
        while (index < end) {
            char cCharAt = csq.charAt(index);
            boolean[] zArr = this.d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                break;
            }
            index++;
        }
        return index;
    }

    @Override // defpackage.j1h, defpackage.fx4
    public String escape(String s) {
        bqc.checkNotNull(s);
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            boolean[] zArr = this.d;
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                return c(s, i);
            }
        }
        return s;
    }
}
