package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public class q8f extends rp0 {
    public final RectF H;
    public final Paint I;
    public final float[] J;
    public final Path K;
    public final yh8 L;

    @l1b
    public pp0<ColorFilter, ColorFilter> M;

    public q8f(xa9 xa9Var, yh8 yh8Var) {
        super(xa9Var, yh8Var);
        this.H = new RectF();
        pg8 pg8Var = new pg8();
        this.I = pg8Var;
        this.J = new float[8];
        this.K = new Path();
        this.L = yh8Var;
        pg8Var.setAlpha(0);
        pg8Var.setStyle(Paint.Style.FILL);
        pg8Var.setColor(yh8Var.k());
    }

    @Override // defpackage.rp0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.K) {
            if (sb9Var == null) {
                this.M = null;
            } else {
                this.M = new hah(sb9Var);
            }
        }
    }

    @Override // defpackage.rp0
    public void drawLayer(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.L.k());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.x.getOpacity() == null ? 100 : this.x.getOpacity().getValue().intValue())) / 100.0f) * 255.0f);
        this.I.setAlpha(iIntValue);
        pp0<ColorFilter, ColorFilter> pp0Var = this.M;
        if (pp0Var != null) {
            this.I.setColorFilter(pp0Var.getValue());
        }
        if (iIntValue > 0) {
            float[] fArr = this.J;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.L.m();
            float[] fArr2 = this.J;
            fArr2[3] = 0.0f;
            fArr2[4] = this.L.m();
            this.J[5] = this.L.l();
            float[] fArr3 = this.J;
            fArr3[6] = 0.0f;
            fArr3[7] = this.L.l();
            matrix.mapPoints(this.J);
            this.K.reset();
            Path path = this.K;
            float[] fArr4 = this.J;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.K;
            float[] fArr5 = this.J;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.K;
            float[] fArr6 = this.J;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.K;
            float[] fArr7 = this.J;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.K;
            float[] fArr8 = this.J;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.K.close();
            canvas.drawPath(this.K, this.I);
        }
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        this.H.set(0.0f, 0.0f, this.L.m(), this.L.l());
        this.o.mapRect(this.H);
        rectF.set(this.H);
    }
}
