package defpackage;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;

/* JADX INFO: loaded from: classes4.dex */
public final class du6 implements rnd<GifDecoder, Bitmap> {
    public final y11 a;

    public du6(y11 y11Var) {
        this.a = y11Var;
    }

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya GifDecoder gifDecoder, int i, int i2, @kya oqb oqbVar) {
        return c21.obtain(gifDecoder.getNextFrame(), this.a);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya GifDecoder gifDecoder, @kya oqb oqbVar) {
        return true;
    }
}
