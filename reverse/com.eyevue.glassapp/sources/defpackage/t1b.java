package defpackage;

import android.os.Build;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes.dex */
public final class t1b {
    @dza
    public static final m1b NullableInputConnectionWrapper(@dza InputConnection inputConnection, @dza gm6<? super m1b, u1h> gm6Var) {
        return Build.VERSION.SDK_INT >= 34 ? new s1b(inputConnection, gm6Var) : new p1b(inputConnection, gm6Var);
    }
}
