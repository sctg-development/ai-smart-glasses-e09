package defpackage;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.drawerlayout.widget.DrawerLayout;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class m8 implements DrawerLayout.e {
    public static final String m = "ActionBarDrawerToggle";
    public static final int[] n = {R.attr.homeAsUpIndicator};
    public static final float o = 0.33333334f;
    public static final int p = 16908332;
    public final Activity a;
    public final a b;
    public final DrawerLayout c;
    public boolean d;
    public boolean e;
    public Drawable f;
    public Drawable g;
    public d h;
    public final int i;
    public final int j;
    public final int k;
    public c l;

    @Deprecated
    public interface a {
        @l1b
        Drawable getThemeUpIndicator();

        void setActionBarDescription(@tkf int i);

        void setActionBarUpIndicator(Drawable drawable, @tkf int i);
    }

    @Deprecated
    public interface b {
        @l1b
        a getDrawerToggleDelegate();
    }

    public static class c {
        public Method a;
        public Method b;
        public ImageView c;

        public c(Activity activity) {
            try {
                this.a = ActionBar.class.getDeclaredMethod("setHomeAsUpIndicator", Drawable.class);
                this.b = ActionBar.class.getDeclaredMethod("setHomeActionContentDescription", Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                View viewFindViewById = activity.findViewById(16908332);
                if (viewFindViewById == null) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
                if (viewGroup.getChildCount() != 2) {
                    return;
                }
                View childAt = viewGroup.getChildAt(0);
                childAt = childAt.getId() == 16908332 ? viewGroup.getChildAt(1) : childAt;
                if (childAt instanceof ImageView) {
                    this.c = (ImageView) childAt;
                }
            }
        }
    }

    public class d extends InsetDrawable implements Drawable.Callback {
        public final boolean a;
        public final Rect b;
        public float c;
        public float d;

        public d(Drawable drawable) {
            super(drawable, 0);
            this.a = true;
            this.b = new Rect();
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(@kya Canvas canvas) {
            copyBounds(this.b);
            canvas.save();
            boolean z = vfh.getLayoutDirection(m8.this.a.getWindow().getDecorView()) == 1;
            int i = z ? -1 : 1;
            float fWidth = this.b.width();
            canvas.translate((-this.d) * fWidth * this.c * i, 0.0f);
            if (z && !this.a) {
                canvas.translate(fWidth, 0.0f);
                canvas.scale(-1.0f, 1.0f);
            }
            super.draw(canvas);
            canvas.restore();
        }

        public float getPosition() {
            return this.c;
        }

        public void setOffset(float f) {
            this.d = f;
            invalidateSelf();
        }

        public void setPosition(float f) {
            this.c = f;
            invalidateSelf();
        }
    }

    public m8(Activity activity, DrawerLayout drawerLayout, @ui4 int i, @tkf int i2, @tkf int i3) {
        this(activity, drawerLayout, !assumeMaterial(activity), i, i2, i3);
    }

    private static boolean assumeMaterial(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 21;
    }

    private Drawable getThemeUpIndicator() {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.getThemeUpIndicator();
        }
        ActionBar actionBar = this.a.getActionBar();
        TypedArray typedArrayObtainStyledAttributes = (actionBar != null ? actionBar.getThemedContext() : this.a).obtainStyledAttributes(null, n, R.attr.actionBarStyle, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable;
    }

    private void setActionBarDescription(int i) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.setActionBarDescription(i);
            return;
        }
        ActionBar actionBar = this.a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeActionContentDescription(i);
        }
    }

    private void setActionBarUpIndicator(Drawable drawable, int i) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.setActionBarUpIndicator(drawable, i);
            return;
        }
        ActionBar actionBar = this.a.getActionBar();
        if (actionBar != null) {
            actionBar.setHomeAsUpIndicator(drawable);
            actionBar.setHomeActionContentDescription(i);
        }
    }

    public boolean isDrawerIndicatorEnabled() {
        return this.d;
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.e) {
            this.f = getThemeUpIndicator();
        }
        this.g = gx2.getDrawable(this.a, this.i);
        syncState();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void onDrawerClosed(View view) {
        this.h.setPosition(0.0f);
        if (this.d) {
            setActionBarDescription(this.j);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void onDrawerOpened(View view) {
        this.h.setPosition(1.0f);
        if (this.d) {
            setActionBarDescription(this.k);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void onDrawerSlide(View view, float f) {
        float position = this.h.getPosition();
        this.h.setPosition(f > 0.5f ? Math.max(position, Math.max(0.0f, f - 0.5f) * 2.0f) : Math.min(position, f * 2.0f));
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void onDrawerStateChanged(int i) {
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.d) {
            return false;
        }
        if (this.c.isDrawerVisible(8388611)) {
            this.c.closeDrawer(8388611);
            return true;
        }
        this.c.openDrawer(8388611);
        return true;
    }

    public void setDrawerIndicatorEnabled(boolean z) {
        if (z != this.d) {
            if (z) {
                setActionBarUpIndicator(this.h, this.c.isDrawerOpen(8388611) ? this.k : this.j);
            } else {
                setActionBarUpIndicator(this.f, 0);
            }
            this.d = z;
        }
    }

    public void setHomeAsUpIndicator(Drawable drawable) {
        if (drawable == null) {
            this.f = getThemeUpIndicator();
            this.e = false;
        } else {
            this.f = drawable;
            this.e = true;
        }
        if (this.d) {
            return;
        }
        setActionBarUpIndicator(this.f, 0);
    }

    public void syncState() {
        if (this.c.isDrawerOpen(8388611)) {
            this.h.setPosition(1.0f);
        } else {
            this.h.setPosition(0.0f);
        }
        if (this.d) {
            setActionBarUpIndicator(this.h, this.c.isDrawerOpen(8388611) ? this.k : this.j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m8(Activity activity, DrawerLayout drawerLayout, boolean z, @ui4 int i, @tkf int i2, @tkf int i3) {
        this.d = true;
        this.a = activity;
        if (activity instanceof b) {
            this.b = ((b) activity).getDrawerToggleDelegate();
        } else {
            this.b = null;
        }
        this.c = drawerLayout;
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.f = getThemeUpIndicator();
        this.g = gx2.getDrawable(activity, i);
        d dVar = new d(this.g);
        this.h = dVar;
        dVar.setOffset(z ? 0.33333334f : 0.0f);
    }

    public void setHomeAsUpIndicator(int i) {
        setHomeAsUpIndicator(i != 0 ? gx2.getDrawable(this.a, i) : null);
    }
}
