package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPathMeasure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathMeasure.android.kt\nandroidx/compose/ui/graphics/AndroidPathMeasure\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,86:1\n38#2,5:87\n38#2,5:92\n*S KotlinDebug\n*F\n+ 1 AndroidPathMeasure.android.kt\nandroidx/compose/ui/graphics/AndroidPathMeasure\n*L\n43#1:87,5\n49#1:92,5\n*E\n"})
public final class fu implements p2c {

    @dza
    public final PathMeasure a;

    @k1b
    public float[] b;

    @k1b
    public float[] c;

    public fu(@dza PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    @Override // defpackage.p2c
    public float getLength() {
        return this.a.getLength();
    }

    @Override // defpackage.p2c
    /* JADX INFO: renamed from: getPosition-tuRUvjQ, reason: not valid java name */
    public long mo1894getPositiontuRUvjQ(float f) {
        if (this.b == null) {
            this.b = new float[2];
        }
        if (this.c == null) {
            this.c = new float[2];
        }
        if (!this.a.getPosTan(f, this.b, this.c)) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        float[] fArr = this.b;
        t08.checkNotNull(fArr);
        float f2 = fArr[0];
        float[] fArr2 = this.b;
        t08.checkNotNull(fArr2);
        return oib.Offset(f2, fArr2[1]);
    }

    @Override // defpackage.p2c
    public boolean getSegment(float f, float f2, @dza w1c w1cVar, boolean z) {
        PathMeasure pathMeasure = this.a;
        if (w1cVar instanceof au) {
            return pathMeasure.getSegment(f, f2, ((au) w1cVar).getInternalPath(), z);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // defpackage.p2c
    /* JADX INFO: renamed from: getTangent-tuRUvjQ, reason: not valid java name */
    public long mo1895getTangenttuRUvjQ(float f) {
        if (this.b == null) {
            this.b = new float[2];
        }
        if (this.c == null) {
            this.c = new float[2];
        }
        if (!this.a.getPosTan(f, this.b, this.c)) {
            return kib.b.m2914getUnspecifiedF1C5BW0();
        }
        float[] fArr = this.c;
        t08.checkNotNull(fArr);
        float f2 = fArr[0];
        float[] fArr2 = this.c;
        t08.checkNotNull(fArr2);
        return oib.Offset(f2, fArr2[1]);
    }

    @Override // defpackage.p2c
    public void setPath(@k1b w1c w1cVar, boolean z) {
        Path internalPath;
        PathMeasure pathMeasure = this.a;
        if (w1cVar == null) {
            internalPath = null;
        } else {
            if (!(w1cVar instanceof au)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            internalPath = ((au) w1cVar).getInternalPath();
        }
        pathMeasure.setPath(internalPath, z);
    }
}
