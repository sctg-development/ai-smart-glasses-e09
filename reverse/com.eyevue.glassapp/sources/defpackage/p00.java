package defpackage;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(29)
public final class p00 {

    @dza
    public static final p00 a = new p00();
    public static final int b = 0;

    private p00() {
    }

    @la4
    public final int getRecommendedTimeoutMillis(@dza AccessibilityManager accessibilityManager, int i, int i2) {
        return accessibilityManager.getRecommendedTimeoutMillis(i, i2);
    }
}
