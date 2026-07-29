package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageColorInvertFilter;

/* JADX INFO: loaded from: classes7.dex */
public class y18 extends wp6 {
    public static final int g = 1;
    public static final String h = "jp.wasabeef.glide.transformations.gpu.InvertFilterTransformation.1";

    public y18() {
        super(new GPUImageColorInvertFilter());
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof y18;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return 2014901395;
    }

    @Override // defpackage.wp6
    public String toString() {
        return "InvertFilterTransformation()";
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(h.getBytes(md8.b));
    }
}
