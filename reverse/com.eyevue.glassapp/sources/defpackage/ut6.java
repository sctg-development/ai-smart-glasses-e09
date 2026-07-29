package defpackage;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@smd(21)
public class ut6 implements tt6 {
    public static boolean C = false;
    public static final String b = "GhostViewApi21";
    public static Class<?> c;
    public static boolean d;
    public static Method e;
    public static boolean f;
    public static Method m;
    public final View a;

    private ut6(@kya View view) {
        this.a = view;
    }

    public static tt6 a(View view, ViewGroup viewGroup, Matrix matrix) {
        fetchAddGhostMethod();
        Method method = e;
        if (method != null) {
            try {
                return new ut6((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
        return null;
    }

    public static void b(View view) {
        fetchRemoveGhostMethod();
        Method method = m;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
    }

    private static void fetchAddGhostMethod() {
        if (f) {
            return;
        }
        try {
            fetchGhostViewClass();
            Method declaredMethod = c.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            e = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e2) {
            Log.i(b, "Failed to retrieve addGhost method", e2);
        }
        f = true;
    }

    private static void fetchGhostViewClass() {
        if (d) {
            return;
        }
        try {
            c = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e2) {
            Log.i(b, "Failed to retrieve GhostView class", e2);
        }
        d = true;
    }

    private static void fetchRemoveGhostMethod() {
        if (C) {
            return;
        }
        try {
            fetchGhostViewClass();
            Method declaredMethod = c.getDeclaredMethod("removeGhost", View.class);
            m = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e2) {
            Log.i(b, "Failed to retrieve removeGhost method", e2);
        }
        C = true;
    }

    @Override // defpackage.tt6
    public void reserveEndViewTransition(ViewGroup viewGroup, View view) {
    }

    @Override // defpackage.tt6
    public void setVisibility(int i) {
        this.a.setVisibility(i);
    }
}
