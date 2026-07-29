package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.ej4;
import defpackage.fdg;
import defpackage.it5;
import defpackage.j7g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l20;
import defpackage.la4;
import defpackage.lq4;
import defpackage.mi4;
import defpackage.mjh;
import defpackage.r20;
import defpackage.smd;
import defpackage.v20;
import defpackage.vfh;
import defpackage.xm;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton implements lq4 {
    public static final int K1 = 250;
    public static final int L1 = 0;
    public static final int M1 = 1;
    public static final int N1 = 2;
    public static final String O1 = "android.widget.Switch";
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public static final int R1 = 3;
    public static final Property<SwitchCompat, Float> S1 = new a(Float.class, "thumbPos");
    public static final int[] T1 = {16842912};
    public final TextPaint A1;
    public ColorStateList B1;
    public PorterDuff.Mode C;
    public Layout C1;
    public Layout D1;

    @l1b
    public TransformationMethod E1;
    public boolean F;
    public ObjectAnimator F1;
    public final v20 G1;
    public boolean H;

    @kya
    public l20 H1;

    @l1b
    public c I1;
    public final Rect J1;
    public int L;
    public int M;
    public int N;
    public boolean Q;
    public Drawable a;
    public ColorStateList b;
    public PorterDuff.Mode c;
    public boolean d;
    public boolean e;
    public Drawable f;
    public CharSequence g1;
    public CharSequence h1;
    public CharSequence i1;
    public CharSequence j1;
    public boolean k1;
    public int l1;
    public ColorStateList m;
    public int m1;
    public float n1;
    public float o1;
    public VelocityTracker p1;
    public int q1;
    public float r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public int w1;
    public int x1;
    public int y1;
    public boolean z1;

    public class a extends Property<SwitchCompat, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.r1);
        }

        @Override // android.util.Property
        public void set(SwitchCompat switchCompat, Float f) {
            switchCompat.setThumbPosition(f.floatValue());
        }
    }

    @smd(18)
    public static class b {
        private b() {
        }

        @la4
        public static void a(ObjectAnimator objectAnimator, boolean z) {
            objectAnimator.setAutoCancel(z);
        }
    }

    public static class c extends androidx.emoji2.text.c.g {
        public final Reference<SwitchCompat> a;

        public c(SwitchCompat switchCompat) {
            this.a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.c.g
        public void onFailed(@l1b Throwable th) {
            SwitchCompat switchCompat = this.a.get();
            if (switchCompat != null) {
                switchCompat.a();
            }
        }

        @Override // androidx.emoji2.text.c.g
        public void onInitialized() {
            SwitchCompat switchCompat = this.a.get();
            if (switchCompat != null) {
                switchCompat.a();
            }
        }
    }

    public SwitchCompat(@kya Context context) {
        this(context, null);
    }

    private void animateThumbToCheckedState(boolean z) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, S1, z ? 1.0f : 0.0f);
        this.F1 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        b.a(this.F1, true);
        this.F1.start();
    }

    private void applyThumbTint() {
        Drawable drawable = this.a;
        if (drawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = mi4.wrap(drawable).mutate();
                this.a = drawableMutate;
                if (this.d) {
                    mi4.setTintList(drawableMutate, this.b);
                }
                if (this.e) {
                    mi4.setTintMode(this.a, this.c);
                }
                if (this.a.isStateful()) {
                    this.a.setState(getDrawableState());
                }
            }
        }
    }

    private void applyTrackTint() {
        Drawable drawable = this.f;
        if (drawable != null) {
            if (this.F || this.H) {
                Drawable drawableMutate = mi4.wrap(drawable).mutate();
                this.f = drawableMutate;
                if (this.F) {
                    mi4.setTintList(drawableMutate, this.m);
                }
                if (this.H) {
                    mi4.setTintMode(this.f, this.C);
                }
                if (this.f.isStateful()) {
                    this.f.setState(getDrawableState());
                }
            }
        }
    }

    private void cancelPositionAnimator() {
        ObjectAnimator objectAnimator = this.F1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void cancelSuperTouch(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    private static float constrain(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    @l1b
    private CharSequence doTransformForOnOffText(@l1b CharSequence charSequence) {
        TransformationMethod transformationMethodWrapTransformationMethod = getEmojiTextViewHelper().wrapTransformationMethod(this.E1);
        return transformationMethodWrapTransformationMethod != null ? transformationMethodWrapTransformationMethod.getTransformation(charSequence, this) : charSequence;
    }

    @kya
    private l20 getEmojiTextViewHelper() {
        if (this.H1 == null) {
            this.H1 = new l20(this);
        }
        return this.H1;
    }

    private boolean getTargetCheckedState() {
        return this.r1 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((mjh.isLayoutRtl(this) ? 1.0f - this.r1 : this.r1) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.J1;
        drawable.getPadding(rect);
        Drawable drawable2 = this.a;
        Rect opticalBounds = drawable2 != null ? ej4.getOpticalBounds(drawable2) : ej4.c;
        return ((((this.s1 - this.u1) - rect.left) - rect.right) - opticalBounds.left) - opticalBounds.right;
    }

    private boolean hitThumb(float f, float f2) {
        if (this.a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.a.getPadding(this.J1);
        int i = this.w1;
        int i2 = this.m1;
        int i3 = i - i2;
        int i4 = (this.v1 + thumbOffset) - i2;
        int i5 = this.u1 + i4;
        Rect rect = this.J1;
        return f > ((float) i4) && f < ((float) (((i5 + rect.left) + rect.right) + i2)) && f2 > ((float) i3) && f2 < ((float) (this.y1 + i2));
    }

    private Layout makeLayout(CharSequence charSequence) {
        TextPaint textPaint = this.A1;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void setOffStateDescriptionOnRAndAbove() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.i1;
            if (string == null) {
                string = getResources().getString(R.string.abc_capital_off);
            }
            vfh.setStateDescription(this, string);
        }
    }

    private void setOnStateDescriptionOnRAndAbove() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.g1;
            if (string == null) {
                string = getResources().getString(R.string.abc_capital_on);
            }
            vfh.setStateDescription(this, string);
        }
    }

    private void setSwitchTypefaceByIndex(int i, int i2) {
        Typeface typeface;
        if (i == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i != 2) {
            typeface = i != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        setSwitchTypeface(typeface, i2);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.i1 = charSequence;
        this.j1 = doTransformForOnOffText(charSequence);
        this.D1 = null;
        if (this.k1) {
            setupEmojiCompatLoadCallback();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.g1 = charSequence;
        this.h1 = doTransformForOnOffText(charSequence);
        this.C1 = null;
        if (this.k1) {
            setupEmojiCompatLoadCallback();
        }
    }

    private void setupEmojiCompatLoadCallback() {
        if (this.I1 == null && this.H1.isEnabled() && androidx.emoji2.text.c.isConfigured()) {
            androidx.emoji2.text.c cVar = androidx.emoji2.text.c.get();
            int loadState = cVar.getLoadState();
            if (loadState == 3 || loadState == 0) {
                c cVar2 = new c(this);
                this.I1 = cVar2;
                cVar.registerInitCallback(cVar2);
            }
        }
    }

    private void stopDrag(MotionEvent motionEvent) {
        this.l1 = 0;
        boolean targetCheckedState = true;
        boolean z = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z) {
            this.p1.computeCurrentVelocity(1000);
            float xVelocity = this.p1.getXVelocity();
            if (Math.abs(xVelocity) <= this.q1) {
                targetCheckedState = getTargetCheckedState();
            } else if (!mjh.isLayoutRtl(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        cancelSuperTouch(motionEvent);
    }

    public void a() {
        setTextOnInternal(this.g1);
        setTextOffInternal(this.i1);
        requestLayout();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int i2;
        Rect rect = this.J1;
        int i3 = this.v1;
        int i4 = this.w1;
        int i5 = this.x1;
        int i6 = this.y1;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.a;
        Rect opticalBounds = drawable != null ? ej4.getOpticalBounds(drawable) : ej4.c;
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (opticalBounds != null) {
                int i8 = opticalBounds.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = opticalBounds.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = opticalBounds.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = opticalBounds.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.f.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.f.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.u1 + rect.right;
            this.a.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                mi4.setHotspotBounds(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.a;
        if (drawable != null) {
            mi4.setHotspot(drawable, f, f2);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            mi4.setHotspot(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!mjh.isLayoutRtl(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.s1;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.N : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (mjh.isLayoutRtl(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.s1;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.N : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    @l1b
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return j7g.unwrapCustomSelectionActionModeCallback(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.k1;
    }

    public boolean getSplitTrack() {
        return this.Q;
    }

    public int getSwitchMinWidth() {
        return this.M;
    }

    public int getSwitchPadding() {
        return this.N;
    }

    public CharSequence getTextOff() {
        return this.i1;
    }

    public CharSequence getTextOn() {
        return this.g1;
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    @it5(from = 0.0d, to = 1.0d)
    public final float getThumbPosition() {
        return this.r1;
    }

    public int getThumbTextPadding() {
        return this.L;
    }

    @l1b
    public ColorStateList getThumbTintList() {
        return this.b;
    }

    @l1b
    public PorterDuff.Mode getThumbTintMode() {
        return this.c;
    }

    public Drawable getTrackDrawable() {
        return this.f;
    }

    @l1b
    public ColorStateList getTrackTintList() {
        return this.m;
    }

    @l1b
    public PorterDuff.Mode getTrackTintMode() {
        return this.C;
    }

    @Override // defpackage.lq4
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().isEnabled();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.F1;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.F1.end();
        this.F1 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, T1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.J1;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.w1;
        int i2 = this.y1;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.a;
        if (drawable != null) {
            if (!this.Q || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect opticalBounds = ej4.getOpticalBounds(drawable2);
                drawable2.copyBounds(rect);
                rect.left += opticalBounds.left;
                rect.right -= opticalBounds.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.C1 : this.D1;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.B1;
            if (colorStateList != null) {
                this.A1.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.A1.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i3 + i4) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(O1);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(O1);
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.g1 : this.i1;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int i5;
        int paddingTop;
        int height;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.a != null) {
            Rect rect = this.J1;
            Drawable drawable = this.f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect opticalBounds = ej4.getOpticalBounds(this.a);
            iMax = Math.max(0, opticalBounds.left - rect.left);
            iMax2 = Math.max(0, opticalBounds.right - rect.right);
        } else {
            iMax = 0;
        }
        if (mjh.isLayoutRtl(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.s1 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.s1) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i5 = this.t1;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.t1;
            }
            this.v1 = paddingLeft;
            this.w1 = paddingTop;
            this.y1 = height;
            this.x1 = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i5 = this.t1;
        paddingTop = paddingTop2 - (i5 / 2);
        height = i5 + paddingTop;
        this.v1 = paddingLeft;
        this.w1 = paddingTop;
        this.y1 = height;
        this.x1 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.k1) {
            if (this.C1 == null) {
                this.C1 = makeLayout(this.h1);
            }
            if (this.D1 == null) {
                this.D1 = makeLayout(this.j1);
            }
        }
        Rect rect = this.J1;
        Drawable drawable = this.a;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.u1 = Math.max(this.k1 ? Math.max(this.C1.getWidth(), this.D1.getWidth()) + (this.L * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.a;
        if (drawable3 != null) {
            Rect opticalBounds = ej4.getOpticalBounds(drawable3);
            iMax = Math.max(iMax, opticalBounds.left);
            iMax2 = Math.max(iMax2, opticalBounds.right);
        }
        int iMax3 = this.z1 ? Math.max(this.M, (this.u1 * 2) + iMax + iMax2) : this.M;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.s1 = iMax3;
        this.t1 = iMax4;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.g1 : this.i1;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        this.p1.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (isEnabled() && hitThumb(x, y)) {
                this.l1 = 1;
                this.n1 = x;
                this.o1 = y;
            }
        } else if (actionMasked == 1) {
            if (this.l1 == 2) {
                stopDrag(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.l1 = 0;
            this.p1.clear();
        } else if (actionMasked == 2) {
            int i = this.l1;
            if (i == 1) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                if (Math.abs(x2 - this.n1) > this.m1 || Math.abs(y2 - this.o1) > this.m1) {
                    this.l1 = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.n1 = x2;
                    this.o1 = y2;
                    return true;
                }
            } else if (i == 2) {
                float x3 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f2 = x3 - this.n1;
                if (thumbScrollRange != 0) {
                    f = f2 / thumbScrollRange;
                } else {
                    f = f2 > 0.0f ? 1.0f : -1.0f;
                }
                if (mjh.isLayoutRtl(this)) {
                    f = -f;
                }
                float fConstrain = constrain(this.r1 + f, 0.0f, 1.0f);
                if (fConstrain != this.r1) {
                    this.n1 = x3;
                    setThumbPosition(fConstrain);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.l1 == 2) {
                stopDrag(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.l1 = 0;
            this.p1.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            setOnStateDescriptionOnRAndAbove();
        } else {
            setOffStateDescriptionOnRAndAbove();
        }
        if (getWindowToken() != null && vfh.isLaidOut(this)) {
            animateThumbToCheckedState(zIsChecked);
        } else {
            cancelPositionAnimator();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@l1b ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j7g.wrapCustomSelectionActionModeCallback(this, callback));
    }

    @Override // defpackage.lq4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
        setTextOnInternal(this.g1);
        setTextOffInternal(this.i1);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.z1 = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@kya InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            requestLayout();
            if (z) {
                setupEmojiCompatLoadCallback();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.Q = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.M = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.N = i;
        requestLayout();
    }

    public void setSwitchTextAppearance(Context context, int i) {
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, i, R.styleable.TextAppearance);
        ColorStateList colorStateList = fdgVarObtainStyledAttributes.getColorStateList(R.styleable.TextAppearance_android_textColor);
        if (colorStateList != null) {
            this.B1 = colorStateList;
        } else {
            this.B1 = getTextColors();
        }
        int dimensionPixelSize = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            if (f != this.A1.getTextSize()) {
                this.A1.setTextSize(f);
                requestLayout();
            }
        }
        setSwitchTypefaceByIndex(fdgVarObtainStyledAttributes.getInt(R.styleable.TextAppearance_android_typeface, -1), fdgVarObtainStyledAttributes.getInt(R.styleable.TextAppearance_android_textStyle, -1));
        if (fdgVarObtainStyledAttributes.getBoolean(R.styleable.TextAppearance_textAllCaps, false)) {
            this.E1 = new xm(getContext());
        } else {
            this.E1 = null;
        }
        setTextOnInternal(this.g1);
        setTextOffInternal(this.i1);
        fdgVarObtainStyledAttributes.recycle();
    }

    public void setSwitchTypeface(Typeface typeface, int i) {
        if (i <= 0) {
            this.A1.setFakeBoldText(false);
            this.A1.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i) : Typeface.create(typeface, i);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i2 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i;
            this.A1.setFakeBoldText((i2 & 1) != 0);
            this.A1.setTextSkewX((i2 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        setOffStateDescriptionOnRAndAbove();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            setOnStateDescriptionOnRAndAbove();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.r1 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(r20.getDrawable(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.L = i;
        requestLayout();
    }

    public void setThumbTintList(@l1b ColorStateList colorStateList) {
        this.b = colorStateList;
        this.d = true;
        applyThumbTint();
    }

    public void setThumbTintMode(@l1b PorterDuff.Mode mode) {
        this.c = mode;
        this.e = true;
        applyThumbTint();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(r20.getDrawable(getContext(), i));
    }

    public void setTrackTintList(@l1b ColorStateList colorStateList) {
        this.m = colorStateList;
        this.F = true;
        applyTrackTint();
    }

    public void setTrackTintMode(@l1b PorterDuff.Mode mode) {
        this.C = mode;
        this.H = true;
        applyTrackTint();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a || drawable == this.f;
    }

    public SwitchCompat(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchStyle);
    }

    public SwitchCompat(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.m = null;
        this.C = null;
        this.F = false;
        this.H = false;
        this.p1 = VelocityTracker.obtain();
        this.z1 = true;
        this.J1 = new Rect();
        c8g.checkAppCompatTheme(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.A1 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.SwitchCompat, i, 0);
        vfh.saveAttributeDataForStyleable(this, context, R.styleable.SwitchCompat, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        Drawable drawable = fdgVarObtainStyledAttributes.getDrawable(R.styleable.SwitchCompat_android_thumb);
        this.a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        Drawable drawable2 = fdgVarObtainStyledAttributes.getDrawable(R.styleable.SwitchCompat_track);
        this.f = drawable2;
        if (drawable2 != null) {
            drawable2.setCallback(this);
        }
        setTextOnInternal(fdgVarObtainStyledAttributes.getText(R.styleable.SwitchCompat_android_textOn));
        setTextOffInternal(fdgVarObtainStyledAttributes.getText(R.styleable.SwitchCompat_android_textOff));
        this.k1 = fdgVarObtainStyledAttributes.getBoolean(R.styleable.SwitchCompat_showText, true);
        this.L = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.SwitchCompat_thumbTextPadding, 0);
        this.M = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.SwitchCompat_switchMinWidth, 0);
        this.N = fdgVarObtainStyledAttributes.getDimensionPixelSize(R.styleable.SwitchCompat_switchPadding, 0);
        this.Q = fdgVarObtainStyledAttributes.getBoolean(R.styleable.SwitchCompat_splitTrack, false);
        ColorStateList colorStateList = fdgVarObtainStyledAttributes.getColorStateList(R.styleable.SwitchCompat_thumbTint);
        if (colorStateList != null) {
            this.b = colorStateList;
            this.d = true;
        }
        PorterDuff.Mode tintMode = ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.SwitchCompat_thumbTintMode, -1), null);
        if (this.c != tintMode) {
            this.c = tintMode;
            this.e = true;
        }
        if (this.d || this.e) {
            applyThumbTint();
        }
        ColorStateList colorStateList2 = fdgVarObtainStyledAttributes.getColorStateList(R.styleable.SwitchCompat_trackTint);
        if (colorStateList2 != null) {
            this.m = colorStateList2;
            this.F = true;
        }
        PorterDuff.Mode tintMode2 = ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.SwitchCompat_trackTintMode, -1), null);
        if (this.C != tintMode2) {
            this.C = tintMode2;
            this.H = true;
        }
        if (this.F || this.H) {
            applyTrackTint();
        }
        int resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.SwitchCompat_switchTextAppearance, 0);
        if (resourceId != 0) {
            setSwitchTextAppearance(context, resourceId);
        }
        v20 v20Var = new v20(this);
        this.G1 = v20Var;
        v20Var.k(attributeSet, i);
        fdgVarObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.m1 = viewConfiguration.getScaledTouchSlop();
        this.q1 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.A1.getTypeface() == null || this.A1.getTypeface().equals(typeface)) && (this.A1.getTypeface() != null || typeface == null)) {
            return;
        }
        this.A1.setTypeface(typeface);
        requestLayout();
        invalidate();
    }
}
