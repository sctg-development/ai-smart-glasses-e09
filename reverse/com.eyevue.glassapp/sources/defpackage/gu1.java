package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class gu1 {
    public static final char i = 65535;
    public static final int j = 12;
    public static final int k = 4096;
    public static final int l = 3072;
    public final char[] a;
    public final Reader b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final String[] h;

    public gu1(Reader reader, int i2) {
        this.h = new String[128];
        z9h.notNull(reader);
        z9h.isTrue(reader.markSupported());
        this.b = reader;
        this.a = new char[4096];
        bufferUp();
    }

    private void bufferUp() {
        int i2 = this.e;
        if (i2 < this.d) {
            return;
        }
        try {
            this.b.skip(i2);
            this.b.mark(4096);
            int i3 = this.b.read(this.a);
            this.b.reset();
            if (i3 != -1) {
                this.c = i3;
                this.f += this.e;
                this.e = 0;
                this.g = 0;
                if (i3 > 3072) {
                    i3 = 3072;
                }
                this.d = i3;
            }
        } catch (IOException e) {
            throw new i0h(e);
        }
    }

    private static String cacheString(char[] cArr, String[] strArr, int i2, int i3) {
        if (i3 > 12) {
            return new String(cArr, i2, i3);
        }
        if (i3 < 1) {
            return "";
        }
        int i4 = 0;
        int i5 = i2;
        int i6 = 0;
        while (i4 < i3) {
            i6 = (i6 * 31) + cArr[i5];
            i4++;
            i5++;
        }
        int length = i6 & (strArr.length - 1);
        String str = strArr[length];
        if (str == null) {
            String str2 = new String(cArr, i2, i3);
            strArr[length] = str2;
            return str2;
        }
        if (y(cArr, i2, i3, str)) {
            return str;
        }
        String str3 = new String(cArr, i2, i3);
        strArr[length] = str3;
        return str3;
    }

    private boolean isEmptyNoBufferUp() {
        return this.e >= this.c;
    }

    public static boolean y(char[] cArr, int i2, int i3, String str) {
        if (i3 != str.length()) {
            return false;
        }
        int i4 = 0;
        while (true) {
            int i5 = i3 - 1;
            if (i3 == 0) {
                return true;
            }
            int i6 = i2 + 1;
            int i7 = i4 + 1;
            if (cArr[i2] != str.charAt(i4)) {
                return false;
            }
            i2 = i6;
            i3 = i5;
            i4 = i7;
        }
    }

    public void A() {
        this.e--;
    }

    public char a() {
        bufferUp();
        char c = isEmptyNoBufferUp() ? (char) 65535 : this.a[this.e];
        this.e++;
        return c;
    }

    public void advance() {
        this.e++;
    }

    public String b() {
        int i2;
        char c;
        bufferUp();
        int i3 = this.e;
        int i4 = this.c;
        char[] cArr = this.a;
        while (true) {
            i2 = this.e;
            if (i2 >= i4 || (c = cArr[i2]) == '&' || c == '<' || c == 0) {
                break;
            }
            this.e = i2 + 1;
        }
        return i2 > i3 ? cacheString(this.a, this.h, i3, i2 - i3) : "";
    }

    public String c() {
        int i2;
        char c;
        bufferUp();
        int i3 = this.e;
        while (true) {
            i2 = this.e;
            if (i2 >= this.c || (c = this.a[i2]) < '0' || c > '9') {
                break;
            }
            this.e = i2 + 1;
        }
        return cacheString(this.a, this.h, i3, i2 - i3);
    }

    public String consumeTo(char c) {
        int iV = v(c);
        if (iV == -1) {
            return j();
        }
        String strCacheString = cacheString(this.a, this.h, this.e, iV);
        this.e += iV;
        return strCacheString;
    }

    public String consumeToAny(char... cArr) {
        bufferUp();
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr2 = this.a;
        loop0: while (this.e < i3) {
            for (char c : cArr) {
                if (cArr2[this.e] == c) {
                    break loop0;
                }
            }
            this.e++;
        }
        int i4 = this.e;
        return i4 > i2 ? cacheString(this.a, this.h, i2, i4 - i2) : "";
    }

    public char current() {
        bufferUp();
        if (isEmptyNoBufferUp()) {
            return (char) 65535;
        }
        return this.a[this.e];
    }

    public String d() {
        int i2;
        char c;
        bufferUp();
        int i3 = this.e;
        while (true) {
            i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.e = i2 + 1;
        }
        return cacheString(this.a, this.h, i3, i2 - i3);
    }

    public String e() {
        char c;
        bufferUp();
        int i2 = this.e;
        while (true) {
            int i3 = this.e;
            if (i3 >= this.c || (((c = this.a[i3]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        return cacheString(this.a, this.h, i2, this.e - i2);
    }

    public String f() {
        char c;
        bufferUp();
        int i2 = this.e;
        while (true) {
            int i3 = this.e;
            if (i3 >= this.c || (((c = this.a[i3]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        while (!isEmptyNoBufferUp()) {
            char[] cArr = this.a;
            int i4 = this.e;
            char c2 = cArr[i4];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.e = i4 + 1;
        }
        return cacheString(this.a, this.h, i2, this.e - i2);
    }

    public String g() {
        int i2;
        char c;
        bufferUp();
        int i3 = this.e;
        int i4 = this.c;
        char[] cArr = this.a;
        while (true) {
            i2 = this.e;
            if (i2 >= i4 || (c = cArr[i2]) == '\t' || c == '\n' || c == '\r' || c == '\f' || c == ' ' || c == '/' || c == '>' || c == 0) {
                break;
            }
            this.e = i2 + 1;
        }
        return i2 > i3 ? cacheString(this.a, this.h, i3, i2 - i3) : "";
    }

    public String h(String str) {
        int iW = w(str);
        if (iW == -1) {
            return j();
        }
        String strCacheString = cacheString(this.a, this.h, this.e, iW);
        this.e += iW;
        return strCacheString;
    }

    public String i(char... cArr) {
        bufferUp();
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr2 = this.a;
        while (true) {
            int i4 = this.e;
            if (i4 >= i3 || Arrays.binarySearch(cArr, cArr2[i4]) >= 0) {
                break;
            }
            this.e++;
        }
        int i5 = this.e;
        return i5 > i2 ? cacheString(this.a, this.h, i2, i5 - i2) : "";
    }

    public boolean isEmpty() {
        bufferUp();
        return this.e >= this.c;
    }

    public String j() {
        bufferUp();
        char[] cArr = this.a;
        String[] strArr = this.h;
        int i2 = this.e;
        String strCacheString = cacheString(cArr, strArr, i2, this.c - i2);
        this.e = this.c;
        return strCacheString;
    }

    public boolean k(String str) {
        Locale locale = Locale.ENGLISH;
        return w(str.toLowerCase(locale)) > -1 || w(str.toUpperCase(locale)) > -1;
    }

    public void l() {
        this.g = this.e;
    }

    public boolean m(String str) {
        bufferUp();
        if (!p(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean n(String str) {
        if (!t(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean o(char c) {
        return !isEmpty() && this.a[this.e] == c;
    }

    public boolean p(String str) {
        bufferUp();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != this.a[this.e + i2]) {
                return false;
            }
        }
        return true;
    }

    public int pos() {
        return this.f + this.e;
    }

    public boolean q(char... cArr) {
        if (isEmpty()) {
            return false;
        }
        bufferUp();
        char c = this.a[this.e];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public boolean r(char[] cArr) {
        bufferUp();
        return !isEmpty() && Arrays.binarySearch(cArr, this.a[this.e]) >= 0;
    }

    public boolean s() {
        char c;
        return !isEmpty() && (c = this.a[this.e]) >= '0' && c <= '9';
    }

    public boolean t(String str) {
        bufferUp();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.toUpperCase(str.charAt(i2)) != Character.toUpperCase(this.a[this.e + i2])) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        char[] cArr = this.a;
        int i2 = this.e;
        return new String(cArr, i2, this.c - i2);
    }

    public boolean u() {
        if (isEmpty()) {
            return false;
        }
        char c = this.a[this.e];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || Character.isLetter(c);
    }

    public int v(char c) {
        bufferUp();
        for (int i2 = this.e; i2 < this.c; i2++) {
            if (c == this.a[i2]) {
                return i2 - this.e;
            }
        }
        return -1;
    }

    public int w(CharSequence charSequence) {
        bufferUp();
        char cCharAt = charSequence.charAt(0);
        int i2 = this.e;
        while (i2 < this.c) {
            if (cCharAt != this.a[i2]) {
                do {
                    i2++;
                    if (i2 >= this.c) {
                        break;
                    }
                } while (cCharAt != this.a[i2]);
            }
            int i3 = i2 + 1;
            int length = (charSequence.length() + i3) - 1;
            int i4 = this.c;
            if (i2 < i4 && length <= i4) {
                int i5 = i3;
                for (int i6 = 1; i5 < length && charSequence.charAt(i6) == this.a[i5]; i6++) {
                    i5++;
                }
                if (i5 == length) {
                    return i2 - this.e;
                }
            }
            i2 = i3;
        }
        return -1;
    }

    public boolean x(int i2, int i3, String str) {
        return y(this.a, i2, i3, str);
    }

    public void z() {
        this.e = this.g;
    }

    public gu1(Reader reader) {
        this(reader, 4096);
    }

    public gu1(String str) {
        this(new StringReader(str), str.length());
    }
}
