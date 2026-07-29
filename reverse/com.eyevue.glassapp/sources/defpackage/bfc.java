package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImagePixelationFilter;

/* JADX INFO: loaded from: classes7.dex */
public class bfc extends wp6 {
    public static final int h = 1;
    public static final String i = "jp.wasabeef.glide.transformations.gpu.PixelationFilterTransformation.1";
    public final float g;

    public bfc() {
        this(10.0f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof bfc;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return 1525023660 + ((int) (this.g * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "PixelationFilterTransformation(pixel=" + this.g + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((i + this.g).getBytes(md8.b));
    }

    public bfc(float pixel) {
        super(new GPUImagePixelationFilter());
        this.g = pixel;
        ((GPUImagePixelationFilter) getFilter()).setPixel(pixel);
    }
}
