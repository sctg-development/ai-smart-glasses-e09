package defpackage;

import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageBrightnessFilter;

/* JADX INFO: loaded from: classes7.dex */
public class rb1 extends wp6 {
    public static final int h = 1;
    public static final String i = "jp.wasabeef.glide.transformations.gpu.BrightnessFilterTransformation.1";
    public final float g;

    public rb1() {
        this(0.0f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return (o instanceof rb1) && ((rb1) o).g == this.g;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-1311211954) + ((int) ((this.g + 1.0f) * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "BrightnessFilterTransformation(brightness=" + this.g + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((i + this.g).getBytes(md8.b));
    }

    public rb1(float brightness) {
        super(new GPUImageBrightnessFilter());
        this.g = brightness;
        ((GPUImageBrightnessFilter) getFilter()).setBrightness(brightness);
    }
}
