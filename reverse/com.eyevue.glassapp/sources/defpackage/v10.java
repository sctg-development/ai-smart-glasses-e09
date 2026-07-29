package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class v10 {

    @kya
    public final View a;
    public ddg d;
    public ddg e;
    public ddg f;
    public int c = -1;
    public final j20 b = j20.get();

    public v10(@kya View view) {
        this.a = view;
    }

    private boolean applyFrameworkTintUsingColorFilter(@kya Drawable drawable) {
        if (this.f == null) {
            this.f = new ddg();
        }
        ddg ddgVar = this.f;
        ddgVar.a();
        ColorStateList backgroundTintList = vfh.getBackgroundTintList(this.a);
        if (backgroundTintList != null) {
            ddgVar.d = true;
            ddgVar.a = backgroundTintList;
        }
        PorterDuff.Mode backgroundTintMode = vfh.getBackgroundTintMode(this.a);
        if (backgroundTintMode != null) {
            ddgVar.c = true;
            ddgVar.b = backgroundTintMode;
        }
        if (!ddgVar.d && !ddgVar.c) {
            return false;
        }
        j20.e(drawable, ddgVar, this.a.getDrawableState());
        return true;
    }

    private boolean shouldApplyFrameworkTintUsingColorFilter() {
        return this.d != null;
    }

    public void a() {
        Drawable background = this.a.getBackground();
        if (background != null) {
            if (shouldApplyFrameworkTintUsingColorFilter() && applyFrameworkTintUsingColorFilter(background)) {
                return;
            }
            ddg ddgVar = this.e;
            if (ddgVar != null) {
                j20.e(background, ddgVar, this.a.getDrawableState());
                return;
            }
            ddg ddgVar2 = this.d;
            if (ddgVar2 != null) {
                j20.e(background, ddgVar2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        ddg ddgVar = this.e;
        if (ddgVar != null) {
            return ddgVar.a;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        ddg ddgVar = this.e;
        if (ddgVar != null) {
            return ddgVar.b;
        }
        return null;
    }

    public void d(@l1b AttributeSet attributeSet, int i) {
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(this.a.getContext(), attributeSet, R.styleable.ViewBackgroundHelper, i, 0);
        View view = this.a;
        vfh.saveAttributeDataForStyleable(view, view.getContext(), R.styleable.ViewBackgroundHelper, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        try {
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.ViewBackgroundHelper_android_background)) {
                this.c = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListC = this.b.c(this.a.getContext(), this.c);
                if (colorStateListC != null) {
                    g(colorStateListC);
                }
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.ViewBackgroundHelper_backgroundTint)) {
                vfh.setBackgroundTintList(this.a, fdgVarObtainStyledAttributes.getColorStateList(R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                vfh.setBackgroundTintMode(this.a, ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    public void e(Drawable drawable) {
        this.c = -1;
        g(null);
        a();
    }

    public void f(int i) {
        this.c = i;
        j20 j20Var = this.b;
        g(j20Var != null ? j20Var.c(this.a.getContext(), i) : null);
        a();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.d == null) {
                this.d = new ddg();
            }
            ddg ddgVar = this.d;
            ddgVar.a = colorStateList;
            ddgVar.d = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void h(ColorStateList colorStateList) {
        if (this.e == null) {
            this.e = new ddg();
        }
        ddg ddgVar = this.e;
        ddgVar.a = colorStateList;
        ddgVar.d = true;
        a();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.e == null) {
            this.e = new ddg();
        }
        ddg ddgVar = this.e;
        ddgVar.b = mode;
        ddgVar.c = true;
        a();
    }
}
