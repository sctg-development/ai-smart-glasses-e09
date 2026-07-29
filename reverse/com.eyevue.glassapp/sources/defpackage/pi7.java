package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes3.dex */
public class pi7 extends rp0 {
    public final Paint H;
    public final Rect I;
    public final Rect J;

    @l1b
    public final ab9 K;

    @l1b
    public pp0<ColorFilter, ColorFilter> L;

    @l1b
    public pp0<Bitmap, Bitmap> M;

    public pi7(xa9 xa9Var, yh8 yh8Var) {
        super(xa9Var, yh8Var);
        this.H = new pg8(3);
        this.I = new Rect();
        this.J = new Rect();
        this.K = xa9Var.getLottieImageAssetForId(yh8Var.i());
    }

    @l1b
    private Bitmap getBitmap() {
        Bitmap value;
        pp0<Bitmap, Bitmap> pp0Var = this.M;
        if (pp0Var != null && (value = pp0Var.getValue()) != null) {
            return value;
        }
        Bitmap bitmapForId = this.p.getBitmapForId(this.q.i());
        if (bitmapForId != null) {
            return bitmapForId;
        }
        ab9 ab9Var = this.K;
        if (ab9Var != null) {
            return ab9Var.getBitmap();
        }
        return null;
    }

    @Override // defpackage.rp0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.K) {
            if (sb9Var == null) {
                this.L = null;
                return;
            } else {
                this.L = new hah(sb9Var);
                return;
            }
        }
        if (t == kb9.N) {
            if (sb9Var == null) {
                this.M = null;
            } else {
                this.M = new hah(sb9Var);
            }
        }
    }

    @Override // defpackage.rp0
    public void drawLayer(@kya Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmap = getBitmap();
        if (bitmap == null || bitmap.isRecycled() || this.K == null) {
            return;
        }
        float fDpScale = h9h.dpScale();
        this.H.setAlpha(i);
        pp0<ColorFilter, ColorFilter> pp0Var = this.L;
        if (pp0Var != null) {
            this.H.setColorFilter(pp0Var.getValue());
        }
        canvas.save();
        canvas.concat(matrix);
        this.I.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (this.p.getMaintainOriginalImageBounds()) {
            this.J.set(0, 0, (int) (this.K.getWidth() * fDpScale), (int) (this.K.getHeight() * fDpScale));
        } else {
            this.J.set(0, 0, (int) (bitmap.getWidth() * fDpScale), (int) (bitmap.getHeight() * fDpScale));
        }
        canvas.drawBitmap(bitmap, this.I, this.J, this.H);
        canvas.restore();
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        if (this.K != null) {
            float fDpScale = h9h.dpScale();
            rectF.set(0.0f, 0.0f, this.K.getWidth() * fDpScale, this.K.getHeight() * fDpScale);
            this.o.mapRect(rectF);
        }
    }
}
