package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.appcompat.R;
import androidx.fragment.app.FragmentTransaction;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.x8;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    @Deprecated
    public static final int a = 0;

    @Deprecated
    public static final int b = 1;

    @Deprecated
    public static final int c = 2;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 8;
    public static final int h = 16;

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0018a {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public interface d {
        void onMenuVisibilityChanged(boolean z);
    }

    @Deprecated
    public interface e {
        boolean onNavigationItemSelected(int i, long j);
    }

    @Deprecated
    public static abstract class f {
        public static final int a = -1;

        public abstract CharSequence getContentDescription();

        public abstract View getCustomView();

        public abstract Drawable getIcon();

        public abstract int getPosition();

        public abstract Object getTag();

        public abstract CharSequence getText();

        public abstract void select();

        public abstract f setContentDescription(@tkf int i);

        public abstract f setContentDescription(CharSequence charSequence);

        public abstract f setCustomView(int i);

        public abstract f setCustomView(View view);

        public abstract f setIcon(@ui4 int i);

        public abstract f setIcon(Drawable drawable);

        public abstract f setTabListener(g gVar);

        public abstract f setTag(Object obj);

        public abstract f setText(int i);

        public abstract f setText(CharSequence charSequence);
    }

    @Deprecated
    public interface g {
        void onTabReselected(f fVar, FragmentTransaction fragmentTransaction);

        void onTabSelected(f fVar, FragmentTransaction fragmentTransaction);

        void onTabUnselected(f fVar, FragmentTransaction fragmentTransaction);
    }

    public void a() {
    }

    public abstract void addOnMenuVisibilityListener(d dVar);

    @Deprecated
    public abstract void addTab(f fVar);

    @Deprecated
    public abstract void addTab(f fVar, int i);

    @Deprecated
    public abstract void addTab(f fVar, int i, boolean z);

    @Deprecated
    public abstract void addTab(f fVar, boolean z);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean closeOptionsMenu() {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean collapseActionView() {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void dispatchMenuVisibilityChanged(boolean z) {
    }

    public abstract View getCustomView();

    public abstract int getDisplayOptions();

    public float getElevation() {
        return 0.0f;
    }

    public abstract int getHeight();

    public int getHideOffset() {
        return 0;
    }

    @Deprecated
    public abstract int getNavigationItemCount();

    @Deprecated
    public abstract int getNavigationMode();

    @Deprecated
    public abstract int getSelectedNavigationIndex();

    @l1b
    @Deprecated
    public abstract f getSelectedTab();

    @l1b
    public abstract CharSequence getSubtitle();

    @Deprecated
    public abstract f getTabAt(int i);

    @Deprecated
    public abstract int getTabCount();

    public Context getThemedContext() {
        return null;
    }

    @l1b
    public abstract CharSequence getTitle();

    public abstract void hide();

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean invalidateOptionsMenu() {
        return false;
    }

    public boolean isHideOnContentScrollEnabled() {
        return false;
    }

    public abstract boolean isShowing();

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean isTitleTruncated() {
        return false;
    }

    @Deprecated
    public abstract f newTab();

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void onConfigurationChanged(Configuration configuration) {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean onMenuKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean openOptionsMenu() {
        return false;
    }

    @Deprecated
    public abstract void removeAllTabs();

    public abstract void removeOnMenuVisibilityListener(d dVar);

    @Deprecated
    public abstract void removeTab(f fVar);

    @Deprecated
    public abstract void removeTabAt(int i);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean requestFocus() {
        return false;
    }

    @Deprecated
    public abstract void selectTab(f fVar);

    public abstract void setBackgroundDrawable(@l1b Drawable drawable);

    public abstract void setCustomView(int i);

    public abstract void setCustomView(View view);

    public abstract void setCustomView(View view, b bVar);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setDefaultDisplayHomeAsUpEnabled(boolean z) {
    }

    public abstract void setDisplayHomeAsUpEnabled(boolean z);

    public abstract void setDisplayOptions(int i);

    public abstract void setDisplayOptions(int i, int i2);

    public abstract void setDisplayShowCustomEnabled(boolean z);

    public abstract void setDisplayShowHomeEnabled(boolean z);

    public abstract void setDisplayShowTitleEnabled(boolean z);

    public abstract void setDisplayUseLogoEnabled(boolean z);

    public void setElevation(float f2) {
        if (f2 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public void setHideOffset(int i) {
        if (i != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    public void setHomeActionContentDescription(@tkf int i) {
    }

    public void setHomeAsUpIndicator(@ui4 int i) {
    }

    public void setHomeButtonEnabled(boolean z) {
    }

    public abstract void setIcon(@ui4 int i);

    public abstract void setIcon(Drawable drawable);

    @Deprecated
    public abstract void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, e eVar);

    public abstract void setLogo(@ui4 int i);

    public abstract void setLogo(Drawable drawable);

    @Deprecated
    public abstract void setNavigationMode(int i);

    @Deprecated
    public abstract void setSelectedNavigationItem(int i);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setShowHideAnimationEnabled(boolean z) {
    }

    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    public void setStackedBackgroundDrawable(Drawable drawable) {
    }

    public abstract void setSubtitle(int i);

    public abstract void setSubtitle(CharSequence charSequence);

    public abstract void setTitle(@tkf int i);

    public abstract void setTitle(CharSequence charSequence);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setWindowTitle(CharSequence charSequence) {
    }

    public abstract void show();

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public x8 startActionMode(x8.a aVar) {
        return null;
    }

    public void setHomeActionContentDescription(@l1b CharSequence charSequence) {
    }

    public void setHomeAsUpIndicator(@l1b Drawable drawable) {
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public int a;

        public b(@kya Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBarLayout);
            this.a = typedArrayObtainStyledAttributes.getInt(R.styleable.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(int i, int i2) {
            super(i, i2);
            this.a = 8388627;
        }

        public b(int i, int i2, int i3) {
            super(i, i2);
            this.a = i3;
        }

        public b(int i) {
            this(-2, -1, i);
        }

        public b(b bVar) {
            super((ViewGroup.MarginLayoutParams) bVar);
            this.a = 0;
            this.a = bVar.a;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
        }
    }
}
