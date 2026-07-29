package defpackage;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class t92 {

    @dza
    public static final t92 a = new t92();

    private t92() {
    }

    @la4
    @dza
    /* JADX INFO: renamed from: getColorMatrix-8unuwjk, reason: not valid java name */
    public final float[] m4486getColorMatrix8unuwjk(@dza ColorMatrixColorFilter colorMatrixColorFilter) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrixColorFilter.getColorMatrix(colorMatrix);
        return r92.m4105constructorimpl(colorMatrix.getArray());
    }
}
