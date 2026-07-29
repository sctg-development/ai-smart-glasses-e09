package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class m11 implements lng<BitmapDrawable> {
    public final lng<Drawable> c;

    public m11(lng<Bitmap> lngVar) {
        this.c = (lng) zpc.checkNotNull(new yi4(lngVar, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static jnd<BitmapDrawable> convertToBitmapDrawableResource(jnd<Drawable> jndVar) {
        if (jndVar.get() instanceof BitmapDrawable) {
            return jndVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + jndVar.get());
    }

    private static jnd<Drawable> convertToDrawableResource(jnd<BitmapDrawable> jndVar) {
        return jndVar;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof m11) {
            return this.c.equals(((m11) obj).c);
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.lng
    @kya
    public jnd<BitmapDrawable> transform(@kya Context context, @kya jnd<BitmapDrawable> jndVar, int i, int i2) {
        return convertToBitmapDrawableResource(this.c.transform(context, convertToDrawableResource(jndVar), i, i2));
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
    }
}
