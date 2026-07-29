package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
public class fa9 {
    public static final Map<String, qb9<s99>> a = new HashMap();
    public static final byte[] b = {BuiltinOptions.UniqueOptions, 75, 3, 4};

    private fa9() {
    }

    private static qb9<s99> cache(@l1b final String str, Callable<ob9<s99>> callable) {
        final s99 s99Var = str == null ? null : t99.getInstance().get(str);
        if (s99Var != null) {
            return new qb9<>(new Callable() { // from class: ca9
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return fa9.lambda$cache$8(s99Var);
                }
            });
        }
        if (str != null) {
            Map<String, qb9<s99>> map = a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        qb9<s99> qb9Var = new qb9<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            qb9Var.addListener(new fb9() { // from class: da9
                @Override // defpackage.fb9
                public final void onResult(Object obj) {
                    fa9.lambda$cache$9(str, atomicBoolean, (s99) obj);
                }
            });
            qb9Var.addFailureListener(new fb9() { // from class: ea9
                @Override // defpackage.fb9
                public final void onResult(Object obj) {
                    fa9.lambda$cache$10(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                a.put(str, qb9Var);
            }
        }
        return qb9Var;
    }

    public static void clearCache(Context context) {
        a.clear();
        t99.getInstance().clear();
        ig8.networkCache(context).clear();
    }

    @l1b
    private static ab9 findImageAssetForFileName(s99 s99Var, String str) {
        for (ab9 ab9Var : s99Var.getImages().values()) {
            if (ab9Var.getFileName().equals(str)) {
                return ab9Var;
            }
        }
        return null;
    }

    public static qb9<s99> fromAsset(Context context, String str) {
        return fromAsset(context, str, "asset_" + str);
    }

    @ayh
    public static ob9<s99> fromAssetSync(Context context, String str) {
        return fromAssetSync(context, str, "asset_" + str);
    }

    @Deprecated
    public static qb9<s99> fromJson(final JSONObject jSONObject, @l1b final String str) {
        return cache(str, new Callable() { // from class: y99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromJsonSync(jSONObject, str);
            }
        });
    }

    public static qb9<s99> fromJsonInputStream(final InputStream inputStream, @l1b final String str) {
        return cache(str, new Callable() { // from class: x99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromJsonInputStreamSync(inputStream, str);
            }
        });
    }

    @ayh
    public static ob9<s99> fromJsonInputStreamSync(InputStream inputStream, @l1b String str) {
        return fromJsonInputStreamSync(inputStream, str, true);
    }

