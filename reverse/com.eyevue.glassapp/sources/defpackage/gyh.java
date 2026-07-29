package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class gyh extends Drawable implements Drawable.Callback, fyh, bdg {
    public static final PorterDuff.Mode m = PorterDuff.Mode.SRC_IN;
    public int a;
    public PorterDuff.Mode b;
    public boolean c;
    public iyh d;
    public boolean e;
    public Drawable f;

    public gyh(@kya iyh iyhVar, @l1b Resources resources) {
        this.d = iyhVar;
        updateLocalState(resources);
    }

    @kya
    private iyh mutateConstantState() {
        return new iyh(this.d);
    }

    private void updateLocalState(@l1b Resources resources) {
        Drawable.ConstantState constantState;
        iyh iyhVar = this.d;
        if (iyhVar == null || (constantState = iyhVar.b) == null) {
            return;
        }
        setWrappedDrawable(constantState.newDrawable(resources));
    }

    private boolean updateTint(int[] iArr) {
        if (!a()) {
            return false;
        }
        iyh iyhVar = this.d;
        ColorStateList colorStateList = iyhVar.c;
        PorterDuff.Mode mode = iyhVar.d;
        if (colorStateList == null || mode == null) {
            this.c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.c || colorForState != this.a || mode != this.b) {
                setColorFilter(colorForState, mode);
                this.a = colorForState;
                this.b = mode;
                this.c = true;
                return true;
            }
        }
        return false;
    }

    public boolean a() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        this.f.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        iyh iyhVar = this.d;
        return changingConfigurations | (iyhVar != null ? iyhVar.getChangingConfigurations() : 0) | this.f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    @l1b
    public Drawable.ConstantState getConstantState() {
        iyh iyhVar = this.d;
        if (iyhVar == null || !iyhVar.a()) {
            return null;
        }
        this.d.a = getChangingConfigurations();
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public Drawable getCurrent() {
        return this.f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @smd(23)
    public int getLayoutDirection() {
        return mi4.getLayoutDirection(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@kya Rect rect) {
        return this.f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public int[] getState() {
        return this.f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f.getTransparentRegion();
    }

    @Override // defpackage.fyh
    public final Drawable getWrappedDrawable() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@kya Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return mi4.isAutoMirrored(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        iyh iyhVar;
        ColorStateList colorStateList = (!a() || (iyhVar = this.d) == null) ? null : iyhVar.c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public Drawable mutate() {
        if (!this.e && super.mutate() == this) {
            this.d = mutateConstantState();
            Drawable drawable = this.f;
            if (drawable != null) {
                drawable.mutate();
            }
            iyh iyhVar = this.d;
            if (iyhVar != null) {
                Drawable drawable2 = this.f;
                iyhVar.b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @smd(23)
    public boolean onLayoutDirectionChanged(int i) {
        return mi4.setLayoutDirection(this.f, i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        return this.f.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        mi4.setAutoMirrored(this.f, z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i) {
        this.f.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f.setDither(z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f.setFilterBitmap(z);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(@kya int[] iArr) {
        return updateTint(iArr) || this.f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintList(ColorStateList colorStateList) {
        this.d.c = colorStateList;
        updateTint(getState());
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintMode(@kya PorterDuff.Mode mode) {
        this.d.d = mode;
        updateTint(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2) || this.f.setVisible(z, z2);
    }

    @Override // defpackage.fyh
    public final void setWrappedDrawable(Drawable drawable) {
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            iyh iyhVar = this.d;
            if (iyhVar != null) {
                iyhVar.b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public gyh(@l1b Drawable drawable) {
        this.d = mutateConstantState();
        setWrappedDrawable(drawable);
    }
}
