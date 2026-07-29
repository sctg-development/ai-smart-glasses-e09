package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class cwg {
    public static final String b = "TypefaceCompatBaseImpl";
    public static final int c = 0;

    @nrf({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, gd6.d> a = new ConcurrentHashMap<>();

    public class a implements d<vd6.c> {
        public a() {
        }

        @Override // cwg.d
        public int getWeight(vd6.c cVar) {
            return cVar.getWeight();
        }

        @Override // cwg.d
        public boolean isItalic(vd6.c cVar) {
            return cVar.isItalic();
        }
    }

    public class b implements d<gd6.e> {
        public b() {
        }

        @Override // cwg.d
        public int getWeight(gd6.e eVar) {
            return eVar.getWeight();
        }

        @Override // cwg.d
        public boolean isItalic(gd6.e eVar) {
            return eVar.isItalic();
        }
    }

    public class c implements d<gd6.e> {
        public c() {
        }

        @Override // cwg.d
        public int getWeight(gd6.e eVar) {
            return eVar.getWeight();
        }

        @Override // cwg.d
        public boolean isItalic(gd6.e eVar) {
            return eVar.isItalic();
        }
    }

    public interface d<T> {
        int getWeight(T t);

        boolean isItalic(T t);
    }

    private void addFontFamily(Typeface typeface, gd6.d dVar) {
        long uniqueKey = getUniqueKey(typeface);
        if (uniqueKey != 0) {
            this.a.put(Long.valueOf(uniqueKey), dVar);
        }
    }

    private gd6.e findBestEntry(gd6.d dVar, int i) {
        return (gd6.e) findBestFont(dVar.getEntries(), i, new b());
    }

    private static <T> T findBestFont(T[] tArr, int i, d<T> dVar) {
        return (T) findBestFont(tArr, (i & 1) == 0 ? 400 : 700, (i & 2) != 0, dVar);
    }

    private static long getUniqueKey(@l1b Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException e) {
            Log.e(b, "Could not retrieve font from family.", e);
            return 0L;
        } catch (NoSuchFieldException e2) {
            Log.e(b, "Could not retrieve font from family.", e2);
            return 0L;
        }
    }

    @l1b
    public Typeface a(Context context, gd6.d dVar, Resources resources, int i, boolean z) {
        gd6.e eVarFindBestEntry = findBestEntry(dVar, i, z);
        if (eVarFindBestEntry == null) {
            return null;
        }
        Typeface typefaceCreateFromResourcesFontFile = vvg.createFromResourcesFontFile(context, resources, eVarFindBestEntry.getResourceId(), eVarFindBestEntry.getFileName(), 0, 0);
        addFontFamily(typefaceCreateFromResourcesFontFile, dVar);
        return typefaceCreateFromResourcesFontFile;
    }

    public Typeface b(Context context, InputStream inputStream) {
        File tempFile = dwg.getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (dwg.copyToFile(tempFile, inputStream)) {
                return Typeface.createFromFile(tempFile.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            tempFile.delete();
        }
    }

    @kya
    public Typeface c(@kya Context context, @kya Typeface typeface, int i, boolean z) {
        Typeface typefaceA;
        try {
            typefaceA = brh.a(this, context, typeface, i, z);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? typeface : typefaceA;
    }

    @l1b
    public Typeface createFromFontFamilyFilesResourceEntry(Context context, gd6.d dVar, Resources resources, int i) {
        gd6.e eVarFindBestEntry = findBestEntry(dVar, i);
        if (eVarFindBestEntry == null) {
            return null;
        }
        Typeface typefaceCreateFromResourcesFontFile = vvg.createFromResourcesFontFile(context, resources, eVarFindBestEntry.getResourceId(), eVarFindBestEntry.getFileName(), 0, i);
        addFontFamily(typefaceCreateFromResourcesFontFile, dVar);
        return typefaceCreateFromResourcesFontFile;
    }

    @l1b
    public Typeface createFromFontInfo(Context context, @l1b CancellationSignal cancellationSignal, @kya vd6.c[] cVarArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (cVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(d(cVarArr, i).getUri());
            try {
                Typeface typefaceB = b(context, inputStreamOpenInputStream);
                dwg.closeQuietly(inputStreamOpenInputStream);
                return typefaceB;
            } catch (IOException unused) {
                dwg.closeQuietly(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                dwg.closeQuietly(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @l1b
    public Typeface createFromResourcesFontFile(Context context, Resources resources, int i, String str, int i2) {
        File tempFile = dwg.getTempFile(context);
        if (tempFile == null) {
            return null;
        }
        try {
            if (dwg.copyToFile(tempFile, resources, i)) {
                return Typeface.createFromFile(tempFile.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            tempFile.delete();
        }
    }

    public vd6.c d(vd6.c[] cVarArr, int i) {
        return (vd6.c) findBestFont(cVarArr, i, new a());
    }

    @l1b
    public gd6.d e(Typeface typeface) {
        long uniqueKey = getUniqueKey(typeface);
        if (uniqueKey == 0) {
            return null;
        }
        return this.a.get(Long.valueOf(uniqueKey));
    }

    private gd6.e findBestEntry(gd6.d dVar, int i, boolean z) {
        return (gd6.e) findBestFont(dVar.getEntries(), i, z, new c());
    }

    private static <T> T findBestFont(T[] tArr, int i, boolean z, d<T> dVar) {
        T t = null;
        int i2 = Integer.MAX_VALUE;
        for (T t2 : tArr) {
            int iAbs = (Math.abs(dVar.getWeight(t2) - i) * 2) + (dVar.isItalic(t2) == z ? 0 : 1);
            if (t == null || i2 > iAbs) {
                t = t2;
                i2 = iAbs;
            }
        }
        return t;
    }
}
