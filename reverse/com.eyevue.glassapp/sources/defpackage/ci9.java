package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class ci9 extends e21 {
    public static final int d = 1;
    public static final String e = "jp.wasabeef.glide.transformations.MaskTransformation.1";
    public static final Paint f;
    public final int c;

    static {
        Paint paint = new Paint();
        f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public ci9(int maskId) {
        this.c = maskId;
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        int width = toTransform.getWidth();
        int height = toTransform.getHeight();
        Bitmap bitmap = pool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap.setHasAlpha(true);
        Drawable drawable = context.getDrawable(this.c);
        a(toTransform, bitmap);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        canvas.drawBitmap(toTransform, 0.0f, 0.0f, f);
        return bitmap;
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return (o instanceof ci9) && ((ci9) o).c == this.c;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-1949385457) + (this.c * 10);
    }

    public String toString() {
        return "MaskTransformation(maskId=" + this.c + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((e + this.c).getBytes(md8.b));
    }
}
