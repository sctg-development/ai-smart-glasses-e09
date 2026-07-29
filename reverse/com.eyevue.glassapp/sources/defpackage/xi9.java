package defpackage;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class xi9 {
    @l1b
    public static TypedValue resolve(@kya Context context, @qb0 int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean resolveBoolean(@kya Context context, @qb0 int i, boolean z) {
        TypedValue typedValueResolve = resolve(context, i);
        if (typedValueResolve == null || typedValueResolve.type != 18) {
            return z;
        }
        return typedValueResolve.data != 0;
    }

    public static boolean resolveBooleanOrThrow(@kya Context context, @qb0 int i, @kya String str) {
        return resolveOrThrow(context, i, str) != 0;
    }

    @v1d
    public static int resolveDimension(@kya Context context, @qb0 int i, @z54 int i2) {
        TypedValue typedValueResolve = resolve(context, i);
        return (int) ((typedValueResolve == null || typedValueResolve.type != 5) ? context.getResources().getDimension(i2) : typedValueResolve.getDimension(context.getResources().getDisplayMetrics()));
    }

    public static int resolveInteger(@kya Context context, @qb0 int i, int i2) {
        TypedValue typedValueResolve = resolve(context, i);
        return (typedValueResolve == null || typedValueResolve.type != 16) ? i2 : typedValueResolve.data;
    }

    @v1d
    public static int resolveMinimumAccessibleTouchTarget(@kya Context context) {
        return resolveDimension(context, R.attr.minTouchTargetSize, R.dimen.mtrl_min_touch_target_size);
    }

    public static int resolveOrThrow(@kya Context context, @qb0 int i, @kya String str) {
        return resolveTypedValueOrThrow(context, i, str).data;
    }

    @kya
    public static TypedValue resolveTypedValueOrThrow(@kya View view, @qb0 int i) {
        return resolveTypedValueOrThrow(view.getContext(), i, view.getClass().getCanonicalName());
    }

    public static int resolveOrThrow(@kya View view, @qb0 int i) {
        return resolveTypedValueOrThrow(view, i).data;
    }

    @kya
    public static TypedValue resolveTypedValueOrThrow(@kya Context context, @qb0 int i, @kya String str) {
        TypedValue typedValueResolve = resolve(context, i);
        if (typedValueResolve != null) {
            return typedValueResolve;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }
}
