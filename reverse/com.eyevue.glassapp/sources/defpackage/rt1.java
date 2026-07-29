package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public final class rt1 {
    public int b = -1;
    public final Map<Character, String> a = new HashMap();

    public static class a extends qt1 {
        public final char[][] c;
        public final int d;

        public a(char[][] replacements) {
            this.c = replacements;
            this.d = replacements.length;
        }

        @Override // defpackage.qt1
        @tv1
        public char[] a(char c) {
            if (c < this.d) {
                return this.c[c];
            }
            return null;
        }

        @Override // defpackage.qt1, defpackage.fx4
        public String escape(String s) {
            int length = s.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = s.charAt(i);
                char[][] cArr = this.c;
                if (cCharAt < cArr.length && cArr[cCharAt] != null) {
                    return b(s, i);
                }
            }
            return s;
        }
    }

    @vn1
    public rt1 addEscape(char c, String r) {
        this.a.put(Character.valueOf(c), (String) bqc.checkNotNull(r));
        if (c > this.b) {
            this.b = c;
        }
        return this;
    }

    @vn1
    public rt1 addEscapes(char[] cs, String r) {
        bqc.checkNotNull(r);
        for (char c : cs) {
            addEscape(c, r);
        }
        return this;
    }

    public char[][] toArray() {
        char[][] cArr = new char[this.b + 1][];
        for (Map.Entry<Character, String> entry : this.a.entrySet()) {
            cArr[entry.getKey().charValue()] = entry.getValue().toCharArray();
        }
        return cArr;
    }

    public fx4 toEscaper() {
        return new a(toArray());
    }
}
