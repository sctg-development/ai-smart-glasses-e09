package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class li4 implements sod<Drawable, byte[]> {
    public final y11 a;
    public final sod<Bitmap, byte[]> b;
    public final sod<GifDrawable, byte[]> c;

    public li4(@kya y11 y11Var, @kya sod<Bitmap, byte[]> sodVar, @kya sod<GifDrawable, byte[]> sodVar2) {
        this.a = y11Var;
        this.b = sodVar;
        this.c = sodVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kya
    private static jnd<GifDrawable> toGifDrawableResource(@kya jnd<Drawable> jndVar) {
        return jndVar;
    }

    @Override // defpackage.sod
    @l1b
    public jnd<byte[]> transcode(@kya jnd<Drawable> jndVar, @kya oqb oqbVar) {
        Drawable drawable = jndVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.b.transcode(c21.obtain(((BitmapDrawable) drawable).getBitmap(), this.a), oqbVar);
        }
        if (drawable instanceof GifDrawable) {
            return this.c.transcode(toGifDrawableResource(jndVar), oqbVar);
        }
        return null;
    }
}
