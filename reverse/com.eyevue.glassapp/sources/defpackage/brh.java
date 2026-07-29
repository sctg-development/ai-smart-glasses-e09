package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public final class brh {
    public static final String a = "WeightTypeface";
    public static final String b = "native_instance";
    public static final Field c;

    @k07("sWeightCacheLock")
    public static final q89<SparseArray<Typeface>> d;
    public static final Object e;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception e2) {
            Log.e("WeightTypeface", e2.getClass().getName(), e2);
            declaredField = null;
        }
        c = declaredField;
        d = new q89<>(3);
        e = new Object();
    }

    private brh() {
    }

    @l1b
    public static Typeface a(@kya cwg cwgVar, @kya Context context, @kya Typeface typeface, int i, boolean z) {
        if (!isPrivateApiAvailable()) {
            return null;
        }
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (e) {
            try {
                long nativeInstance = getNativeInstance(typeface);
                q89<SparseArray<Typeface>> q89Var = d;
                SparseArray<Typeface> sparseArray = q89Var.get(nativeInstance);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>(4);
                    q89Var.put(nativeInstance, sparseArray);
                } else {
                    Typeface typeface2 = sparseArray.get(i2 == true ? 1 : 0);
                    if (typeface2 != null) {
                        return typeface2;
                    }
                }
                Typeface bestFontFromFamily = getBestFontFromFamily(cwgVar, context, typeface, i, z);
                if (bestFontFromFamily == null) {
                    bestFontFromFamily = platformTypefaceCreate(typeface, i, z);
                }
                sparseArray.put(i2 == true ? 1 : 0, bestFontFromFamily);
                return bestFontFromFamily;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    private static Typeface getBestFontFromFamily(@kya cwg cwgVar, @kya Context context, @kya Typeface typeface, int i, boolean z) {
        gd6.d dVarE = cwgVar.e(typeface);
        if (dVarE == null) {
            return null;
        }
        return cwgVar.a(context, dVarE, context.getResources(), i, z);
    }

    private static long getNativeInstance(@kya Typeface typeface) {
        try {
            return ((Number) c.get(typeface)).longValue();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static boolean isPrivateApiAvailable() {
        return c != null;
    }

    private static Typeface platformTypefaceCreate(Typeface typeface, int i, boolean z) {
        int i2 = 0;
        boolean z2 = i >= 600;
        if (z2 || z) {
            if (z2) {
                i2 = !z ? 1 : 3;
            } else {
                i2 = 2;
            }
        }
        return Typeface.create(typeface, i2);
    }
}
