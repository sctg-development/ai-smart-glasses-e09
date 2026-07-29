package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class lj5 extends kj5 {
    @dza
    public static final oi5 walk(@dza File file, @dza dj5 dj5Var) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(dj5Var, "direction");
        return new oi5(file, dj5Var);
    }

    public static /* synthetic */ oi5 walk$default(File file, dj5 dj5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dj5Var = dj5.TOP_DOWN;
        }
        return walk(file, dj5Var);
    }

    @dza
    public static final oi5 walkBottomUp(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        return walk(file, dj5.BOTTOM_UP);
    }

    @dza
    public static final oi5 walkTopDown(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        return walk(file, dj5.TOP_DOWN);
    }
}
