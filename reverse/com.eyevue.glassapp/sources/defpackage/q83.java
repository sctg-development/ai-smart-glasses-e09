package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class q83 extends e21 {
    public static final int d = 1;
    public static final String e = "jp.wasabeef.glide.transformations.CropSquareTransformation.1";
    public int c;

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        int iMax = Math.max(outWidth, outHeight);
        this.c = iMax;
        return nng.centerCrop(pool, toTransform, iMax, iMax);
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return (o instanceof q83) && ((q83) o).c == this.c;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-789843280) + (this.c * 10);
    }

    public String toString() {
        return "CropSquareTransformation(size=" + this.c + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((e + this.c).getBytes(md8.b));
    }
}
