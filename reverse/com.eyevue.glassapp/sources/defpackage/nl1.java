package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class nl1 implements ml1 {

    @dza
    public final float[] a;

    @dza
    public final int[] b;

    public /* synthetic */ nl1(float[] fArr, oo3 oo3Var) {
        this(fArr);
    }

    /* JADX INFO: renamed from: preConcat-tU-YjHk, reason: not valid java name */
    private final void m3429preConcattUYjHk(float[] fArr, Matrix matrix) {
        pt.m3874setFromtUYjHk(this.a, matrix);
        gr.m1997preTransformJiSxe2E(fArr, this.a);
    }

    /* JADX INFO: renamed from: preTranslate-3XD1CNM, reason: not valid java name */
    private final void m3430preTranslate3XD1CNM(float[] fArr, float f, float f2) {
        gr.m1998preTranslatecG2Xzmc(fArr, f, f2, this.a);
    }

    /* JADX INFO: renamed from: transformMatrixToWindow-EL8BTi8, reason: not valid java name */
    private final void m3431transformMatrixToWindowEL8BTi8(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            m3431transformMatrixToWindowEL8BTi8((View) parent, fArr);
            m3430preTranslate3XD1CNM(fArr, -view.getScrollX(), -view.getScrollY());
            m3430preTranslate3XD1CNM(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = this.b;
            view.getLocationInWindow(iArr);
            m3430preTranslate3XD1CNM(fArr, -view.getScrollX(), -view.getScrollY());
            m3430preTranslate3XD1CNM(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        m3429preConcattUYjHk(fArr, matrix);
    }

    @Override // defpackage.ml1
    /* JADX INFO: renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo3292calculateMatrixToWindowEL8BTi8(@dza View view, @dza float[] fArr) {
        nq9.m3448resetimpl(fArr);
        m3431transformMatrixToWindowEL8BTi8(view, fArr);
    }

    private nl1(float[] fArr) {
        this.a = fArr;
        this.b = new int[2];
    }
}
