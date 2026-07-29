package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSepiaToneFilter;

/* JADX INFO: loaded from: classes7.dex */
public class xfe extends wp6 {
    public static final int h = 1;
    public static final String i = "jp.wasabeef.glide.transformations.gpu.SepiaFilterTransformation.1";
    public final float g;

    public xfe() {
        this(1.0f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof xfe;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return 895516065 + ((int) (this.g * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "SepiaFilterTransformation(intensity=" + this.g + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((i + this.g).getBytes(md8.b));
    }

    public xfe(float intensity) {
        super(new GPUImageSepiaToneFilter());
        this.g = intensity;
        ((GPUImageSepiaToneFilter) getFilter()).setIntensity(intensity);
    }
}
