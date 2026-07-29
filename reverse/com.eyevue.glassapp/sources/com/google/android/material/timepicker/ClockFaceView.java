package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.R;
import defpackage.g6;
import defpackage.i7;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.qp9;
import defpackage.r20;
import defpackage.tkf;
import defpackage.vfh;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.c {
    public static final float W1 = 0.001f;
    public static final int X1 = 12;
    public static final String Y1 = "";
    public final ClockHandView H1;
    public final Rect I1;
    public final RectF J1;
    public final Rect K1;
    public final SparseArray<TextView> L1;
    public final g6 M1;
    public final int[] N1;
    public final float[] O1;
    public final int P1;
    public final int Q1;
    public final int R1;
    public final int S1;
    public String[] T1;
    public float U1;
    public final ColorStateList V1;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.setRadius(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.H1.getSelectorRadius()) - ClockFaceView.this.P1);
            return true;
        }
    }

    public class b extends g6 {
        public b() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
            if (iIntValue > 0) {
                i7Var.setTraversalAfter((View) ClockFaceView.this.L1.get(iIntValue - 1));
            }
            i7Var.setCollectionItemInfo(i7.g.obtain(0, 1, iIntValue, 1, false, view.isSelected()));
            i7Var.setClickable(true);
            i7Var.addAction(i7.a.j);
        }

        @Override // defpackage.g6
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.I1);
            float fCenterX = ClockFaceView.this.I1.centerX();
            float fCenterY = ClockFaceView.this.I1.centerY();
            ClockFaceView.this.H1.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.H1.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(@kya Context context) {
        this(context, null);
    }

    private void findIntersectingTextView() {
        RectF currentSelectorBox = this.H1.getCurrentSelectorBox();
        TextView selectedTextView = getSelectedTextView(currentSelectorBox);
        for (int i = 0; i < this.L1.size(); i++) {
            TextView textView = this.L1.get(i);
            if (textView != null) {
                textView.setSelected(textView == selectedTextView);
                textView.getPaint().setShader(getGradientForTextView(currentSelectorBox, textView));
                textView.invalidate();
            }
        }
    }

    @l1b
    private RadialGradient getGradientForTextView(RectF rectF, TextView textView) {
        textView.getHitRect(this.I1);
        this.J1.set(this.I1);
        textView.getLineBounds(0, this.K1);
        RectF rectF2 = this.J1;
        Rect rect = this.K1;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.J1)) {
            return new RadialGradient(rectF.centerX() - this.J1.left, rectF.centerY() - this.J1.top, rectF.width() * 0.5f, this.N1, this.O1, Shader.TileMode.CLAMP);
        }
        return null;
    }

    @l1b
    private TextView getSelectedTextView(RectF rectF) {
        float f = Float.MAX_VALUE;
        TextView textView = null;
        for (int i = 0; i < this.L1.size(); i++) {
            TextView textView2 = this.L1.get(i);
            if (textView2 != null) {
                textView2.getHitRect(this.I1);
                this.J1.set(this.I1);
                this.J1.union(rectF);
                float fWidth = this.J1.width() * this.J1.height();
                if (fWidth < f) {
                    textView = textView2;
                    f = fWidth;
                }
            }
        }
        return textView;
    }

    private static float max3(float f, float f2, float f3) {
        return Math.max(Math.max(f, f2), f3);
    }

    private void updateTextViews(@tkf int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.L1.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.T1.length, size); i2++) {
            TextView textView = this.L1.get(i2);
            if (i2 >= this.T1.length) {
                removeView(textView);
                this.L1.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    this.L1.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.T1[i2]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i3));
                if (i3 > 1) {
                    z = true;
                }
                vfh.setAccessibilityDelegate(textView, this.M1);
                textView.setTextColor(this.V1);
                if (i != 0) {
                    textView.setContentDescription(getResources().getString(i, this.T1[i2]));
                }
            }
        }
        this.H1.d(z);
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void k() {
        super.k();
        for (int i = 0; i < this.L1.size(); i++) {
            this.L1.get(i).setVisibility(0);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        i7.wrap(accessibilityNodeInfo).setCollectionInfo(i7.f.obtain(1, this.T1.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        findIntersectingTextView();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax3 = (int) (this.S1 / max3(this.Q1 / displayMetrics.heightPixels, this.R1 / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824);
        setMeasuredDimension(iMax3, iMax3);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void onRotate(float f, boolean z) {
        if (Math.abs(this.U1 - f) > 0.001f) {
            this.U1 = f;
            findIntersectingTextView();
        }
    }

    public int p() {
        return this.H1.b();
    }

    public void q(int i) {
        this.H1.c(i);
    }

    public void setHandRotation(@it5(from = 0.0d, to = 360.0d) float f) {
        this.H1.setHandRotation(f);
        findIntersectingTextView();
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void setRadius(int i) {
        if (i != getRadius()) {
            super.setRadius(i);
            this.H1.setCircleRadius(getRadius());
        }
    }

    public void setValues(String[] strArr, @tkf int i) {
        this.T1 = strArr;
        updateTextViews(i);
    }

    public ClockFaceView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }

    @nrf({"ClickableViewAccessibility"})
    public ClockFaceView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.I1 = new Rect();
        this.J1 = new RectF();
        this.K1 = new Rect();
        this.L1 = new SparseArray<>();
        this.O1 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ClockFaceView, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateList = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.ClockFaceView_clockNumberTextColor);
        this.V1 = colorStateList;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.H1 = clockHandView;
        this.P1 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateList.getColorForState(new int[]{android.R.attr.state_selected}, colorStateList.getDefaultColor());
        this.N1 = new int[]{colorForState, colorForState, colorStateList.getDefaultColor()};
        clockHandView.addOnRotateListener(this);
        int defaultColor = r20.getColorStateList(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateList2 = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.ClockFaceView_clockFaceBackgroundColor);
        setBackgroundColor(colorStateList2 != null ? colorStateList2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.M1 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        setValues(strArr, 0);
        this.Q1 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.R1 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.S1 = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }
}
