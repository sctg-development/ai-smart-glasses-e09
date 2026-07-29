package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class k92 extends e21 {
    public static final int d = 1;
    public static final String e = "jp.wasabeef.glide.transformations.ColorFilterTransformation.1";
    public final int c;

    public k92(int color) {
        this.c = color;
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        Bitmap bitmap = pool.get(toTransform.getWidth(), toTransform.getHeight(), toTransform.getConfig() != null ? toTransform.getConfig() : Bitmap.Config.ARGB_8888);
        a(toTransform, bitmap);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColorFilter(new PorterDuffColorFilter(this.c, PorterDuff.Mode.SRC_ATOP));
        canvas.drawBitmap(toTransform, 0.0f, 0.0f, paint);
        return bitmap;
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return (o instanceof k92) && ((k92) o).c == this.c;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 705373712 + (this.c * 10);
    }

    public String toString() {
        return "ColorFilterTransformation(color=" + this.c + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((e + this.c).getBytes(md8.b));
    }
}
