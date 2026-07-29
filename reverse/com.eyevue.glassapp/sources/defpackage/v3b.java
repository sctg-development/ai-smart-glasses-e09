package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class v3b extends k85 {
    private v3b() {
    }

    public static boolean equal(@tv1 Object a, @tv1 Object b) {
        return a == b || (a != null && a.equals(b));
    }

    public static int hashCode(@tv1 Object... objects) {
        return Arrays.hashCode(objects);
    }
}
