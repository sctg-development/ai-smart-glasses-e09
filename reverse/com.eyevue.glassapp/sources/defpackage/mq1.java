package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class mq1 implements pq1 {
    public final RectF a = new RectF();

    public class a implements ftd.a {
        public a() {
        }

        @Override // ftd.a
        public void drawRoundRect(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float fWidth = (rectF.width() - f2) - 1.0f;
            float fHeight = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                mq1.this.a.set(f4, f4, f3, f3);
                int iSave = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(mq1.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(mq1.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fHeight, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(mq1.this.a, 180.0f, 90.0f, true, paint);
                canvas.translate(fWidth, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(mq1.this.a, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(iSave);
                float f5 = (rectF.left + f3) - 1.0f;
                float f6 = rectF.top;
                canvas.drawRect(f5, f6, (rectF.right - f3) + 1.0f, f6 + f3, paint);
                float f7 = (rectF.left + f3) - 1.0f;
                float f8 = rectF.bottom;
                canvas.drawRect(f7, f8 - f3, (rectF.right - f3) + 1.0f, f8, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    private ftd createBackground(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new ftd(context.getResources(), colorStateList, f, f2, f3);
    }

    private ftd getShadowBackground(oq1 oq1Var) {
        return (ftd) oq1Var.getCardBackground();
    }

    @Override // defpackage.pq1
    public ColorStateList getBackgroundColor(oq1 oq1Var) {
        return getShadowBackground(oq1Var).c();
    }

    @Override // defpackage.pq1
    public float getElevation(oq1 oq1Var) {
        return getShadowBackground(oq1Var).i();
    }

    @Override // defpackage.pq1
    public float getMaxElevation(oq1 oq1Var) {
        return getShadowBackground(oq1Var).f();
    }

    @Override // defpackage.pq1
    public float getMinHeight(oq1 oq1Var) {
        return getShadowBackground(oq1Var).g();
    }

    @Override // defpackage.pq1
    public float getMinWidth(oq1 oq1Var) {
        return getShadowBackground(oq1Var).h();
    }

    @Override // defpackage.pq1
    public float getRadius(oq1 oq1Var) {
        return getShadowBackground(oq1Var).d();
    }

    @Override // defpackage.pq1
    public void initStatic() {
        ftd.s = new a();
    }

    @Override // defpackage.pq1
    public void initialize(oq1 oq1Var, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        ftd ftdVarCreateBackground = createBackground(context, colorStateList, f, f2, f3);
        ftdVarCreateBackground.j(oq1Var.getPreventCornerOverlap());
        oq1Var.setCardBackground(ftdVarCreateBackground);
        updatePadding(oq1Var);
    }

    @Override // defpackage.pq1
    public void onCompatPaddingChanged(oq1 oq1Var) {
    }

    @Override // defpackage.pq1
    public void onPreventCornerOverlapChanged(oq1 oq1Var) {
        getShadowBackground(oq1Var).j(oq1Var.getPreventCornerOverlap());
        updatePadding(oq1Var);
    }

    @Override // defpackage.pq1
    public void setBackgroundColor(oq1 oq1Var, @l1b ColorStateList colorStateList) {
        getShadowBackground(oq1Var).k(colorStateList);
    }

    @Override // defpackage.pq1
    public void setElevation(oq1 oq1Var, float f) {
        getShadowBackground(oq1Var).n(f);
    }

    @Override // defpackage.pq1
    public void setMaxElevation(oq1 oq1Var, float f) {
        getShadowBackground(oq1Var).m(f);
        updatePadding(oq1Var);
    }

    @Override // defpackage.pq1
    public void setRadius(oq1 oq1Var, float f) {
        getShadowBackground(oq1Var).l(f);
        updatePadding(oq1Var);
    }

    @Override // defpackage.pq1
    public void updatePadding(oq1 oq1Var) {
        Rect rect = new Rect();
        getShadowBackground(oq1Var).e(rect);
        oq1Var.setMinWidthHeightInternal((int) Math.ceil(getMinWidth(oq1Var)), (int) Math.ceil(getMinHeight(oq1Var)));
        oq1Var.setShadowPadding(rect.left, rect.top, rect.right, rect.bottom);
    }
}
