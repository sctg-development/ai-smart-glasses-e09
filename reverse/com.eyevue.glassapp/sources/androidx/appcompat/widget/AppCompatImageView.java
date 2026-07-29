package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import defpackage.c8g;
import defpackage.cdg;
import defpackage.fpd;
import defpackage.gdg;
import defpackage.kdg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n20;
import defpackage.ui4;
import defpackage.v10;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements gdg, kdg {
    private final v10 mBackgroundTintHelper;
    private boolean mHasLevel;
    private final n20 mImageHelper;

    public AppCompatImageView(@kya Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            v10Var.a();
        }
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.b();
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportBackgroundTintList() {
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            return v10Var.b();
        }
        return null;
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            return v10Var.c();
        }
        return null;
    }

    @Override // defpackage.kdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public ColorStateList getSupportImageTintList() {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            return n20Var.c();
        }
        return null;
    }

    @Override // defpackage.kdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PorterDuff.Mode getSupportImageTintMode() {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            return n20Var.d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.mImageHelper.e() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@l1b Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            v10Var.e(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@ui4 int i) {
        super.setBackgroundResource(i);
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            v10Var.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@l1b Drawable drawable) {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null && drawable != null && !this.mHasLevel) {
            n20Var.f(drawable);
        }
        super.setImageDrawable(drawable);
        n20 n20Var2 = this.mImageHelper;
        if (n20Var2 != null) {
            n20Var2.b();
            if (this.mHasLevel) {
                return;
            }
            this.mImageHelper.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@ui4 int i) {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.setImageResource(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(@l1b Uri uri) {
        super.setImageURI(uri);
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.b();
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@l1b ColorStateList colorStateList) {
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            v10Var.h(colorStateList);
        }
    }

    @Override // defpackage.gdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        v10 v10Var = this.mBackgroundTintHelper;
        if (v10Var != null) {
            v10Var.i(mode);
        }
    }

    @Override // defpackage.kdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintList(@l1b ColorStateList colorStateList) {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.h(colorStateList);
        }
    }

    @Override // defpackage.kdg
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setSupportImageTintMode(@l1b PorterDuff.Mode mode) {
        n20 n20Var = this.mImageHelper;
        if (n20Var != null) {
            n20Var.i(mode);
        }
    }

    public AppCompatImageView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(cdg.wrap(context), attributeSet, i);
        this.mHasLevel = false;
        c8g.checkAppCompatTheme(this, getContext());
        v10 v10Var = new v10(this);
        this.mBackgroundTintHelper = v10Var;
        v10Var.d(attributeSet, i);
        n20 n20Var = new n20(this);
        this.mImageHelper = n20Var;
        n20Var.loadFromAttributes(attributeSet, i);
    }
}
