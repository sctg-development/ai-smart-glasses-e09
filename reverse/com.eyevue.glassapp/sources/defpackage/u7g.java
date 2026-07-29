package defpackage;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class u7g {
    public static int a = 0;
    public static boolean b = false;
    public static y7g c;

    private static void applyTheme(Activity activity, int i) {
        activity.setTheme(i);
    }

    public static void changeTheme(Activity activity, int i) {
        if (getCurrentTheme(activity) == i) {
            return;
        }
        saveTheme(activity, i);
        applyTheme(activity, i);
        recreateActivityViews(activity);
    }

    public static int getCurrentTheme(Activity activity) {
        return getSavedTheme(activity);
    }

    public static int getSavedTheme(Context context) {
        y7g y7gVar = c;
        return y7gVar != null ? y7gVar.getSavedTheme(context, a) : a;
    }

    public static void init(y7g y7gVar, Context context, int i) {
        if (!b) {
            b = true;
        }
        c = y7gVar;
        a = i;
        applyTheme((Activity) context, getSavedTheme(context));
    }

    public static void initTheme(int i) {
        a = i;
    }

    private static void recreateActivityViews(Activity activity) {
        try {
            v7g v7gVar = new v7g();
            v7gVar.a = 1;
            e0b.defaultCenter().publish(v7gVar);
        } catch (Exception unused) {
            activity.recreate();
        }
    }

    private static void saveTheme(Context context, int i) {
        y7g y7gVar = c;
        if (y7gVar != null) {
            y7gVar.saveTheme(context, i);
        }
    }
}
