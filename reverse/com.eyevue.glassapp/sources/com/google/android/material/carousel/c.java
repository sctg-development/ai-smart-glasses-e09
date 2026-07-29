package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import defpackage.fpd;
import defpackage.hq9;
import defpackage.kya;
import defpackage.mkh;
import defpackage.rq1;
import defpackage.sq1;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends sq1 {
    public static final float b = 0.1f;
    public static final int[] c = {1};
    public static final int[] d = {1, 0};
    public static final int[] e = {0};
    public final boolean a;

    @mkh
    public static final class a {
        public final int a;
        public float b;
        public final int c;
        public final int d;
        public float e;
        public float f;
        public final int g;
        public final float h;

        public a(int i, float f, float f2, float f3, int i2, float f4, int i3, float f5, int i4, float f6) {
            this.a = i;
            this.b = hq9.clamp(f, f2, f3);
            this.c = i2;
            this.e = f4;
            this.d = i3;
            this.f = f5;
            this.g = i4;
            fit(f6, f2, f3, f5);
            this.h = cost(f5);
        }

        private float calculateLargeSize(float f, int i, float f2, int i2, int i3) {
            if (i <= 0) {
                f2 = 0.0f;
            }
            float f3 = i2 / 2.0f;
            return (f - ((i + f3) * f2)) / (i3 + f3);
        }

        private float cost(float f) {
            if (isValid()) {
                return Math.abs(f - this.f) * this.a;
            }
            return Float.MAX_VALUE;
        }

        private void fit(float f, float f2, float f3, float f4) {
            float space = f - getSpace();
            int i = this.c;
            if (i > 0 && space > 0.0f) {
                float f5 = this.b;
                this.b = f5 + Math.min(space / i, f3 - f5);
            } else if (i > 0 && space < 0.0f) {
                float f6 = this.b;
                this.b = f6 + Math.max(space / i, f2 - f6);
            }
            float fCalculateLargeSize = calculateLargeSize(f, this.c, this.b, this.d, this.g);
            this.f = fCalculateLargeSize;
            float f7 = (this.b + fCalculateLargeSize) / 2.0f;
            this.e = f7;
            int i2 = this.d;
            if (i2 <= 0 || fCalculateLargeSize == f4) {
                return;
            }
            float f8 = (f4 - fCalculateLargeSize) * this.g;
            float fMin = Math.min(Math.abs(f8), f7 * 0.1f * i2);
            if (f8 > 0.0f) {
                this.e -= fMin / this.d;
                this.f += fMin / this.g;
            } else {
                this.e += fMin / this.d;
                this.f -= fMin / this.g;
            }
        }

        private float getSpace() {
            return (this.f * this.g) + (this.e * this.d) + (this.b * this.c);
        }

        private boolean isValid() {
            int i = this.g;
            if (i <= 0 || this.c <= 0 || this.d <= 0) {
                return i <= 0 || this.c <= 0 || this.f > this.b;
            }
            float f = this.f;
            float f2 = this.e;
            return f > f2 && f2 > this.b;
        }

        @kya
        public String toString() {
            return "Arrangement [priority=" + this.a + ", smallCount=" + this.c + ", smallSize=" + this.b + ", mediumCount=" + this.d + ", mediumSize=" + this.e + ", largeCount=" + this.g + ", largeSize=" + this.f + ", cost=" + this.h + "]";
        }
    }

    public c() {
        this(false);
    }

    private static a findLowestCostArrangement(float f, float f2, float f3, float f4, int[] iArr, float f5, int[] iArr2, float f6, int[] iArr3) {
        a aVar = null;
        int i = 1;
        for (int i2 : iArr3) {
            int length = iArr2.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArr2[i3];
                int length2 = iArr.length;
                int i5 = 0;
                while (i5 < length2) {
                    int i6 = i5;
                    int i7 = length2;
                    int i8 = i3;
                    int i9 = length;
                    a aVar2 = new a(i, f2, f3, f4, iArr[i5], f5, i4, f6, i2, f);
                    if (aVar == null || aVar2.h < aVar.h) {
                        if (aVar2.h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i++;
                    i5 = i6 + 1;
                    length2 = i7;
                    i3 = i8;
                    length = i9;
                }
                i3++;
            }
        }
        return aVar;
    }

    private float getExtraSmallSize(@kya Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_gone_size);
    }

    private float getSmallSizeMax(@kya Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
    }

    private float getSmallSizeMin(@kya Context context) {
        return context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
    }

    private static int maxValue(int[] iArr) {
        int i = Integer.MIN_VALUE;
        for (int i2 : iArr) {
            if (i2 > i) {
                i = i2;
            }
        }
        return i;
    }

    @Override // defpackage.sq1
    @kya
    public com.google.android.material.carousel.a b(@kya rq1 rq1Var, @kya View view) {
        float containerWidth = rq1Var.getContainerWidth();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        float smallSizeMin = getSmallSizeMin(view.getContext()) + f;
        float smallSizeMax = getSmallSizeMax(view.getContext()) + f;
        float measuredWidth = view.getMeasuredWidth();
        float fMin = Math.min(measuredWidth + f, containerWidth);
        float fClamp = hq9.clamp((measuredWidth / 3.0f) + f, getSmallSizeMin(view.getContext()) + f, getSmallSizeMax(view.getContext()) + f);
        float f2 = (fMin + fClamp) / 2.0f;
        int[] iArr = c;
        int[] iArr2 = this.a ? e : d;
        int iMax = (int) Math.max(1.0d, Math.floor(((containerWidth - (maxValue(iArr2) * f2)) - (maxValue(iArr) * smallSizeMax)) / fMin));
        int iCeil = (int) Math.ceil(containerWidth / fMin);
        int i = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = iCeil - i2;
        }
        a aVarFindLowestCostArrangement = findLowestCostArrangement(containerWidth, fClamp, smallSizeMin, smallSizeMax, iArr, f2, iArr2, fMin, iArr3);
        float extraSmallSize = getExtraSmallSize(view.getContext()) + f;
        float f3 = extraSmallSize / 2.0f;
        float f4 = 0.0f - f3;
        float f5 = (aVarFindLowestCostArrangement.f / 2.0f) + 0.0f;
        float fMax = Math.max(0, aVarFindLowestCostArrangement.g - 1);
        float f6 = aVarFindLowestCostArrangement.f;
        float f7 = f5 + (fMax * f6);
        float f8 = (f6 / 2.0f) + f7;
        int i3 = aVarFindLowestCostArrangement.d;
        if (i3 > 0) {
            f7 = (aVarFindLowestCostArrangement.e / 2.0f) + f8;
        }
        if (i3 > 0) {
            f8 = (aVarFindLowestCostArrangement.e / 2.0f) + f7;
        }
        float f9 = aVarFindLowestCostArrangement.c > 0 ? f8 + (aVarFindLowestCostArrangement.b / 2.0f) : f7;
        float containerWidth2 = rq1Var.getContainerWidth() + f3;
        float fA = sq1.a(extraSmallSize, aVarFindLowestCostArrangement.f, f);
        float fA2 = sq1.a(aVarFindLowestCostArrangement.b, aVarFindLowestCostArrangement.f, f);
        float fA3 = sq1.a(aVarFindLowestCostArrangement.e, aVarFindLowestCostArrangement.f, f);
        com.google.android.material.carousel.a.b bVarD = new com.google.android.material.carousel.a.b(aVarFindLowestCostArrangement.f).a(f4, fA, extraSmallSize).d(f5, 0.0f, aVarFindLowestCostArrangement.f, aVarFindLowestCostArrangement.g, true);
        if (aVarFindLowestCostArrangement.d > 0) {
            bVarD.a(f7, fA3, aVarFindLowestCostArrangement.e);
        }
        int i4 = aVarFindLowestCostArrangement.c;
        if (i4 > 0) {
            bVarD.c(f9, fA2, aVarFindLowestCostArrangement.b, i4);
        }
        bVarD.a(containerWidth2, fA, extraSmallSize);
        return bVarD.e();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public c(boolean z) {
        this.a = z;
    }
}
