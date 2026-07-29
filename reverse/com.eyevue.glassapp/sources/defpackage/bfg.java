package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageToonFilter;

/* JADX INFO: loaded from: classes7.dex */
public class bfg extends wp6 {
    public static final int i = 1;
    public static final String j = "jp.wasabeef.glide.transformations.gpu.ToonFilterTransformation.1";
    public final float g;
    public final float h;

    public bfg() {
        this(0.2f, 10.0f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof bfg) {
            bfg bfgVar = (bfg) o;
            if (bfgVar.g == this.g && bfgVar.h == this.h) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return 1209810327 + ((int) (this.g * 1000.0f)) + ((int) (this.h * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "ToonFilterTransformation(threshold=" + this.g + ",quantizationLevels=" + this.h + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((j + this.g + this.h).getBytes(md8.b));
    }

    public bfg(float threshold, float quantizationLevels) {
        super(new GPUImageToonFilter());
        this.g = threshold;
        this.h = quantizationLevels;
        GPUImageToonFilter gPUImageToonFilter = (GPUImageToonFilter) getFilter();
        gPUImageToonFilter.setThreshold(threshold);
        gPUImageToonFilter.setQuantizationLevels(quantizationLevels);
    }
}
