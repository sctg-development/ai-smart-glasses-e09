package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public class c1b extends rp0 {
    public c1b(xa9 xa9Var, yh8 yh8Var) {
        super(xa9Var, yh8Var);
    }

    @Override // defpackage.rp0
    public void drawLayer(Canvas canvas, Matrix matrix, int i) {
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
