package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class vod {
    public static final String a = "ResourcesCompat";
    public static final ThreadLocal<TypedValue> b = new ThreadLocal<>();

    @k07("sColorStateCacheLock")
    public static final WeakHashMap<e, SparseArray<d>> c = new WeakHashMap<>(0);
    public static final Object d = new Object();

    @b00
    public static final int e = 0;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static Drawable a(Resources resources, int i, Resources.Theme theme) {
            return resources.getDrawable(i, theme);
        }

        @la4
        public static Drawable b(Resources resources, int i, int i2, Resources.Theme theme) {
            return resources.getDrawableForDensity(i, i2, theme);
        }
    }

    @smd(23)
    public static class b {
        private b() {
        }

        @la4
        public static int a(Resources resources, int i, Resources.Theme theme) {
            return resources.getColor(i, theme);
        }

        @kya
        @la4
        public static ColorStateList b(@kya Resources resources, @ba2 int i, @l1b Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }
    }

    @smd(29)
    public static class c {
        private c() {
        }

        @la4
        public static float a(@kya Resources resources, @z54 int i) {
            return resources.getFloat(i);
        }
    }

    public static class d {
        public final ColorStateList a;
        public final Configuration b;
        public final int c;

        public d(@kya ColorStateList colorStateList, @kya Configuration configuration, @l1b Resources.Theme theme) {
            this.a = colorStateList;
            this.b = configuration;
            this.c = theme == null ? 0 : theme.hashCode();
        }
    }

    public static final class e {
        public final Resources a;
        public final Resources.Theme b;

        public e(@kya Resources resources, @l1b Resources.Theme theme) {
            this.a = resources;
            this.b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.a.equals(eVar.a) && w3b.equals(this.b, eVar.b);
        }

        public int hashCode() {
            return w3b.hash(this.a, this.b);
        }
    }

    public static abstract class f {
        @kya
        @fpd({fpd.a.LIBRARY})
        public static Handler getHandler(@l1b Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public final void callbackFailAsync(final int i, @l1b Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: xod
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callbackFailAsync$1(i);
                }
            });
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public final void callbackSuccessAsync(@kya final Typeface typeface, @l1b Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: wod
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$callbackSuccessAsync$0(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: onFontRetrievalFailed, reason: merged with bridge method [inline-methods] */
        public abstract void lambda$callbackFailAsync$1(int i);

        /* JADX INFO: renamed from: onFontRetrieved, reason: merged with bridge method [inline-methods] */
        public abstract void lambda$callbackSuccessAsync$0(@kya Typeface typeface);
    }

    public static final class g {

        @smd(23)
        public static class a {
            public static final Object a = new Object();
            public static Method b;
            public static boolean c;

            private a() {
            }

            /* JADX WARN: Code duplicated, block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @nrf({"BanUncheckedReflection"})
            public static void a(@kya Resources.Theme theme) {
                Method method;
                synchronized (a) {
                    if (c) {
                        method = b;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i(vod.a, "Failed to retrieve rebase() method", e);
                        }
                        c = true;
                        method = b;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e2) {
                                Log.i(vod.a, "Failed to invoke rebase() method via reflection", e2);
                                b = null;
                            }
                        }
                    }
                    throw th;
                }
            }
        }

        @smd(29)
        public static class b {
            private b() {
            }

            @la4
            public static void a(@kya Resources.Theme theme) {
                theme.rebase();
            }
        }

        private g() {
        }

        public static void rebase(@kya Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                b.a(theme);
            } else {
                a.a(theme);
            }
        }
    }

    private vod() {
    }

    private static void addColorStateListToCache(@kya e eVar, @ba2 int i, @kya ColorStateList colorStateList, @l1b Resources.Theme theme) {
        synchronized (d) {
            try {
                WeakHashMap<e, SparseArray<d>> weakHashMap = c;
                SparseArray<d> sparseArray = weakHashMap.get(eVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(eVar, sparseArray);
                }
                sparseArray.append(i, new d(colorStateList, eVar.a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void clearCachesForTheme(@kya Resources.Theme theme) {
        synchronized (d) {
            try {
                Iterator<e> it = c.keySet().iterator();
                while (it.hasNext()) {
                    e next = it.next();
                    if (next != null && theme.equals(next.b)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.c == r5.hashCode()) goto L22;
     */
    @defpackage.l1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.content.res.ColorStateList getCachedColorStateList(@defpackage.kya vod.e r5, @defpackage.ba2 int r6) {
        /*
            java.lang.Object r0 = defpackage.vod.d
            monitor-enter(r0)
            java.util.WeakHashMap<vod$e, android.util.SparseArray<vod$d>> r1 = defpackage.vod.c     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L32
            android.util.SparseArray r1 = (android.util.SparseArray) r1     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L45
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L32
            if (r2 <= 0) goto L45
            java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Throwable -> L32
            vod$d r2 = (vod.d) r2     // Catch: java.lang.Throwable -> L32
            if (r2 == 0) goto L45
            android.content.res.Configuration r3 = r2.b     // Catch: java.lang.Throwable -> L32
            android.content.res.Resources r4 = r5.a     // Catch: java.lang.Throwable -> L32
            android.content.res.Configuration r4 = r4.getConfiguration()     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L42
            android.content.res.Resources$Theme r5 = r5.b     // Catch: java.lang.Throwable -> L32
            if (r5 != 0) goto L34
            int r3 = r2.c     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L3e
            goto L34
        L32:
            r5 = move-exception
            goto L48
        L34:
            if (r5 == 0) goto L42
            int r3 = r2.c     // Catch: java.lang.Throwable -> L32
            int r5 = r5.hashCode()     // Catch: java.lang.Throwable -> L32
            if (r3 != r5) goto L42
        L3e:
            android.content.res.ColorStateList r5 = r2.a     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return r5
        L42:
            r1.remove(r6)     // Catch: java.lang.Throwable -> L32
        L45:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            r5 = 0
            return r5
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vod.getCachedColorStateList(vod$e, int):android.content.res.ColorStateList");
    }

    @l1b
    public static Typeface getCachedFont(@kya Context context, @fd6 int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, null, false, true);
    }

    @m92
    public static int getColor(@kya Resources resources, @ba2 int i, @l1b Resources.Theme theme) throws Resources.NotFoundException {
        return b.a(resources, i, theme);
    }

    @l1b
    public static ColorStateList getColorStateList(@kya Resources resources, @ba2 int i, @l1b Resources.Theme theme) throws Resources.NotFoundException {
        e eVar = new e(resources, theme);
        ColorStateList cachedColorStateList = getCachedColorStateList(eVar, i);
        if (cachedColorStateList != null) {
            return cachedColorStateList;
        }
        ColorStateList colorStateListInflateColorStateList = inflateColorStateList(resources, i, theme);
        if (colorStateListInflateColorStateList == null) {
            return b.b(resources, i, theme);
        }
        addColorStateListToCache(eVar, i, colorStateListInflateColorStateList, theme);
        return colorStateListInflateColorStateList;
    }

    @l1b
    public static Drawable getDrawable(@kya Resources resources, @ui4 int i, @l1b Resources.Theme theme) throws Resources.NotFoundException {
        return a.a(resources, i, theme);
    }

    @l1b
    public static Drawable getDrawableForDensity(@kya Resources resources, @ui4 int i, int i2, @l1b Resources.Theme theme) throws Resources.NotFoundException {
        return a.b(resources, i, i2, theme);
    }

    public static float getFloat(@kya Resources resources, @z54 int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return c.a(resources, i);
        }
        TypedValue typedValue = getTypedValue();
        resources.getValue(i, typedValue, true);
        if (typedValue.type == 4) {
            return typedValue.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValue.type) + " is not valid");
    }

    @l1b
    public static Typeface getFont(@kya Context context, @fd6 int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, null, false, false);
    }

    @kya
    private static TypedValue getTypedValue() {
        ThreadLocal<TypedValue> threadLocal = b;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @l1b
    private static ColorStateList inflateColorStateList(Resources resources, int i, @l1b Resources.Theme theme) {
        if (isColorInt(resources, i)) {
            return null;
        }
        try {
            return xa2.createFromXml(resources, resources.getXml(i), theme);
        } catch (Exception e2) {
            Log.w(a, "Failed to inflate ColorStateList, leaving it to the framework", e2);
            return null;
        }
    }

    private static boolean isColorInt(@kya Resources resources, @ba2 int i) {
        TypedValue typedValue = getTypedValue();
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        return i2 >= 28 && i2 <= 31;
    }

    private static Typeface loadFont(@kya Context context, int i, @kya TypedValue typedValue, int i2, @l1b f fVar, @l1b Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceLoadFont = loadFont(context, resources, typedValue, i, i2, fVar, handler, z, z2);
        if (typefaceLoadFont != null || fVar != null || z2) {
            return typefaceLoadFont;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    public static void getFont(@kya Context context, @fd6 int i, @kya f fVar, @l1b Handler handler) throws Resources.NotFoundException {
        fqc.checkNotNull(fVar);
        if (context.isRestricted()) {
            fVar.callbackFailAsync(-4, handler);
        } else {
            loadFont(context, i, new TypedValue(), 0, fVar, handler, false, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    private static Typeface loadFont(@kya Context context, Resources resources, @kya TypedValue typedValue, int i, int i2, @l1b f fVar, @l1b Handler handler, boolean z, boolean z2) {
        CharSequence charSequence = typedValue.string;
        if (charSequence != null) {
            String string = charSequence.toString();
            int i3 = 0;
            if (!string.startsWith("res/")) {
                if (fVar != null) {
                    fVar.callbackFailAsync(-3, handler);
                }
                return null;
            }
            Typeface typefaceFindFromCache = vvg.findFromCache(resources, i, string, typedValue.assetCookie, i2);
            if (typefaceFindFromCache != null) {
                if (fVar != null) {
                    fVar.callbackSuccessAsync(typefaceFindFromCache, handler);
                }
                return typefaceFindFromCache;
            }
            if (z2) {
                return null;
            }
            try {
                try {
                    if (string.toLowerCase().endsWith(androidx.appcompat.widget.a.y)) {
                        gd6.b bVar = gd6.parse(resources.getXml(i), resources);
                        if (bVar == null) {
                            Log.e(a, "Failed to find font-family tag");
                            if (fVar != null) {
                                fVar.callbackFailAsync(-3, handler);
                            }
                            return null;
                        }
                        return vvg.createFromResourcesFamilyXml(context, bVar, resources, i, string, typedValue.assetCookie, i2, fVar, handler, z);
                    }
                    Typeface typefaceCreateFromResourcesFontFile = vvg.createFromResourcesFontFile(context, resources, i, string, typedValue.assetCookie, i2);
                    if (fVar != null) {
                        if (typefaceCreateFromResourcesFontFile != null) {
                            fVar.callbackSuccessAsync(typefaceCreateFromResourcesFontFile, handler);
                        } else {
                            fVar.callbackFailAsync(-3, handler);
                        }
                    }
                    return typefaceCreateFromResourcesFontFile;
                } catch (IOException e2) {
                    e = e2;
                    Log.e(a, "Failed to read xml resource " + string, e);
                    if (fVar != null) {
                        return null;
                    }
                    fVar.callbackFailAsync(i3, handler);
                    return null;
                } catch (XmlPullParserException e3) {
                    e = e3;
                    Log.e(a, "Failed to parse xml resource " + string, e);
                    if (fVar != null) {
                        return null;
                    }
                    fVar.callbackFailAsync(i3, handler);
                    return null;
                }
            } catch (IOException e4) {
                e = e4;
                i3 = -3;
            } catch (XmlPullParserException e5) {
                e = e5;
                i3 = -3;
            }
        } else {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static Typeface getFont(@kya Context context, @fd6 int i, @kya TypedValue typedValue, int i2, @l1b f fVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, typedValue, i2, fVar, null, true, false);
    }
}
