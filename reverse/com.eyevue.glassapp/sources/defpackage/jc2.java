package defpackage;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jc2 {
    public static final Map<String, String> a;

    static {
        Map<String, String> map;
        try {
            Field declaredField = k97.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(null);
        } catch (Throwable th) {
            Map<String, String> mapEmptyMap = Collections.emptyMap();
            th.printStackTrace();
            map = mapEmptyMap;
        }
        a = map;
    }

    private jc2() {
    }

    public static int codepointsForName(@kya String str, @kya int[] iArr) {
        String str2 = a.get(str);
        if (str2 == null) {
            return 0;
        }
        int length = str2.length();
        if (length == 1) {
            iArr[0] = str2.charAt(0);
        } else {
            iArr[0] = str2.charAt(0);
            iArr[1] = str2.charAt(1);
        }
        return length;
    }

    public static boolean isNamedEntity(@kya String str) {
        return a.containsKey(str);
    }
}
