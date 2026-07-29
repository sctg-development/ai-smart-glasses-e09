package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageContrastFilter;

/* JADX INFO: loaded from: classes7.dex */
public class iz2 extends wp6 {
    public static final int h = 1;
    public static final String i = "jp.wasabeef.glide.transformations.gpu.ContrastFilterTransformation.1";
    public final float g;

    public iz2() {
        this(1.0f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof iz2;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-306633601) + ((int) (this.g * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "ContrastFilterTransformation(contrast=" + this.g + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((i + this.g).getBytes(md8.b));
    }

    public iz2(float contrast) {
        super(new GPUImageContrastFilter());
        this.g = contrast;
        ((GPUImageContrastFilter) getFilter()).setContrast(contrast);
    }
}
