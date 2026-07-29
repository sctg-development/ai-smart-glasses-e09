package defpackage;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingComponent;

/* JADX INFO: loaded from: classes3.dex */
public class ve3 {
    public static ue3 a = new DataBinderMapperImpl();
    public static DataBindingComponent b = null;

    private ve3() {
    }

    public static <T extends fgh> T a(DataBindingComponent dataBindingComponent, View view, int i) {
        return (T) a.getDataBinder(dataBindingComponent, view, i);
    }

    public static <T extends fgh> T b(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        return (T) a.getDataBinder(dataBindingComponent, viewArr, i);
    }

    @l1b
    public static <T extends fgh> T bind(@kya View view) {
        return (T) bind(view, b);
    }

    private static <T extends fgh> T bindToAddedViews(DataBindingComponent dataBindingComponent, ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        int i3 = childCount - i;
        if (i3 == 1) {
            return (T) a(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i2);
        }
        View[] viewArr = new View[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            viewArr[i4] = viewGroup.getChildAt(i4 + i);
        }
        return (T) b(dataBindingComponent, viewArr, i2);
    }

    @l1b
    public static String convertBrIdToString(int i) {
        return a.convertBrIdToString(i);
    }

    @l1b
    public static <T extends fgh> T findBinding(@kya View view) {
        while (view != null) {
            T t = (T) fgh.m(view);
            if (t != null) {
                return t;
            }
            Object tag = view.getTag();
            if (tag instanceof String) {
                String str = (String) tag;
                if (str.startsWith(itg.w) && str.endsWith("_0")) {
                    char cCharAt = str.charAt(6);
                    int iIndexOf = str.indexOf(47, 7);
                    if (cCharAt == '/') {
                        if (iIndexOf == -1) {
                            return null;
                        }
                    } else if (cCharAt == '-' && iIndexOf != -1 && str.indexOf(47, iIndexOf + 1) == -1) {
                        return null;
                    }
                }
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    @l1b
    public static <T extends fgh> T getBinding(@kya View view) {
        return (T) fgh.m(view);
    }

    @l1b
    public static DataBindingComponent getDefaultComponent() {
        return b;
    }

    public static <T extends fgh> T inflate(@kya LayoutInflater layoutInflater, int i, @l1b ViewGroup viewGroup, boolean z) {
        return (T) inflate(layoutInflater, i, viewGroup, z, b);
    }

    public static <T extends fgh> T setContentView(@kya Activity activity, int i) {
        return (T) setContentView(activity, i, b);
    }

    public static void setDefaultComponent(@l1b DataBindingComponent dataBindingComponent) {
        b = dataBindingComponent;
    }

    @l1b
    public static <T extends fgh> T bind(@kya View view, DataBindingComponent dataBindingComponent) {
        T t = (T) getBinding(view);
        if (t != null) {
            return t;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        int layoutId = a.getLayoutId((String) tag);
        if (layoutId != 0) {
            return (T) a.getDataBinder(dataBindingComponent, view, layoutId);
        }
        throw new IllegalArgumentException("View is not a binding layout. Tag: " + tag);
    }

    public static <T extends fgh> T inflate(@kya LayoutInflater layoutInflater, int i, @l1b ViewGroup viewGroup, boolean z, @l1b DataBindingComponent dataBindingComponent) {
        boolean z2 = viewGroup != null && z;
        return z2 ? (T) bindToAddedViews(dataBindingComponent, viewGroup, z2 ? viewGroup.getChildCount() : 0, i) : (T) a(dataBindingComponent, layoutInflater.inflate(i, viewGroup, z), i);
    }

    public static <T extends fgh> T setContentView(@kya Activity activity, int i, @l1b DataBindingComponent dataBindingComponent) {
        activity.setContentView(i);
        return (T) bindToAddedViews(dataBindingComponent, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i);
    }
}
