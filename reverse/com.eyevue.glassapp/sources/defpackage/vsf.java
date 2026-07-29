package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class vsf {
    public final a[] a;
    public final int b;

    public static class a {
        public final String a;
        public final char[] b;
        public final int c;

        public a(String str, int i) {
            this.a = str;
            this.b = str.toCharArray();
            this.c = i;
        }
    }

    public vsf(int i) {
        this.b = i - 1;
        this.a = new a[i];
        addSymbol("$ref", 0, 4, 1185263);
        addSymbol(p48.c, 0, 5, 62680954);
    }

    public static int hash(char[] cArr, int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            i4 = (i4 * 31) + cArr[i];
            i3++;
            i++;
        }
        return i4;
    }

    private static String subString(String str, int i, int i2) {
        char[] cArr = new char[i2];
        str.getChars(i, i2 + i, cArr, 0);
        return new String(cArr);
    }

    public String addSymbol(char[] cArr, int i, int i2, int i3) {
        int i4 = this.b & i3;
        a aVar = this.a[i4];
        if (aVar == null) {
            String strIntern = new String(cArr, i, i2).intern();
            this.a[i4] = new a(strIntern, i3);
            return strIntern;
        }
        if (i3 == aVar.c && i2 == aVar.b.length) {
            for (int i5 = 0; i5 < i2; i5++) {
                if (cArr[i + i5] == aVar.b[i5]) {
                }
            }
            return aVar.a;
        }
        return new String(cArr, i, i2);
    }

    public String addSymbol(String str, int i, int i2, int i3) {
        int i4 = this.b & i3;
        a aVar = this.a[i4];
        if (aVar != null) {
            if (i3 == aVar.c && i2 == aVar.b.length && str.regionMatches(i, aVar.a, 0, i2)) {
                return aVar.a;
            }
            return subString(str, i, i2);
        }
        if (i2 != str.length()) {
            str = subString(str, i, i2);
        }
        String strIntern = str.intern();
        this.a[i4] = new a(strIntern, i3);
        return strIntern;
    }
}
