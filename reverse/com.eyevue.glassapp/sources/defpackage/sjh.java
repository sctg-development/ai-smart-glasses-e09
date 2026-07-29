package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@smd(21)
public class sjh extends pjh {
    public static boolean i = true;
    public static boolean j = true;
    public static boolean k = true;

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void setAnimationMatrix(@kya View view, @l1b Matrix matrix) {
        if (i) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                i = false;
            }
        }
    }

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void transformMatrixToGlobal(@kya View view, @kya Matrix matrix) {
        if (j) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                j = false;
            }
        }
    }

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void transformMatrixToLocal(@kya View view, @kya Matrix matrix) {
        if (k) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                k = false;
            }
        }
    }
}
