package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
@smd(23)
public final class wn4 implements co4 {
    @Override // defpackage.co4
    @la4
    public void setUp(@dza auf aufVar, @dza auf aufVar2, @dza Window window, @dza View view, boolean z, boolean z2) {
        t08.checkNotNullParameter(aufVar, "statusBarStyle");
        t08.checkNotNullParameter(aufVar2, "navigationBarStyle");
        t08.checkNotNullParameter(window, "window");
        t08.checkNotNullParameter(view, "view");
        rsh.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(aufVar.getScrim$activity_release(z));
        window.setNavigationBarColor(aufVar2.getDarkScrim$activity_release());
        new avh(window, view).setAppearanceLightStatusBars(!z);
    }
}
