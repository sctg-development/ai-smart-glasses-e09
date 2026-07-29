package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.provider.BaseColumns;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class vd6 {

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final String a = "font_results";

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final int b = -1;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static final int c = -2;

    public static final class a implements BaseColumns {
        public static final String a = "file_id";
        public static final String b = "font_ttc_index";
        public static final String c = "font_variation_settings";
        public static final String d = "font_weight";
        public static final String e = "font_italic";
        public static final String f = "result_code";
        public static final int g = 0;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 3;
    }

    public static class b {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public final int a;
        public final c[] b;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public b(int i, @l1b c[] cVarArr) {
            this.a = i;
            this.b = cVarArr;
        }

        public static b a(int i, @l1b c[] cVarArr) {
            return new b(i, cVarArr);
        }

        public c[] getFonts() {
            return this.b;
        }

        public int getStatusCode() {
            return this.a;
        }
    }

    public static class c {
        public final Uri a;
        public final int b;
        public final int c;
        public final boolean d;
        public final int e;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public c(@kya Uri uri, @nu7(from = 0) int i, @nu7(from = 1, to = 1000) int i2, boolean z, int i3) {
            this.a = (Uri) fqc.checkNotNull(uri);
            this.b = i;
            this.c = i2;
            this.d = z;
            this.e = i3;
        }

        public static c a(@kya Uri uri, @nu7(from = 0) int i, @nu7(from = 1, to = 1000) int i2, boolean z, int i3) {
            return new c(uri, i, i2, z, i3);
        }

        public int getResultCode() {
            return this.e;
        }

        @nu7(from = 0)
        public int getTtcIndex() {
            return this.b;
        }

        @kya
        public Uri getUri() {
            return this.a;
        }

        @nu7(from = 1, to = 1000)
        public int getWeight() {
            return this.c;
        }

        public boolean isItalic() {
            return this.d;
        }
    }

    public static class d {

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = -1;
        public static final int d = -2;
        public static final int e = -3;
        public static final int f = -4;
        public static final int g = 1;
        public static final int h = 2;
        public static final int i = 3;

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public void onTypefaceRequestFailed(int i2) {
        }

        public void onTypefaceRetrieved(Typeface typeface) {
        }
    }

    private vd6() {
    }

    @l1b
    public static Typeface buildTypeface(@kya Context context, @l1b CancellationSignal cancellationSignal, @kya c[] cVarArr) {
        return vvg.createFromFontInfo(context, cancellationSignal, cVarArr, 0);
    }

    @kya
    public static b fetchFonts(@kya Context context, @l1b CancellationSignal cancellationSignal, @kya bd6 bd6Var) throws PackageManager.NameNotFoundException {
        return ad6.b(context, bd6Var, cancellationSignal);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Typeface getFontSync(Context context, bd6 bd6Var, @l1b vod.f fVar, @l1b Handler handler, boolean z, int i, int i2) {
        return requestFont(context, bd6Var, i2, z, i, vod.f.getHandler(handler), new vvg.a(fVar));
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    @Deprecated
    @mkh
    public static ProviderInfo getProvider(@kya PackageManager packageManager, @kya bd6 bd6Var, @l1b Resources resources) throws PackageManager.NameNotFoundException {
        return ad6.c(packageManager, bd6Var, resources);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static Map<Uri, ByteBuffer> prepareFontData(Context context, c[] cVarArr, CancellationSignal cancellationSignal) {
        return dwg.readFontInfoIntoByteBuffer(context, cVarArr, cancellationSignal);
    }

    public static void requestFont(@kya Context context, @kya bd6 bd6Var, @kya d dVar, @kya Handler handler) {
        vm1 vm1Var = new vm1(dVar);
        ed6.b(context.getApplicationContext(), bd6Var, 0, sld.b(handler), vm1Var);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static void resetCache() {
        ed6.d();
    }

    @fpd({fpd.a.LIBRARY})
    @mkh
    public static void resetTypefaceCache() {
        ed6.d();
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static Typeface requestFont(@kya Context context, @kya bd6 bd6Var, int i, boolean z, @nu7(from = 0) int i2, @kya Handler handler, @kya d dVar) {
        vm1 vm1Var = new vm1(dVar, handler);
        if (z) {
            return ed6.c(context, bd6Var, vm1Var, i, i2);
        }
        return ed6.b(context, bd6Var, i, null, vm1Var);
    }
}
