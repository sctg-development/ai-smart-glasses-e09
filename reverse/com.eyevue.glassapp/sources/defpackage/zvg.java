package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class zvg extends wvg {
    public static final int A = -1;
    public static final String t = "TypefaceCompatApi26Impl";
    public static final String u = "android.graphics.FontFamily";
    public static final String v = "addFontFromAssetManager";
    public static final String w = "addFontFromBuffer";
    public static final String x = "createFromFamiliesWithDefault";
    public static final String y = "freeze";
    public static final String z = "abortCreation";
    public final Class<?> m;
    public final Constructor<?> n;
    public final Method o;
    public final Method p;
    public final Method q;
    public final Method r;
    public final Method s;

    public zvg() {
        Class<?> clsJ;
        Constructor<?> constructorK;
        Method methodG;
        Method methodH;
        Method methodL;
        Method methodF;
        Method methodI;
        try {
            clsJ = j();
            constructorK = k(clsJ);
            methodG = g(clsJ);
            methodH = h(clsJ);
            methodL = l(clsJ);
            methodF = f(clsJ);
            methodI = i(clsJ);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e(t, "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            clsJ = null;
            constructorK = null;
            methodG = null;
            methodH = null;
            methodL = null;
            methodF = null;
            methodI = null;
        }
        this.m = clsJ;
        this.n = constructorK;
        this.o = methodG;
        this.p = methodH;
        this.q = methodL;
        this.r = methodF;
        this.s = methodI;
    }

    private void abortCreation(Object obj) {
        try {
            this.r.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean addFontFromAssetManager(Context context, Object obj, String str, int i, int i2, int i3, @l1b FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.o.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean addFontFromBuffer(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.p.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean freeze(Object obj) {
        try {
            return ((Boolean) this.q.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean isFontFamilyPrivateAPIAvailable() {
        if (this.o == null) {
            Log.w(t, "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.o != null;
    }

    @l1b
    private Object newFamily() {
        try {
            return this.n.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.wvg, defpackage.cwg
    @kya
    public Typeface c(@kya Context context, @kya Typeface typeface, int i, boolean z2) {
        Typeface typefaceA;
        try {
            typefaceA = drh.a(typeface, i, z2);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? super.c(context, typeface, i, z2) : typefaceA;
    }

    @l1b
    public Typeface createFromFamiliesWithDefault(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.m, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.s.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // defpackage.wvg, defpackage.cwg
    @l1b
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, gd6.d dVar, Resources resources, int i) {
        if (!isFontFamilyPrivateAPIAvailable()) {
            return super.createFromFontFamilyFilesResourceEntry(context, dVar, resources, i);
        }
        Object objNewFamily = newFamily();
        if (objNewFamily == null) {
            return null;
        }
        for (gd6.e eVar : dVar.getEntries()) {
            if (!addFontFromAssetManager(context, objNewFamily, eVar.getFileName(), eVar.getTtcIndex(), eVar.getWeight(), eVar.isItalic() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(eVar.getVariationSettings()))) {
                abortCreation(objNewFamily);
                return null;
            }
        }
        if (freeze(objNewFamily)) {
            return createFromFamiliesWithDefault(objNewFamily);
        }
        return null;
    }

    @Override // defpackage.wvg, defpackage.cwg
    @l1b
    public Typeface createFromFontInfo(Context context, @l1b CancellationSignal cancellationSignal, @kya vd6.c[] cVarArr, int i) {
        Typeface typefaceCreateFromFamiliesWithDefault;
        if (cVarArr.length < 1) {
            return null;
        }
        if (!isFontFamilyPrivateAPIAvailable()) {
            vd6.c cVarD = d(cVarArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(cVarD.getUri(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(cVarD.getWeight()).setItalic(cVarD.isItalic()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map<Uri, ByteBuffer> fontInfoIntoByteBuffer = dwg.readFontInfoIntoByteBuffer(context, cVarArr, cancellationSignal);
        Object objNewFamily = newFamily();
        if (objNewFamily == null) {
            return null;
        }
        boolean z2 = false;
        for (vd6.c cVar : cVarArr) {
            ByteBuffer byteBuffer = fontInfoIntoByteBuffer.get(cVar.getUri());
            if (byteBuffer != null) {
                if (!addFontFromBuffer(objNewFamily, byteBuffer, cVar.getTtcIndex(), cVar.getWeight(), cVar.isItalic() ? 1 : 0)) {
                    abortCreation(objNewFamily);
                    return null;
                }
                z2 = true;
            }
        }
        if (!z2) {
            abortCreation(objNewFamily);
            return null;
        }
        if (freeze(objNewFamily) && (typefaceCreateFromFamiliesWithDefault = createFromFamiliesWithDefault(objNewFamily)) != null) {
            return Typeface.create(typefaceCreateFromFamiliesWithDefault, i);
        }
        return null;
    }

    @Override // defpackage.cwg
    @l1b
    public Typeface createFromResourcesFontFile(Context context, Resources resources, int i, String str, int i2) {
        if (!isFontFamilyPrivateAPIAvailable()) {
            return super.createFromResourcesFontFile(context, resources, i, str, i2);
        }
        Object objNewFamily = newFamily();
        if (objNewFamily == null) {
            return null;
        }
        if (!addFontFromAssetManager(context, objNewFamily, str, 0, -1, -1, null)) {
            abortCreation(objNewFamily);
            return null;
        }
        if (freeze(objNewFamily)) {
            return createFromFamiliesWithDefault(objNewFamily);
        }
        return null;
    }

    public Method f(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(z, null);
    }

    public Method g(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(v, AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method h(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        return cls.getMethod(w, ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method i(Class<?> cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance(cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public Class<?> j() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    public Constructor<?> k(Class<?> cls) throws NoSuchMethodException {
        return cls.getConstructor(null);
    }

    public Method l(Class<?> cls) throws NoSuchMethodException {
        return cls.getMethod(y, null);
    }
}
