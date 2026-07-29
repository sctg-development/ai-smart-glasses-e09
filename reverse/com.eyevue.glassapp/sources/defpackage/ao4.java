package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class ao4 implements co4 {
    @Override // defpackage.co4
    @la4
    public void setUp(@dza auf aufVar, @dza auf aufVar2, @dza Window window, @dza View view, boolean z, boolean z2) {
        t08.checkNotNullParameter(aufVar, "statusBarStyle");
        t08.checkNotNullParameter(aufVar2, "navigationBarStyle");
        t08.checkNotNullParameter(window, "window");
        t08.checkNotNullParameter(view, "view");
        rsh.setDecorFitsSystemWindows(window, false);
        window.setStatusBarColor(aufVar.getScrimWithEnforcedContrast$activity_release(z));
        window.setNavigationBarColor(aufVar2.getScrimWithEnforcedContrast$activity_release(z2));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(aufVar2.getNightMode$activity_release() == 0);
        avh avhVar = new avh(window, view);
        avhVar.setAppearanceLightStatusBars(!z);
        avhVar.setAppearanceLightNavigationBars(true ^ z2);
    }
}
