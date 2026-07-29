package defpackage;

import android.graphics.Typeface;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
@fpd({fpd.a.LIBRARY})
@nrf({"SoonBlockedPrivateApi"})
public final class crh {
    public static final String a = "WeightTypeface";
    public static final String b = "native_instance";
    public static final String c = "nativeCreateFromTypeface";
    public static final String d = "nativeCreateWeightAlias";
    public static final Field e;
    public static final Method f;
    public static final Method g;
    public static final Constructor<Typeface> h;

    @k07("sWeightCacheLock")
    public static final q89<SparseArray<Typeface>> i;
    public static final Object j;

    static {
        Field declaredField;
        Constructor<Typeface> declaredConstructor;
        Method declaredMethod;
        Method declaredMethod2;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            declaredMethod = Typeface.class.getDeclaredMethod(c, cls, cls2);
            declaredMethod.setAccessible(true);
            declaredMethod2 = Typeface.class.getDeclaredMethod(d, cls, cls2);
            declaredMethod2.setAccessible(true);
            declaredConstructor = Typeface.class.getDeclaredConstructor(cls);
            declaredConstructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e2) {
            Log.e("WeightTypeface", e2.getClass().getName(), e2);
            declaredField = null;
            declaredConstructor = null;
            declaredMethod = null;
            declaredMethod2 = null;
        }
        e = declaredField;
        f = declaredMethod;
        g = declaredMethod2;
        h = declaredConstructor;
        i = new q89<>(3);
        j = new Object();
    }

    private crh() {
    }

    @l1b
    public static Typeface a(@kya Typeface typeface, int i2, boolean z) {
        if (!isPrivateApiAvailable()) {
            return null;
        }
        int i3 = (i2 << 1) | (z ? 1 : 0);
        synchronized (j) {
            try {
                long nativeInstance = getNativeInstance(typeface);
                q89<SparseArray<Typeface>> q89Var = i;
                SparseArray<Typeface> sparseArray = q89Var.get(nativeInstance);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>(4);
                    q89Var.put(nativeInstance, sparseArray);
                } else {
                    Typeface typeface2 = sparseArray.get(i3 == true ? 1 : 0);
                    if (typeface2 != null) {
                        return typeface2;
                    }
                }
                Typeface typefaceCreate = z == typeface.isItalic() ? create(nativeCreateWeightAlias(nativeInstance, i2)) : create(nativeCreateFromTypefaceWithExactStyle(nativeInstance, i2, z));
                sparseArray.put(i3 == true ? 1 : 0, typefaceCreate);
                return typefaceCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l1b
    private static Typeface create(long j2) {
        try {
            return h.newInstance(Long.valueOf(j2));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static long getNativeInstance(@kya Typeface typeface) {
        try {
            return e.getLong(typeface);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static boolean isPrivateApiAvailable() {
        return e != null;
    }

    @nrf({"BanUncheckedReflection"})
    private static long nativeCreateFromTypefaceWithExactStyle(long j2, int i2, boolean z) {
        try {
            Long l = (Long) f.invoke(null, Long.valueOf(j2), Integer.valueOf(z ? 2 : 0));
            l.longValue();
            return ((Long) g.invoke(null, l, Integer.valueOf(i2))).longValue();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @nrf({"BanUncheckedReflection"})
    private static long nativeCreateWeightAlias(long j2, int i2) {
        try {
            return ((Long) g.invoke(null, Long.valueOf(j2), Integer.valueOf(i2))).longValue();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }
}
