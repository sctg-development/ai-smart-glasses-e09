package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class mjh {
    public static final String a = "ViewUtils";
    public static Method b;

    @ow1(api = 27)
    @fpd({fpd.a.LIBRARY})
    public static final boolean c;

    static {
        c = Build.VERSION.SDK_INT >= 27;
        try {
            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
            b = declaredMethod;
            if (declaredMethod.isAccessible()) {
                return;
            }
            b.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
    }

    private mjh() {
    }

    public static void computeFitSystemWindows(View view, Rect rect, Rect rect2) {
        Method method = b;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean isLayoutRtl(View view) {
        return vfh.getLayoutDirection(view) == 1;
    }

    public static void makeOptionalFitsSystemWindows(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}
