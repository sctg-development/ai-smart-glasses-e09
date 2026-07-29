package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class p83 extends e21 {
    public static final int e = 1;
    public static final String f = "jp.wasabeef.glide.transformations.CropCircleWithBorderTransformation.1";
    public final int c;
    public final int d;

    public p83() {
        this.c = l9h.toDp(4);
        this.d = -16777216;
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        Bitmap bitmapCircleCrop = nng.circleCrop(pool, toTransform, outWidth, outHeight);
        a(toTransform, bitmapCircleCrop);
        Paint paint = new Paint();
        paint.setColor(this.d);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.c);
        paint.setAntiAlias(true);
        new Canvas(bitmapCircleCrop).drawCircle(outWidth / 2.0f, outHeight / 2.0f, (Math.max(outWidth, outHeight) / 2.0f) - (this.c / 2.0f), paint);
        return bitmapCircleCrop;
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof p83) {
            p83 p83Var = (p83) o;
            if (p83Var.c == this.c && p83Var.d == this.d) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 882652245 + (this.c * 100) + this.d + 10;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((f + this.c + this.d).getBytes(md8.b));
    }

    public p83(int borderSize, @m92 int borderColor) {
        this.c = borderSize;
        this.d = borderColor;
    }
}
