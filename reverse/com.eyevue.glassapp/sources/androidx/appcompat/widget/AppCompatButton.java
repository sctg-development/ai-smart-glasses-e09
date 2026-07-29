package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.j7g;
import defpackage.jdg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l20;
import defpackage.lq4;
import defpackage.mjh;
import defpackage.nrf;
import defpackage.ph0;
import defpackage.ui4;
import defpackage.v10;
import defpackage.v20;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button implements gdg, ph0, jdg, lq4 {
    public final v10 a;
    public final v20 b;

    @kya
    public l20 c;

    public AppCompatButton(@kya Context context) {
        this(context, null);
    }

    @kya
    private l20 getEmojiTextViewHelper() {
        if (this.c == null) {
            this.c = new l20(this);
        }
        return this.c;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v10 v10Var = this.a;
        if (v10Var != null) {
            v10Var.a();
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.a();
        }
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (mjh.c) {
            return super.getAutoSizeMaxTextSize();
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            return v20Var.c();
        }
        return -1;
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (mjh.c) {
            return super.getAutoSizeMinTextSize();
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            return v20Var.d();
        }
        return -1;
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (mjh.c) {
            return super.getAutoSizeStepGranularity();
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            return v20Var.e();
        }
        return -1;
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (mjh.c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        v20 v20Var = this.b;
        return v20Var != null ? v20Var.f() : new int[0];
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (mjh.c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            return v20Var.g();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @l1b
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return j7g.unwrapCustomSelectionActionModeCallback(super.getCustomSelectionActionModeCallback());
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportBackgroundTintList() {
        v10 v10Var = this.a;
        if (v10Var != null) {
            return v10Var.b();
        }
        return null;
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v10 v10Var = this.a;
        if (v10Var != null) {
            return v10Var.c();
        }
        return null;
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.h();
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.i();
    }

    @Override // defpackage.lq4
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().isEnabled();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.m(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        v20 v20Var = this.b;
        if (v20Var == null || mjh.c || !v20Var.j()) {
            return;
        }
        this.b.b();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (mjh.c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.r(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@kya int[] iArr, int i) throws IllegalArgumentException {
        if (mjh.c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.s(iArr, i);
        }
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (mjh.c) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.t(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@l1b Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v10 v10Var = this.a;
        if (v10Var != null) {
            v10Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@ui4 int i) {
        super.setBackgroundResource(i);
        v10 v10Var = this.a;
        if (v10Var != null) {
            v10Var.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@l1b ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j7g.wrapCustomSelectionActionModeCallback(this, callback));
    }

    @Override // defpackage.lq4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@kya InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.q(z);
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@l1b ColorStateList colorStateList) {
        v10 v10Var = this.a;
        if (v10Var != null) {
            v10Var.h(colorStateList);
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        v10 v10Var = this.a;
        if (v10Var != null) {
            v10Var.i(mode);
        }
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@l1b ColorStateList colorStateList) {
        this.b.u(colorStateList);
        this.b.a();
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@l1b PorterDuff.Mode mode) {
        this.b.v(mode);
        this.b.a();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.o(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (mjh.c) {
            super.setTextSize(i, f);
            return;
        }
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.w(i, f);
        }
    }

    public AppCompatButton(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public AppCompatButton(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        c8g.checkAppCompatTheme(this, getContext());
        v10 v10Var = new v10(this);
        this.a = v10Var;
        v10Var.d(attributeSet, i);
        v20 v20Var = new v20(this);
        this.b = v20Var;
        v20Var.k(attributeSet, i);
        v20Var.a();
        getEmojiTextViewHelper().b(attributeSet, i);
    }
}
