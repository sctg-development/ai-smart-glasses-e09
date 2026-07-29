package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class b8g {
    public static String getAppTheme() {
        return kxd.getInstance().getString("THEMES", "isFollowSys");
    }

    public static String getH5AiSummaryColor(Context context) {
        return isCurrentlyDark(context) ? ol.getInstance().getAiSummaryThemeDarkColor() : ol.getInstance().getAiSummaryThemeLightColor();
    }

    public static boolean isCurrentlyDark(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
