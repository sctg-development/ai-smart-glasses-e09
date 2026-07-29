package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public abstract class j50 extends qt1 {
    public final char[][] c;
    public final int d;
    public final char e;
    public final char f;

    public j50(Map<Character, String> replacementMap, char safeMin, char safeMax) {
        this(k50.create(replacementMap), safeMin, safeMax);
    }

    @Override // defpackage.qt1
    @tv1
    public final char[] a(char c) {
        char[] cArr;
        if (c < this.d && (cArr = this.c[c]) != null) {
            return cArr;
        }
        if (c < this.e || c > this.f) {
            return c(c);
        }
        return null;
    }

    @tv1
    public abstract char[] c(char c);

    @Override // defpackage.qt1, defpackage.fx4
    public final String escape(String s) {
        bqc.checkNotNull(s);
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            if ((cCharAt < this.d && this.c[cCharAt] != null) || cCharAt > this.f || cCharAt < this.e) {
                return b(s, i);
            }
        }
        return s;
    }

    public j50(k50 escaperMap, char safeMin, char safeMax) {
        bqc.checkNotNull(escaperMap);
        char[][] cArrB = escaperMap.b();
        this.c = cArrB;
        this.d = cArrB.length;
        if (safeMax < safeMin) {
            safeMax = 0;
            safeMin = 65535;
        }
        this.e = safeMin;
        this.f = safeMax;
    }
}
