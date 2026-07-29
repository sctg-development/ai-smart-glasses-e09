package androidx.graphics.path;

import defpackage.dza;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class ConicConverter {
    public int a;
    public int b;

    @dza
    public float[] c = new float[130];

    public static /* synthetic */ void convert$default(ConicConverter conicConverter, float[] fArr, float f, float f2, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        conicConverter.convert(fArr, f, f2, i);
    }

    private final native int internalConicToQuadratics(float[] fArr, int i, float[] fArr2, float f, float f2);

    public static /* synthetic */ boolean nextQuadratic$default(ConicConverter conicConverter, float[] fArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return conicConverter.nextQuadratic(fArr, i);
    }

    public final void convert(@dza float[] fArr, float f, float f2, int i) {
        t08.checkNotNullParameter(fArr, "points");
        int iInternalConicToQuadratics = internalConicToQuadratics(fArr, i, this.c, f, f2);
        this.a = iInternalConicToQuadratics;
        int i2 = (iInternalConicToQuadratics * 4) + 2;
        if (i2 > this.c.length) {
            float[] fArr2 = new float[i2];
            this.c = fArr2;
            this.a = internalConicToQuadratics(fArr, i, fArr2, f, f2);
        }
        this.b = 0;
    }

    public final int getCurrentQuadratic() {
        return this.b;
    }

    public final int getQuadraticCount() {
        return this.a;
    }

    public final boolean nextQuadratic(@dza float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "points");
        int i2 = this.b;
        if (i2 >= this.a) {
            return false;
        }
        int i3 = i2 * 4;
        float[] fArr2 = this.c;
        fArr[i] = fArr2[i3];
        fArr[i + 1] = fArr2[i3 + 1];
        fArr[i + 2] = fArr2[i3 + 2];
        fArr[i + 3] = fArr2[i3 + 3];
        fArr[i + 4] = fArr2[i3 + 4];
        fArr[i + 5] = fArr2[i3 + 5];
        this.b = i2 + 1;
        return true;
    }

    public final void setCurrentQuadratic(int i) {
        this.b = i;
    }
}
