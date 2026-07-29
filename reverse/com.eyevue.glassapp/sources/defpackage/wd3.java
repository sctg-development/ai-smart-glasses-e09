package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class wd3 extends rp9 {

    @kya
    public b t1;

    public static class c extends wd3 {
        public Paint u1;
        public int v1;

        public c(@kya b bVar) {
            super(bVar);
        }

        private Paint getCutoutPaint() {
            if (this.u1 == null) {
                Paint paint = new Paint(1);
                this.u1 = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.u1.setColor(-1);
                this.u1.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            return this.u1;
        }

        private void postDraw(@kya Canvas canvas) {
            if (useHardwareLayer(getCallback())) {
                return;
            }
            canvas.restoreToCount(this.v1);
        }

        private void preDraw(@kya Canvas canvas) {
            Drawable.Callback callback = getCallback();
            if (!useHardwareLayer(callback)) {
                saveCanvasLayer(canvas);
                return;
            }
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        }

        private void saveCanvasLayer(@kya Canvas canvas) {
            this.v1 = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }

        private boolean useHardwareLayer(Drawable.Callback callback) {
            return callback instanceof View;
        }

        @Override // defpackage.rp9, android.graphics.drawable.Drawable
        public void draw(@kya Canvas canvas) {
            preDraw(canvas);
            super.draw(canvas);
            postDraw(canvas);
        }

        @Override // defpackage.rp9
        public void h(@kya Canvas canvas) {
            super.h(canvas);
            canvas.drawRect(this.t1.w, getCutoutPaint());
        }
    }

    @pxf(18)
    public static class d extends wd3 {
        public d(@kya b bVar) {
            super(bVar);
        }

        @Override // defpackage.rp9
        public void h(@kya Canvas canvas) {
            if (this.t1.w.isEmpty()) {
                super.h(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.t1.w);
            super.h(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static wd3 create(@kya b bVar) {
        return new d(bVar);
    }

    public static wd3 k(@l1b mpe mpeVar) {
        if (mpeVar == null) {
            mpeVar = new mpe();
        }
        return create(new b(mpeVar, new RectF()));
    }

    public boolean l() {
        return !this.t1.w.isEmpty();
    }

    public void m() {
        n(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    @kya
    public Drawable mutate() {
        this.t1 = new b(this.t1);
        return this;
    }

    public void n(float f, float f2, float f3, float f4) {
        if (f == this.t1.w.left && f2 == this.t1.w.top && f3 == this.t1.w.right && f4 == this.t1.w.bottom) {
            return;
        }
        this.t1.w.set(f, f2, f3, f4);
        invalidateSelf();
    }

    public void o(@kya RectF rectF) {
        n(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final class b extends rp9.d {

        @kya
        public final RectF w;

        @Override // rp9.d, android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable() {
            wd3 wd3VarCreate = wd3.create(this);
            wd3VarCreate.invalidateSelf();
            return wd3VarCreate;
        }

        private b(@kya mpe mpeVar, @kya RectF rectF) {
            super(mpeVar, null);
            this.w = rectF;
        }

        private b(@kya b bVar) {
            super(bVar);
            this.w = bVar.w;
        }
    }

    private wd3(@kya b bVar) {
        super(bVar);
        this.t1 = bVar;
    }
}
