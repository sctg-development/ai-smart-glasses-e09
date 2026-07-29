package defpackage;

import android.graphics.ColorFilter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class s92 extends j92 {

    @k1b
    public float[] c;

    public /* synthetic */ s92(float[] fArr, oo3 oo3Var) {
        this(fArr);
    }

    /* JADX INFO: renamed from: copyColorMatrix-gBh15pI$default, reason: not valid java name */
    public static /* synthetic */ float[] m4314copyColorMatrixgBh15pI$default(s92 s92Var, float[] fArr, int i, Object obj) {
        if ((i & 1) != 0) {
            fArr = r92.m4106constructorimpl$default(null, 1, null);
        }
        return s92Var.m4316copyColorMatrixgBh15pI(fArr);
    }

    /* JADX INFO: renamed from: obtainColorMatrix-p10-uLo, reason: not valid java name */
    private final float[] m4315obtainColorMatrixp10uLo() {
        float[] fArr = this.c;
        if (fArr != null) {
            return fArr;
        }
        float[] fArrActualColorMatrixFromFilter = iq.actualColorMatrixFromFilter(getNativeColorFilter$ui_graphics_release());
        this.c = fArrActualColorMatrixFromFilter;
        return fArrActualColorMatrixFromFilter;
    }

    @dza
    /* JADX INFO: renamed from: copyColorMatrix-gBh15pI, reason: not valid java name */
    public final float[] m4316copyColorMatrixgBh15pI(@dza float[] fArr) {
        q70.copyInto$default(m4315obtainColorMatrixp10uLo(), fArr, 0, 0, 0, 14, (Object) null);
        return fArr;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s92) && Arrays.equals(m4315obtainColorMatrixp10uLo(), ((s92) obj).m4315obtainColorMatrixp10uLo());
    }

    public int hashCode() {
        float[] fArr = this.c;
        if (fArr != null) {
            return r92.m4113hashCodeimpl(fArr);
        }
        return 0;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorMatrixColorFilter(colorMatrix=");
        float[] fArr = this.c;
        sb.append((Object) (fArr == null ? "null" : r92.m4124toStringimpl(fArr)));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ s92(float[] fArr, ColorFilter colorFilter, oo3 oo3Var) {
        this(fArr, colorFilter);
    }

    private s92(float[] fArr, ColorFilter colorFilter) {
        super(colorFilter);
        this.c = fArr;
    }

    private s92(float[] fArr) {
        this(fArr, iq.m2302actualColorMatrixColorFilterjHGOpc(fArr), null);
    }
}
