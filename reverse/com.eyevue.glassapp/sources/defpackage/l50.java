package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public abstract class l50 extends j1h {
    public final char[][] c;
    public final int d;
    public final int e;
    public final int f;
    public final char g;
    public final char h;

    public l50(Map<Character, String> replacementMap, int safeMin, int safeMax, String unsafeReplacement) {
        this(k50.create(replacementMap), safeMin, safeMax, unsafeReplacement);
    }

    @Override // defpackage.j1h
    @tv1
    public final char[] b(int cp) {
        char[] cArr;
        if (cp < this.d && (cArr = this.c[cp]) != null) {
            return cArr;
        }
        if (cp < this.e || cp > this.f) {
            return e(cp);
        }
        return null;
    }

    @Override // defpackage.j1h
    public final int d(CharSequence csq, int index, int end) {
        while (index < end) {
            char cCharAt = csq.charAt(index);
            if ((cCharAt < this.d && this.c[cCharAt] != null) || cCharAt > this.h || cCharAt < this.g) {
                break;
            }
            index++;
        }
        return index;
    }

    @tv1
    public abstract char[] e(int cp);

    @Override // defpackage.j1h, defpackage.fx4
    public final String escape(String s) {
        bqc.checkNotNull(s);
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            if ((cCharAt < this.d && this.c[cCharAt] != null) || cCharAt > this.h || cCharAt < this.g) {
                return c(s, i);
            }
        }
        return s;
    }

    public l50(k50 escaperMap, int safeMin, int safeMax, String unsafeReplacement) {
        bqc.checkNotNull(escaperMap);
        char[][] cArrB = escaperMap.b();
        this.c = cArrB;
        this.d = cArrB.length;
        if (safeMax < safeMin) {
            safeMax = -1;
            safeMin = Integer.MAX_VALUE;
        }
        this.e = safeMin;
        this.f = safeMax;
        if (safeMin >= 55296) {
            this.g = (char) 65535;
            this.h = (char) 0;
        } else {
            this.g = (char) safeMin;
            this.h = (char) Math.min(safeMax, 55295);
        }
    }
}
