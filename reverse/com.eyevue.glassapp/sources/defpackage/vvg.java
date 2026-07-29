package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public class vvg {
    public static final cwg a;
    public static final gc9<String, Typeface> b;

    @fpd({fpd.a.LIBRARY})
    public static class a extends vd6.d {

        @l1b
        public vod.f j;

        public a(@l1b vod.f fVar) {
            this.j = fVar;
        }

        @Override // vd6.d
        public void onTypefaceRequestFailed(int i) {
            vod.f fVar = this.j;
            if (fVar != null) {
                fVar.lambda$callbackFailAsync$1(i);
            }
        }

        @Override // vd6.d
        public void onTypefaceRetrieved(@kya Typeface typeface) {
            vod.f fVar = this.j;
            if (fVar != null) {
                fVar.lambda$callbackSuccessAsync$0(typeface);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new bwg();
        } else if (i >= 28) {
            a = new awg();
        } else {
            a = new zvg();
        }
        b = new gc9<>(16);
    }

    private vvg() {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public static void clearCache() {
        b.evictAll();
    }

    @kya
    public static Typeface create(@kya Context context, @l1b Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static Typeface createFromFontInfo(@kya Context context, @l1b CancellationSignal cancellationSignal, @kya vd6.c[] cVarArr, int i) {
        return a.createFromFontInfo(context, cancellationSignal, cVarArr, i);
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static Typeface createFromResourcesFamilyXml(@kya Context context, @kya gd6.b bVar, @kya Resources resources, int i, @l1b String str, int i2, int i3, @l1b vod.f fVar, @l1b Handler handler, boolean z) {
        Typeface typefaceCreateFromFontFamilyFilesResourceEntry;
        if (bVar instanceof gd6.f) {
            gd6.f fVar2 = (gd6.f) bVar;
            Typeface systemFontFamily = getSystemFontFamily(fVar2.getSystemFontFamilyName());
            if (systemFontFamily != null) {
                if (fVar != null) {
                    fVar.callbackSuccessAsync(systemFontFamily, handler);
                }
                return systemFontFamily;
            }
            typefaceCreateFromFontFamilyFilesResourceEntry = vd6.requestFont(context, fVar2.getRequest(), i3, !z ? fVar != null : fVar2.getFetchStrategy() != 0, z ? fVar2.getTimeout() : -1, vod.f.getHandler(handler), new a(fVar));
        } else {
            typefaceCreateFromFontFamilyFilesResourceEntry = a.createFromFontFamilyFilesResourceEntry(context, (gd6.d) bVar, resources, i3);
            if (fVar != null) {
                if (typefaceCreateFromFontFamilyFilesResourceEntry != null) {
                    fVar.callbackSuccessAsync(typefaceCreateFromFontFamilyFilesResourceEntry, handler);
                } else {
                    fVar.callbackFailAsync(-3, handler);
                }
            }
        }
        if (typefaceCreateFromFontFamilyFilesResourceEntry != null) {
            b.put(createResourceUid(resources, i, str, i2, i3), typefaceCreateFromFontFamilyFilesResourceEntry);
        }
        return typefaceCreateFromFontFamilyFilesResourceEntry;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static Typeface createFromResourcesFontFile(@kya Context context, @kya Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceCreateFromResourcesFontFile = a.createFromResourcesFontFile(context, resources, i, str, i3);
        if (typefaceCreateFromResourcesFontFile != null) {
            b.put(createResourceUid(resources, i, str, i2, i3), typefaceCreateFromResourcesFontFile);
        }
        return typefaceCreateFromResourcesFontFile;
    }

    private static String createResourceUid(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static Typeface findFromCache(@kya Resources resources, int i, @l1b String str, int i2, int i3) {
        return b.get(createResourceUid(resources, i, str, i2, i3));
    }

    @l1b
    private static Typeface getBestFontFromFamily(Context context, Typeface typeface, int i) {
        cwg cwgVar = a;
        gd6.d dVarE = cwgVar.e(typeface);
        if (dVarE == null) {
            return null;
        }
        return cwgVar.createFromFontFamilyFilesResourceEntry(context, dVarE, context.getResources(), i);
    }

    private static Typeface getSystemFontFamily(@l1b String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    @Deprecated
    public static Typeface findFromCache(@kya Resources resources, int i, int i2) {
        return findFromCache(resources, i, null, 0, i2);
    }

    @kya
    public static Typeface create(@kya Context context, @l1b Typeface typeface, @nu7(from = 1, to = 1000) int i, boolean z) {
        if (context != null) {
            fqc.checkArgumentInRange(i, 1, 1000, "weight");
            if (typeface == null) {
                typeface = Typeface.DEFAULT;
            }
            return a.c(context, typeface, i, z);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    @Deprecated
    public static Typeface createFromResourcesFontFile(@kya Context context, @kya Resources resources, int i, String str, int i2) {
        return createFromResourcesFontFile(context, resources, i, str, 0, i2);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    @Deprecated
    public static Typeface createFromResourcesFamilyXml(@kya Context context, @kya gd6.b bVar, @kya Resources resources, int i, int i2, @l1b vod.f fVar, @l1b Handler handler, boolean z) {
        return createFromResourcesFamilyXml(context, bVar, resources, i, null, 0, i2, fVar, handler, z);
    }
}
