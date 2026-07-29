package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.R;
import defpackage.ej9;
import defpackage.fdg;
import defpackage.fj4;
import defpackage.fpd;
import defpackage.io2;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mi4;
import defpackage.nrf;
import defpackage.qp9;
import defpackage.qqh;
import defpackage.r20;
import defpackage.rx;
import defpackage.smd;
import defpackage.sw;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.wp9;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    public static final int r1 = 0;
    public static final int s1 = 1;
    public static final int t1 = 2;
    public static final int[] v1;
    public static final int[][] w1;

    @nrf({"DiscouragedApi"})
    public static final int x1;
    public boolean C;
    public boolean F;
    public boolean H;

    @l1b
    public CharSequence L;

    @l1b
    public Drawable M;

    @l1b
    public Drawable N;
    public boolean Q;

    @kya
    public final LinkedHashSet<d> e;

    @kya
    public final LinkedHashSet<c> f;

    @l1b
    public ColorStateList g1;

    @l1b
    public ColorStateList h1;

    @kya
    public PorterDuff.Mode i1;
    public int j1;
    public int[] k1;
    public boolean l1;

    @l1b
    public ColorStateList m;

    @l1b
    public CharSequence m1;

    @l1b
    public CompoundButton.OnCheckedChangeListener n1;

    @l1b
    public final rx o1;
    public final sw.a p1;
    public static final int q1 = R.style.Widget_MaterialComponents_CompoundButton_CheckBox;
    public static final int[] u1 = {R.attr.state_indeterminate};

    public static class SavedState extends View.BaseSavedState {

        @kya
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @kya
        private String getCheckedStateString() {
            int i = this.a;
            if (i != 1) {
                return i != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        @kya
        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + getCheckedStateString() + qqh.e;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(Integer.valueOf(this.a));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    public class a extends sw.a {
        public a() {
        }

        @Override // sw.a
        public void onAnimationEnd(Drawable drawable) {
            super.onAnimationEnd(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.g1;
            if (colorStateList != null) {
                mi4.setTintList(drawable, colorStateList);
            }
        }

        @Override // sw.a
        public void onAnimationStart(Drawable drawable) {
            super.onAnimationStart(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.g1;
            if (colorStateList != null) {
                mi4.setTint(drawable, colorStateList.getColorForState(materialCheckBox.k1, MaterialCheckBox.this.g1.getDefaultColor()));
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void onCheckedStateChangedListener(@kya MaterialCheckBox materialCheckBox, int i);
    }

    public interface d {
        void onErrorChanged(@kya MaterialCheckBox materialCheckBox, boolean z);
    }

    static {
        int i = R.attr.state_error;
        v1 = new int[]{i};
        w1 = new int[][]{new int[]{16842910, i}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
        x1 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    @kya
    private String getButtonStateDescription() {
        int i = this.j1;
        if (i == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.m == null) {
            int[][] iArr = w1;
            int[] iArr2 = new int[iArr.length];
            int color = ej9.getColor(this, R.attr.colorControlActivated);
            int color2 = ej9.getColor(this, R.attr.colorError);
            int color3 = ej9.getColor(this, R.attr.colorSurface);
            int color4 = ej9.getColor(this, R.attr.colorOnSurface);
            iArr2[0] = ej9.layer(color3, color2, 1.0f);
            iArr2[1] = ej9.layer(color3, color, 1.0f);
            iArr2[2] = ej9.layer(color3, color4, 0.54f);
            iArr2[3] = ej9.layer(color3, color4, 0.38f);
            iArr2[4] = ej9.layer(color3, color4, 0.38f);
            this.m = new ColorStateList(iArr, iArr2);
        }
        return this.m;
    }

    @l1b
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.g1;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private boolean isButtonDrawableLegacy(fdg fdgVar) {
        return fdgVar.getResourceId(R.styleable.MaterialCheckBox_android_button, 0) == x1 && fdgVar.getResourceId(R.styleable.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.N.jumpToCurrentState();
    }

    private void refreshButtonDrawable() {
        this.M = fj4.createTintableMutatedDrawableIfNeeded(this.M, this.g1, io2.getButtonTintMode(this));
        this.N = fj4.createTintableMutatedDrawableIfNeeded(this.N, this.h1, this.i1);
        setUpDefaultButtonDrawableAnimationIfNeeded();
        updateButtonTints();
        super.setButtonDrawable(fj4.compositeTwoLayeredDrawable(this.M, this.N));
        refreshDrawableState();
    }

    private void setDefaultStateDescription() {
        if (Build.VERSION.SDK_INT < 30 || this.m1 != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    private void setUpDefaultButtonDrawableAnimationIfNeeded() {
        rx rxVar;
        if (this.Q) {
            rx rxVar2 = this.o1;
            if (rxVar2 != null) {
                rxVar2.unregisterAnimationCallback(this.p1);
                this.o1.registerAnimationCallback(this.p1);
            }
            Drawable drawable = this.M;
            if (!(drawable instanceof AnimatedStateListDrawable) || (rxVar = this.o1) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(R.id.checked, R.id.unchecked, rxVar, false);
            ((AnimatedStateListDrawable) this.M).addTransition(R.id.indeterminate, R.id.unchecked, this.o1, false);
        }
    }

    private void updateButtonTints() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.M;
        if (drawable != null && (colorStateList2 = this.g1) != null) {
            mi4.setTintList(drawable, colorStateList2);
        }
        Drawable drawable2 = this.N;
        if (drawable2 == null || (colorStateList = this.h1) == null) {
            return;
        }
        mi4.setTintList(drawable2, colorStateList);
    }

    private void updateIconTintIfNeeded() {
    }

    public void addOnCheckedStateChangedListener(@kya c cVar) {
        this.f.add(cVar);
    }

    public void addOnErrorChangedListener(@kya d dVar) {
        this.e.add(dVar);
    }

    public void clearOnCheckedStateChangedListeners() {
        this.f.clear();
    }

    public void clearOnErrorChangedListeners() {
        this.e.clear();
    }

    @Override // android.widget.CompoundButton
    @l1b
    public Drawable getButtonDrawable() {
        return this.M;
    }

    @l1b
    public Drawable getButtonIconDrawable() {
        return this.N;
    }

    @l1b
    public ColorStateList getButtonIconTintList() {
        return this.h1;
    }

    @kya
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.i1;
    }

    @Override // android.widget.CompoundButton
    @l1b
    public ColorStateList getButtonTintList() {
        return this.g1;
    }

    public int getCheckedState() {
        return this.j1;
    }

    @l1b
    public CharSequence getErrorAccessibilityLabel() {
        return this.L;
    }

    public boolean isCenterIfNoTextEnabled() {
        return this.F;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.j1 == 1;
    }

    public boolean isErrorShown() {
        return this.H;
    }

    public boolean isUseMaterialThemeColors() {
        return this.C;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.C && this.g1 == null && this.h1 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, u1);
        }
        if (isErrorShown()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v1);
        }
        this.k1 = fj4.getCheckedState(iArrOnCreateDrawableState);
        updateIconTintIfNeeded();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.F || !TextUtils.isEmpty(getText()) || (buttonDrawable = io2.getButtonDrawable(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (jjh.isLayoutRtl(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            mi4.setHotspotBounds(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@l1b AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && isErrorShown()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.L));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@l1b Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    @l1b
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = getCheckedState();
        return savedState;
    }

    public void removeOnCheckedStateChangedListener(@kya c cVar) {
        this.f.remove(cVar);
    }

    public void removeOnErrorChangedListener(@kya d dVar) {
        this.e.remove(dVar);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@ui4 int i) {
        setButtonDrawable(r20.getDrawable(getContext(), i));
    }

    public void setButtonIconDrawable(@l1b Drawable drawable) {
        this.N = drawable;
        refreshButtonDrawable();
    }

    public void setButtonIconDrawableResource(@ui4 int i) {
        setButtonIconDrawable(r20.getDrawable(getContext(), i));
    }

    public void setButtonIconTintList(@l1b ColorStateList colorStateList) {
        if (this.h1 == colorStateList) {
            return;
        }
        this.h1 = colorStateList;
        refreshButtonDrawable();
    }

    public void setButtonIconTintMode(@kya PorterDuff.Mode mode) {
        if (this.i1 == mode) {
            return;
        }
        this.i1 = mode;
        refreshButtonDrawable();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@l1b ColorStateList colorStateList) {
        if (this.g1 == colorStateList) {
            return;
        }
        this.g1 = colorStateList;
        refreshButtonDrawable();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@l1b PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        refreshButtonDrawable();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.F = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.j1 != i) {
            this.j1 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            setDefaultStateDescription();
            if (this.l1) {
                return;
            }
            this.l1 = true;
            LinkedHashSet<c> linkedHashSet = this.f;
            if (linkedHashSet != null) {
                Iterator<c> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().onCheckedStateChangedListener(this, this.j1);
                }
            }
            if (this.j1 != 2 && (onCheckedChangeListener = this.n1) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.l1 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        updateIconTintIfNeeded();
    }

    public void setErrorAccessibilityLabel(@l1b CharSequence charSequence) {
        this.L = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@tkf int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        refreshDrawableState();
        Iterator<d> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onErrorChanged(this, this.H);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@l1b CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.n1 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @smd(30)
    public void setStateDescription(@l1b CharSequence charSequence) {
        this.m1 = charSequence;
        if (charSequence == null) {
            setDefaultStateDescription();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.C = z;
        if (z) {
            io2.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            io2.setButtonTintList(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public MaterialCheckBox(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@l1b Drawable drawable) {
        this.M = drawable;
        this.Q = false;
        refreshButtonDrawable();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = q1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.e = new LinkedHashSet<>();
        this.f = new LinkedHashSet<>();
        this.o1 = rx.create(getContext(), R.drawable.mtrl_checkbox_button_checked_unchecked);
        this.p1 = new a();
        Context context2 = getContext();
        this.M = io2.getButtonDrawable(this);
        this.g1 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        fdg fdgVarObtainTintedStyledAttributes = t7g.obtainTintedStyledAttributes(context2, attributeSet, R.styleable.MaterialCheckBox, i, i2, new int[0]);
        this.N = fdgVarObtainTintedStyledAttributes.getDrawable(R.styleable.MaterialCheckBox_buttonIcon);
        if (this.M != null && t7g.isMaterial3Theme(context2) && isButtonDrawableLegacy(fdgVarObtainTintedStyledAttributes)) {
            super.setButtonDrawable((Drawable) null);
            this.M = r20.getDrawable(context2, R.drawable.mtrl_checkbox_button);
            this.Q = true;
            if (this.N == null) {
                this.N = r20.getDrawable(context2, R.drawable.mtrl_checkbox_button_icon);
            }
        }
        this.h1 = qp9.getColorStateList(context2, fdgVarObtainTintedStyledAttributes, R.styleable.MaterialCheckBox_buttonIconTint);
        this.i1 = jjh.parseTintMode(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.C = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.MaterialCheckBox_useMaterialThemeColors, false);
        this.F = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.H = fdgVarObtainTintedStyledAttributes.getBoolean(R.styleable.MaterialCheckBox_errorShown, false);
        this.L = fdgVarObtainTintedStyledAttributes.getText(R.styleable.MaterialCheckBox_errorAccessibilityLabel);
        if (fdgVarObtainTintedStyledAttributes.hasValue(R.styleable.MaterialCheckBox_checkedState)) {
            setCheckedState(fdgVarObtainTintedStyledAttributes.getInt(R.styleable.MaterialCheckBox_checkedState, 0));
        }
        fdgVarObtainTintedStyledAttributes.recycle();
        refreshButtonDrawable();
    }
}
