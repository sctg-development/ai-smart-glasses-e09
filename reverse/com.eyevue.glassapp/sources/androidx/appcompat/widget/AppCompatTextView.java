package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.gpc;
import defpackage.j7g;
import defpackage.jdg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l20;
import defpackage.lq4;
import defpackage.m20;
import defpackage.mjh;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.ph0;
import defpackage.r20;
import defpackage.smd;
import defpackage.u20;
import defpackage.ui4;
import defpackage.v10;
import defpackage.v1d;
import defpackage.v20;
import defpackage.vvg;
import defpackage.xzg;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements gdg, jdg, ph0, lq4 {
    public final v10 a;
    public final v20 b;
    public final u20 c;

    @kya
    public l20 d;
    public boolean e;

    @l1b
    public a f;

    @l1b
    public Future<gpc> m;

    public interface a {
        int getAutoSizeMaxTextSize();

        int getAutoSizeMinTextSize();

        int getAutoSizeStepGranularity();

        int[] getAutoSizeTextAvailableSizes();

        int getAutoSizeTextType();

        TextClassifier getTextClassifier();

        void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4);

        void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i);

        void setAutoSizeTextTypeWithDefaults(int i);

        void setFirstBaselineToTopHeight(@v1d int i);

        void setLastBaselineToBottomHeight(@v1d int i);

        void setTextClassifier(@l1b TextClassifier textClassifier);
    }

    @smd(api = 26)
    public class b implements a {
        public b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeMaxTextSize() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeMinTextSize() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeStepGranularity() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int[] getAutoSizeTextAvailableSizes() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeTextType() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public TextClassifier getTextClassifier() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeWithDefaults(int i) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setFirstBaselineToTopHeight(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setLastBaselineToBottomHeight(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setTextClassifier(@l1b TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }
    }

    @smd(api = 28)
    public class c extends b {
        public c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void setFirstBaselineToTopHeight(@v1d int i) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void setLastBaselineToBottomHeight(@v1d int i) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i);
        }
    }

    public AppCompatTextView(@kya Context context) {
        this(context, null);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<gpc> future = this.m;
        if (future != null) {
            try {
                this.m = null;
                j7g.setPrecomputedText(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @kya
    private l20 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new l20(this);
        }
        return this.d;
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
            return getSuperCaller().getAutoSizeMaxTextSize();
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
            return getSuperCaller().getAutoSizeMinTextSize();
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
            return getSuperCaller().getAutoSizeStepGranularity();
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
            return getSuperCaller().getAutoSizeTextAvailableSizes();
        }
        v20 v20Var = this.b;
        return v20Var != null ? v20Var.f() : new int[0];
    }

    @Override // android.widget.TextView, defpackage.ph0
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (mjh.c) {
            return getSuperCaller().getAutoSizeTextType() == 1 ? 1 : 0;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return j7g.getFirstBaselineToTopHeight(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return j7g.getLastBaselineToBottomHeight(this);
    }

    @smd(api = 26)
    @xzg
    public a getSuperCaller() {
        if (this.f == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f = new c();
            } else {
                this.f = new b();
            }
        }
        return this.f;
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
    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    @Override // android.widget.TextView
    @kya
    @smd(api = 26)
    public TextClassifier getTextClassifier() {
        u20 u20Var;
        return (Build.VERSION.SDK_INT >= 28 || (u20Var = this.c) == null) ? getSuperCaller().getTextClassifier() : u20Var.getTextClassifier();
    }

    @kya
    public gpc.b getTextMetricsParamsCompat() {
        return j7g.getTextMetricsParams(this);
    }

    @Override // defpackage.lq4
    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().isEnabled();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.p(this, inputConnectionOnCreateInputConnection, editorInfo);
        return m20.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.m(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(i, i2);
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
            getSuperCaller().setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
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
            getSuperCaller().setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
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
            getSuperCaller().setAutoSizeTextTypeWithDefaults(i);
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
    @smd(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.n();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@l1b Drawable drawable, @l1b Drawable drawable2, @l1b Drawable drawable3, @l1b Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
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
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(@kya InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@nu7(from = 0) @v1d int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().setFirstBaselineToTopHeight(i);
        } else {
            j7g.setFirstBaselineToTopHeight(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@nu7(from = 0) @v1d int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().setLastBaselineToBottomHeight(i);
        } else {
            j7g.setLastBaselineToBottomHeight(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@nu7(from = 0) @v1d int i) {
        j7g.setLineHeight(this, i);
    }

    public void setPrecomputedText(@kya gpc gpcVar) {
        j7g.setPrecomputedText(this, gpcVar);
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

    public void setTextFuture(@l1b Future<gpc> future) {
        this.m = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@kya gpc.b bVar) {
        j7g.setTextMetricsParams(this, bVar);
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

    @Override // android.widget.TextView
    public void setTypeface(@l1b Typeface typeface, int i) {
        if (this.e) {
            return;
        }
        Typeface typefaceCreate = (typeface == null || i <= 0) ? null : vvg.create(getContext(), typeface, i);
        this.e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.e = false;
        }
    }

    public AppCompatTextView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        this.e = false;
        this.f = null;
        c8g.checkAppCompatTheme(this, getContext());
        v10 v10Var = new v10(this);
        this.a = v10Var;
        v10Var.d(attributeSet, i);
        v20 v20Var = new v20(this);
        this.b = v20Var;
        v20Var.k(attributeSet, i);
        v20Var.a();
        this.c = new u20(this);
        getEmojiTextViewHelper().b(attributeSet, i);
    }

    @Override // android.widget.TextView
    @smd(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? r20.getDrawable(context, i) : null, i2 != 0 ? r20.getDrawable(context, i2) : null, i3 != 0 ? r20.getDrawable(context, i3) : null, i4 != 0 ? r20.getDrawable(context, i4) : null);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.n();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? r20.getDrawable(context, i) : null, i2 != 0 ? r20.getDrawable(context, i2) : null, i3 != 0 ? r20.getDrawable(context, i3) : null, i4 != 0 ? r20.getDrawable(context, i4) : null);
        v20 v20Var = this.b;
        if (v20Var != null) {
            v20Var.n();
        }
    }
}
