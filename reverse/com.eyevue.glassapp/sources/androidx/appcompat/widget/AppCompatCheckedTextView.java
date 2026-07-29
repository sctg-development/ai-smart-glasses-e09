package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.hdg;
import defpackage.j7g;
import defpackage.jdg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l20;
import defpackage.lq4;
import defpackage.m20;
import defpackage.r20;
import defpackage.smd;
import defpackage.ui4;
import defpackage.v10;
import defpackage.v20;
import defpackage.x10;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements hdg, gdg, lq4, jdg {
    public final x10 a;
    public final v10 b;
    public final v20 c;

    @kya
    public l20 d;

    public AppCompatCheckedTextView(@kya Context context) {
        this(context, null);
    }

    @kya
    private l20 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new l20(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v20 v20Var = this.c;
        if (v20Var != null) {
            v20Var.a();
        }
        v10 v10Var = this.b;
        if (v10Var != null) {
            v10Var.a();
        }
        x10 x10Var = this.a;
        if (x10Var != null) {
            x10Var.a();
        }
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

    @Override // defpackage.hdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportCheckMarkTintList() {
        x10 x10Var = this.a;
        if (x10Var != null) {
            return x10Var.b();
        }
        return null;
    }

    @Override // defpackage.hdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        x10 x10Var = this.a;
        if (x10Var != null) {
            return x10Var.c();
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

    @Override // android.widget.TextView, android.view.View
    @l1b
    public InputConnection onCreateInputConnection(@kya EditorInfo editorInfo) {
        return m20.a(super.onCreateInputConnection(editorInfo), editorInfo, this);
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@l1b Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        x10 x10Var = this.a;
        if (x10Var != null) {
            x10Var.e();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@l1b ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j7g.wrapCustomSelectionActionModeCallback(this, callback));
    }

    @Override // defpackage.lq4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    @Override // defpackage.hdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCheckMarkTintList(@l1b ColorStateList colorStateList) {
        x10 x10Var = this.a;
        if (x10Var != null) {
            x10Var.f(colorStateList);
        }
    }

    @Override // defpackage.hdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportCheckMarkTintMode(@l1b PorterDuff.Mode mode) {
        x10 x10Var = this.a;
        if (x10Var != null) {
            x10Var.g(mode);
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

    @Override // android.widget.TextView
    public void setTextAppearance(@kya Context context, int i) {
        super.setTextAppearance(context, i);
        v20 v20Var = this.c;
        if (v20Var != null) {
            v20Var.o(context, i);
        }
    }

    public AppCompatCheckedTextView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkedTextViewStyle);
    }

    public AppCompatCheckedTextView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        c8g.checkAppCompatTheme(this, getContext());
        v20 v20Var = new v20(this);
        this.c = v20Var;
        v20Var.k(attributeSet, i);
        v20Var.a();
        v10 v10Var = new v10(this);
        this.b = v10Var;
        v10Var.d(attributeSet, i);
        x10 x10Var = new x10(this);
        this.a = x10Var;
        x10Var.d(attributeSet, i);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@ui4 int i) {
        setCheckMarkDrawable(r20.getDrawable(getContext(), i));
    }
}
