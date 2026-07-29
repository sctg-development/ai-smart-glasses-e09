package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class bu6 implements lng<GifDrawable> {
    public final lng<Bitmap> c;

    public bu6(lng<Bitmap> lngVar) {
        this.c = (lng) zpc.checkNotNull(lngVar);
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof bu6) {
            return this.c.equals(((bu6) obj).c);
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.lng
    @kya
    public jnd<GifDrawable> transform(@kya Context context, @kya jnd<GifDrawable> jndVar, int i, int i2) {
        GifDrawable gifDrawable = jndVar.get();
        jnd<Bitmap> c21Var = new c21(gifDrawable.getFirstFrame(), a.get(context).getBitmapPool());
        jnd<Bitmap> jndVarTransform = this.c.transform(context, c21Var, i, i2);
        if (!c21Var.equals(jndVarTransform)) {
            c21Var.recycle();
        }
        gifDrawable.setFrameTransformation(this.c, jndVarTransform.get());
        return jndVar;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
    }
}
