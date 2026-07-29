package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f21 implements lng<Bitmap> {
    public abstract Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2);

    @Override // defpackage.lng
    @kya
    public final jnd<Bitmap> transform(@kya Context context, @kya jnd<Bitmap> jndVar, int i, int i2) {
        if (!z8h.isValidDimensions(i, i2)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        y11 bitmapPool = a.get(context).getBitmapPool();
        Bitmap bitmap = jndVar.get();
        if (i == Integer.MIN_VALUE) {
            i = bitmap.getWidth();
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = bitmap.getHeight();
        }
        Bitmap bitmapTransform = transform(bitmapPool, bitmap, i, i2);
        return bitmap.equals(bitmapTransform) ? jndVar : c21.obtain(bitmapTransform, bitmapPool);
    }
}
