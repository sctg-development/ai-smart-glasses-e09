package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class r83 extends e21 {
    public static final int f = 1;
    public static final String g = "jp.wasabeef.glide.transformations.CropTransformation.1";
    public int c;
    public int d;
    public b e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum b {
        TOP,
        CENTER,
        BOTTOM
    }

    public r83(int width, int height) {
        this(width, height, b.CENTER);
    }

    private float getTop(float scaledHeight) {
        int i = a.a[this.e.ordinal()];
        if (i == 2) {
            return (this.d - scaledHeight) / 2.0f;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d - scaledHeight;
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        int width = this.c;
        if (width == 0) {
            width = toTransform.getWidth();
        }
        this.c = width;
        int height = this.d;
        if (height == 0) {
            height = toTransform.getHeight();
        }
        this.d = height;
        Bitmap bitmap = pool.get(this.c, this.d, toTransform.getConfig() != null ? toTransform.getConfig() : Bitmap.Config.ARGB_8888);
        bitmap.setHasAlpha(true);
        float fMax = Math.max(this.c / toTransform.getWidth(), this.d / toTransform.getHeight());
        float width2 = toTransform.getWidth() * fMax;
        float height2 = fMax * toTransform.getHeight();
        float f2 = (this.c - width2) / 2.0f;
        float top = getTop(height2);
        RectF rectF = new RectF(f2, top, width2 + f2, height2 + top);
        a(toTransform, bitmap);
        new Canvas(bitmap).drawBitmap(toTransform, (Rect) null, rectF, (Paint) null);
        return bitmap;
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof r83) {
            r83 r83Var = (r83) o;
            if (r83Var.c == this.c && r83Var.d == this.d && r83Var.e == this.e) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-1462327117) + (this.c * 100000) + (this.d * 1000) + (this.e.ordinal() * 10);
    }

    public String toString() {
        return "CropTransformation(width=" + this.c + ", height=" + this.d + ", cropType=" + this.e + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((g + this.c + this.d + this.e).getBytes(md8.b));
    }

    public r83(int width, int height, b cropType) {
        b bVar = b.CENTER;
        this.c = width;
        this.d = height;
        this.e = cropType;
    }
}
