package defpackage;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
public class oq5 {
    public static final nq5 a = new a();
    public static final nq5 b = new b();

    public class a implements nq5 {
        @Override // defpackage.nq5
        public void applyMask(RectF rectF, float f, rq5 rq5Var) {
            rectF.bottom -= Math.abs(rq5Var.f - rq5Var.d) * f;
        }

        @Override // defpackage.nq5
        public rq5 evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fM = apg.m(f4, f6, f2, f3, f, true);
            float f8 = fM / f4;
            float f9 = fM / f6;
            return new rq5(f8, f9, fM, f5 * f8, fM, f7 * f9);
        }

        @Override // defpackage.nq5
        public boolean shouldMaskStartBounds(rq5 rq5Var) {
            return rq5Var.d > rq5Var.f;
        }
    }

    public class b implements nq5 {
        @Override // defpackage.nq5
        public void applyMask(RectF rectF, float f, rq5 rq5Var) {
            float fAbs = (Math.abs(rq5Var.e - rq5Var.c) / 2.0f) * f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }

        @Override // defpackage.nq5
        public rq5 evaluate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            float fM = apg.m(f5, f7, f2, f3, f, true);
            float f8 = fM / f5;
            float f9 = fM / f7;
            return new rq5(f8, f9, f4 * f8, fM, f6 * f9, fM);
        }

        @Override // defpackage.nq5
        public boolean shouldMaskStartBounds(rq5 rq5Var) {
            return rq5Var.c > rq5Var.e;
        }
    }

    private oq5() {
    }

    public static nq5 a(int i, boolean z, RectF rectF, RectF rectF2) {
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
