package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSketchFilter;

/* JADX INFO: loaded from: classes7.dex */
public class j4f extends wp6 {
    public static final int g = 1;
    public static final String h = "jp.wasabeef.glide.transformations.gpu.SketchFilterTransformation.1";

    public j4f() {
        super(new GPUImageSketchFilter());
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof j4f;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return -1790215191;
    }

    @Override // defpackage.wp6
    public String toString() {
        return "SketchFilterTransformation()";
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(h.getBytes(md8.b));
    }
}
