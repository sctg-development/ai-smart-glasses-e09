package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageKuwaharaFilter;

/* JADX INFO: loaded from: classes7.dex */
public class hg8 extends wp6 {
    public static final int h = 1;
    public static final String i = "jp.wasabeef.glide.transformations.gpu.KuwaharaFilterTransformation.1";
    public final int g;

    public hg8() {
        this(25);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof hg8;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-1859800423) + (this.g * 10);
    }

    @Override // defpackage.wp6
    public String toString() {
        return "KuwaharaFilterTransformation(radius=" + this.g + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((i + this.g).getBytes(md8.b));
    }

    public hg8(int radius) {
        super(new GPUImageKuwaharaFilter());
        this.g = radius;
        ((GPUImageKuwaharaFilter) getFilter()).setRadius(radius);
    }
}
