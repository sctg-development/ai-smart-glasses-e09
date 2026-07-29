package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@smd(29)
public class xjh extends wjh {
    @Override // defpackage.pjh, androidx.transition.z
    public float getTransitionAlpha(@kya View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.sjh, androidx.transition.z
    public void setAnimationMatrix(@kya View view, @l1b Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // defpackage.ujh, androidx.transition.z
    public void setLeftTopRightBottom(@kya View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.pjh, androidx.transition.z
    public void setTransitionAlpha(@kya View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.wjh, androidx.transition.z
    public void setTransitionVisibility(@kya View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.sjh, androidx.transition.z
    public void transformMatrixToGlobal(@kya View view, @kya Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.sjh, androidx.transition.z
    public void transformMatrixToLocal(@kya View view, @kya Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
