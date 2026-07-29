package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.blankj.utilcode.util.f;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.gx2;
import defpackage.j9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.la4;
import defpackage.m92;
import defpackage.me7;
import defpackage.mkh;
import defpackage.rc4;
import defpackage.smd;
import defpackage.ui4;
import defpackage.vod;
import defpackage.w3b;
import defpackage.wja;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    @mkh
    public static final String A = "obj";

    @mkh
    public static final String B = "int1";

    @mkh
    public static final String C = "int2";

    @mkh
    public static final String D = "tint_list";

    @mkh
    public static final String E = "tint_mode";

    @mkh
    public static final String F = "string1";
    public static final PorterDuff.Mode G = PorterDuff.Mode.SRC_IN;
    public static final String k = "IconCompat";
    public static final int l = -1;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 3;
    public static final int p = 4;
    public static final int q = 5;
    public static final int r = 6;
    public static final float s = 0.25f;
    public static final float t = 0.6666667f;
    public static final float u = 0.9166667f;
    public static final float v = 0.010416667f;
    public static final float w = 0.020833334f;
    public static final int x = 61;
    public static final int y = 30;

    @mkh
    public static final String z = "type";

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int a;
    public Object b;

    @fpd({fpd.a.LIBRARY})
    @l1b
    public byte[] c;

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Parcelable d;

    @fpd({fpd.a.LIBRARY})
    public int e;

    @fpd({fpd.a.LIBRARY})
    public int f;

    @fpd({fpd.a.LIBRARY})
    @l1b
    public ColorStateList g;
    public PorterDuff.Mode h;

    @fpd({fpd.a.LIBRARY})
    @l1b
    public String i;

    @fpd({fpd.a.LIBRARY})
    @l1b
    public String j;

    @smd(23)
    public static class a {
        private a() {
        }

        @l1b
        public static IconCompat a(@kya Context context, @kya Icon icon) {
            int iE = e(icon);
            if (iE == 2) {
                String strD = d(icon);
                try {
                    return IconCompat.createWithResource(IconCompat.b(context, strD), strD, c(icon));
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            }
            if (iE == 4) {
                return IconCompat.createWithContentUri(f(icon));
            }
            if (iE == 6) {
                return IconCompat.createWithAdaptiveBitmapContentUri(f(icon));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.b = icon;
            return iconCompat;
        }

        public static IconCompat b(@kya Object obj) {
            fqc.checkNotNull(obj);
            int iE = e(obj);
            if (iE == 2) {
                return IconCompat.createWithResource(null, d(obj), c(obj));
            }
            if (iE == 4) {
                return IconCompat.createWithContentUri(f(obj));
            }
            if (iE == 6) {
                return IconCompat.createWithAdaptiveBitmapContentUri(f(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.b = obj;
            return iconCompat;
        }

        @me7
        @ui4
        public static int c(@kya Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e) {
                Log.e(IconCompat.k, "Unable to get icon resource", e);
                return 0;
            } catch (NoSuchMethodException e2) {
                Log.e(IconCompat.k, "Unable to get icon resource", e2);
                return 0;
            } catch (InvocationTargetException e3) {
                Log.e(IconCompat.k, "Unable to get icon resource", e3);
                return 0;
            }
        }

        @l1b
        public static String d(@kya Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e) {
                Log.e(IconCompat.k, "Unable to get icon package", e);
                return null;
            } catch (NoSuchMethodException e2) {
                Log.e(IconCompat.k, "Unable to get icon package", e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e(IconCompat.k, "Unable to get icon package", e3);
                return null;
            }
        }

        public static int e(@kya Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e) {
                Log.e(IconCompat.k, "Unable to get icon type " + obj, e);
                return -1;
            } catch (NoSuchMethodException e2) {
                Log.e(IconCompat.k, "Unable to get icon type " + obj, e2);
                return -1;
            } catch (InvocationTargetException e3) {
                Log.e(IconCompat.k, "Unable to get icon type " + obj, e3);
                return -1;
            }
        }

        @la4
        @l1b
        public static Uri f(@kya Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e) {
                Log.e(IconCompat.k, "Unable to get icon uri", e);
                return null;
            } catch (NoSuchMethodException e2) {
                Log.e(IconCompat.k, "Unable to get icon uri", e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e(IconCompat.k, "Unable to get icon uri", e3);
                return null;
            }
        }

        @la4
        public static Drawable g(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        @la4
        public static Icon h(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.a) {
                case -1:
                    return (Icon) iconCompat.b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.getResPackage(), iconCompat.e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                    break;
                case 5:
                    iconCreateWithBitmap = b.b((Bitmap) iconCompat.b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.getUri());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.getUri());
                        }
                        InputStream uriInputStream = iconCompat.getUriInputStream(context);
                        if (uriInputStream == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.getUri());
                        }
                        iconCreateWithBitmap = b.b(BitmapFactory.decodeStream(uriInputStream));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.h;
            if (mode != IconCompat.G) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    @smd(26)
    public static class b {
        private b() {
        }

        @la4
        public static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        @la4
        public static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @smd(28)
    public static class c {
        private c() {
        }

        @la4
        public static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        @la4
        public static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        @la4
        public static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        @la4
        public static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    @smd(30)
    public static class d {
        private d() {
        }

        @la4
        public static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @fpd({fpd.a.LIBRARY})
    public IconCompat() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = G;
        this.i = null;
    }

    @mkh
    public static Bitmap a(Bitmap bitmap, boolean z2) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f = iMin;
        float f2 = 0.5f * f;
        float f3 = 0.9166667f * f2;
        if (z2) {
            float f4 = 0.010416667f * f;
            paint.setColor(0);
            paint.setShadowLayer(f4, 0.0f, f * 0.020833334f, 1023410176);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.setShadowLayer(f4, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f2, f2, f3, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f2, f2, f3, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static Resources b(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e(k, String.format("Unable to find pkg=%s for icon", str), e2);
            return null;
        }
    }

    @l1b
    public static IconCompat createFromBundle(@kya Bundle bundle) {
        int i = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i);
        iconCompat.e = bundle.getInt(B);
        iconCompat.f = bundle.getInt(C);
        iconCompat.j = bundle.getString(F);
        if (bundle.containsKey(D)) {
            iconCompat.g = (ColorStateList) bundle.getParcelable(D);
        }
        if (bundle.containsKey(E)) {
            iconCompat.h = PorterDuff.Mode.valueOf(bundle.getString(E));
        }
        switch (i) {
            case -1:
            case 1:
            case 5:
                iconCompat.b = bundle.getParcelable(A);
                return iconCompat;
            case 0:
            default:
                Log.w(k, "Unknown type " + i);
                return null;
            case 2:
            case 4:
            case 6:
                iconCompat.b = bundle.getString(A);
                return iconCompat;
            case 3:
                iconCompat.b = bundle.getByteArray(A);
                return iconCompat;
        }
    }

    @smd(23)
    @l1b
    public static IconCompat createFromIcon(@kya Context context, @kya Icon icon) {
        fqc.checkNotNull(icon);
        return a.a(context, icon);
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static IconCompat createFromIconOrNullIfZeroResId(@kya Icon icon) {
        if (a.e(icon) == 2 && a.c(icon) == 0) {
            return null;
        }
        return a.b(icon);
    }

    @kya
    public static IconCompat createWithAdaptiveBitmap(@kya Bitmap bitmap) {
        w3b.requireNonNull(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.b = bitmap;
        return iconCompat;
    }

    @kya
    public static IconCompat createWithAdaptiveBitmapContentUri(@kya String str) {
        w3b.requireNonNull(str);
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.b = str;
        return iconCompat;
    }

    @kya
    public static IconCompat createWithBitmap(@kya Bitmap bitmap) {
        w3b.requireNonNull(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.b = bitmap;
        return iconCompat;
    }

    @kya
    public static IconCompat createWithContentUri(@kya String str) {
        w3b.requireNonNull(str);
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.b = str;
        return iconCompat;
    }

    @kya
    public static IconCompat createWithData(@kya byte[] bArr, int i, int i2) {
        w3b.requireNonNull(bArr);
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.b = bArr;
        iconCompat.e = i;
        iconCompat.f = i2;
        return iconCompat;
    }

    @kya
    public static IconCompat createWithResource(@kya Context context, @ui4 int i) {
        w3b.requireNonNull(context);
        return createWithResource(context.getResources(), context.getPackageName(), i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Drawable loadDrawableInner(Context context) {
        switch (this.a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.b);
            case 2:
                String resPackage = getResPackage();
                if (TextUtils.isEmpty(resPackage)) {
                    resPackage = context.getPackageName();
                }
                try {
                    return vod.getDrawable(b(context, resPackage), this.e, context.getTheme());
                } catch (RuntimeException e2) {
                    Log.e(k, String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.e), this.b), e2);
                }
                break;
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.b, this.e, this.f));
            case 4:
                InputStream uriInputStream = getUriInputStream(context);
                if (uriInputStream != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(uriInputStream));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), a((Bitmap) this.b, false));
            case 6:
                InputStream uriInputStream2 = getUriInputStream(context);
                if (uriInputStream2 != null) {
                    return b.a(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(uriInputStream2)));
                }
                return null;
            default:
                return null;
        }
    }

    private static String typeToString(int i) {
        switch (i) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void addToShortcutIntent(@kya Intent intent, @l1b Drawable drawable, @kya Context context) {
        Bitmap bitmapCopy;
        checkResource(context);
        int i = this.a;
        if (i == 1) {
            bitmapCopy = (Bitmap) this.b;
            if (drawable != null) {
                bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), true);
            }
        } else if (i == 2) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(getResPackage(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(contextCreatePackageContext, this.e));
                    return;
                }
                Drawable drawable2 = gx2.getDrawable(contextCreatePackageContext, this.e);
                if (drawable2.getIntrinsicWidth() <= 0 || drawable2.getIntrinsicHeight() <= 0) {
                    int launcherLargeIconSize = ((ActivityManager) contextCreatePackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                    bitmapCopy = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCopy = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                }
                drawable2.setBounds(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                drawable2.draw(new Canvas(bitmapCopy));
            } catch (PackageManager.NameNotFoundException e2) {
                throw new IllegalArgumentException("Can't find package " + this.b, e2);
            }
        } else {
            if (i != 5) {
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
            bitmapCopy = a((Bitmap) this.b, true);
        }
        if (drawable != null) {
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmapCopy));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmapCopy);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void checkResource(@kya Context context) {
        Object obj;
        if (this.a != 2 || (obj = this.b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(j9h.c)) {
            String str2 = str.split(j9h.c, -1)[1];
            String str3 = str2.split(rc4.b, -1)[0];
            String str4 = str2.split(rc4.b, -1)[1];
            String str5 = str.split(j9h.c, -1)[0];
            if ("0_resource_name_obfuscated".equals(str4)) {
                Log.i(k, "Found obfuscated resource, not trying to update resource id for it");
                return;
            }
            String resPackage = getResPackage();
            int identifier = b(context, resPackage).getIdentifier(str4, str3, str5);
            if (this.e != identifier) {
                Log.i(k, "Id has changed for " + resPackage + f.z + str);
                this.e = identifier;
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public Bitmap getBitmap() {
        int i = this.a;
        if (i == -1) {
            Object obj = this.b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i == 1) {
            return (Bitmap) this.b;
        }
        if (i == 5) {
            return a((Bitmap) this.b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @ui4
    public int getResId() {
        int i = this.a;
        if (i == -1) {
            return a.c(this.b);
        }
        if (i == 2) {
            return this.e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @kya
    public String getResPackage() {
        int i = this.a;
        if (i == -1) {
            return a.d(this.b);
        }
        if (i == 2) {
            String str = this.j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.b).split(j9h.c, -1)[0] : this.j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int getType() {
        int i = this.a;
        return i == -1 ? a.e(this.b) : i;
    }

    @kya
    public Uri getUri() {
        int i = this.a;
        if (i == -1) {
            return a.f(this.b);
        }
        if (i == 4 || i == 6) {
            return Uri.parse((String) this.b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @l1b
    public InputStream getUriInputStream(@kya Context context) {
        Uri uri = getUri();
        String scheme = uri.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uri);
            } catch (Exception e2) {
                Log.w(k, "Unable to load image from URI: " + uri, e2);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.b));
        } catch (FileNotFoundException e3) {
            Log.w(k, "Unable to load image from path: " + uri, e3);
            return null;
        }
    }

    @l1b
    public Drawable loadDrawable(@kya Context context) {
        checkResource(context);
        return a.g(toIcon(context), context);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPostParceling() {
        this.h = PorterDuff.Mode.valueOf(this.i);
        switch (this.a) {
            case -1:
                Parcelable parcelable = this.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.d;
                if (parcelable2 != null) {
                    this.b = parcelable2;
                    return;
                }
                byte[] bArr = this.c;
                this.b = bArr;
                this.a = 3;
                this.e = 0;
                this.f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.c, Charset.forName(CharsetNames.UTF_16));
                this.b = str;
                if (this.a == 2 && this.j == null) {
                    this.j = str.split(j9h.c, -1)[0];
                    return;
                }
                return;
            case 3:
                this.b = this.c;
                return;
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void onPreParceling(boolean z2) {
        this.i = this.h.name();
        switch (this.a) {
            case -1:
                if (z2) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.d = (Parcelable) this.b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z2) {
                    this.d = (Parcelable) this.b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.c = ((String) this.b).getBytes(Charset.forName(CharsetNames.UTF_16));
                return;
            case 3:
                this.c = (byte[]) this.b;
                return;
            case 4:
            case 6:
                this.c = this.b.toString().getBytes(Charset.forName(CharsetNames.UTF_16));
                return;
        }
    }

    @kya
    public IconCompat setTint(@m92 int i) {
        return setTintList(ColorStateList.valueOf(i));
    }

    @kya
    public IconCompat setTintList(@l1b ColorStateList colorStateList) {
        this.g = colorStateList;
        return this;
    }

    @kya
    public IconCompat setTintMode(@l1b PorterDuff.Mode mode) {
        this.h = mode;
        return this;
    }

    @kya
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        switch (this.a) {
            case -1:
                bundle.putParcelable(A, (Parcelable) this.b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable(A, (Bitmap) this.b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString(A, (String) this.b);
                break;
            case 3:
                bundle.putByteArray(A, (byte[]) this.b);
                break;
        }
        bundle.putInt("type", this.a);
        bundle.putInt(B, this.e);
        bundle.putInt(C, this.f);
        bundle.putString(F, this.j);
        ColorStateList colorStateList = this.g;
        if (colorStateList != null) {
            bundle.putParcelable(D, colorStateList);
        }
        PorterDuff.Mode mode = this.h;
        if (mode != G) {
            bundle.putString(E, mode.name());
        }
        return bundle;
    }

    @kya
    @smd(23)
    @Deprecated
    public Icon toIcon() {
        return toIcon(null);
    }

    @kya
    public String toString() {
        if (this.a == -1) {
            return String.valueOf(this.b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(typeToString(this.a));
        switch (this.a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(getResId())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.e);
                if (this.f != 0) {
                    sb.append(" off=");
                    sb.append(this.f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.b);
                break;
        }
        if (this.g != null) {
            sb.append(" tint=");
            sb.append(this.g);
        }
        if (this.h != G) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(wja.d);
        return sb.toString();
    }

    @kya
    @smd(23)
    public Icon toIcon(@l1b Context context) {
        return a.h(this, context);
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static IconCompat createFromIcon(@kya Icon icon) {
        return a.b(icon);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static IconCompat createWithResource(@l1b Resources resources, @kya String str, @ui4 int i) {
        w3b.requireNonNull(str);
        if (i != 0) {
            IconCompat iconCompat = new IconCompat(2);
            iconCompat.e = i;
            if (resources != null) {
                try {
                    iconCompat.b = resources.getResourceName(i);
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            } else {
                iconCompat.b = str;
            }
            iconCompat.j = str;
            return iconCompat;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    @kya
    public static IconCompat createWithAdaptiveBitmapContentUri(@kya Uri uri) {
        w3b.requireNonNull(uri);
        return createWithAdaptiveBitmapContentUri(uri.toString());
    }

    @kya
    public static IconCompat createWithContentUri(@kya Uri uri) {
        w3b.requireNonNull(uri);
        return createWithContentUri(uri.toString());
    }

    public IconCompat(int i) {
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = G;
        this.i = null;
        this.a = i;
    }
}