    public static qb9<s99> fromJsonReader(final r98 r98Var, @l1b final String str) {
        return cache(str, new Callable() { // from class: aa9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromJsonReaderSync(r98Var, str);
            }
        });
    }

    @ayh
    public static ob9<s99> fromJsonReaderSync(r98 r98Var, @l1b String str) {
        return fromJsonReaderSyncInternal(r98Var, str, true);
    }

    private static ob9<s99> fromJsonReaderSyncInternal(r98 r98Var, @l1b String str, boolean z) {
        try {
            s99 s99Var = ga9.parse(r98Var);
            if (str != null) {
                t99.getInstance().put(str, s99Var);
            }
            return new ob9<>(s99Var);
        } catch (Exception e) {
            return new ob9<>((Throwable) e);
        } finally {
            if (z) {
                h9h.closeQuietly(r98Var);
            }
        }
    }

    public static qb9<s99> fromJsonString(final String str, @l1b final String str2) {
        return cache(str2, new Callable() { // from class: z99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromJsonStringSync(str, str2);
            }
        });
    }

    @ayh
    public static ob9<s99> fromJsonStringSync(String str, @l1b String str2) {
        return fromJsonReaderSync(r98.of(Okio.buffer(Okio.source(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    @ayh
    @Deprecated
    public static ob9<s99> fromJsonSync(JSONObject jSONObject, @l1b String str) {
        return fromJsonStringSync(jSONObject.toString(), str);
    }

    public static qb9<s99> fromRawRes(Context context, @i7d int i) {
        return fromRawRes(context, i, rawResCacheKey(context, i));
    }

    @ayh
    public static ob9<s99> fromRawResSync(Context context, @i7d int i) {
        return fromRawResSync(context, i, rawResCacheKey(context, i));
    }

    public static qb9<s99> fromUrl(Context context, String str) {
        return fromUrl(context, str, "url_" + str);
    }

    @ayh
    public static ob9<s99> fromUrlSync(Context context, String str) {
        return fromUrlSync(context, str, str);
    }

    public static qb9<s99> fromZipStream(final ZipInputStream zipInputStream, @l1b final String str) {
        return cache(str, new Callable() { // from class: w99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromZipStreamSync(zipInputStream, str);
            }
        });
    }

    @ayh
    public static ob9<s99> fromZipStreamSync(ZipInputStream zipInputStream, @l1b String str) {
        try {
            return fromZipStreamSyncInternal(zipInputStream, str);
        } finally {
            h9h.closeQuietly(zipInputStream);
        }
    }

    @ayh
    private static ob9<s99> fromZipStreamSyncInternal(ZipInputStream zipInputStream, @l1b String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            s99 value = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    value = fromJsonReaderSyncInternal(r98.of(Okio.buffer(Okio.source(zipInputStream))), null, false).getValue();
                } else if (name.contains(".png") || name.contains(pi5.g0) || name.contains(pi5.c0) || name.contains(pi5.d0)) {
                    String[] strArrSplit = name.split(rc4.b);
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (value == null) {
                return new ob9<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                ab9 ab9VarFindImageAssetForFileName = findImageAssetForFileName(value, (String) entry.getKey());
                if (ab9VarFindImageAssetForFileName != null) {
                    ab9VarFindImageAssetForFileName.setBitmap(h9h.resizeBitmapIfNeeded((Bitmap) entry.getValue(), ab9VarFindImageAssetForFileName.getWidth(), ab9VarFindImageAssetForFileName.getHeight()));
                }
            }
            for (Map.Entry<String, ab9> entry2 : value.getImages().entrySet()) {
                if (entry2.getValue().getBitmap() == null) {
                    return new ob9<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().getFileName()));
                }
            }
            if (str != null) {
                t99.getInstance().put(str, value);
            }
            return new ob9<>(value);
        } catch (IOException e) {
            return new ob9<>((Throwable) e);
        }
    }

    private static boolean isNightMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean isZipCompressed(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b2 : b) {
                if (bufferedSourcePeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e) {
            v59.error("Failed to check zip file header", e);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cache$10(String str, AtomicBoolean atomicBoolean, Throwable th) {
        a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob9 lambda$cache$8(s99 s99Var) throws Exception {
        return new ob9(s99Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cache$9(String str, AtomicBoolean atomicBoolean, s99 s99Var) {
        a.remove(str);
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob9 lambda$fromRawRes$2(WeakReference weakReference, Context context, int i, String str) throws Exception {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return fromRawResSync(context, i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob9 lambda$fromUrl$0(Context context, String str, String str2) throws Exception {
        ob9<s99> ob9VarFetchSync = ig8.networkFetcher(context).fetchSync(str, str2);
        if (str2 != null && ob9VarFetchSync.getValue() != null) {
            t99.getInstance().put(str2, ob9VarFetchSync.getValue());
        }
        return ob9VarFetchSync;
    }

    private static String rawResCacheKey(Context context, @i7d int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(isNightMode(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static void setMaxCacheSize(int i) {
        t99.getInstance().resize(i);
    }

    @ayh
    private static ob9<s99> fromJsonInputStreamSync(InputStream inputStream, @l1b String str, boolean z) {
        try {
            return fromJsonReaderSync(r98.of(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z) {
                h9h.closeQuietly(inputStream);
            }
        }
    }

    public static qb9<s99> fromRawRes(Context context, @i7d final int i, @l1b final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return cache(str, new Callable() { // from class: v99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.lambda$fromRawRes$2(weakReference, applicationContext, i, str);
            }
        });
    }

    @ayh
    public static ob9<s99> fromRawResSync(Context context, @i7d int i, @l1b String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            return isZipCompressed(bufferedSourceBuffer).booleanValue() ? fromZipStreamSync(new ZipInputStream(bufferedSourceBuffer.inputStream()), str) : fromJsonInputStreamSync(bufferedSourceBuffer.inputStream(), str);
        } catch (Resources.NotFoundException e) {
            return new ob9<>((Throwable) e);
        }
    }

    public static qb9<s99> fromUrl(final Context context, final String str, @l1b final String str2) {
        return cache(str2, new Callable() { // from class: u99
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.lambda$fromUrl$0(context, str, str2);
            }
        });
    }

    @ayh
    public static ob9<s99> fromUrlSync(Context context, String str, @l1b String str2) {
        ob9<s99> ob9VarFetchSync = ig8.networkFetcher(context).fetchSync(str, str2);
        if (str2 != null && ob9VarFetchSync.getValue() != null) {
            t99.getInstance().put(str2, ob9VarFetchSync.getValue());
        }
        return ob9VarFetchSync;
    }

    public static qb9<s99> fromAsset(Context context, final String str, @l1b final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return cache(str2, new Callable() { // from class: ba9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fa9.fromAssetSync(applicationContext, str, str2);
            }
        });
    }

    @ayh
    public static ob9<s99> fromAssetSync(Context context, String str, @l1b String str2) {
        try {
            if (!str.endsWith(bib.h) && !str.endsWith(".lottie")) {
                return fromJsonInputStreamSync(context.getAssets().open(str), str2);
            }
            return fromZipStreamSync(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new ob9<>((Throwable) e);
        }
    }
}
