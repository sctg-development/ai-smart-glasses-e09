package defpackage;

import android.graphics.PointF;
import java.security.MessageDigest;
import jp.co.cyberagent.android.gpuimage.filter.GPUImageSwirlFilter;

/* JADX INFO: loaded from: classes7.dex */
public class qsf extends wp6 {
    public static final int j = 1;
    public static final String k = "jp.wasabeef.glide.transformations.gpu.SwirlFilterTransformation.1";
    public final float g;
    public final float h;
    public final PointF i;

    public qsf() {
        this(0.5f, 1.0f, new PointF(0.5f, 0.5f));
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof qsf) {
            qsf qsfVar = (qsf) o;
            float f = qsfVar.g;
            float f2 = this.g;
            if (f == f2 && qsfVar.h == f2) {
                PointF pointF = qsfVar.i;
                PointF pointF2 = this.i;
                if (pointF.equals(pointF2.x, pointF2.y)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public int hashCode() {
        return (-981084566) + ((int) (this.g * 1000.0f)) + ((int) (this.h * 10.0f)) + this.i.hashCode();
    }

    @Override // defpackage.wp6
    public String toString() {
        return "SwirlFilterTransformation(radius=" + this.g + ",angle=" + this.h + ",center=" + this.i.toString() + wja.d;
    }

    @Override // defpackage.wp6, defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((k + this.g + this.h + this.i.hashCode()).getBytes(md8.b));
    }

    public qsf(float radius, float angle, PointF center) {
        super(new GPUImageSwirlFilter());
        this.g = radius;
        this.h = angle;
        this.i = center;
        GPUImageSwirlFilter gPUImageSwirlFilter = (GPUImageSwirlFilter) getFilter();
        gPUImageSwirlFilter.setRadius(radius);
        gPUImageSwirlFilter.setAngle(angle);
        gPUImageSwirlFilter.setCenter(center);
    }
}
