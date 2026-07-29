package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class xvg extends cwg {
    public static final String d = "TypefaceCompatApi24Impl";
    public static final String e = "android.graphics.FontFamily";
    public static final String f = "addFontWeightStyle";
    public static final String g = "createFromFamiliesWithDefault";
    public static final Class<?> h;
    public static final Constructor<?> i;
    public static final Method j;
    public static final Method k;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.e(d, e2.getClass().getName(), e2);
            cls = null;
            method = null;
            method2 = null;
        }
        i = constructor;
        h = cls;
        j = method2;
        k = method;
    }

    private static boolean addFontWeightStyle(Object obj, ByteBuffer byteBuffer, int i2, int i3, boolean z) {
        try {
            return ((Boolean) j.invoke(obj, byteBuffer, Integer.valueOf(i2), null, Integer.valueOf(i3), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface createFromFamiliesWithDefault(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) k.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean isUsable() {
        Method method = j;
        if (method == null) {
            Log.w(d, "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object newFamily() {
        try {
            return i.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.cwg
    @kya
    public Typeface c(@kya Context context, @kya Typeface typeface, int i2, boolean z) {
        Typeface typefaceA;
        try {
            typefaceA = crh.a(typeface, i2, z);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? super.c(context, typeface, i2, z) : typefaceA;
    }

    @Override // defpackage.cwg
    @l1b
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, gd6.d dVar, Resources resources, int i2) {
        Object objNewFamily = newFamily();
        if (objNewFamily == null) {
            return null;
        }
        for (gd6.e eVar : dVar.getEntries()) {
            ByteBuffer byteBufferCopyToDirectBuffer = dwg.copyToDirectBuffer(context, resources, eVar.getResourceId());
            if (byteBufferCopyToDirectBuffer == null || !addFontWeightStyle(objNewFamily, byteBufferCopyToDirectBuffer, eVar.getTtcIndex(), eVar.getWeight(), eVar.isItalic())) {
                return null;
            }
        }
        return createFromFamiliesWithDefault(objNewFamily);
    }

    @Override // defpackage.cwg
    @l1b
    public Typeface createFromFontInfo(Context context, @l1b CancellationSignal cancellationSignal, @kya vd6.c[] cVarArr, int i2) {
        Object objNewFamily = newFamily();
        if (objNewFamily == null) {
            return null;
        }
        rte rteVar = new rte();
        for (vd6.c cVar : cVarArr) {
            Uri uri = cVar.getUri();
            ByteBuffer byteBufferMmap = (ByteBuffer) rteVar.get(uri);
            if (byteBufferMmap == null) {
                byteBufferMmap = dwg.mmap(context, cancellationSignal, uri);
                rteVar.put(uri, byteBufferMmap);
            }
            if (byteBufferMmap == null || !addFontWeightStyle(objNewFamily, byteBufferMmap, cVar.getTtcIndex(), cVar.getWeight(), cVar.isItalic())) {
                return null;
            }
        }
        Typeface typefaceCreateFromFamiliesWithDefault = createFromFamiliesWithDefault(objNewFamily);
        if (typefaceCreateFromFamiliesWithDefault == null) {
            return null;
        }
        return Typeface.create(typefaceCreateFromFamiliesWithDefault, i2);
    }
}
