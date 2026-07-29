package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import com.google.android.material.R;
import com.google.android.material.slider.BaseSlider;
import defpackage.a64;
import defpackage.ba2;
import defpackage.c04;
import defpackage.dih;
import defpackage.fj4;
import defpackage.hq9;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.nu7;
import defpackage.qp9;
import defpackage.qy;
import defpackage.r20;
import defpackage.rp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.vfh;
import defpackage.wja;
import defpackage.wp9;
import defpackage.xg8;
import defpackage.xq0;
import defpackage.yq0;
import defpackage.z54;
import defpackage.z65;
import defpackage.zeg;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends xq0<S>, T extends yq0<S>> extends View {
    public static final String Z1 = "BaseSlider";
    public static final String a2 = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    public static final String b2 = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String c2 = "valueFrom(%s) must be smaller than valueTo(%s)";
    public static final String d2 = "valueTo(%s) must be greater than valueFrom(%s)";
    public static final String e2 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    public static final String f2 = "minSeparation(%s) must be greater or equal to 0";
    public static final String g2 = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    public static final String h2 = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    public static final String i2 = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    public static final int j2 = 200;
    public static final int k2 = 63;
    public static final double l2 = 1.0E-4d;
    public static final int n2 = 1;
    public static final int o2 = 0;
    public static final int p2 = 83;
    public static final int q2 = 117;

    @a64
    public static final int v2 = 48;
    public boolean A1;
    public float B1;
    public final AccessibilityManager C;
    public float C1;
    public ArrayList<Float> D1;
    public int E1;
    public BaseSlider<S, L, T>.c F;
    public int F1;
    public float G1;
    public int H;
    public float[] H1;
    public boolean I1;
    public int J1;
    public int K1;

    @kya
    public final List<zeg> L;
    public int L1;

    @kya
    public final List<L> M;
    public boolean M1;

    @kya
    public final List<T> N;
    public boolean N1;
    public boolean O1;

    @kya
    public ColorStateList P1;
    public boolean Q;

    @kya
    public ColorStateList Q1;

    @kya
    public ColorStateList R1;

    @kya
    public ColorStateList S1;

    @kya
    public ColorStateList T1;

    @kya
    public final rp9 U1;

    @l1b
    public Drawable V1;

    @kya
    public List<Drawable> W1;
    public float X1;
    public int Y1;

    @kya
    public final Paint a;

    @kya
    public final Paint b;

    @kya
    public final Paint c;

    @kya
    public final Paint d;

    @kya
    public final Paint e;

    @kya
    public final Paint f;
    public ValueAnimator g1;
    public ValueAnimator h1;
    public final int i1;
    public int j1;
    public int k1;
    public int l1;

    @kya
    public final d m;
    public int m1;
    public int n1;

    @a64(unit = 1)
    public int o1;
    public int p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public float x1;
    public MotionEvent y1;
    public xg8 z1;
    public static final int m2 = R.style.Widget_MaterialComponents_Slider;
    public static final int r2 = R.attr.motionDurationMedium4;
    public static final int s2 = R.attr.motionDurationShort3;
    public static final int t2 = R.attr.motionEasingEmphasizedInterpolator;
    public static final int u2 = R.attr.motionEasingEmphasizedAccelerateInterpolator;

    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();
        public float a;
        public float b;
        public ArrayList<Float> c;
        public float d;
        public boolean e;

        public class a implements Parcelable.Creator<SliderState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @kya
            public SliderState createFromParcel(@kya Parcel parcel) {
                return new SliderState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @kya
            public SliderState[] newArray(int i) {
                return new SliderState[i];
            }
        }

        public /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.a);
            parcel.writeFloat(this.b);
            parcel.writeList(this.c);
            parcel.writeFloat(this.d);
            parcel.writeBooleanArray(new boolean[]{this.e});
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(@kya Parcel parcel) {
            super(parcel);
            this.a = parcel.readFloat();
            this.b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.d = parcel.readFloat();
            this.e = parcel.createBooleanArray()[0];
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it = BaseSlider.this.L.iterator();
            while (it.hasNext()) {
                ((zeg) it.next()).setRevealFraction(fFloatValue);
            }
            vfh.postInvalidateOnAnimation(BaseSlider.this);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            dih contentViewOverlay = jjh.getContentViewOverlay(BaseSlider.this);
            Iterator it = BaseSlider.this.L.iterator();
            while (it.hasNext()) {
                contentViewOverlay.remove((zeg) it.next());
            }
        }
    }

    public static class d extends z65 {
        public final BaseSlider<?, ?, ?> q;
        public final Rect r;

        public d(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.r = new Rect();
            this.q = baseSlider;
        }

        @kya
        private String startOrEndDescription(int i) {
            if (i == this.q.getValues().size() - 1) {
                return this.q.getContext().getString(R.string.material_slider_range_end);
            }
            return i == 0 ? this.q.getContext().getString(R.string.material_slider_range_start) : "";
        }

        @Override // defpackage.z65
        public int a(float f, float f2) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                this.q.j(i, this.r);
                if (this.r.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // defpackage.z65
        public void b(List<Integer> list) {
            for (int i = 0; i < this.q.getValues().size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // defpackage.z65
        public boolean d(int i, int i2, Bundle bundle) {
            if (!this.q.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 == 16908349 && bundle != null && bundle.containsKey(i7.e0)) {
                    if (this.q.snapThumbToValue(i, bundle.getFloat(i7.e0))) {
                        this.q.updateHaloHotspot();
                        this.q.postInvalidate();
                        invalidateVirtualView(i);
                        return true;
                    }
                }
                return false;
            }
            float fCalculateStepIncrement = this.q.calculateStepIncrement(20);
            if (i2 == 8192) {
                fCalculateStepIncrement = -fCalculateStepIncrement;
            }
            if (this.q.h()) {
                fCalculateStepIncrement = -fCalculateStepIncrement;
            }
            if (!this.q.snapThumbToValue(i, hq9.clamp(this.q.getValues().get(i).floatValue() + fCalculateStepIncrement, this.q.getValueFrom(), this.q.getValueTo()))) {
                return false;
            }
            this.q.updateHaloHotspot();
            this.q.postInvalidate();
            invalidateVirtualView(i);
            return true;
        }

        @Override // defpackage.z65
        public void h(int i, i7 i7Var) {
            i7Var.addAction(i7.a.M);
            List<Float> values = this.q.getValues();
            float fFloatValue = values.get(i).floatValue();
            float valueFrom = this.q.getValueFrom();
            float valueTo = this.q.getValueTo();
            if (this.q.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    i7Var.addAction(8192);
                }
                if (fFloatValue < valueTo) {
                    i7Var.addAction(4096);
                }
            }
            i7Var.setRangeInfo(i7.h.obtain(1, valueFrom, valueTo, fFloatValue));
            i7Var.setClassName(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (this.q.getContentDescription() != null) {
                sb.append(this.q.getContentDescription());
                sb.append(",");
            }
            String value = this.q.formatValue(fFloatValue);
            String string = this.q.getContext().getString(R.string.material_slider_value);
            if (values.size() > 1) {
                string = startOrEndDescription(i);
            }
            sb.append(String.format(Locale.US, "%s, %s", string, value));
            i7Var.setContentDescription(sb.toString());
            this.q.j(i, this.r);
            i7Var.setBoundsInParent(this.r);
        }
    }

    public BaseSlider(@kya Context context) {
        this(context, null);
    }

    private void adjustCustomThumbDrawableBounds(Drawable drawable) {
        int i = this.u1 * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i, i);
        } else {
            float fMax = i / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    private void attachLabelToContentView(zeg zegVar) {
        zegVar.setRelativeToView(jjh.getContentView(this));
    }

    @l1b
    private Float calculateIncrementForKey(int i) {
        float fCalculateStepIncrement = this.N1 ? calculateStepIncrement(20) : calculateStepIncrement();
        if (i == 21) {
            if (!h()) {
                fCalculateStepIncrement = -fCalculateStepIncrement;
            }
            return Float.valueOf(fCalculateStepIncrement);
        }
        if (i == 22) {
            if (h()) {
                fCalculateStepIncrement = -fCalculateStepIncrement;
            }
            return Float.valueOf(fCalculateStepIncrement);
        }
        if (i == 69) {
            return Float.valueOf(-fCalculateStepIncrement);
        }
        if (i == 70 || i == 81) {
            return Float.valueOf(fCalculateStepIncrement);
        }
        return null;
    }

    private float calculateStepIncrement() {
        float f = this.G1;
        if (f == 0.0f) {
            return 1.0f;
        }
        return f;
    }

    private int calculateTrackCenter() {
        return (this.q1 / 2) + ((this.r1 == 1 || shouldAlwaysShowLabel()) ? this.L.get(0).getIntrinsicHeight() : 0);
    }

    private ValueAnimator createLabelAnimator(boolean z) {
        int iResolveThemeDuration;
        TimeInterpolator timeInterpolatorResolveThemeInterpolator;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getAnimatorCurrentValueOrDefault(z ? this.h1 : this.g1, z ? 0.0f : 1.0f), z ? 1.0f : 0.0f);
        if (z) {
            iResolveThemeDuration = wja.resolveThemeDuration(getContext(), r2, 83);
            timeInterpolatorResolveThemeInterpolator = wja.resolveThemeInterpolator(getContext(), t2, qy.e);
        } else {
            iResolveThemeDuration = wja.resolveThemeDuration(getContext(), s2, 117);
            timeInterpolatorResolveThemeInterpolator = wja.resolveThemeInterpolator(getContext(), u2, qy.c);
        }
        valueAnimatorOfFloat.setDuration(iResolveThemeDuration);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorResolveThemeInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new a());
        return valueAnimatorOfFloat;
    }

    private void createLabelPool() {
        if (this.L.size() > this.D1.size()) {
            List<zeg> listSubList = this.L.subList(this.D1.size(), this.L.size());
            for (zeg zegVar : listSubList) {
                if (vfh.isAttachedToWindow(this)) {
                    detachLabelFromContentView(zegVar);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.L.size() >= this.D1.size()) {
                break;
            }
            zeg zegVarCreateFromAttributes = zeg.createFromAttributes(getContext(), null, 0, this.H);
            this.L.add(zegVarCreateFromAttributes);
            if (vfh.isAttachedToWindow(this)) {
                attachLabelToContentView(zegVarCreateFromAttributes);
            }
        }
        int i = this.L.size() != 1 ? 1 : 0;
        Iterator<zeg> it = this.L.iterator();
        while (it.hasNext()) {
            it.next().setStrokeWidth(i);
        }
    }

    private void detachLabelFromContentView(zeg zegVar) {
        dih contentViewOverlay = jjh.getContentViewOverlay(this);
        if (contentViewOverlay != null) {
            contentViewOverlay.remove(zegVar);
            zegVar.detachView(jjh.getContentView(this));
        }
    }

    private float dimenToValue(float f) {
        if (f == 0.0f) {
            return 0.0f;
        }
        float f3 = (f - this.t1) / this.L1;
        float f4 = this.B1;
        return (f3 * (f4 - this.C1)) + f4;
    }

    private void dispatchOnChangedFromUser(int i) {
        Iterator<L> it = this.M.iterator();
        while (it.hasNext()) {
            it.next().onValueChange(this, this.D1.get(i).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.C;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        scheduleAccessibilityEventSender(i);
    }

    private void dispatchOnChangedProgrammatically() {
        for (L l : this.M) {
            Iterator<Float> it = this.D1.iterator();
            while (it.hasNext()) {
                l.onValueChange(this, it.next().floatValue(), false);
            }
        }
    }

    private void drawActiveTrack(@kya Canvas canvas, int i, int i3) {
        float[] activeRange = getActiveRange();
        int i4 = this.t1;
        float f = i;
        float f3 = i3;
        canvas.drawLine(i4 + (activeRange[0] * f), f3, i4 + (activeRange[1] * f), f3, this.b);
    }

    private void drawInactiveTrack(@kya Canvas canvas, int i, int i3) {
        float[] activeRange = getActiveRange();
        int i4 = this.t1;
        float f = i;
        float f3 = i4 + (activeRange[1] * f);
        if (f3 < i4 + i) {
            float f4 = i3;
            canvas.drawLine(f3, f4, i4 + i, f4, this.a);
        }
        int i5 = this.t1;
        float f5 = i5 + (activeRange[0] * f);
        if (f5 > i5) {
            float f6 = i3;
            canvas.drawLine(i5, f6, f5, f6, this.a);
        }
    }

    private void drawThumbDrawable(@kya Canvas canvas, int i, int i3, float f, @kya Drawable drawable) {
        canvas.save();
        canvas.translate((this.t1 + ((int) (normalizeValue(f) * i))) - (drawable.getBounds().width() / 2.0f), i3 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private void drawThumbs(@kya Canvas canvas, int i, int i3) {
        for (int i4 = 0; i4 < this.D1.size(); i4++) {
            float fFloatValue = this.D1.get(i4).floatValue();
            Drawable drawable = this.V1;
            if (drawable != null) {
                drawThumbDrawable(canvas, i, i3, fFloatValue, drawable);
            } else if (i4 < this.W1.size()) {
                drawThumbDrawable(canvas, i, i3, fFloatValue, this.W1.get(i4));
            } else {
                if (!isEnabled()) {
                    canvas.drawCircle(this.t1 + (normalizeValue(fFloatValue) * i), i3, this.u1, this.c);
                }
                drawThumbDrawable(canvas, i, i3, fFloatValue, this.U1);
            }
        }
    }

    private void ensureLabelsAdded() {
        if (this.r1 == 2) {
            return;
        }
        if (!this.Q) {
            this.Q = true;
            ValueAnimator valueAnimatorCreateLabelAnimator = createLabelAnimator(true);
            this.g1 = valueAnimatorCreateLabelAnimator;
            this.h1 = null;
            valueAnimatorCreateLabelAnimator.start();
        }
        Iterator<zeg> it = this.L.iterator();
        for (int i = 0; i < this.D1.size() && it.hasNext(); i++) {
            if (i != this.F1) {
                setValueForLabel(it.next(), this.D1.get(i).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.L.size()), Integer.valueOf(this.D1.size())));
        }
        setValueForLabel(it.next(), this.D1.get(this.F1).floatValue());
    }

    private void ensureLabelsRemoved() {
        if (this.Q) {
            this.Q = false;
            ValueAnimator valueAnimatorCreateLabelAnimator = createLabelAnimator(false);
            this.h1 = valueAnimatorCreateLabelAnimator;
            this.g1 = null;
            valueAnimatorCreateLabelAnimator.addListener(new b());
            this.h1.start();
        }
    }

    private void focusThumbOnFocusGained(int i) {
        if (i == 1) {
            moveFocus(Integer.MAX_VALUE);
            return;
        }
        if (i == 2) {
            moveFocus(Integer.MIN_VALUE);
        } else if (i == 17) {
            moveFocusInAbsoluteDirection(Integer.MAX_VALUE);
        } else {
            if (i != 66) {
                return;
            }
            moveFocusInAbsoluteDirection(Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatValue(float f) {
        if (hasLabelFormatter()) {
            return this.z1.getFormattedValue(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    private float[] getActiveRange() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.D1.size() == 1) {
            fFloatValue2 = this.B1;
        }
        float fNormalizeValue = normalizeValue(fFloatValue2);
        float fNormalizeValue2 = normalizeValue(fFloatValue);
        return h() ? new float[]{fNormalizeValue2, fNormalizeValue} : new float[]{fNormalizeValue, fNormalizeValue2};
    }

    private static float getAnimatorCurrentValueOrDefault(ValueAnimator valueAnimator, float f) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    private float getClampedValue(int i, float f) {
        float minSeparation = getMinSeparation();
        if (this.Y1 == 0) {
            minSeparation = dimenToValue(minSeparation);
        }
        if (h()) {
            minSeparation = -minSeparation;
        }
        int i3 = i + 1;
        int i4 = i - 1;
        return hq9.clamp(f, i4 < 0 ? this.B1 : this.D1.get(i4).floatValue() + minSeparation, i3 >= this.D1.size() ? this.C1 : this.D1.get(i3).floatValue() - minSeparation);
    }

    @m92
    private int getColorForState(@kya ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private float getValueOfTouchPosition() {
        double dSnapPosition = snapPosition(this.X1);
        if (h()) {
            dSnapPosition = 1.0d - dSnapPosition;
        }
        float f = this.C1;
        float f3 = this.B1;
        return (float) ((dSnapPosition * ((double) (f - f3))) + ((double) f3));
    }

    private float getValueOfTouchPositionAbsolute() {
        float f = this.X1;
        if (h()) {
            f = 1.0f - f;
        }
        float f3 = this.C1;
        float f4 = this.B1;
        return (f * (f3 - f4)) + f4;
    }

    private Drawable initializeCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        adjustCustomThumbDrawableBounds(drawableNewDrawable);
        return drawableNewDrawable;
    }

    private void invalidateTrack() {
        this.a.setStrokeWidth(this.s1);
        this.b.setStrokeWidth(this.s1);
    }

    private boolean isInVerticalScrollingContainer() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private static boolean isMouseEvent(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    private boolean isMultipleOfStepSize(float f) {
        double dDoubleValue = new BigDecimal(Float.toString(f)).divide(new BigDecimal(Float.toString(this.G1)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    private boolean isPotentialVerticalScroll(MotionEvent motionEvent) {
        return !isMouseEvent(motionEvent) && isInVerticalScrollingContainer();
    }

    private void loadResources(@kya Resources resources) {
        this.p1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.j1 = dimensionPixelOffset;
        this.t1 = dimensionPixelOffset;
        this.k1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.l1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.m1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.n1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.w1 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
    }

    private void maybeCalculateTicksCoordinates() {
        if (this.G1 <= 0.0f) {
            return;
        }
        validateConfigurationIfDirty();
        int iMin = Math.min((int) (((this.C1 - this.B1) / this.G1) + 1.0f), (this.L1 / (this.s1 * 2)) + 1);
        float[] fArr = this.H1;
        if (fArr == null || fArr.length != iMin * 2) {
            this.H1 = new float[iMin * 2];
        }
        float f = this.L1 / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.H1;
            fArr2[i] = this.t1 + ((i / 2.0f) * f);
            fArr2[i + 1] = calculateTrackCenter();
        }
    }

    private void maybeDrawCompatHalo(@kya Canvas canvas, int i, int i3) {
        if (shouldDrawCompatHalo()) {
            int iNormalizeValue = (int) (this.t1 + (normalizeValue(this.D1.get(this.F1).floatValue()) * i));
            if (Build.VERSION.SDK_INT < 28) {
                int i4 = this.v1;
                canvas.clipRect(iNormalizeValue - i4, i3 - i4, iNormalizeValue + i4, i4 + i3, Region.Op.UNION);
            }
            canvas.drawCircle(iNormalizeValue, i3, this.v1, this.d);
        }
    }

    private void maybeDrawTicks(@kya Canvas canvas) {
        if (!this.I1 || this.G1 <= 0.0f) {
            return;
        }
        float[] activeRange = getActiveRange();
        int iPivotIndex = pivotIndex(this.H1, activeRange[0]);
        int iPivotIndex2 = pivotIndex(this.H1, activeRange[1]);
        int i = iPivotIndex * 2;
        canvas.drawPoints(this.H1, 0, i, this.e);
        int i3 = iPivotIndex2 * 2;
        canvas.drawPoints(this.H1, i, i3 - i, this.f);
        float[] fArr = this.H1;
        canvas.drawPoints(fArr, i3, fArr.length - i3, this.e);
    }

    private boolean maybeIncreaseTrackSidePadding() {
        int iMax = this.j1 + Math.max(Math.max(Math.max(this.u1 - this.k1, 0), Math.max((this.s1 - this.l1) / 2, 0)), Math.max(Math.max(this.J1 - this.m1, 0), Math.max(this.K1 - this.n1, 0)));
        if (this.t1 == iMax) {
            return false;
        }
        this.t1 = iMax;
        if (!vfh.isLaidOut(this)) {
            return true;
        }
        updateTrackWidth(getWidth());
        return true;
    }

    private boolean maybeIncreaseWidgetHeight() {
        int iMax = Math.max(this.p1, Math.max(this.s1 + getPaddingTop() + getPaddingBottom(), (this.u1 * 2) + getPaddingTop() + getPaddingBottom()));
        if (iMax == this.q1) {
            return false;
        }
        this.q1 = iMax;
        return true;
    }

    private boolean moveFocus(int i) {
        int i3 = this.F1;
        int iClamp = (int) hq9.clamp(((long) i3) + ((long) i), 0L, this.D1.size() - 1);
        this.F1 = iClamp;
        if (iClamp == i3) {
            return false;
        }
        if (this.E1 != -1) {
            this.E1 = iClamp;
        }
        updateHaloHotspot();
        postInvalidate();
        return true;
    }

    private boolean moveFocusInAbsoluteDirection(int i) {
        if (h()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        return moveFocus(i);
    }

    private float normalizeValue(float f) {
        float f3 = this.B1;
        float f4 = (f - f3) / (this.C1 - f3);
        return h() ? 1.0f - f4 : f4;
    }

    @l1b
    private Boolean onKeyDownNoActiveThumb(int i, @kya KeyEvent keyEvent) {
        if (i == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(moveFocus(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(moveFocus(-1)) : Boolean.FALSE;
        }
        if (i != 66) {
            if (i != 81) {
                if (i == 69) {
                    moveFocus(-1);
                    return Boolean.TRUE;
                }
                if (i != 70) {
                    switch (i) {
                        case 21:
                            moveFocusInAbsoluteDirection(-1);
                            return Boolean.TRUE;
                        case 22:
                            moveFocusInAbsoluteDirection(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            moveFocus(1);
            return Boolean.TRUE;
        }
        this.E1 = this.F1;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void onStartTrackingTouch() {
        Iterator<T> it = this.N.iterator();
        while (it.hasNext()) {
            it.next().onStartTrackingTouch(this);
        }
    }

    private void onStopTrackingTouch() {
        Iterator<T> it = this.N.iterator();
        while (it.hasNext()) {
            it.next().onStopTrackingTouch(this);
        }
    }

    private static int pivotIndex(float[] fArr, float f) {
        return Math.round(f * ((fArr.length / 2) - 1));
    }

    private void processAttributes(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.Slider, i, m2, new int[0]);
        this.H = typedArrayObtainStyledAttributes.getResourceId(R.styleable.Slider_labelStyle, R.style.Widget_MaterialComponents_Tooltip);
        this.B1 = typedArrayObtainStyledAttributes.getFloat(R.styleable.Slider_android_valueFrom, 0.0f);
        this.C1 = typedArrayObtainStyledAttributes.getFloat(R.styleable.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.B1));
        this.G1 = typedArrayObtainStyledAttributes.getFloat(R.styleable.Slider_android_stepSize, 0.0f);
        this.o1 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(R.styleable.Slider_minTouchTargetSize, (float) Math.ceil(jjh.dpToPx(getContext(), 48))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.Slider_trackColor);
        int i3 = zHasValue ? R.styleable.Slider_trackColor : R.styleable.Slider_trackColorInactive;
        int i4 = zHasValue ? R.styleable.Slider_trackColor : R.styleable.Slider_trackColorActive;
        ColorStateList colorStateList = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, i3);
        if (colorStateList == null) {
            colorStateList = r20.getColorStateList(context, R.color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateList);
        ColorStateList colorStateList2 = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, i4);
        if (colorStateList2 == null) {
            colorStateList2 = r20.getColorStateList(context, R.color.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateList2);
        this.U1.setFillColor(qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.Slider_thumbColor));
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.Slider_thumbStrokeColor)) {
            setThumbStrokeColor(qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.Slider_thumbStrokeColor));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R.styleable.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateList3 = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.Slider_haloColor);
        if (colorStateList3 == null) {
            colorStateList3 = r20.getColorStateList(context, R.color.material_slider_halo_color);
        }
        setHaloTintList(colorStateList3);
        this.I1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.Slider_tickVisible, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.Slider_tickColor);
        int i5 = zHasValue2 ? R.styleable.Slider_tickColor : R.styleable.Slider_tickColorInactive;
        int i6 = zHasValue2 ? R.styleable.Slider_tickColor : R.styleable.Slider_tickColorActive;
        ColorStateList colorStateList4 = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, i5);
        if (colorStateList4 == null) {
            colorStateList4 = r20.getColorStateList(context, R.color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateList4);
        ColorStateList colorStateList5 = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, i6);
        if (colorStateList5 == null) {
            colorStateList5 = r20.getColorStateList(context, R.color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateList5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_thumbRadius, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_haloRadius, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(R.styleable.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_trackHeight, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_tickRadiusActive, 0));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Slider_tickRadiusInactive, 0));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(R.styleable.Slider_labelBehavior, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(R.styleable.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void scheduleAccessibilityEventSender(int i) {
        BaseSlider<S, L, T>.c cVar = this.F;
        if (cVar == null) {
            this.F = new c(this, null);
        } else {
            removeCallbacks(cVar);
        }
        this.F.a(i);
        postDelayed(this.F, 200L);
    }

    private void setValueForLabel(zeg zegVar, float f) {
        zegVar.setText(formatValue(f));
        int iNormalizeValue = (this.t1 + ((int) (normalizeValue(f) * this.L1))) - (zegVar.getIntrinsicWidth() / 2);
        int iCalculateTrackCenter = calculateTrackCenter() - (this.w1 + this.u1);
        zegVar.setBounds(iNormalizeValue, iCalculateTrackCenter - zegVar.getIntrinsicHeight(), zegVar.getIntrinsicWidth() + iNormalizeValue, iCalculateTrackCenter);
        Rect rect = new Rect(zegVar.getBounds());
        c04.offsetDescendantRect(jjh.getContentView(this), this, rect);
        zegVar.setBounds(rect);
        jjh.getContentViewOverlay(this).add(zegVar);
    }

    private void setValuesInternal(@kya ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.D1.size() == arrayList.size() && this.D1.equals(arrayList)) {
            return;
        }
        this.D1 = arrayList;
        this.O1 = true;
        this.F1 = 0;
        updateHaloHotspot();
        createLabelPool();
        dispatchOnChangedProgrammatically();
        postInvalidate();
    }

    private boolean shouldAlwaysShowLabel() {
        return this.r1 == 3;
    }

    private boolean shouldDrawCompatHalo() {
        return this.M1 || !(getBackground() instanceof RippleDrawable);
    }

    private boolean snapActiveThumbToValue(float f) {
        return snapThumbToValue(this.E1, f);
    }

    private double snapPosition(float f) {
        float f3 = this.G1;
        if (f3 <= 0.0f) {
            return f;
        }
        int i = (int) ((this.C1 - this.B1) / f3);
        return ((double) Math.round(f * i)) / ((double) i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean snapThumbToValue(int i, float f) {
        this.F1 = i;
        if (Math.abs(f - this.D1.get(i).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.D1.set(i, Float.valueOf(getClampedValue(i, f)));
        dispatchOnChangedFromUser(i);
        return true;
    }

    private boolean snapTouchPosition() {
        return snapActiveThumbToValue(getValueOfTouchPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHaloHotspot() {
        if (shouldDrawCompatHalo() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iNormalizeValue = (int) ((normalizeValue(this.D1.get(this.F1).floatValue()) * this.L1) + this.t1);
            int iCalculateTrackCenter = calculateTrackCenter();
            int i = this.v1;
            mi4.setHotspotBounds(background, iNormalizeValue - i, iCalculateTrackCenter - i, iNormalizeValue + i, iCalculateTrackCenter + i);
        }
    }

    private void updateTrackWidth(int i) {
        this.L1 = Math.max(i - (this.t1 * 2), 0);
        maybeCalculateTicksCoordinates();
    }

    private void updateWidgetLayout() {
        boolean zMaybeIncreaseWidgetHeight = maybeIncreaseWidgetHeight();
        boolean zMaybeIncreaseTrackSidePadding = maybeIncreaseTrackSidePadding();
        if (zMaybeIncreaseWidgetHeight) {
            requestLayout();
        } else if (zMaybeIncreaseTrackSidePadding) {
            postInvalidate();
        }
    }

    private void validateConfigurationIfDirty() {
        if (this.O1) {
            validateValueFrom();
            validateValueTo();
            validateStepSize();
            validateValues();
            validateMinSeparation();
            warnAboutFloatingPointError();
            this.O1 = false;
        }
    }

    private void validateMinSeparation() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format(f2, Float.valueOf(minSeparation)));
        }
        float f = this.G1;
        if (f <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.Y1 != 1) {
            throw new IllegalStateException(String.format(g2, Float.valueOf(minSeparation), Float.valueOf(this.G1)));
        }
        if (minSeparation < f || !isMultipleOfStepSize(minSeparation)) {
            throw new IllegalStateException(String.format(h2, Float.valueOf(minSeparation), Float.valueOf(this.G1), Float.valueOf(this.G1)));
        }
    }

    private void validateStepSize() {
        if (this.G1 > 0.0f && !valueLandsOnTick(this.C1)) {
            throw new IllegalStateException(String.format(e2, Float.valueOf(this.G1), Float.valueOf(this.B1), Float.valueOf(this.C1)));
        }
    }

    private void validateValueFrom() {
        if (this.B1 >= this.C1) {
            throw new IllegalStateException(String.format(c2, Float.valueOf(this.B1), Float.valueOf(this.C1)));
        }
    }

    private void validateValueTo() {
        if (this.C1 <= this.B1) {
            throw new IllegalStateException(String.format(d2, Float.valueOf(this.C1), Float.valueOf(this.B1)));
        }
    }

    private void validateValues() {
        for (Float f : this.D1) {
            if (f.floatValue() < this.B1 || f.floatValue() > this.C1) {
                throw new IllegalStateException(String.format(a2, f, Float.valueOf(this.B1), Float.valueOf(this.C1)));
            }
            if (this.G1 > 0.0f && !valueLandsOnTick(f.floatValue())) {
                throw new IllegalStateException(String.format(b2, f, Float.valueOf(this.B1), Float.valueOf(this.G1), Float.valueOf(this.G1)));
            }
        }
    }

    private boolean valueLandsOnTick(float f) {
        return isMultipleOfStepSize(f - this.B1);
    }

    private float valueToX(float f) {
        return (normalizeValue(f) * this.L1) + this.t1;
    }

    private void warnAboutFloatingPointError() {
        float f = this.G1;
        if (f == 0.0f) {
            return;
        }
        if (((int) f) != f) {
            Log.w(Z1, String.format(i2, "stepSize", Float.valueOf(f)));
        }
        float f3 = this.B1;
        if (((int) f3) != f3) {
            Log.w(Z1, String.format(i2, "valueFrom", Float.valueOf(f3)));
        }
        float f4 = this.C1;
        if (((int) f4) != f4) {
            Log.w(Z1, String.format(i2, "valueTo", Float.valueOf(f4)));
        }
    }

    public void addOnChangeListener(@kya L l) {
        this.M.add(l);
    }

    public void addOnSliderTouchListener(@kya T t) {
        this.N.add(t);
    }

    public void clearOnChangeListeners() {
        this.M.clear();
    }

    public void clearOnSliderTouchListeners() {
        this.N.clear();
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@kya MotionEvent motionEvent) {
        return this.m.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@kya KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.setColor(getColorForState(this.T1));
        this.b.setColor(getColorForState(this.S1));
        this.e.setColor(getColorForState(this.R1));
        this.f.setColor(getColorForState(this.Q1));
        for (zeg zegVar : this.L) {
            if (zegVar.isStateful()) {
                zegVar.setState(getDrawableState());
            }
        }
        if (this.U1.isStateful()) {
            this.U1.setState(getDrawableState());
        }
        this.d.setColor(getColorForState(this.P1));
        this.d.setAlpha(63);
    }

    @mkh
    public void g(boolean z) {
        this.M1 = z;
    }

    @Override // android.view.View
    @kya
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @mkh
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.m.getAccessibilityFocusedVirtualViewId();
    }

    public int getActiveThumbIndex() {
        return this.E1;
    }

    public int getFocusedThumbIndex() {
        return this.F1;
    }

    @a64
    public int getHaloRadius() {
        return this.v1;
    }

    @kya
    public ColorStateList getHaloTintList() {
        return this.P1;
    }

    public int getLabelBehavior() {
        return this.r1;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.G1;
    }

    public float getThumbElevation() {
        return this.U1.getElevation();
    }

    @a64
    public int getThumbRadius() {
        return this.u1;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.U1.getStrokeColor();
    }

    public float getThumbStrokeWidth() {
        return this.U1.getStrokeWidth();
    }

    @kya
    public ColorStateList getThumbTintList() {
        return this.U1.getFillColor();
    }

    @a64
    public int getTickActiveRadius() {
        return this.J1;
    }

    @kya
    public ColorStateList getTickActiveTintList() {
        return this.Q1;
    }

    @a64
    public int getTickInactiveRadius() {
        return this.K1;
    }

    @kya
    public ColorStateList getTickInactiveTintList() {
        return this.R1;
    }

    @kya
    public ColorStateList getTickTintList() {
        if (this.R1.equals(this.Q1)) {
            return this.Q1;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @kya
    public ColorStateList getTrackActiveTintList() {
        return this.S1;
    }

    @a64
    public int getTrackHeight() {
        return this.s1;
    }

    @kya
    public ColorStateList getTrackInactiveTintList() {
        return this.T1;
    }

    @a64
    public int getTrackSidePadding() {
        return this.t1;
    }

    @kya
    public ColorStateList getTrackTintList() {
        if (this.T1.equals(this.S1)) {
            return this.S1;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @a64
    public int getTrackWidth() {
        return this.L1;
    }

    public float getValueFrom() {
        return this.B1;
    }

    public float getValueTo() {
        return this.C1;
    }

    @kya
    public List<Float> getValues() {
        return new ArrayList(this.D1);
    }

    public final boolean h() {
        return vfh.getLayoutDirection(this) == 1;
    }

    public boolean hasLabelFormatter() {
        return this.z1 != null;
    }

    public boolean i() {
        if (this.E1 != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float fValueToX = valueToX(valueOfTouchPositionAbsolute);
        this.E1 = 0;
        float fAbs = Math.abs(this.D1.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i = 1; i < this.D1.size(); i++) {
            float fAbs2 = Math.abs(this.D1.get(i).floatValue() - valueOfTouchPositionAbsolute);
            float fValueToX2 = valueToX(this.D1.get(i).floatValue());
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z = !h() ? fValueToX2 - fValueToX >= 0.0f : fValueToX2 - fValueToX <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.E1 = i;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fValueToX2 - fValueToX) < this.i1) {
                        this.E1 = -1;
                        return false;
                    }
                    if (z) {
                        this.E1 = i;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.E1 != -1;
    }

    public boolean isTickVisible() {
        return this.I1;
    }

    public void j(int i, Rect rect) {
        int iNormalizeValue = this.t1 + ((int) (normalizeValue(getValues().get(i).floatValue()) * this.L1));
        int iCalculateTrackCenter = calculateTrackCenter();
        int i3 = this.u1;
        int i4 = this.o1;
        if (i3 <= i4) {
            i3 = i4;
        }
        int i5 = i3 / 2;
        rect.set(iNormalizeValue - i5, iCalculateTrackCenter - i5, iNormalizeValue + i5, iCalculateTrackCenter + i5);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator<zeg> it = this.L.iterator();
        while (it.hasNext()) {
            attachLabelToContentView(it.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.c cVar = this.F;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
        this.Q = false;
        Iterator<zeg> it = this.L.iterator();
        while (it.hasNext()) {
            detachLabelFromContentView(it.next());
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(@kya Canvas canvas) {
        if (this.O1) {
            validateConfigurationIfDirty();
            maybeCalculateTicksCoordinates();
        }
        super.onDraw(canvas);
        int iCalculateTrackCenter = calculateTrackCenter();
        drawInactiveTrack(canvas, this.L1, iCalculateTrackCenter);
        if (((Float) Collections.max(getValues())).floatValue() > this.B1) {
            drawActiveTrack(canvas, this.L1, iCalculateTrackCenter);
        }
        maybeDrawTicks(canvas);
        if ((this.A1 || isFocused()) && isEnabled()) {
            maybeDrawCompatHalo(canvas, this.L1, iCalculateTrackCenter);
        }
        if ((this.E1 != -1 || shouldAlwaysShowLabel()) && isEnabled()) {
            ensureLabelsAdded();
        } else {
            ensureLabelsRemoved();
        }
        drawThumbs(canvas, this.L1, iCalculateTrackCenter);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, @l1b Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            focusThumbOnFocusGained(i);
            this.m.requestKeyboardFocusForVirtualView(this.F1);
        } else {
            this.E1 = -1;
            this.m.clearKeyboardFocusForVirtualView(this.F1);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, @kya KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.D1.size() == 1) {
            this.E1 = 0;
        }
        if (this.E1 == -1) {
            Boolean boolOnKeyDownNoActiveThumb = onKeyDownNoActiveThumb(i, keyEvent);
            return boolOnKeyDownNoActiveThumb != null ? boolOnKeyDownNoActiveThumb.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        this.N1 |= keyEvent.isLongPress();
        Float fCalculateIncrementForKey = calculateIncrementForKey(i);
        if (fCalculateIncrementForKey != null) {
            if (snapActiveThumbToValue(this.D1.get(this.E1).floatValue() + fCalculateIncrementForKey.floatValue())) {
                updateHaloHotspot();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return moveFocus(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return moveFocus(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.E1 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, @kya KeyEvent keyEvent) {
        this.N1 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i3) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.q1 + ((this.r1 == 1 || shouldAlwaysShowLabel()) ? this.L.get(0).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.B1 = sliderState.a;
        this.C1 = sliderState.b;
        setValuesInternal(sliderState.c);
        this.G1 = sliderState.d;
        if (sliderState.e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.a = this.B1;
        sliderState.b = this.C1;
        sliderState.c = new ArrayList<>(this.D1);
        sliderState.d = this.G1;
        sliderState.e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i3, int i4, int i5) {
        updateTrackWidth(i);
        updateHaloHotspot();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    @Override // android.view.View
    public boolean onTouchEvent(@kya MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (!isEnabled()) {
            return false;
        }
        float x = motionEvent.getX();
        float f = (x - this.t1) / this.L1;
        this.X1 = f;
        float fMax = Math.max(0.0f, f);
        this.X1 = fMax;
        this.X1 = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.x1 = x;
            if (!isPotentialVerticalScroll(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (i()) {
                    requestFocus();
                    this.A1 = true;
                    snapTouchPosition();
                    updateHaloHotspot();
                    invalidate();
                    onStartTrackingTouch();
                }
            }
        } else if (actionMasked == 1) {
            this.A1 = false;
            motionEvent2 = this.y1;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.y1.getX() - motionEvent.getX()) <= this.i1 && Math.abs(this.y1.getY() - motionEvent.getY()) <= this.i1 && i()) {
                onStartTrackingTouch();
            }
            if (this.E1 != -1) {
                snapTouchPosition();
                updateHaloHotspot();
                this.E1 = -1;
                onStopTrackingTouch();
            }
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.A1) {
                if (isPotentialVerticalScroll(motionEvent) && Math.abs(x - this.x1) < this.i1) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                onStartTrackingTouch();
            }
            if (i()) {
                this.A1 = true;
                snapTouchPosition();
                updateHaloHotspot();
                invalidate();
            }
        } else if (actionMasked == 3) {
            this.A1 = false;
            motionEvent2 = this.y1;
            if (motionEvent2 != null) {
                onStartTrackingTouch();
            }
            if (this.E1 != -1) {
                snapTouchPosition();
                updateHaloHotspot();
                this.E1 = -1;
                onStopTrackingTouch();
            }
            invalidate();
        }
        setPressed(this.A1);
        this.y1 = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@kya View view, int i) {
        dih contentViewOverlay;
        super.onVisibilityChanged(view, i);
        if (i == 0 || (contentViewOverlay = jjh.getContentViewOverlay(this)) == null) {
            return;
        }
        Iterator<zeg> it = this.L.iterator();
        while (it.hasNext()) {
            contentViewOverlay.remove(it.next());
        }
    }

    public void removeOnChangeListener(@kya L l) {
        this.M.remove(l);
    }

    public void removeOnSliderTouchListener(@kya T t) {
        this.N.remove(t);
    }

    public void setActiveThumbIndex(int i) {
        this.E1 = i;
    }

    public void setCustomThumbDrawable(@ui4 int i) {
        setCustomThumbDrawable(getResources().getDrawable(i));
    }

    public void setCustomThumbDrawablesForValues(@kya @ui4 int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i) {
        if (i < 0 || i >= this.D1.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.F1 = i;
        this.m.requestKeyboardFocusForVirtualView(i);
        postInvalidate();
    }

    public void setHaloRadius(@nu7(from = 0) @a64 int i) {
        if (i == this.v1) {
            return;
        }
        this.v1 = i;
        Drawable background = getBackground();
        if (shouldDrawCompatHalo() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            fj4.setRippleDrawableRadius((RippleDrawable) background, this.v1);
        }
    }

    public void setHaloRadiusResource(@z54 int i) {
        setHaloRadius(getResources().getDimensionPixelSize(i));
    }

    public void setHaloTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.P1)) {
            return;
        }
        this.P1 = colorStateList;
        Drawable background = getBackground();
        if (!shouldDrawCompatHalo() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.d.setColor(getColorForState(colorStateList));
        this.d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i) {
        if (this.r1 != i) {
            this.r1 = i;
            requestLayout();
        }
    }

    public void setLabelFormatter(@l1b xg8 xg8Var) {
        this.z1 = xg8Var;
    }

    public void setSeparationUnit(int i) {
        this.Y1 = i;
        this.O1 = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format(e2, Float.valueOf(f), Float.valueOf(this.B1), Float.valueOf(this.C1)));
        }
        if (this.G1 != f) {
            this.G1 = f;
            this.O1 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f) {
        this.U1.setElevation(f);
    }

    public void setThumbElevationResource(@z54 int i) {
        setThumbElevation(getResources().getDimension(i));
    }

    public void setThumbRadius(@nu7(from = 0) @a64 int i) {
        if (i == this.u1) {
            return;
        }
        this.u1 = i;
        this.U1.setShapeAppearanceModel(mpe.builder().setAllCorners(0, this.u1).build());
        rp9 rp9Var = this.U1;
        int i3 = this.u1;
        rp9Var.setBounds(0, 0, i3 * 2, i3 * 2);
        Drawable drawable = this.V1;
        if (drawable != null) {
            adjustCustomThumbDrawableBounds(drawable);
        }
        Iterator<Drawable> it = this.W1.iterator();
        while (it.hasNext()) {
            adjustCustomThumbDrawableBounds(it.next());
        }
        updateWidgetLayout();
    }

    public void setThumbRadiusResource(@z54 int i) {
        setThumbRadius(getResources().getDimensionPixelSize(i));
    }

    public void setThumbStrokeColor(@l1b ColorStateList colorStateList) {
        this.U1.setStrokeColor(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@ba2 int i) {
        if (i != 0) {
            setThumbStrokeColor(r20.getColorStateList(getContext(), i));
        }
    }

    public void setThumbStrokeWidth(float f) {
        this.U1.setStrokeWidth(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@z54 int i) {
        if (i != 0) {
            setThumbStrokeWidth(getResources().getDimension(i));
        }
    }

    public void setThumbTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.U1.getFillColor())) {
            return;
        }
        this.U1.setFillColor(colorStateList);
        invalidate();
    }

    public void setTickActiveRadius(@nu7(from = 0) @a64 int i) {
        if (this.J1 != i) {
            this.J1 = i;
            this.f.setStrokeWidth(i * 2);
            updateWidgetLayout();
        }
    }

    public void setTickActiveTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.Q1)) {
            return;
        }
        this.Q1 = colorStateList;
        this.f.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(@nu7(from = 0) @a64 int i) {
        if (this.K1 != i) {
            this.K1 = i;
            this.e.setStrokeWidth(i * 2);
            updateWidgetLayout();
        }
    }

    public void setTickInactiveTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.R1)) {
            return;
        }
        this.R1 = colorStateList;
        this.e.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTickTintList(@kya ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z) {
        if (this.I1 != z) {
            this.I1 = z;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.S1)) {
            return;
        }
        this.S1 = colorStateList;
        this.b.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTrackHeight(@nu7(from = 0) @a64 int i) {
        if (this.s1 != i) {
            this.s1 = i;
            invalidateTrack();
            updateWidgetLayout();
        }
    }

    public void setTrackInactiveTintList(@kya ColorStateList colorStateList) {
        if (colorStateList.equals(this.T1)) {
            return;
        }
        this.T1 = colorStateList;
        this.a.setColor(getColorForState(colorStateList));
        invalidate();
    }

    public void setTrackTintList(@kya ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.B1 = f;
        this.O1 = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.C1 = f;
        this.O1 = true;
        postInvalidate();
    }

    public void setValues(@kya Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    public class c implements Runnable {
        public int a;

        private c() {
            this.a = -1;
        }

        public void a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.m.sendEventForVirtualView(this.a, 4);
        }

        public /* synthetic */ c(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public BaseSlider(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float calculateStepIncrement(int i) {
        float fCalculateStepIncrement = calculateStepIncrement();
        float f = (this.C1 - this.B1) / fCalculateStepIncrement;
        float f3 = i;
        return f <= f3 ? fCalculateStepIncrement : Math.round(f / f3) * fCalculateStepIncrement;
    }

    public void setCustomThumbDrawable(@kya Drawable drawable) {
        this.V1 = initializeCustomThumbDrawable(drawable);
        this.W1.clear();
        postInvalidate();
    }

    public BaseSlider(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(wp9.wrap(context, attributeSet, i, m2), attributeSet, i);
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.Q = false;
        this.A1 = false;
        this.D1 = new ArrayList<>();
        this.E1 = -1;
        this.F1 = -1;
        this.G1 = 0.0f;
        this.I1 = true;
        this.N1 = false;
        rp9 rp9Var = new rp9();
        this.U1 = rp9Var;
        this.W1 = Collections.emptyList();
        this.Y1 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        loadResources(context2.getResources());
        processAttributes(context2, attributeSet, i);
        setFocusable(true);
        setClickable(true);
        rp9Var.setShadowCompatibilityMode(2);
        this.i1 = ViewConfiguration.get(context2).getScaledTouchSlop();
        d dVar = new d(this);
        this.m = dVar;
        vfh.setAccessibilityDelegate(this, dVar);
        this.C = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public void setValues(@kya List<Float> list) {
        setValuesInternal(new ArrayList<>(list));
    }

    public void setCustomThumbDrawablesForValues(@kya Drawable... drawableArr) {
        this.V1 = null;
        this.W1 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.W1.add(initializeCustomThumbDrawable(drawable));
        }
        postInvalidate();
    }
}
