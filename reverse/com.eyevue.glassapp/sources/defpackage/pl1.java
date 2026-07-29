package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class pl1 implements ml1 {

    @dza
    public final Matrix a = new Matrix();

    @dza
    public final int[] b = new int[2];

    @Override // defpackage.ml1
    @la4
    /* JADX INFO: renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo3292calculateMatrixToWindowEL8BTi8(@dza View view, @dza float[] fArr) {
        this.a.reset();
        view.transformMatrixToGlobal(this.a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.b);
        int[] iArr = this.b;
        int i = iArr[0];
        int i2 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.b;
        this.a.postTranslate(iArr2[0] - i, iArr2[1] - i2);
        pt.m3874setFromtUYjHk(fArr, this.a);
    }
}
