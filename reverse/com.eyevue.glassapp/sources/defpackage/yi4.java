package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class yi4 implements lng<Drawable> {
    public final lng<Bitmap> c;
    public final boolean d;

    public yi4(lng<Bitmap> lngVar, boolean z) {
        this.c = lngVar;
        this.d = z;
    }

    private jnd<Drawable> newDrawableResource(Context context, jnd<Bitmap> jndVar) {
        return ok8.obtain(context.getResources(), jndVar);
    }

    public lng<BitmapDrawable> asBitmapDrawable() {
        return this;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (obj instanceof yi4) {
            return this.c.equals(((yi4) obj).c);
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.lng
    @kya
    public jnd<Drawable> transform(@kya Context context, @kya jnd<Drawable> jndVar, int i, int i2) {
        y11 bitmapPool = a.get(context).getBitmapPool();
        Drawable drawable = jndVar.get();
        jnd<Bitmap> jndVarA = xi4.a(bitmapPool, drawable, i, i2);
        if (jndVarA != null) {
            jnd<Bitmap> jndVarTransform = this.c.transform(context, jndVarA, i, i2);
            if (!jndVarTransform.equals(jndVarA)) {
                return newDrawableResource(context, jndVarTransform);
            }
            jndVarTransform.recycle();
            return jndVar;
        }
        if (!this.d) {
            return jndVar;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        this.c.updateDiskCacheKey(messageDigest);
    }
}
