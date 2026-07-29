package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mjh;
import defpackage.py6;
import defpackage.qy6;
import defpackage.vfh;
import defpackage.wja;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    public static final int h1 = 0;
    public static final int i1 = 1;
    public static final int j1 = 0;
    public static final int k1 = 1;
    public static final int l1 = 2;
    public static final int m1 = 4;
    public static final int n1 = 4;
    public static final int o1 = 0;
    public static final int p1 = 1;
    public static final int q1 = 2;
    public static final int r1 = 3;
    public static final String s1 = "androidx.appcompat.widget.LinearLayoutCompat";
    public boolean C;
    public int[] F;
    public int[] H;
    public Drawable L;
    public int M;
    public int N;
    public int Q;
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g1;
    public float m;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public static class b extends LinearLayout.LayoutParams {
        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public b(int i, int i2) {
            super(i, i2);
        }

        public b(int i, int i2, float f) {
            super(i, i2, f);
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public LinearLayoutCompat(@kya Context context) {
        this(context, null);
    }

    private void forceUniformHeight(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewJ = j(i3);
            if (viewJ.getVisibility() != 8) {
                b bVar = (b) viewJ.getLayoutParams();
                if (((LinearLayout.LayoutParams) bVar).height == -1) {
                    int i4 = ((LinearLayout.LayoutParams) bVar).width;
                    ((LinearLayout.LayoutParams) bVar).width = viewJ.getMeasuredWidth();
                    measureChildWithMargins(viewJ, i2, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) bVar).width = i4;
                }
            }
        }
    }

    private void forceUniformWidth(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i3 = 0; i3 < i; i3++) {
            View viewJ = j(i3);
            if (viewJ.getVisibility() != 8) {
                b bVar = (b) viewJ.getLayoutParams();
                if (((LinearLayout.LayoutParams) bVar).width == -1) {
                    int i4 = ((LinearLayout.LayoutParams) bVar).height;
                    ((LinearLayout.LayoutParams) bVar).height = viewJ.getMeasuredHeight();
                    measureChildWithMargins(viewJ, iMakeMeasureSpec, 0, i2, 0);
                    ((LinearLayout.LayoutParams) bVar).height = i4;
                }
            }
        }
    }

    private void setChildFrame(View view, int i, int i2, int i3, int i4) {
        view.layout(i, i2, i3 + i, i4 + i2);
    }

    public void a(Canvas canvas) {
        int right;
        int left;
        int i;
        int virtualChildCount = getVirtualChildCount();
        boolean zIsLayoutRtl = mjh.isLayoutRtl(this);
        for (int i2 = 0; i2 < virtualChildCount; i2++) {
            View viewJ = j(i2);
            if (viewJ != null && viewJ.getVisibility() != 8 && k(i2)) {
                b bVar = (b) viewJ.getLayoutParams();
                d(canvas, zIsLayoutRtl ? viewJ.getRight() + ((LinearLayout.LayoutParams) bVar).rightMargin : (viewJ.getLeft() - ((LinearLayout.LayoutParams) bVar).leftMargin) - this.M);
            }
        }
        if (k(virtualChildCount)) {
            View viewJ2 = j(virtualChildCount - 1);
            if (viewJ2 != null) {
                b bVar2 = (b) viewJ2.getLayoutParams();
                if (zIsLayoutRtl) {
                    left = viewJ2.getLeft() - ((LinearLayout.LayoutParams) bVar2).leftMargin;
                    i = this.M;
                    right = left - i;
                } else {
                    right = viewJ2.getRight() + ((LinearLayout.LayoutParams) bVar2).rightMargin;
                }
            } else if (zIsLayoutRtl) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.M;
                right = left - i;
            }
            d(canvas, right);
        }
    }

    public void b(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i = 0; i < virtualChildCount; i++) {
            View viewJ = j(i);
            if (viewJ != null && viewJ.getVisibility() != 8 && k(i)) {
                c(canvas, (viewJ.getTop() - ((LinearLayout.LayoutParams) ((b) viewJ.getLayoutParams())).topMargin) - this.N);
            }
        }
        if (k(virtualChildCount)) {
            View viewJ2 = j(virtualChildCount - 1);
            c(canvas, viewJ2 == null ? (getHeight() - getPaddingBottom()) - this.N : viewJ2.getBottom() + ((LinearLayout.LayoutParams) ((b) viewJ2.getLayoutParams())).bottomMargin);
        }
    }

    public void c(Canvas canvas, int i) {
        this.L.setBounds(getPaddingLeft() + this.g1, i, (getWidth() - getPaddingRight()) - this.g1, this.N + i);
        this.L.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public void d(Canvas canvas, int i) {
        this.L.setBounds(i, getPaddingTop() + this.g1, this.M + i, (getHeight() - getPaddingBottom()) - this.g1);
        this.L.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        int i = this.d;
        if (i == 0) {
            return new b(-2, -2);
        }
        if (i == 1) {
            return new b(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public int g(View view, int i) {
        return 0;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.b;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.c;
        if (this.d == 1 && (i = this.e & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((b) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.b;
    }

    public Drawable getDividerDrawable() {
        return this.L;
    }

    public int getDividerPadding() {
        return this.g1;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int getDividerWidth() {
        return this.M;
    }

    @qy6
    public int getGravity() {
        return this.e;
    }

    public int getOrientation() {
        return this.d;
    }

    public int getShowDividers() {
        return this.Q;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.m;
    }

    public int h(View view) {
        return 0;
    }

    public int i(View view) {
        return 0;
    }

    public boolean isBaselineAligned() {
        return this.a;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.C;
    }

    public View j(int i) {
        return getChildAt(i);
    }

    @fpd({fpd.a.LIBRARY})
    public boolean k(int i) {
        if (i == 0) {
            return (this.Q & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.Q & 4) != 0;
        }
        if ((this.Q & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    public void l(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        boolean z;
        int baseline;
        int i7;
        int i8;
        int measuredHeight;
        boolean zIsLayoutRtl = mjh.isLayoutRtl(this);
        int paddingTop = getPaddingTop();
        int i9 = i4 - i2;
        int paddingBottom = i9 - getPaddingBottom();
        int paddingBottom2 = (i9 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i10 = this.e;
        int i11 = i10 & 112;
        boolean z2 = this.a;
        int[] iArr = this.F;
        int[] iArr2 = this.H;
        int absoluteGravity = py6.getAbsoluteGravity(8388615 & i10, vfh.getLayoutDirection(this));
        boolean z3 = true;
        if (absoluteGravity != 1) {
            paddingLeft = absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.f;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.f) / 2);
        }
        if (zIsLayoutRtl) {
            i5 = virtualChildCount - 1;
            i6 = -1;
        } else {
            i5 = 0;
            i6 = 1;
        }
        int iG = 0;
        while (iG < virtualChildCount) {
            int i12 = i5 + (i6 * iG);
            View viewJ = j(i12);
            if (viewJ == null) {
                paddingLeft += p(i12);
                z = z3;
            } else {
                if (viewJ.getVisibility() != 8) {
                    int measuredWidth = viewJ.getMeasuredWidth();
                    int measuredHeight2 = viewJ.getMeasuredHeight();
                    b bVar = (b) viewJ.getLayoutParams();
                    int i13 = iG;
                    if (z2) {
                        virtualChildCount = virtualChildCount;
                        baseline = ((LinearLayout.LayoutParams) bVar).height != -1 ? viewJ.getBaseline() : -1;
                        i7 = ((LinearLayout.LayoutParams) bVar).gravity;
                        if (i7 < 0) {
                            i7 = i11;
                        }
                        i8 = i7 & 112;
                        i11 = i11;
                        if (i8 != 16) {
                            if (i8 != 48) {
                                measuredHeight = ((LinearLayout.LayoutParams) bVar).topMargin + paddingTop;
                                if (baseline != -1) {
                                    z = true;
                                    measuredHeight += iArr[1] - baseline;
                                }
                            } else if (i8 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) bVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight -= iArr2[2] - (viewJ.getMeasuredHeight() - baseline);
                                }
                            }
                            z = true;
                        } else {
                            z = true;
                            measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) bVar).topMargin) - ((LinearLayout.LayoutParams) bVar).bottomMargin;
                        }
                        if (k(i12)) {
                            paddingLeft += this.M;
                        }
                        int i14 = ((LinearLayout.LayoutParams) bVar).leftMargin + paddingLeft;
                        paddingTop = paddingTop;
                        setChildFrame(viewJ, i14 + h(viewJ), measuredHeight, measuredWidth, measuredHeight2);
                        int i15 = i14 + measuredWidth + ((LinearLayout.LayoutParams) bVar).rightMargin + i(viewJ);
                        iG = i13 + g(viewJ, i12);
                        paddingLeft = i15;
                    } else {
                        virtualChildCount = virtualChildCount;
                    }
                    i7 = ((LinearLayout.LayoutParams) bVar).gravity;
                    if (i7 < 0) {
                        i7 = i11;
                    }
                    i8 = i7 & 112;
                    i11 = i11;
                    if (i8 != 16) {
                        if (i8 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) bVar).topMargin + paddingTop;
                            if (baseline != -1) {
                                z = true;
                                measuredHeight += iArr[1] - baseline;
                            }
                        } else if (i8 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) bVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (viewJ.getMeasuredHeight() - baseline);
                            }
                        }
                        z = true;
                    } else {
                        z = true;
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((LinearLayout.LayoutParams) bVar).topMargin) - ((LinearLayout.LayoutParams) bVar).bottomMargin;
                    }
                    if (k(i12)) {
                        paddingLeft += this.M;
                    }
                    int i16 = ((LinearLayout.LayoutParams) bVar).leftMargin + paddingLeft;
                    paddingTop = paddingTop;
                    setChildFrame(viewJ, i16 + h(viewJ), measuredHeight, measuredWidth, measuredHeight2);
                    int i17 = i16 + measuredWidth + ((LinearLayout.LayoutParams) bVar).rightMargin + i(viewJ);
                    iG = i13 + g(viewJ, i12);
                    paddingLeft = i17;
                } else {
                    z = true;
                }
                iG++;
                virtualChildCount = virtualChildCount;
                i11 = i11;
                z3 = z;
                paddingTop = paddingTop;
            }
            iG++;
            virtualChildCount = virtualChildCount;
            i11 = i11;
            z3 = z;
            paddingTop = paddingTop;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    public void m(int i, int i2, int i3, int i4) {
        int paddingTop;
        int i5;
        int i6;
        int i7;
        int i8;
        int paddingLeft = getPaddingLeft();
        int i9 = i3 - i;
        int paddingRight = i9 - getPaddingRight();
        int paddingRight2 = (i9 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i10 = this.e;
        int i11 = i10 & 112;
        int i12 = i10 & py6.d;
        if (i11 != 16) {
            paddingTop = i11 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.f;
        } else {
            paddingTop = getPaddingTop() + (((i4 - i2) - this.f) / 2);
        }
        int iG = 0;
        while (iG < virtualChildCount) {
            View viewJ = j(iG);
            if (viewJ == null) {
                paddingTop += p(iG);
            } else {
                if (viewJ.getVisibility() != 8) {
                    int measuredWidth = viewJ.getMeasuredWidth();
                    int measuredHeight = viewJ.getMeasuredHeight();
                    b bVar = (b) viewJ.getLayoutParams();
                    int i13 = ((LinearLayout.LayoutParams) bVar).gravity;
                    if (i13 < 0) {
                        i13 = i12;
                    }
                    int absoluteGravity = py6.getAbsoluteGravity(i13, vfh.getLayoutDirection(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i7 = ((LinearLayout.LayoutParams) bVar).leftMargin + paddingLeft;
                        } else {
                            i5 = paddingRight - measuredWidth;
                            i6 = ((LinearLayout.LayoutParams) bVar).rightMargin;
                        }
                        int i14 = i7;
                        if (k(iG)) {
                            paddingTop += this.N;
                        }
                        int i15 = paddingTop + ((LinearLayout.LayoutParams) bVar).topMargin;
                        setChildFrame(viewJ, i14, i15 + h(viewJ), measuredWidth, measuredHeight);
                        int i16 = i15 + measuredHeight + ((LinearLayout.LayoutParams) bVar).bottomMargin + i(viewJ);
                        iG += g(viewJ, iG);
                        paddingTop = i16;
                        i8 = 1;
                    } else {
                        i5 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) bVar).leftMargin;
                        i6 = ((LinearLayout.LayoutParams) bVar).rightMargin;
                    }
                    i7 = i5 - i6;
                    int i17 = i7;
                    if (k(iG)) {
                        paddingTop += this.N;
                    }
                    int i18 = paddingTop + ((LinearLayout.LayoutParams) bVar).topMargin;
                    setChildFrame(viewJ, i17, i18 + h(viewJ), measuredWidth, measuredHeight);
                    int i19 = i18 + measuredHeight + ((LinearLayout.LayoutParams) bVar).bottomMargin + i(viewJ);
                    iG += g(viewJ, iG);
                    paddingTop = i19;
                    i8 = 1;
                }
                iG += i8;
            }
            i8 = 1;
            iG += i8;
        }
    }

    public void n(View view, int i, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    /* JADX WARN: Code duplicated, block: B:200:0x045b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e0  */
    public void o(int i, int i2) {
        int[] iArr;
        int iCombineMeasuredStates;
        int i3;
        int iMax;
        int i4;
        int i5;
        int baseline;
        int i6;
        int i7;
        byte b2;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        View view;
        int i10;
        boolean z3;
        int i11;
        int measuredHeight;
        int iG;
        int baseline2;
        int i12;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (this.F == null || this.H == null) {
            this.F = new int[4];
            this.H = new int[4];
        }
        int[] iArr2 = this.F;
        int[] iArr3 = this.H;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z4 = this.a;
        boolean z5 = this.C;
        int i13 = 1073741824;
        boolean z6 = mode == 1073741824;
        int iG2 = 0;
        int iMax2 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        int iMax5 = 0;
        boolean z7 = false;
        int iCombineMeasuredStates2 = 0;
        boolean z8 = false;
        boolean z9 = true;
        float f = 0.0f;
        while (true) {
            iArr = iArr3;
            if (iG2 >= virtualChildCount) {
                break;
            }
            View viewJ = j(iG2);
            if (viewJ == null) {
                this.f += p(iG2);
            } else {
                if (viewJ.getVisibility() == 8) {
                    iG2 += g(viewJ, iG2);
                } else {
                    if (k(iG2)) {
                        this.f += this.M;
                    }
                    b bVar = (b) viewJ.getLayoutParams();
                    float f2 = ((LinearLayout.LayoutParams) bVar).weight;
                    float f3 = f + f2;
                    if (mode == i13 && ((LinearLayout.LayoutParams) bVar).width == 0 && f2 > 0.0f) {
                        if (z6) {
                            this.f += ((LinearLayout.LayoutParams) bVar).leftMargin + ((LinearLayout.LayoutParams) bVar).rightMargin;
                        } else {
                            int i14 = this.f;
                            this.f = Math.max(i14, ((LinearLayout.LayoutParams) bVar).leftMargin + i14 + ((LinearLayout.LayoutParams) bVar).rightMargin);
                        }
                        if (z4) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewJ.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i9 = iG2;
                            z = z5;
                            z2 = z4;
                            view = viewJ;
                        } else {
                            i9 = iG2;
                            z = z5;
                            z2 = z4;
                            view = viewJ;
                            z7 = true;
                            i10 = 1073741824;
                        }
                        if (mode2 == i10 && ((LinearLayout.LayoutParams) bVar).height == -1) {
                            z3 = true;
                            z8 = true;
                        } else {
                            z3 = false;
                        }
                        i11 = ((LinearLayout.LayoutParams) bVar).topMargin + ((LinearLayout.LayoutParams) bVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i11;
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                        if (z2 && (baseline2 = view.getBaseline()) != -1) {
                            i12 = ((LinearLayout.LayoutParams) bVar).gravity;
                            if (i12 < 0) {
                                i12 = this.e;
                            }
                            int i15 = (((i12 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i15] = Math.max(iArr2[i15], baseline2);
                            iArr[i15] = Math.max(iArr[i15], measuredHeight - baseline2);
                        }
                        iMax3 = Math.max(iMax3, measuredHeight);
                        if (z9 || ((LinearLayout.LayoutParams) bVar).height != -1) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (((LinearLayout.LayoutParams) bVar).weight > 0.0f) {
                            if (!z3) {
                                i11 = measuredHeight;
                            }
                            iMax5 = Math.max(iMax5, i11);
                        } else {
                            int i16 = iMax5;
                            if (!z3) {
                                i11 = measuredHeight;
                            }
                            iMax4 = Math.max(iMax4, i11);
                            iMax5 = i16;
                        }
                        int i17 = i9;
                        iG = g(view, i17) + i17;
                        f = f3;
                    } else {
                        if (((LinearLayout.LayoutParams) bVar).width != 0 || f2 <= 0.0f) {
                            b2 = -2;
                            i8 = Integer.MIN_VALUE;
                        } else {
                            b2 = -2;
                            ((LinearLayout.LayoutParams) bVar).width = -2;
                            i8 = 0;
                        }
                        i9 = iG2;
                        int i18 = i8;
                        z = z5;
                        z2 = z4;
                        n(viewJ, i9, i, f3 == 0.0f ? this.f : 0, i2, 0);
                        if (i18 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) bVar).width = i18;
                        }
                        int measuredWidth = viewJ.getMeasuredWidth();
                        if (z6) {
                            view = viewJ;
                            this.f += ((LinearLayout.LayoutParams) bVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) bVar).rightMargin + i(view);
                        } else {
                            view = viewJ;
                            int i19 = this.f;
                            this.f = Math.max(i19, i19 + measuredWidth + ((LinearLayout.LayoutParams) bVar).leftMargin + ((LinearLayout.LayoutParams) bVar).rightMargin + i(view));
                        }
                        if (z) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    i10 = 1073741824;
                    if (mode2 == i10) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    i11 = ((LinearLayout.LayoutParams) bVar).topMargin + ((LinearLayout.LayoutParams) bVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i11;
                    iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, view.getMeasuredState());
                    if (z2) {
                        i12 = ((LinearLayout.LayoutParams) bVar).gravity;
                        if (i12 < 0) {
                            i12 = this.e;
                        }
                        int i110 = (((i12 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i110] = Math.max(iArr2[i110], baseline2);
                        iArr[i110] = Math.max(iArr[i110], measuredHeight - baseline2);
                    }
                    iMax3 = Math.max(iMax3, measuredHeight);
                    if (z9) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (((LinearLayout.LayoutParams) bVar).weight > 0.0f) {
                        if (!z3) {
                            i11 = measuredHeight;
                        }
                        iMax5 = Math.max(iMax5, i11);
                    } else {
                        int i111 = iMax5;
                        if (!z3) {
                            i11 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i11);
                        iMax5 = i111;
                    }
                    int i112 = i9;
                    iG = g(view, i112) + i112;
                    f = f3;
                }
                int i20 = iG + 1;
                iArr3 = iArr;
                z5 = z;
                z4 = z2;
                i13 = i10;
                iG2 = i20;
            }
            z = z5;
            z2 = z4;
            int i21 = i13;
            iG = iG2;
            i10 = i21;
            int i22 = iG + 1;
            iArr3 = iArr;
            z5 = z;
            z4 = z2;
            i13 = i10;
            iG2 = i22;
        }
        boolean z10 = z5;
        boolean z11 = z4;
        int i23 = iMax3;
        int i24 = iMax4;
        int i25 = iMax5;
        int i26 = iCombineMeasuredStates2;
        if (this.f > 0 && k(virtualChildCount)) {
            this.f += this.M;
        }
        int i27 = iArr2[1];
        int iMax6 = (i27 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? i23 : Math.max(i23, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i27, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        if (z10 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f = 0;
            int iG3 = 0;
            while (iG3 < virtualChildCount) {
                View viewJ2 = j(iG3);
                if (viewJ2 == null) {
                    this.f += p(iG3);
                } else if (viewJ2.getVisibility() == 8) {
                    iG3 += g(viewJ2, iG3);
                } else {
                    b bVar2 = (b) viewJ2.getLayoutParams();
                    if (z6) {
                        this.f += ((LinearLayout.LayoutParams) bVar2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) bVar2).rightMargin + i(viewJ2);
                    } else {
                        int i28 = this.f;
                        this.f = Math.max(i28, i28 + iMax2 + ((LinearLayout.LayoutParams) bVar2).leftMargin + ((LinearLayout.LayoutParams) bVar2).rightMargin + i(viewJ2));
                    }
                    iG3++;
                    iMax6 = iMax6;
                }
                iG3++;
                iMax6 = iMax6;
            }
        }
        int iMax7 = iMax6;
        int paddingLeft = this.f + getPaddingLeft() + getPaddingRight();
        this.f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, 0);
        int i29 = (16777215 & iResolveSizeAndState) - this.f;
        if (z7 || (i29 != 0 && f > 0.0f)) {
            float f4 = this.m;
            if (f4 > 0.0f) {
                f = f4;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f = 0;
            int i30 = i24;
            int iMax8 = -1;
            iCombineMeasuredStates = i26;
            int i31 = 0;
            while (i31 < virtualChildCount) {
                View viewJ3 = j(i31);
                if (viewJ3 == null || viewJ3.getVisibility() == 8) {
                    i4 = i29;
                    virtualChildCount = virtualChildCount;
                } else {
                    b bVar3 = (b) viewJ3.getLayoutParams();
                    float f5 = ((LinearLayout.LayoutParams) bVar3).weight;
                    if (f5 > 0.0f) {
                        int i32 = (int) ((i29 * f5) / f);
                        float f6 = f - f5;
                        int i33 = i29 - i32;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) bVar3).topMargin + ((LinearLayout.LayoutParams) bVar3).bottomMargin, ((LinearLayout.LayoutParams) bVar3).height);
                        if (((LinearLayout.LayoutParams) bVar3).width == 0) {
                            i7 = 1073741824;
                            if (mode == 1073741824) {
                                if (i32 <= 0) {
                                    i32 = 0;
                                }
                                viewJ3.measure(View.MeasureSpec.makeMeasureSpec(i32, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewJ3.getMeasuredState() & (-16777216));
                            f = f6;
                            i4 = i33;
                        } else {
                            i7 = 1073741824;
                        }
                        int measuredWidth2 = viewJ3.getMeasuredWidth() + i32;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewJ3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i7), childMeasureSpec);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewJ3.getMeasuredState() & (-16777216));
                        f = f6;
                        i4 = i33;
                    } else {
                        i4 = i29;
                    }
                    if (z6) {
                        this.f += viewJ3.getMeasuredWidth() + ((LinearLayout.LayoutParams) bVar3).leftMargin + ((LinearLayout.LayoutParams) bVar3).rightMargin + i(viewJ3);
                    } else {
                        int i34 = this.f;
                        this.f = Math.max(i34, viewJ3.getMeasuredWidth() + i34 + ((LinearLayout.LayoutParams) bVar3).leftMargin + ((LinearLayout.LayoutParams) bVar3).rightMargin + i(viewJ3));
                    }
                    boolean z12 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) bVar3).height == -1;
                    int i35 = ((LinearLayout.LayoutParams) bVar3).topMargin + ((LinearLayout.LayoutParams) bVar3).bottomMargin;
                    int measuredHeight2 = viewJ3.getMeasuredHeight() + i35;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z12) {
                        i35 = measuredHeight2;
                    }
                    int iMax9 = Math.max(i30, i35);
                    if (z9) {
                        i5 = -1;
                        boolean z13 = ((LinearLayout.LayoutParams) bVar3).height == -1;
                        if (z11 && (baseline = viewJ3.getBaseline()) != i5) {
                            i6 = ((LinearLayout.LayoutParams) bVar3).gravity;
                            if (i6 < 0) {
                                i6 = this.e;
                            }
                            int i36 = (((i6 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i36] = Math.max(iArr2[i36], baseline);
                            iArr[i36] = Math.max(iArr[i36], measuredHeight2 - baseline);
                        }
                        z9 = z13;
                        i30 = iMax9;
                        f = f;
                    } else {
                        i5 = -1;
                    }
                    if (z11) {
                        i6 = ((LinearLayout.LayoutParams) bVar3).gravity;
                        if (i6 < 0) {
                            i6 = this.e;
                        }
                        int i37 = (((i6 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i37] = Math.max(iArr2[i37], baseline);
                        iArr[i37] = Math.max(iArr[i37], measuredHeight2 - baseline);
                    }
                    z9 = z13;
                    i30 = iMax9;
                    f = f;
                }
                i31++;
                i29 = i4;
                virtualChildCount = virtualChildCount;
            }
            i3 = virtualChildCount;
            this.f += getPaddingLeft() + getPaddingRight();
            int i38 = iArr2[1];
            iMax7 = (i38 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i38, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax = i30;
        } else {
            iMax = Math.max(i24, i25);
            if (z10 && mode != 1073741824) {
                for (int i39 = 0; i39 < virtualChildCount; i39++) {
                    View viewJ4 = j(i39);
                    if (viewJ4 != null && viewJ4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((b) viewJ4.getLayoutParams())).weight > 0.0f) {
                        viewJ4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(viewJ4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = virtualChildCount;
            iCombineMeasuredStates = i26;
        }
        if (z9 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(iResolveSizeAndState | ((-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates << 16));
        if (z8) {
            forceUniformHeight(i3, i);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        if (this.d == 1) {
            b(canvas);
        } else {
            a(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(s1);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(s1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.d == 1) {
            m(i, i2, i3, i4);
        } else {
            l(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.d == 1) {
            q(i, i2);
        } else {
            o(i, i2);
        }
    }

    public int p(int i) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x032f  */
    public void q(int i, int i2) {
        int i3;
        int iCombineMeasuredStates;
        int iMax;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        View view;
        int iMax3;
        boolean z2;
        this.f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i15 = this.b;
        boolean z3 = this.C;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int iMax4 = 0;
        int i19 = 0;
        int iG = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = true;
        float f = 0.0f;
        while (true) {
            int i20 = 8;
            int i21 = iMax4;
            if (iG >= virtualChildCount) {
                int i22 = i16;
                int i23 = i18;
                int i24 = i19;
                int i25 = mode2;
                int iMax5 = i17;
                int i26 = virtualChildCount;
                if (this.f > 0) {
                    i3 = i26;
                    if (k(i3)) {
                        this.f += this.N;
                    }
                } else {
                    i3 = i26;
                }
                if (z3 && (i25 == Integer.MIN_VALUE || i25 == 0)) {
                    this.f = 0;
                    int iG2 = 0;
                    while (iG2 < i3) {
                        View viewJ = j(iG2);
                        if (viewJ == null) {
                            this.f += p(iG2);
                        } else if (viewJ.getVisibility() == i20) {
                            iG2 += g(viewJ, iG2);
                        } else {
                            b bVar = (b) viewJ.getLayoutParams();
                            int i27 = this.f;
                            this.f = Math.max(i27, i27 + i23 + ((LinearLayout.LayoutParams) bVar).topMargin + ((LinearLayout.LayoutParams) bVar).bottomMargin + i(viewJ));
                        }
                        iG2++;
                        i20 = 8;
                    }
                }
                int paddingTop = this.f + getPaddingTop() + getPaddingBottom();
                this.f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, 0);
                int i28 = (16777215 & iResolveSizeAndState) - this.f;
                if (z4 || (i28 != 0 && f > 0.0f)) {
                    float f2 = this.m;
                    if (f2 > 0.0f) {
                        f = f2;
                    }
                    this.f = 0;
                    int i29 = i28;
                    int i30 = i24;
                    iCombineMeasuredStates = i22;
                    int i31 = 0;
                    while (i31 < i3) {
                        View viewJ2 = j(i31);
                        if (viewJ2.getVisibility() == 8) {
                            i4 = i29;
                        } else {
                            b bVar2 = (b) viewJ2.getLayoutParams();
                            float f3 = ((LinearLayout.LayoutParams) bVar2).weight;
                            if (f3 > 0.0f) {
                                int i32 = (int) ((i29 * f3) / f);
                                float f4 = f - f3;
                                i4 = i29 - i32;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) bVar2).leftMargin + ((LinearLayout.LayoutParams) bVar2).rightMargin, ((LinearLayout.LayoutParams) bVar2).width);
                                if (((LinearLayout.LayoutParams) bVar2).height == 0) {
                                    i7 = 1073741824;
                                    if (i25 == 1073741824) {
                                        if (i32 <= 0) {
                                            i32 = 0;
                                        }
                                        viewJ2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i32, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewJ2.getMeasuredState() & (-256));
                                    f = f4;
                                } else {
                                    i7 = 1073741824;
                                }
                                int measuredHeight = viewJ2.getMeasuredHeight() + i32;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewJ2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i7));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewJ2.getMeasuredState() & (-256));
                                f = f4;
                            } else {
                                i4 = i29;
                            }
                            int i33 = ((LinearLayout.LayoutParams) bVar2).leftMargin + ((LinearLayout.LayoutParams) bVar2).rightMargin;
                            int measuredWidth = viewJ2.getMeasuredWidth() + i33;
                            iMax5 = Math.max(iMax5, measuredWidth);
                            float f5 = f;
                            if (mode != 1073741824) {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                                if (((LinearLayout.LayoutParams) bVar2).width != -1) {
                                }
                                int iMax6 = Math.max(i30, i33);
                                if (z6 || ((LinearLayout.LayoutParams) bVar2).width != i6) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                int i34 = this.f;
                                this.f = Math.max(i34, viewJ2.getMeasuredHeight() + i34 + ((LinearLayout.LayoutParams) bVar2).topMargin + ((LinearLayout.LayoutParams) bVar2).bottomMargin + i(viewJ2));
                                z6 = z;
                                iCombineMeasuredStates = i5;
                                i30 = iMax6;
                                f = f5;
                            } else {
                                i5 = iCombineMeasuredStates;
                                i6 = -1;
                            }
                            i33 = measuredWidth;
                            int iMax7 = Math.max(i30, i33);
                            if (z6) {
                                z = false;
                            } else {
                                z = false;
                            }
                            int i35 = this.f;
                            this.f = Math.max(i35, viewJ2.getMeasuredHeight() + i35 + ((LinearLayout.LayoutParams) bVar2).topMargin + ((LinearLayout.LayoutParams) bVar2).bottomMargin + i(viewJ2));
                            z6 = z;
                            iCombineMeasuredStates = i5;
                            i30 = iMax7;
                            f = f5;
                        }
                        i31++;
                        i29 = i4;
                    }
                    this.f += getPaddingTop() + getPaddingBottom();
                    iMax = i30;
                } else {
                    iMax = Math.max(i24, i21);
                    if (z3 && i25 != 1073741824) {
                        for (int i36 = 0; i36 < i3; i36++) {
                            View viewJ3 = j(i36);
                            if (viewJ3 != null && viewJ3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((b) viewJ3.getLayoutParams())).weight > 0.0f) {
                                viewJ3.measure(View.MeasureSpec.makeMeasureSpec(viewJ3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i23, 1073741824));
                            }
                        }
                    }
                    iCombineMeasuredStates = i22;
                }
                if (z6 || mode == 1073741824) {
                    iMax = iMax5;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates), iResolveSizeAndState);
                if (z5) {
                    forceUniformWidth(i3, i2);
                    return;
                }
                return;
            }
            View viewJ4 = j(iG);
            if (viewJ4 == null) {
                this.f += p(iG);
                i11 = mode2;
                iMax4 = i21;
                i13 = virtualChildCount;
            } else {
                int i37 = i16;
                if (viewJ4.getVisibility() == 8) {
                    iG += g(viewJ4, iG);
                    iMax4 = i21;
                    i16 = i37;
                    i13 = virtualChildCount;
                    i11 = mode2;
                } else {
                    if (k(iG)) {
                        this.f += this.N;
                    }
                    b bVar3 = (b) viewJ4.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) bVar3).weight;
                    float f7 = f + f6;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) bVar3).height == 0 && f6 > 0.0f) {
                        int i38 = this.f;
                        this.f = Math.max(i38, ((LinearLayout.LayoutParams) bVar3).topMargin + i38 + ((LinearLayout.LayoutParams) bVar3).bottomMargin);
                        iMax3 = i18;
                        view = viewJ4;
                        iMax2 = i19;
                        z4 = true;
                        i9 = i37;
                        i10 = i17;
                        i11 = mode2;
                        i12 = i21;
                        i13 = virtualChildCount;
                        i14 = iG;
                    } else {
                        int i39 = i17;
                        if (((LinearLayout.LayoutParams) bVar3).height != 0 || f6 <= 0.0f) {
                            i8 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) bVar3).height = -2;
                            i8 = 0;
                        }
                        i9 = i37;
                        int i40 = i8;
                        i10 = i39;
                        int i41 = i18;
                        i11 = mode2;
                        i12 = i21;
                        i13 = virtualChildCount;
                        iMax2 = i19;
                        i14 = iG;
                        n(viewJ4, iG, i, 0, i2, f7 == 0.0f ? this.f : 0);
                        if (i40 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) bVar3).height = i40;
                        }
                        int measuredHeight2 = viewJ4.getMeasuredHeight();
                        int i42 = this.f;
                        view = viewJ4;
                        this.f = Math.max(i42, i42 + measuredHeight2 + ((LinearLayout.LayoutParams) bVar3).topMargin + ((LinearLayout.LayoutParams) bVar3).bottomMargin + i(view));
                        iMax3 = z3 ? Math.max(measuredHeight2, i41) : i41;
                    }
                    if (i15 >= 0 && i15 == i14 + 1) {
                        this.c = this.f;
                    }
                    if (i14 < i15 && ((LinearLayout.LayoutParams) bVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) bVar3).width != -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                        z5 = true;
                    }
                    int i43 = ((LinearLayout.LayoutParams) bVar3).leftMargin + ((LinearLayout.LayoutParams) bVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i43;
                    int iMax8 = Math.max(i10, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i9, view.getMeasuredState());
                    z6 = z6 && ((LinearLayout.LayoutParams) bVar3).width == -1;
                    if (((LinearLayout.LayoutParams) bVar3).weight > 0.0f) {
                        if (!z2) {
                            i43 = measuredWidth2;
                        }
                        iMax4 = Math.max(i12, i43);
                    } else {
                        if (!z2) {
                            i43 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i43);
                        iMax4 = i12;
                    }
                    int iG3 = g(view, i14) + i14;
                    i18 = iMax3;
                    i17 = iMax8;
                    f = f7;
                    i19 = iMax2;
                    iG = iG3;
                    i16 = iCombineMeasuredStates2;
                }
            }
            iG++;
            virtualChildCount = i13;
            mode2 = i11;
        }
    }

    public void setBaselineAligned(boolean z) {
        this.a = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + wja.d);
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.L) {
            return;
        }
        this.L = drawable;
        if (drawable != null) {
            this.M = drawable.getIntrinsicWidth();
            this.N = drawable.getIntrinsicHeight();
        } else {
            this.M = 0;
            this.N = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.g1 = i;
    }

    public void setGravity(@qy6 int i) {
        if (this.e != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & py6.d;
        int i3 = this.e;
        if ((8388615 & i3) != i2) {
            this.e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.C = z;
    }

    public void setOrientation(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.Q) {
            requestLayout();
        }
        this.Q = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.e;
        if ((i3 & 112) != i2) {
            this.e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.m = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = true;
        this.b = -1;
        this.c = 0;
        this.e = 8388659;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.LinearLayoutCompat, i, 0);
        vfh.saveAttributeDataForStyleable(this, context, R.styleable.LinearLayoutCompat, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        int i2 = fdgVarObtainStyledAttributes.getInt(R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = fdgVarObtainStyledAttributes.getInt(R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean z = fdgVarObtainStyledAttributes.getBoolean(R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!z) {
            setBaselineAligned(z);
        }
        this.m = fdgVarObtainStyledAttributes.getFloat(R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.b = fdgVarObtainStyledAttributes.getInt(R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.C = fdgVarObtainStyledAttributes.getBoolean(R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.LinearLayoutCompat_divider));
        this.Q = fdgVarObtainStyledAttributes.getInt(R.styleable.LinearLayoutCompat_showDividers, 0);
        this.g1 = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.LinearLayoutCompat_dividerPadding, 0);
        fdgVarObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }
}
