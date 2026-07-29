package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class n20 {

    @kya
    public final ImageView a;
    public ddg b;
    public ddg c;
    public ddg d;
    public int e = 0;

    public n20(@kya ImageView imageView) {
        this.a = imageView;
    }

    private boolean applyFrameworkTintUsingColorFilter(@kya Drawable drawable) {
        if (this.d == null) {
            this.d = new ddg();
        }
        ddg ddgVar = this.d;
        ddgVar.a();
        ColorStateList imageTintList = nj7.getImageTintList(this.a);
        if (imageTintList != null) {
            ddgVar.d = true;
            ddgVar.a = imageTintList;
        }
        PorterDuff.Mode imageTintMode = nj7.getImageTintMode(this.a);
        if (imageTintMode != null) {
            ddgVar.c = true;
            ddgVar.b = imageTintMode;
        }
        if (!ddgVar.d && !ddgVar.c) {
            return false;
        }
        j20.e(drawable, ddgVar, this.a.getDrawableState());
        return true;
    }

    private boolean shouldApplyFrameworkTintUsingColorFilter() {
        return this.b != null;
    }

    public void a() {
        if (this.a.getDrawable() != null) {
            this.a.getDrawable().setLevel(this.e);
        }
    }

    public void b() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            ej4.a(drawable);
        }
        if (drawable != null) {
            if (shouldApplyFrameworkTintUsingColorFilter() && applyFrameworkTintUsingColorFilter(drawable)) {
                return;
            }
            ddg ddgVar = this.c;
            if (ddgVar != null) {
                j20.e(drawable, ddgVar, this.a.getDrawableState());
                return;
            }
            ddg ddgVar2 = this.b;
            if (ddgVar2 != null) {
                j20.e(drawable, ddgVar2, this.a.getDrawableState());
            }
        }
    }

    public ColorStateList c() {
        ddg ddgVar = this.c;
        if (ddgVar != null) {
            return ddgVar.a;
        }
        return null;
    }

    public PorterDuff.Mode d() {
        ddg ddgVar = this.c;
        if (ddgVar != null) {
            return ddgVar.b;
        }
        return null;
    }

    public boolean e() {
        return !(this.a.getBackground() instanceof RippleDrawable);
    }

    public void f(@kya Drawable drawable) {
        this.e = drawable.getLevel();
    }

    public void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.b == null) {
                this.b = new ddg();
            }
            ddg ddgVar = this.b;
            ddgVar.a = colorStateList;
            ddgVar.d = true;
        } else {
            this.b = null;
        }
        b();
    }

    public void h(ColorStateList colorStateList) {
        if (this.c == null) {
            this.c = new ddg();
        }
        ddg ddgVar = this.c;
        ddgVar.a = colorStateList;
        ddgVar.d = true;
        b();
    }

    public void i(PorterDuff.Mode mode) {
        if (this.c == null) {
            this.c = new ddg();
        }
        ddg ddgVar = this.c;
        ddgVar.b = mode;
        ddgVar.c = true;
        b();
    }

    public void loadFromAttributes(AttributeSet attributeSet, int i) {
        int resourceId;
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(this.a.getContext(), attributeSet, R.styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.a;
        vfh.saveAttributeDataForStyleable(imageView, imageView.getContext(), R.styleable.AppCompatImageView, attributeSet, fdgVarObtainStyledAttributes.getWrappedTypeArray(), i, 0);
        try {
            Drawable drawable = this.a.getDrawable();
            if (drawable == null && (resourceId = fdgVarObtainStyledAttributes.getResourceId(R.styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = r20.getDrawable(this.a.getContext(), resourceId)) != null) {
                this.a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                ej4.a(drawable);
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatImageView_tint)) {
                nj7.setImageTintList(this.a, fdgVarObtainStyledAttributes.getColorStateList(R.styleable.AppCompatImageView_tint));
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.AppCompatImageView_tintMode)) {
                nj7.setImageTintMode(this.a, ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            fdgVarObtainStyledAttributes.recycle();
        }
    }

    public void setImageResource(int i) {
        if (i != 0) {
            Drawable drawable = r20.getDrawable(this.a.getContext(), i);
            if (drawable != null) {
                ej4.a(drawable);
            }
            this.a.setImageDrawable(drawable);
        } else {
            this.a.setImageDrawable(null);
        }
        b();
    }
}
