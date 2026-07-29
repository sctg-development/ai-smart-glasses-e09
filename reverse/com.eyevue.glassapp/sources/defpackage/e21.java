package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e21 implements lng<Bitmap> {
    public void a(@kya Bitmap toTransform, @kya Bitmap canvasBitmap) {
        canvasBitmap.setDensity(toTransform.getDensity());
    }

    public abstract Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight);

    @Override // defpackage.md8
    public abstract boolean equals(Object o);

    @Override // defpackage.md8
    public abstract int hashCode();

    @Override // defpackage.lng
    @kya
    public final jnd<Bitmap> transform(@kya Context context, @kya jnd<Bitmap> resource, int outWidth, int outHeight) {
        if (!z8h.isValidDimensions(outWidth, outHeight)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + outWidth + " or height: " + outHeight + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        y11 bitmapPool = a.get(context).getBitmapPool();
        Bitmap bitmap = resource.get();
        if (outWidth == Integer.MIN_VALUE) {
            outWidth = bitmap.getWidth();
        }
        int i = outWidth;
        if (outHeight == Integer.MIN_VALUE) {
            outHeight = bitmap.getHeight();
        }
        Bitmap bitmapB = b(context.getApplicationContext(), bitmapPool, bitmap, i, outHeight);
        return bitmap.equals(bitmapB) ? resource : c21.obtain(bitmapB, bitmapPool);
    }

    @Override // defpackage.md8
    public abstract void updateDiskCacheKey(@kya MessageDigest messageDigest);
}
