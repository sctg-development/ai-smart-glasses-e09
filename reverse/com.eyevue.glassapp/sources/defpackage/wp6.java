package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.GPUImage;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageFilter;

/* JADX INFO: loaded from: classes7.dex */
public class wp6 extends e21 {
    public static final int d = 1;
    public static final String e = "jp.wasabeef.glide.transformations.gpu.GPUFilterTransformation.1";
    public static final byte[] f = e.getBytes(md8.b);
    public final GPUImageFilter c;

    public wp6(GPUImageFilter filter) {
        this.c = filter;
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        GPUImage gPUImage = new GPUImage(context);
        gPUImage.setImage(toTransform);
        gPUImage.setFilter(this.c);
        return gPUImage.getBitmapWithFilterApplied();
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof wp6;
    }

    public <T> T getFilter() {
        return (T) this.c;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 1751294359;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(f);
    }
}
