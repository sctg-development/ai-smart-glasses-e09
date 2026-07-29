package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class h81 extends e21 {
    public static final int e = 1;
    public static final String f = "jp.wasabeef.glide.transformations.BlurTransformation.1";
    public static final int g = 25;
    public static final int h = 1;
    public final int c;
    public final int d;

    public h81() {
        this(25, 1);
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        int width = toTransform.getWidth();
        int height = toTransform.getHeight();
        int i = this.d;
        Bitmap bitmap = pool.get(width / i, height / i, Bitmap.Config.ARGB_8888);
        a(toTransform, bitmap);
        Canvas canvas = new Canvas(bitmap);
        int i2 = this.d;
        canvas.scale(1.0f / i2, 1.0f / i2);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(toTransform, 0.0f, 0.0f, paint);
        try {
            return g6d.blur(context, bitmap, this.c);
        } catch (RSRuntimeException unused) {
            return me5.blur(bitmap, this.c, true);
        }
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof h81) {
            h81 h81Var = (h81) o;
            if (h81Var.c == this.c && h81Var.d == this.d) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 737513610 + (this.c * 1000) + (this.d * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.c + ", sampling=" + this.d + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((f + this.c + this.d).getBytes(md8.b));
    }

    public h81(int radius) {
        this(radius, 1);
    }

    public h81(int radius, int sampling) {
        this.c = radius;
        this.d = sampling;
    }
}
