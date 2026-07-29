package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@smd(19)
public final class uj7 implements n {
    public static Field C = null;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static int e;
    public static Field f;
    public static Field m;
    public Activity a;

    public uj7(Activity activity) {
        this.a = activity;
    }

    @be9
    @nrf({"SoonBlockedPrivateApi"})
    private static void initializeReflectiveFields() {
        try {
            e = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            m = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            C = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f = declaredField3;
            declaredField3.setAccessible(true);
            e = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
        if (aVar != j.a.ON_DESTROY) {
            return;
        }
        if (e == 0) {
            initializeReflectiveFields();
        }
        if (e == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.a.getSystemService("input_method");
            try {
                Object obj = f.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) m.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    C.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
