package defpackage;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public final class k50 {
    public static final char[][] b = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 0, 0);
    public final char[][] a;

    private k50(char[][] replacementArray) {
        this.a = replacementArray;
    }

    @nkh
    public static char[][] a(Map<Character, String> map) {
        bqc.checkNotNull(map);
        if (map.isEmpty()) {
            return b;
        }
        char[][] cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
        for (Character ch : map.keySet()) {
            cArr[ch.charValue()] = map.get(ch).toCharArray();
        }
        return cArr;
    }

    public static k50 create(Map<Character, String> replacements) {
        return new k50(a(replacements));
    }

    public char[][] b() {
        return this.a;
    }
}
