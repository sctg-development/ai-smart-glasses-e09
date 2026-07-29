package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ScrollingTabContainerView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import defpackage.fpd;
import defpackage.ik3;
import defpackage.kya;
import defpackage.lih;
import defpackage.mih;
import defpackage.n8;
import defpackage.nih;
import defpackage.oih;
import defpackage.pih;
import defpackage.r20;
import defpackage.vfh;
import defpackage.x8;
import defpackage.yqf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class i extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    public static final String N = "WindowDecorActionBar";
    public static final Interpolator O = new AccelerateInterpolator();
    public static final Interpolator P = new DecelerateInterpolator();
    public static final int Q = -1;
    public static final long R = 100;
    public static final long S = 200;
    public boolean A;
    public boolean D;
    public boolean E;
    public boolean F;
    public mih H;
    public boolean I;
    public boolean J;
    public Context i;
    public Context j;
    public Activity k;
    public ActionBarOverlayLayout l;
    public ActionBarContainer m;
    public ik3 n;
    public ActionBarContextView o;
    public View p;
    public ScrollingTabContainerView q;
    public e s;
    public boolean u;
    public d v;
    public x8 w;
    public x8.a x;
    public boolean y;
    public ArrayList<e> r = new ArrayList<>();
    public int t = -1;
    public ArrayList<androidx.appcompat.app.a.d> z = new ArrayList<>();
    public int B = 0;
    public boolean C = true;
    public boolean G = true;
    public final nih K = new a();
    public final nih L = new b();
    public final pih M = new c();

    public class a extends oih {
        public a() {
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationEnd(View view) {
            View view2;
            i iVar = i.this;
            if (iVar.C && (view2 = iVar.p) != null) {
                view2.setTranslationY(0.0f);
                i.this.m.setTranslationY(0.0f);
            }
            i.this.m.setVisibility(8);
            i.this.m.setTransitioning(false);
            i iVar2 = i.this;
            iVar2.H = null;
            iVar2.c();
            ActionBarOverlayLayout actionBarOverlayLayout = i.this.l;
            if (actionBarOverlayLayout != null) {
                vfh.requestApplyInsets(actionBarOverlayLayout);
            }
        }
    }

    public class b extends oih {
        public b() {
        }

        @Override // defpackage.oih, defpackage.nih
        public void onAnimationEnd(View view) {
            i iVar = i.this;
            iVar.H = null;
            iVar.m.requestLayout();
        }
    }

    public class c implements pih {
        public c() {
        }

        @Override // defpackage.pih
        public void onAnimationUpdate(View view) {
            ((View) i.this.m.getParent()).invalidate();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public class d extends x8 implements androidx.appcompat.view.menu.e.a {
        public final Context c;
        public final androidx.appcompat.view.menu.e d;
        public x8.a e;
        public WeakReference<View> f;

        public d(Context context, x8.a aVar) {
            this.c = context;
            this.e = aVar;
            androidx.appcompat.view.menu.e defaultShowAsAction = new androidx.appcompat.view.menu.e(context).setDefaultShowAsAction(1);
            this.d = defaultShowAsAction;
            defaultShowAsAction.setCallback(this);
        }

        public boolean dispatchOnCreate() {
            this.d.stopDispatchingItemsChanged();
            try {
                return this.e.onCreateActionMode(this, this.d);
            } finally {
                this.d.startDispatchingItemsChanged();
            }
        }

        @Override // defpackage.x8
        public void finish() {
            i iVar = i.this;
            if (iVar.v != this) {
                return;
            }
            if (i.b(iVar.D, iVar.E, false)) {
                this.e.onDestroyActionMode(this);
            } else {
                i iVar2 = i.this;
                iVar2.w = this;
                iVar2.x = this.e;
            }
            this.e = null;
            i.this.animateToMode(false);
            i.this.o.closeMode();
            i iVar3 = i.this;
            iVar3.l.setHideOnContentScrollEnabled(iVar3.J);
            i.this.v = null;
        }

        @Override // defpackage.x8
        public View getCustomView() {
            WeakReference<View> weakReference = this.f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // defpackage.x8
        public Menu getMenu() {
            return this.d;
        }

        @Override // defpackage.x8
        public MenuInflater getMenuInflater() {
            return new yqf(this.c);
        }

        @Override // defpackage.x8
        public CharSequence getSubtitle() {
            return i.this.o.getSubtitle();
        }

        @Override // defpackage.x8
        public CharSequence getTitle() {
            return i.this.o.getTitle();
        }

        @Override // defpackage.x8
        public void invalidate() {
            if (i.this.v != this) {
                return;
            }
            this.d.stopDispatchingItemsChanged();
            try {
                this.e.onPrepareActionMode(this, this.d);
            } finally {
                this.d.startDispatchingItemsChanged();
            }
        }

        @Override // defpackage.x8
        public boolean isTitleOptional() {
            return i.this.o.isTitleOptional();
        }

        public void onCloseMenu(androidx.appcompat.view.menu.e eVar, boolean z) {
        }

        public void onCloseSubMenu(m mVar) {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean onMenuItemSelected(@kya androidx.appcompat.view.menu.e eVar, @kya MenuItem menuItem) {
            x8.a aVar = this.e;
            if (aVar != null) {
                return aVar.onActionItemClicked(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void onMenuModeChange(@kya androidx.appcompat.view.menu.e eVar) {
            if (this.e == null) {
                return;
            }
            invalidate();
            i.this.o.showOverflowMenu();
        }

        public boolean onSubMenuSelected(m mVar) {
            if (this.e == null) {
                return false;
            }
            if (!mVar.hasVisibleItems()) {
                return true;
            }
            new androidx.appcompat.view.menu.i(i.this.getThemedContext(), mVar).show();
            return true;
        }

        @Override // defpackage.x8
        public void setCustomView(View view) {
            i.this.o.setCustomView(view);
            this.f = new WeakReference<>(view);
        }

        @Override // defpackage.x8
        public void setSubtitle(CharSequence charSequence) {
            i.this.o.setSubtitle(charSequence);
        }

        @Override // defpackage.x8
        public void setTitle(CharSequence charSequence) {
            i.this.o.setTitle(charSequence);
        }

        @Override // defpackage.x8
        public void setTitleOptionalHint(boolean z) {
            super.setTitleOptionalHint(z);
            i.this.o.setTitleOptional(z);
        }

        @Override // defpackage.x8
        public void setSubtitle(int i) {
            setSubtitle(i.this.i.getResources().getString(i));
        }

        @Override // defpackage.x8
        public void setTitle(int i) {
            setTitle(i.this.i.getResources().getString(i));
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public class e extends androidx.appcompat.app.a.f {
        public androidx.appcompat.app.a.g b;
        public Object c;
        public Drawable d;
        public CharSequence e;
        public CharSequence f;
        public int g = -1;
        public View h;

        public e() {
        }

        public androidx.appcompat.app.a.g getCallback() {
            return this.b;
        }

        @Override // androidx.appcompat.app.a.f
        public CharSequence getContentDescription() {
            return this.f;
        }

        @Override // androidx.appcompat.app.a.f
        public View getCustomView() {
            return this.h;
        }

        @Override // androidx.appcompat.app.a.f
        public Drawable getIcon() {
            return this.d;
        }

        @Override // androidx.appcompat.app.a.f
        public int getPosition() {
            return this.g;
        }

        @Override // androidx.appcompat.app.a.f
        public Object getTag() {
            return this.c;
        }

        @Override // androidx.appcompat.app.a.f
        public CharSequence getText() {
            return this.e;
        }

        @Override // androidx.appcompat.app.a.f
        public void select() {
            i.this.selectTab(this);
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setContentDescription(int i) {
            return setContentDescription(i.this.i.getResources().getText(i));
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setCustomView(View view) {
            this.h = view;
            int i = this.g;
            if (i >= 0) {
                i.this.q.updateTab(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setIcon(Drawable drawable) {
            this.d = drawable;
            int i = this.g;
            if (i >= 0) {
                i.this.q.updateTab(i);
            }
            return this;
        }

        public void setPosition(int i) {
            this.g = i;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setTabListener(androidx.appcompat.app.a.g gVar) {
            this.b = gVar;
            return this;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setTag(Object obj) {
            this.c = obj;
            return this;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setText(CharSequence charSequence) {
            this.e = charSequence;
            int i = this.g;
            if (i >= 0) {
                i.this.q.updateTab(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setContentDescription(CharSequence charSequence) {
            this.f = charSequence;
            int i = this.g;
            if (i >= 0) {
                i.this.q.updateTab(i);
            }
            return this;
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setCustomView(int i) {
            return setCustomView(LayoutInflater.from(i.this.getThemedContext()).inflate(i, (ViewGroup) null));
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setIcon(int i) {
            return setIcon(r20.getDrawable(i.this.i, i));
        }

        @Override // androidx.appcompat.app.a.f
        public androidx.appcompat.app.a.f setText(int i) {
            return setText(i.this.i.getResources().getText(i));
        }
    }

    public i(Activity activity, boolean z) {
        this.k = activity;
        View decorView = activity.getWindow().getDecorView();
        init(decorView);
        if (z) {
            return;
        }
        this.p = decorView.findViewById(R.id.content);
    }

    public static boolean b(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    private void cleanupTabs() {
        if (this.s != null) {
            selectTab(null);
        }
        this.r.clear();
        ScrollingTabContainerView scrollingTabContainerView = this.q;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.removeAllTabs();
        }
        this.t = -1;
    }

    private void configureTab(androidx.appcompat.app.a.f fVar, int i) {
        e eVar = (e) fVar;
        if (eVar.getCallback() == null) {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
        eVar.setPosition(i);
        this.r.add(i, eVar);
        int size = this.r.size();
        while (true) {
            i++;
            if (i >= size) {
                return;
            } else {
                this.r.get(i).setPosition(i);
            }
        }
    }

    private void ensureTabsExist() {
        if (this.q != null) {
            return;
        }
        ScrollingTabContainerView scrollingTabContainerView = new ScrollingTabContainerView(this.i);
        if (this.A) {
            scrollingTabContainerView.setVisibility(0);
            this.n.setEmbeddedTabView(scrollingTabContainerView);
        } else {
            if (getNavigationMode() == 2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.l;
                if (actionBarOverlayLayout != null) {
                    vfh.requestApplyInsets(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
            this.m.setTabContainer(scrollingTabContainerView);
        }
        this.q = scrollingTabContainerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ik3 getDecorToolbar(View view) {
        if (view instanceof ik3) {
            return (ik3) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void hideForActionMode() {
        if (this.F) {
            this.F = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.l;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            updateVisibility(false);
        }
    }

    private void init(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(androidx.appcompat.R.id.decor_content_parent);
        this.l = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.n = getDecorToolbar(view.findViewById(androidx.appcompat.R.id.action_bar));
        this.o = (ActionBarContextView) view.findViewById(androidx.appcompat.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(androidx.appcompat.R.id.action_bar_container);
        this.m = actionBarContainer;
        ik3 ik3Var = this.n;
        if (ik3Var == null || this.o == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.i = ik3Var.getContext();
        boolean z = (this.n.getDisplayOptions() & 4) != 0;
        if (z) {
            this.u = true;
        }
        n8 n8Var = n8.get(this.i);
        setHomeButtonEnabled(n8Var.enableHomeButtonByDefault() || z);
        setHasEmbeddedTabs(n8Var.hasEmbeddedTabs());
        TypedArray typedArrayObtainStyledAttributes = this.i.obtainStyledAttributes(null, androidx.appcompat.R.styleable.ActionBar, androidx.appcompat.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(androidx.appcompat.R.styleable.ActionBar_hideOnContentScroll, false)) {
            setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setHasEmbeddedTabs(boolean z) {
        this.A = z;
        if (z) {
            this.m.setTabContainer(null);
            this.n.setEmbeddedTabView(this.q);
        } else {
            this.n.setEmbeddedTabView(null);
            this.m.setTabContainer(this.q);
        }
        boolean z2 = getNavigationMode() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.q;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.l;
                if (actionBarOverlayLayout != null) {
                    vfh.requestApplyInsets(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.n.setCollapsible(!this.A && z2);
        this.l.setHasNonEmbeddedTabs(!this.A && z2);
    }

    private boolean shouldAnimateContextView() {
        return vfh.isLaidOut(this.m);
    }

    private void showForActionMode() {
        if (this.F) {
            return;
        }
        this.F = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.l;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        updateVisibility(false);
    }

    private void updateVisibility(boolean z) {
        if (b(this.D, this.E, this.F)) {
            if (this.G) {
                return;
            }
            this.G = true;
            doShow(z);
            return;
        }
        if (this.G) {
            this.G = false;
            doHide(z);
        }
    }

    @Override // androidx.appcompat.app.a
    public void addOnMenuVisibilityListener(androidx.appcompat.app.a.d dVar) {
        this.z.add(dVar);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar) {
        addTab(fVar, this.r.isEmpty());
    }

    public void animateToMode(boolean z) {
        lih lihVar;
        lih lihVar2;
        if (z) {
            showForActionMode();
        } else {
            hideForActionMode();
        }
        if (!shouldAnimateContextView()) {
            if (z) {
                this.n.setVisibility(4);
                this.o.setVisibility(0);
                return;
            } else {
                this.n.setVisibility(0);
                this.o.setVisibility(8);
                return;
            }
        }
        if (z) {
            lihVar2 = this.n.setupAnimatorToVisibility(4, 100L);
            lihVar = this.o.setupAnimatorToVisibility(0, 200L);
        } else {
            lihVar = this.n.setupAnimatorToVisibility(0, 200L);
            lihVar2 = this.o.setupAnimatorToVisibility(8, 100L);
        }
        mih mihVar = new mih();
        mihVar.playSequentially(lihVar2, lihVar);
        mihVar.start();
    }

    public void c() {
        x8.a aVar = this.x;
        if (aVar != null) {
            aVar.onDestroyActionMode(this.w);
            this.w = null;
            this.x = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean collapseActionView() {
        ik3 ik3Var = this.n;
        if (ik3Var == null || !ik3Var.hasExpandedActionView()) {
            return false;
        }
        this.n.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void dispatchMenuVisibilityChanged(boolean z) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        int size = this.z.size();
        for (int i = 0; i < size; i++) {
            this.z.get(i).onMenuVisibilityChanged(z);
        }
    }

    public void doHide(boolean z) {
        View view;
        mih mihVar = this.H;
        if (mihVar != null) {
            mihVar.cancel();
        }
        if (this.B != 0 || (!this.I && !z)) {
            this.K.onAnimationEnd(null);
            return;
        }
        this.m.setAlpha(1.0f);
        this.m.setTransitioning(true);
        mih mihVar2 = new mih();
        float f = -this.m.getHeight();
        if (z) {
            int[] iArr = {0, 0};
            this.m.getLocationInWindow(iArr);
            f -= iArr[1];
        }
        lih lihVarTranslationY = vfh.animate(this.m).translationY(f);
        lihVarTranslationY.setUpdateListener(this.M);
        mihVar2.play(lihVarTranslationY);
        if (this.C && (view = this.p) != null) {
            mihVar2.play(vfh.animate(view).translationY(f));
        }
        mihVar2.setInterpolator(O);
        mihVar2.setDuration(250L);
        mihVar2.setListener(this.K);
        this.H = mihVar2;
        mihVar2.start();
    }

    public void doShow(boolean z) {
        View view;
        View view2;
        mih mihVar = this.H;
        if (mihVar != null) {
            mihVar.cancel();
        }
        this.m.setVisibility(0);
        if (this.B == 0 && (this.I || z)) {
            this.m.setTranslationY(0.0f);
            float f = -this.m.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.m.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.m.setTranslationY(f);
            mih mihVar2 = new mih();
            lih lihVarTranslationY = vfh.animate(this.m).translationY(0.0f);
            lihVarTranslationY.setUpdateListener(this.M);
            mihVar2.play(lihVarTranslationY);
            if (this.C && (view2 = this.p) != null) {
                view2.setTranslationY(f);
                mihVar2.play(vfh.animate(this.p).translationY(0.0f));
            }
            mihVar2.setInterpolator(P);
            mihVar2.setDuration(250L);
            mihVar2.setListener(this.L);
            this.H = mihVar2;
            mihVar2.start();
        } else {
            this.m.setAlpha(1.0f);
            this.m.setTranslationY(0.0f);
            if (this.C && (view = this.p) != null) {
                view.setTranslationY(0.0f);
            }
            this.L.onAnimationEnd(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.l;
        if (actionBarOverlayLayout != null) {
            vfh.requestApplyInsets(actionBarOverlayLayout);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void enableContentAnimations(boolean z) {
        this.C = z;
    }

    @Override // androidx.appcompat.app.a
    public View getCustomView() {
        return this.n.getCustomView();
    }

    @Override // androidx.appcompat.app.a
    public int getDisplayOptions() {
        return this.n.getDisplayOptions();
    }

    @Override // androidx.appcompat.app.a
    public float getElevation() {
        return vfh.getElevation(this.m);
    }

    @Override // androidx.appcompat.app.a
    public int getHeight() {
        return this.m.getHeight();
    }

    @Override // androidx.appcompat.app.a
    public int getHideOffset() {
        return this.l.getActionBarHideOffset();
    }

    @Override // androidx.appcompat.app.a
    public int getNavigationItemCount() {
        int navigationMode = this.n.getNavigationMode();
        if (navigationMode == 1) {
            return this.n.getDropdownItemCount();
        }
        if (navigationMode != 2) {
            return 0;
        }
        return this.r.size();
    }

    @Override // androidx.appcompat.app.a
    public int getNavigationMode() {
        return this.n.getNavigationMode();
    }

    @Override // androidx.appcompat.app.a
    public int getSelectedNavigationIndex() {
        e eVar;
        int navigationMode = this.n.getNavigationMode();
        if (navigationMode == 1) {
            return this.n.getDropdownSelectedPosition();
        }
        if (navigationMode == 2 && (eVar = this.s) != null) {
            return eVar.getPosition();
        }
        return -1;
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f getSelectedTab() {
        return this.s;
    }

    @Override // androidx.appcompat.app.a
    public CharSequence getSubtitle() {
        return this.n.getSubtitle();
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f getTabAt(int i) {
        return this.r.get(i);
    }

    @Override // androidx.appcompat.app.a
    public int getTabCount() {
        return this.r.size();
    }

    @Override // androidx.appcompat.app.a
    public Context getThemedContext() {
        if (this.j == null) {
            TypedValue typedValue = new TypedValue();
            this.i.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.j = new ContextThemeWrapper(this.i, i);
            } else {
                this.j = this.i;
            }
        }
        return this.j;
    }

    @Override // androidx.appcompat.app.a
    public CharSequence getTitle() {
        return this.n.getTitle();
    }

    public boolean hasIcon() {
        return this.n.hasIcon();
    }

    public boolean hasLogo() {
        return this.n.hasLogo();
    }

    @Override // androidx.appcompat.app.a
    public void hide() {
        if (this.D) {
            return;
        }
        this.D = true;
        updateVisibility(false);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void hideForSystem() {
        if (this.E) {
            return;
        }
        this.E = true;
        updateVisibility(true);
    }

    @Override // androidx.appcompat.app.a
    public boolean isHideOnContentScrollEnabled() {
        return this.l.isHideOnContentScrollEnabled();
    }

    @Override // androidx.appcompat.app.a
    public boolean isShowing() {
        int height = getHeight();
        return this.G && (height == 0 || getHideOffset() < height);
    }

    @Override // androidx.appcompat.app.a
    public boolean isTitleTruncated() {
        ik3 ik3Var = this.n;
        return ik3Var != null && ik3Var.isTitleTruncated();
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.app.a.f newTab() {
        return new e();
    }

    @Override // androidx.appcompat.app.a
    public void onConfigurationChanged(Configuration configuration) {
        setHasEmbeddedTabs(n8.get(this.i).hasEmbeddedTabs());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onContentScrollStarted() {
        mih mihVar = this.H;
        if (mihVar != null) {
            mihVar.cancel();
            this.H = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onContentScrollStopped() {
    }

    @Override // androidx.appcompat.app.a
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu;
        d dVar = this.v;
        if (dVar == null || (menu = dVar.getMenu()) == null) {
            return false;
        }
        menu.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menu.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i) {
        this.B = i;
    }

    @Override // androidx.appcompat.app.a
    public void removeAllTabs() {
        cleanupTabs();
    }

    @Override // androidx.appcompat.app.a
    public void removeOnMenuVisibilityListener(androidx.appcompat.app.a.d dVar) {
        this.z.remove(dVar);
    }

    @Override // androidx.appcompat.app.a
    public void removeTab(androidx.appcompat.app.a.f fVar) {
        removeTabAt(fVar.getPosition());
    }

    @Override // androidx.appcompat.app.a
    public void removeTabAt(int i) {
        if (this.q == null) {
            return;
        }
        e eVar = this.s;
        int position = eVar != null ? eVar.getPosition() : this.t;
        this.q.removeTabAt(i);
        e eVarRemove = this.r.remove(i);
        if (eVarRemove != null) {
            eVarRemove.setPosition(-1);
        }
        int size = this.r.size();
        for (int i2 = i; i2 < size; i2++) {
            this.r.get(i2).setPosition(i2);
        }
        if (position == i) {
            selectTab(this.r.isEmpty() ? null : this.r.get(Math.max(0, i - 1)));
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean requestFocus() {
        ViewGroup viewGroup = this.n.getViewGroup();
        if (viewGroup == null || viewGroup.hasFocus()) {
            return false;
        }
        viewGroup.requestFocus();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void selectTab(androidx.appcompat.app.a.f fVar) {
        if (getNavigationMode() != 2) {
            this.t = fVar != null ? fVar.getPosition() : -1;
            return;
        }
        FragmentTransaction fragmentTransactionDisallowAddToBackStack = (!(this.k instanceof FragmentActivity) || this.n.getViewGroup().isInEditMode()) ? null : ((FragmentActivity) this.k).getSupportFragmentManager().beginTransaction().disallowAddToBackStack();
        e eVar = this.s;
        if (eVar != fVar) {
            this.q.setTabSelected(fVar != null ? fVar.getPosition() : -1);
            e eVar2 = this.s;
            if (eVar2 != null) {
                eVar2.getCallback().onTabUnselected(this.s, fragmentTransactionDisallowAddToBackStack);
            }
            e eVar3 = (e) fVar;
            this.s = eVar3;
            if (eVar3 != null) {
                eVar3.getCallback().onTabSelected(this.s, fragmentTransactionDisallowAddToBackStack);
            }
        } else if (eVar != null) {
            eVar.getCallback().onTabReselected(this.s, fragmentTransactionDisallowAddToBackStack);
            this.q.animateToTab(fVar.getPosition());
        }
        if (fragmentTransactionDisallowAddToBackStack == null || fragmentTransactionDisallowAddToBackStack.isEmpty()) {
            return;
        }
        fragmentTransactionDisallowAddToBackStack.commit();
    }

    @Override // androidx.appcompat.app.a
    public void setBackgroundDrawable(Drawable drawable) {
        this.m.setPrimaryBackground(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(int i) {
        setCustomView(LayoutInflater.from(getThemedContext()).inflate(i, this.n.getViewGroup(), false));
    }

    @Override // androidx.appcompat.app.a
    public void setDefaultDisplayHomeAsUpEnabled(boolean z) {
        if (this.u) {
            return;
        }
        setDisplayHomeAsUpEnabled(z);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayHomeAsUpEnabled(boolean z) {
        setDisplayOptions(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayOptions(int i) {
        if ((i & 4) != 0) {
            this.u = true;
        }
        this.n.setDisplayOptions(i);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowCustomEnabled(boolean z) {
        setDisplayOptions(z ? 16 : 0, 16);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowHomeEnabled(boolean z) {
        setDisplayOptions(z ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayShowTitleEnabled(boolean z) {
        setDisplayOptions(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayUseLogoEnabled(boolean z) {
        setDisplayOptions(z ? 1 : 0, 1);
    }

    @Override // androidx.appcompat.app.a
    public void setElevation(float f) {
        vfh.setElevation(this.m, f);
    }

    @Override // androidx.appcompat.app.a
    public void setHideOffset(int i) {
        if (i != 0 && !this.l.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
        }
        this.l.setActionBarHideOffset(i);
    }

    @Override // androidx.appcompat.app.a
    public void setHideOnContentScrollEnabled(boolean z) {
        if (z && !this.l.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.J = z;
        this.l.setHideOnContentScrollEnabled(z);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeActionContentDescription(CharSequence charSequence) {
        this.n.setNavigationContentDescription(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeAsUpIndicator(Drawable drawable) {
        this.n.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeButtonEnabled(boolean z) {
        this.n.setHomeButtonEnabled(z);
    }

    @Override // androidx.appcompat.app.a
    public void setIcon(int i) {
        this.n.setIcon(i);
    }

    @Override // androidx.appcompat.app.a
    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, androidx.appcompat.app.a.e eVar) {
        this.n.setDropdownParams(spinnerAdapter, new g(eVar));
    }

    @Override // androidx.appcompat.app.a
    public void setLogo(int i) {
        this.n.setLogo(i);
    }

    @Override // androidx.appcompat.app.a
    public void setNavigationMode(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int navigationMode = this.n.getNavigationMode();
        if (navigationMode == 2) {
            this.t = getSelectedNavigationIndex();
            selectTab(null);
            this.q.setVisibility(8);
        }
        if (navigationMode != i && !this.A && (actionBarOverlayLayout = this.l) != null) {
            vfh.requestApplyInsets(actionBarOverlayLayout);
        }
        this.n.setNavigationMode(i);
        boolean z = false;
        if (i == 2) {
            ensureTabsExist();
            this.q.setVisibility(0);
            int i2 = this.t;
            if (i2 != -1) {
                setSelectedNavigationItem(i2);
                this.t = -1;
            }
        }
        this.n.setCollapsible(i == 2 && !this.A);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.l;
        if (i == 2 && !this.A) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    @Override // androidx.appcompat.app.a
    public void setSelectedNavigationItem(int i) {
        int navigationMode = this.n.getNavigationMode();
        if (navigationMode == 1) {
            this.n.setDropdownSelectedPosition(i);
        } else {
            if (navigationMode != 2) {
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
            }
            selectTab(this.r.get(i));
        }
    }

    @Override // androidx.appcompat.app.a
    public void setShowHideAnimationEnabled(boolean z) {
        mih mihVar;
        this.I = z;
        if (z || (mihVar = this.H) == null) {
            return;
        }
        mihVar.cancel();
    }

    @Override // androidx.appcompat.app.a
    public void setSplitBackgroundDrawable(Drawable drawable) {
    }

    @Override // androidx.appcompat.app.a
    public void setStackedBackgroundDrawable(Drawable drawable) {
        this.m.setStackedBackground(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setSubtitle(int i) {
        setSubtitle(this.i.getString(i));
    }

    @Override // androidx.appcompat.app.a
    public void setTitle(int i) {
        setTitle(this.i.getString(i));
    }

    @Override // androidx.appcompat.app.a
    public void setWindowTitle(CharSequence charSequence) {
        this.n.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void show() {
        if (this.D) {
            this.D = false;
            updateVisibility(false);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void showForSystem() {
        if (this.E) {
            this.E = false;
            updateVisibility(true);
        }
    }

    @Override // androidx.appcompat.app.a
    public x8 startActionMode(x8.a aVar) {
        d dVar = this.v;
        if (dVar != null) {
            dVar.finish();
        }
        this.l.setHideOnContentScrollEnabled(false);
        this.o.killMode();
        d dVar2 = new d(this.o.getContext(), aVar);
        if (!dVar2.dispatchOnCreate()) {
            return null;
        }
        this.v = dVar2;
        dVar2.invalidate();
        this.o.initForMode(dVar2);
        animateToMode(true);
        return dVar2;
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, int i) {
        addTab(fVar, i, this.r.isEmpty());
    }

    @Override // androidx.appcompat.app.a
    public void setHomeActionContentDescription(int i) {
        this.n.setNavigationContentDescription(i);
    }

    @Override // androidx.appcompat.app.a
    public void setHomeAsUpIndicator(int i) {
        this.n.setNavigationIcon(i);
    }

    @Override // androidx.appcompat.app.a
    public void setIcon(Drawable drawable) {
        this.n.setIcon(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setLogo(Drawable drawable) {
        this.n.setLogo(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void setSubtitle(CharSequence charSequence) {
        this.n.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void setTitle(CharSequence charSequence) {
        this.n.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, boolean z) {
        ensureTabsExist();
        this.q.addTab(fVar, z);
        configureTab(fVar, this.r.size());
        if (z) {
            selectTab(fVar);
        }
    }

    @Override // androidx.appcompat.app.a
    public void setDisplayOptions(int i, int i2) {
        int displayOptions = this.n.getDisplayOptions();
        if ((i2 & 4) != 0) {
            this.u = true;
        }
        this.n.setDisplayOptions((i & i2) | ((~i2) & displayOptions));
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(View view) {
        this.n.setCustomView(view);
    }

    @Override // androidx.appcompat.app.a
    public void setCustomView(View view, androidx.appcompat.app.a.b bVar) {
        view.setLayoutParams(bVar);
        this.n.setCustomView(view);
    }

    @Override // androidx.appcompat.app.a
    public void addTab(androidx.appcompat.app.a.f fVar, int i, boolean z) {
        ensureTabsExist();
        this.q.addTab(fVar, i, z);
        configureTab(fVar, i);
        if (z) {
            selectTab(fVar);
        }
    }

    public i(Dialog dialog) {
        init(dialog.getWindow().getDecorView());
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public i(View view) {
        init(view);
    }
}
