package defpackage;

import android.graphics.PointF;
import java.security.MessageDigest;
import java.util.Arrays;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageVignetteFilter;

/* JADX INFO: loaded from: classes7.dex */
public class gkh extends wp6 {
    public static final int k = 1;
    public static final String l = "jp.wasabeef.glide.transformations.gpu.VignetteFilterTransformation.1";
    public final PointF g;
    public final float[] h;
    public final float i;
    public final float j;

    public gkh() {
        this(new PointF(0.5f, 0.5f), new float[]{0.0f, 0.0f, 0.0f}, 0.0f, 0.75f);
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof gkh) {
            gkh gkhVar = (gkh) o;
            PointF pointF = gkhVar.g;
            PointF pointF2 = this.g;
            if (pointF.equals(pointF2.x, pointF2.y) && Arrays.equals(gkhVar.h, this.h) && gkhVar.i == this.i && gkhVar.j == this.j) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return 1874002103 + this.g.hashCode() + Arrays.hashCode(this.h) + ((int) (this.i * 100.0f)) + ((int) (this.j * 10.0f));
    }

    @Override // defpackage.wp6
    public String toString() {
        return "VignetteFilterTransformation(center=" + this.g.toString() + ",color=" + Arrays.toString(this.h) + ",start=" + this.i + ",end=" + this.j + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((l + this.g + Arrays.hashCode(this.h) + this.i + this.j).getBytes(md8.b));
    }

    public gkh(PointF center, float[] color, float start, float end) {
        super(new GPUImageVignetteFilter());
        this.g = center;
        this.h = color;
        this.i = start;
        this.j = end;
        GPUImageVignetteFilter gPUImageVignetteFilter = (GPUImageVignetteFilter) getFilter();
        gPUImageVignetteFilter.setVignetteCenter(center);
        gPUImageVignetteFilter.setVignetteColor(color);
        gPUImageVignetteFilter.setVignetteStart(start);
        gPUImageVignetteFilter.setVignetteEnd(end);
    }
}
