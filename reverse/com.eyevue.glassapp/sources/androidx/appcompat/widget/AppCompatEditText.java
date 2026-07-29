package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.appcompat.R;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.j7g;
import defpackage.jdg;
import defpackage.k20;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l7g;
import defpackage.lq4;
import defpackage.m20;
import defpackage.mnb;
import defpackage.q20;
import defpackage.rv2;
import defpackage.smd;
import defpackage.tq7;
import defpackage.u20;
import defpackage.ui4;
import defpackage.v10;
import defpackage.v20;
import defpackage.vfh;
import defpackage.xzg;
import defpackage.zo4;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatEditText extends EditText implements gdg, mnb, lq4, jdg {
    public final v10 a;
    public final v20 b;
    public final u20 c;
    public final l7g d;

    @kya
    public final k20 e;

    @l1b
    public a f;

    @smd(api = 26)
    public class a {
        public a() {
        }

        @l1b
        public TextClassifier getTextClassifier() {
            return AppCompatEditText.super.getTextClassifier();
        }

        public void setTextClassifier(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(@kya Context context) {
        this(context, null);
    }

    @kya
    @smd(26)
    @xzg
    private a getSuperCaller() {
        if (this.f == null) {
            this.f = new a();
        }
        return this.f;
    }

    public void c(k20 k20Var) {
        KeyListener keyListener = getKeyListener();
        if (k20Var.b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = k20Var.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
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

    @Override // android.widget.TextView
    @kya
    @smd(api = 26)
    public TextClassifier getTextClassifier() {
        u20 u20Var;
        return (Build.VERSION.SDK_INT >= 28 || (u20Var = this.c) == null) ? getSuperCaller().getTextClassifier() : u20Var.getTextClassifier();
    }

    @Override // defpackage.lq4
    public boolean isEmojiCompatEnabled() {
        return this.e.c();
    }

    @Override // android.widget.TextView, android.view.View
    @l1b
    public InputConnection onCreateInputConnection(@kya EditorInfo editorInfo) {
        String[] onReceiveContentMimeTypes;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.p(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionA = m20.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionA != null && Build.VERSION.SDK_INT <= 30 && (onReceiveContentMimeTypes = vfh.getOnReceiveContentMimeTypes(this)) != null) {
            zo4.setContentMimeTypes(editorInfo, onReceiveContentMimeTypes);
            inputConnectionA = tq7.createWrapper(this, inputConnectionA, editorInfo);
        }
        return this.e.e(inputConnectionA, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (q20.a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // defpackage.mnb
    @l1b
    public rv2 onReceiveContent(@kya rv2 rv2Var) {
        return this.d.onReceiveContent(this, rv2Var);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (q20.b(this, i)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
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
    public void setCompoundDrawables(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.n();
        }
    }

    @Override // android.widget.TextView
    @smd(17)
    public void setCompoundDrawablesRelative(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        v20 v20Var = this.b;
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
        this.e.f(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@l1b KeyListener keyListener) {
        super.setKeyListener(this.e.a(keyListener));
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
    @smd(api = 26)
    public void setTextClassifier(@l1b TextClassifier textClassifier) {
        u20 u20Var;
        if (Build.VERSION.SDK_INT >= 28 || (u20Var = this.c) == null) {
            getSuperCaller().setTextClassifier(textClassifier);
        } else {
            u20Var.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    @l1b
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    public AppCompatEditText(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        c8g.checkAppCompatTheme(this, getContext());
        v10 v10Var = new v10(this);
        this.a = v10Var;
        v10Var.d(attributeSet, i);
        v20 v20Var = new v20(this);
        this.b = v20Var;
        v20Var.k(attributeSet, i);
        v20Var.a();
        this.c = new u20(this);
        this.d = new l7g();
        k20 k20Var = new k20(this);
        this.e = k20Var;
        k20Var.d(attributeSet, i);
        c(k20Var);
    }
}
