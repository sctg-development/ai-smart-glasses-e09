package defpackage;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public class pq5 {
    public static final mq5 a = new a();
    public static final mq5 b = new b();

    public class a implements mq5 {
        @Override // defpackage.mq5
        public void applyMask(RectF rectF, float f, qq5 qq5Var) {
            rectF.bottom -= Math.abs(qq5Var.f - qq5Var.d) * f;
        }

        @Override // defpackage.mq5
        public qq5 evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fM = zog.m(f4, f6, f2, f3, f, true);
            float f8 = fM / f4;
            float f9 = fM / f6;
            return new qq5(f8, f9, fM, f5 * f8, fM, f7 * f9);
        }

        @Override // defpackage.mq5
        public boolean shouldMaskStartBounds(qq5 qq5Var) {
            return qq5Var.d > qq5Var.f;
        }
    }

    public class b implements mq5 {
        @Override // defpackage.mq5
        public void applyMask(RectF rectF, float f, qq5 qq5Var) {
            float fAbs = (Math.abs(qq5Var.e - qq5Var.c) / 2.0f) * f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }

        @Override // defpackage.mq5
        public qq5 evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fM = zog.m(f5, f7, f2, f3, f, true);
            float f8 = fM / f5;
            float f9 = fM / f7;
            return new qq5(f8, f9, f4 * f8, fM, f6 * f9, fM);
        }

        @Override // defpackage.mq5
        public boolean shouldMaskStartBounds(qq5 qq5Var) {
            return qq5Var.c > qq5Var.e;
        }
    }

    private pq5() {
    }

    public static mq5 a(int i, boolean z, RectF rectF, RectF rectF2) {
        if (i == 0) {
            return shouldAutoFitToWidth(z, rectF, rectF2) ? a : b;
        }
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i);
    }

    private static boolean shouldAutoFitToWidth(boolean z, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        float f = (fHeight2 * fWidth) / fWidth2;
        float f2 = (fWidth2 * fHeight) / fWidth;
        if (z) {
            if (f < fHeight) {
                return false;
            }
        } else if (f2 < fHeight2) {
            return false;
        }
        return true;
    }
}
