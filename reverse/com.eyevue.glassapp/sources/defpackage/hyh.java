package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public class hyh extends gyh {
    public static final String C = "WrappedDrawableApi21";
    public static Method F;

    public hyh(Drawable drawable) {
        super(drawable);
        findAndCacheIsProjectedDrawableMethod();
    }

    private void findAndCacheIsProjectedDrawableMethod() {
        if (F == null) {
            try {
                F = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception e) {
                Log.w(C, "Failed to retrieve Drawable#isProjected() method", e);
            }
        }
    }

    @Override // defpackage.gyh
    public boolean a() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public Rect getDirtyBounds() {
        return this.f.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@kya Outline outline) {
        this.f.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f;
        if (drawable == null || (method = F) == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (Exception e) {
            Log.w(C, "Error calling Drawable#isProjected() method", e);
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        this.f.setHotspot(f, f2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i, int i2, int i3, int i4) {
        this.f.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // defpackage.gyh, android.graphics.drawable.Drawable
    public boolean setState(@kya int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // defpackage.gyh, android.graphics.drawable.Drawable, defpackage.bdg
    public void setTint(int i) {
        if (a()) {
            super.setTint(i);
        } else {
            this.f.setTint(i);
        }
    }

    @Override // defpackage.gyh, android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintList(ColorStateList colorStateList) {
        if (a()) {
            super.setTintList(colorStateList);
        } else {
            this.f.setTintList(colorStateList);
        }
    }

    @Override // defpackage.gyh, android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintMode(@kya PorterDuff.Mode mode) {
        if (a()) {
            super.setTintMode(mode);
        } else {
            this.f.setTintMode(mode);
        }
    }

    public hyh(iyh iyhVar, Resources resources) {
        super(iyhVar, resources);
        findAndCacheIsProjectedDrawableMethod();
    }
}
