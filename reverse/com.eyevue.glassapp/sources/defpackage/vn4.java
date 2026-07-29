package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public final class vn4 implements co4 {
    @Override // defpackage.co4
    @la4
    public void setUp(@dza auf aufVar, @dza auf aufVar2, @dza Window window, @dza View view, boolean z, boolean z2) {
        t08.checkNotNullParameter(aufVar, "statusBarStyle");
        t08.checkNotNullParameter(aufVar2, "navigationBarStyle");
        t08.checkNotNullParameter(window, "window");
        t08.checkNotNullParameter(view, "view");
        rsh.setDecorFitsSystemWindows(window, false);
        window.addFlags(67108864);
        window.addFlags(134217728);
    }
}
