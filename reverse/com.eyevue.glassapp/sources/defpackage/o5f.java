package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes6.dex */
public class o5f {
    public static float a = Resources.getSystem().getDisplayMetrics().density;

    public static int dp2px(float f) {
        return (int) ((f * a) + 0.5f);
    }

    public static float px2dp(int i) {
        return i / a;
    }
}
