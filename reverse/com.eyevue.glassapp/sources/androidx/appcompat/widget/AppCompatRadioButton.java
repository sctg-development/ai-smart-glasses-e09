package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.idg;
import defpackage.jdg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l20;
import defpackage.lq4;
import defpackage.r20;
import defpackage.smd;
import defpackage.ui4;
import defpackage.v10;
import defpackage.v20;
import defpackage.y10;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton implements idg, gdg, lq4, jdg {
    public final y10 a;
    public final v10 b;
    public final v20 c;
    public l20 d;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    @kya
    private l20 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new l20(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.a();
        }
        v20 v20Var = this.c;
        if (v20Var != null) {
            v20Var.a();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        y10 y10Var = this.a;
        return y10Var != null ? y10Var.b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportBackgroundTintList() {
        v10 v10Var = this.b;
        if (v10Var != null) {
            return v10Var.b();
        }
        return null;
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v10 v10Var = this.b;
        if (v10Var != null) {
            return v10Var.c();
        }
        return null;
    }

    @Override // defpackage.idg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportButtonTintList() {
        y10 y10Var = this.a;
        if (y10Var != null) {
            return y10Var.c();
        }
        return null;
    }

    @Override // defpackage.idg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportButtonTintMode() {
        y10 y10Var = this.a;
        if (y10Var != null) {
            return y10Var.d();
        }
        return null;
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.h();
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.i();
    }

    @Override // defpackage.lq4
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().isEnabled();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@l1b Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@ui4 int i) {
        super.setBackgroundResource(i);
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        y10 y10Var = this.a;
        if (y10Var != null) {
            y10Var.f();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        v20 v20Var = this.c;
        if (v20Var != null) {
            v20Var.n();
        }
    }

    @Override // android.widget.TextView
    @smd(17)
    public void setCompoundDrawablesRelative(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        v20 v20Var = this.c;
        if (v20Var != null) {
            v20Var.n();
        }
    }

    @Override // defpackage.lq4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@kya InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@l1b ColorStateList colorStateList) {
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.h(colorStateList);
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.i(mode);
        }
    }

    @Override // defpackage.idg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportButtonTintList(@l1b ColorStateList colorStateList) {
        y10 y10Var = this.a;
        if (y10Var != null) {
            y10Var.g(colorStateList);
        }
    }

    @Override // defpackage.idg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportButtonTintMode(@l1b PorterDuff.Mode mode) {
        y10 y10Var = this.a;
        if (y10Var != null) {
            y10Var.h(mode);
        }
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@l1b ColorStateList colorStateList) {
        this.c.u(colorStateList);
        this.c.a();
    }

    @Override // defpackage.jdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@l1b PorterDuff.Mode mode) {
        this.c.v(mode);
        this.c.a();
    }

    public AppCompatRadioButton(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        c8g.checkAppCompatTheme(this, getContext());
        y10 y10Var = new y10(this);
        this.a = y10Var;
        y10Var.e(attributeSet, i);
        v10 v10Var = new v10(this);
        this.b = v10Var;
        v10Var.d(attributeSet, i);
        v20 v20Var = new v20(this);
        this.c = v20Var;
        v20Var.k(attributeSet, i);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@ui4 int i) {
        setButtonDrawable(r20.getDrawable(getContext(), i));
    }
}
