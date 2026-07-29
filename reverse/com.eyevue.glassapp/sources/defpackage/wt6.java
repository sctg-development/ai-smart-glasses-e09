package defpackage;

import android.graphics.Bitmap;
import com.bumptech.glide.gifdecoder.GifDecoder;

/* JADX INFO: loaded from: classes4.dex */
public final class wt6 implements GifDecoder.BitmapProvider {
    public final y11 a;

    @l1b
    public final v60 b;

    public wt6(y11 y11Var) {
        this(y11Var, null);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @kya
    public Bitmap obtain(int i, int i2, @kya Bitmap.Config config) {
        return this.a.getDirty(i, i2, config);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @kya
    public byte[] obtainByteArray(int i) {
        v60 v60Var = this.b;
        return v60Var == null ? new byte[i] : (byte[]) v60Var.get(i, byte[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    @kya
    public int[] obtainIntArray(int i) {
        v60 v60Var = this.b;
        return v60Var == null ? new int[i] : (int[]) v60Var.get(i, int[].class);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@kya Bitmap bitmap) {
        this.a.put(bitmap);
    }

    public wt6(y11 y11Var, @l1b v60 v60Var) {
        this.a = y11Var;
        this.b = v60Var;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@kya byte[] bArr) {
        v60 v60Var = this.b;
        if (v60Var == null) {
            return;
        }
        v60Var.put(bArr);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@kya int[] iArr) {
        v60 v60Var = this.b;
        if (v60Var == null) {
            return;
        }
        v60Var.put(iArr);
    }
}
