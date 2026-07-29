package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class w3b {
    private w3b() {
    }

    public static boolean equals(@l1b Object obj, @l1b Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static int hash(@l1b Object... objArr) {
        return Objects.hash(objArr);
    }

    public static int hashCode(@l1b Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @kya
    public static <T> T requireNonNull(@l1b T t) {
        t.getClass();
        return t;
    }

    @l1b
    public static String toString(@l1b Object obj, @l1b String str) {
        return obj != null ? obj.toString() : str;
    }

    @kya
    public static <T> T requireNonNull(@l1b T t, @kya String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }
}
