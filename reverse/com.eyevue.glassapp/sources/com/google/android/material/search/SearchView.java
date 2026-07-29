package com.google.android.material.search;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import defpackage.ej9;
import defpackage.ey2;
import defpackage.fpd;
import defpackage.j7g;
import defpackage.jba;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lj4;
import defpackage.mi4;
import defpackage.nrf;
import defpackage.pkb;
import defpackage.qnf;
import defpackage.r20;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ueg;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vth;
import defpackage.wp9;
import defpackage.xd5;
import defpackage.yp4;
import defpackage.ztf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b {
    public static final long s1 = 100;
    public static final int t1 = R.style.Widget_Material3_SearchView;
    public final Toolbar C;
    public final TextView F;
    public final EditText H;
    public final ImageButton L;
    public final View M;
    public final TouchObserverFrameLayout N;
    public final boolean Q;
    public final View a;
    public final ClippableRoundedCornerLayout b;
    public final View c;
    public final View d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final com.google.android.material.search.b g1;
    public final yp4 h1;
    public final Set<b> i1;

    @l1b
    public SearchBar j1;
    public int k1;
    public boolean l1;
    public final MaterialToolbar m;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public boolean p1;

    @kya
    public c q1;
    public Map<View, Integer> r1;

    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        public Behavior(@kya Context context, @l1b AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(@kya CoordinatorLayout coordinatorLayout, @kya SearchView searchView, @kya View view) {
            if (searchView.isSetupWithSearchBar() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;
        public int b;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcel parcel, @l1b ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readString();
            this.b = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.L.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    public interface b {
        void onStateChanged(@kya SearchView searchView, @kya c cVar, @kya c cVar2);
    }

    public enum c {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(@kya Context context) {
        this(context, null);
    }

    @l1b
    private Window getActivityWindow() {
        Activity activity = ey2.getActivity(getContext());
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.j1;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    @v1d
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier(ztf.d, "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private boolean isNavigationIconDrawerArrowDrawable(@kya Toolbar toolbar) {
        return mi4.unwrap(toolbar.getNavigationIcon()) instanceof lj4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearFocusAndHideKeyboard$9() {
        this.H.clearFocus();
        SearchBar searchBar = this.j1;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        jjh.hideKeyboard(this.H, this.o1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestFocusAndShowKeyboard$8() {
        if (this.H.requestFocus()) {
            this.H.sendAccessibilityEvent(8);
        }
        jjh.showKeyboard(this.H, this.o1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpBackButton$1(View view) {
        hide();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpClearButton$2(View view) {
        clearText();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$setUpContentOnTouchListener$3(View view, MotionEvent motionEvent) {
        if (!k()) {
            return false;
        }
        clearFocusAndHideKeyboard();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ vth lambda$setUpDividerInsetListener$6(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, View view, vth vthVar) {
        marginLayoutParams.leftMargin = i + vthVar.getSystemWindowInsetLeft();
        marginLayoutParams.rightMargin = i2 + vthVar.getSystemWindowInsetRight();
        return vthVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$setUpRootView$0(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ vth lambda$setUpStatusBarSpacerInsetListener$5(View view, vth vthVar) {
        int systemWindowInsetTop = vthVar.getSystemWindowInsetTop();
        setUpStatusBarSpacer(systemWindowInsetTop);
        if (!this.p1) {
            setStatusBarSpacerEnabledInternal(systemWindowInsetTop > 0);
        }
        return vthVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ vth lambda$setUpToolbarInsetListener$4(View view, vth vthVar, jjh.f fVar) {
        boolean zIsLayoutRtl = jjh.isLayoutRtl(this.m);
        this.m.setPadding((zIsLayoutRtl ? fVar.c : fVar.a) + vthVar.getSystemWindowInsetLeft(), fVar.b, (zIsLayoutRtl ? fVar.a : fVar.c) + vthVar.getSystemWindowInsetRight(), fVar.d);
        return vthVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupWithSearchBar$7(View view) {
        show();
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.d.setVisibility(z ? 0 : 8);
    }

    private void setUpBackButton(boolean z, boolean z2) {
        if (z2) {
            this.m.setNavigationIcon((Drawable) null);
            return;
        }
        this.m.setNavigationOnClickListener(new View.OnClickListener() { // from class: nae
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setUpBackButton$1(view);
            }
        });
        if (z) {
            lj4 lj4Var = new lj4(getContext());
            lj4Var.setColor(ej9.getColor(this, R.attr.colorOnSurface));
            this.m.setNavigationIcon(lj4Var);
        }
    }

    private void setUpBackgroundViewElevationOverlay() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    private void setUpClearButton() {
        this.L.setOnClickListener(new View.OnClickListener() { // from class: pae
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setUpClearButton$2(view);
            }
        });
        this.H.addTextChangedListener(new a());
    }

    @nrf({"ClickableViewAccessibility"})
    private void setUpContentOnTouchListener() {
        this.N.setOnTouchListener(new View.OnTouchListener() { // from class: mae
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.a.lambda$setUpContentOnTouchListener$3(view, motionEvent);
            }
        });
    }

    private void setUpDividerInsetListener() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
        final int i = marginLayoutParams.leftMargin;
        final int i2 = marginLayoutParams.rightMargin;
        vfh.setOnApplyWindowInsetsListener(this.M, new pkb() { // from class: gae
            @Override // defpackage.pkb
            public final vth onApplyWindowInsets(View view, vth vthVar) {
                return SearchView.lambda$setUpDividerInsetListener$6(marginLayoutParams, i, i2, view, vthVar);
            }
        });
    }

    private void setUpEditText(@qnf int i, String str, String str2) {
        if (i != -1) {
            j7g.setTextAppearance(this.H, i);
        }
        this.H.setText(str);
        this.H.setHint(str2);
    }

    private void setUpHeaderLayout(int i) {
        if (i != -1) {
            addHeaderView(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.e, false));
        }
    }

    private void setUpInsetListeners() {
        setUpToolbarInsetListener();
        setUpDividerInsetListener();
        setUpStatusBarSpacerInsetListener();
    }

    @nrf({"ClickableViewAccessibility"})
    private void setUpRootView() {
        this.b.setOnTouchListener(new View.OnTouchListener() { // from class: lae
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.lambda$setUpRootView$0(view, motionEvent);
            }
        });
    }

    private void setUpStatusBarSpacer(@v1d int i) {
        if (this.d.getLayoutParams().height != i) {
            this.d.getLayoutParams().height = i;
            this.d.requestLayout();
        }
    }

    private void setUpStatusBarSpacerInsetListener() {
        setUpStatusBarSpacer(getStatusBarHeight());
        vfh.setOnApplyWindowInsetsListener(this.d, new pkb() { // from class: jae
            @Override // defpackage.pkb
            public final vth onApplyWindowInsets(View view, vth vthVar) {
                return this.a.lambda$setUpStatusBarSpacerInsetListener$5(view, vthVar);
            }
        });
    }

    private void setUpToolbarInsetListener() {
        jjh.doOnApplyWindowInsets(this.m, new jjh.e() { // from class: iae
            @Override // jjh.e
            public final vth onApplyWindowInsets(View view, vth vthVar, jjh.f fVar) {
                return this.a.lambda$setUpToolbarInsetListener$4(view, vthVar, fVar);
            }
        });
    }

    @nrf({"InlinedApi"})
    private void updateChildImportantForAccessibility(ViewGroup viewGroup, boolean z) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this) {
                if (childAt.findViewById(this.b.getId()) != null) {
                    updateChildImportantForAccessibility((ViewGroup) childAt, z);
                } else if (z) {
                    this.r1.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    vfh.setImportantForAccessibility(childAt, 4);
                } else {
                    Map<View, Integer> map = this.r1;
                    if (map != null && map.containsKey(childAt)) {
                        vfh.setImportantForAccessibility(childAt, this.r1.get(childAt).intValue());
                    }
                }
            }
        }
    }

    private void updateNavigationIconIfNeeded() {
        MaterialToolbar materialToolbar = this.m;
        if (materialToolbar == null || isNavigationIconDrawerArrowDrawable(materialToolbar)) {
            return;
        }
        int i = R.drawable.ic_arrow_back_black_24;
        if (this.j1 == null) {
            this.m.setNavigationIcon(i);
            return;
        }
        Drawable drawableWrap = mi4.wrap(r20.getDrawable(getContext(), i).mutate());
        if (this.m.getNavigationIconTint() != null) {
            mi4.setTint(drawableWrap, this.m.getNavigationIconTint().intValue());
        }
        this.m.setNavigationIcon(new xd5(this.j1.getNavigationIcon(), drawableWrap));
        updateNavigationIconProgressIfNeeded();
    }

    private void updateNavigationIconProgressIfNeeded() {
        ImageButton navigationIconButton = ueg.getNavigationIconButton(this.m);
        if (navigationIconButton == null) {
            return;
        }
        int i = this.b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableUnwrap = mi4.unwrap(navigationIconButton.getDrawable());
        if (drawableUnwrap instanceof lj4) {
            ((lj4) drawableUnwrap).setProgress(i);
        }
        if (drawableUnwrap instanceof xd5) {
            ((xd5) drawableUnwrap).setProgress(i);
        }
    }

    public void addHeaderView(@kya View view) {
        this.e.addView(view);
        this.e.setVisibility(0);
    }

    public void addTransitionListener(@kya b bVar) {
        this.i1.add(bVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.Q) {
            this.N.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    public void clearFocusAndHideKeyboard() {
        this.H.post(new Runnable() { // from class: oae
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$clearFocusAndHideKeyboard$9();
            }
        });
    }

    public void clearText() {
        this.H.setText("");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @kya
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    @kya
    public c getCurrentTransitionState() {
        return this.q1;
    }

    @kya
    public EditText getEditText() {
        return this.H;
    }

    @l1b
    public CharSequence getHint() {
        return this.H.getHint();
    }

    @kya
    public TextView getSearchPrefix() {
        return this.F;
    }

    @l1b
    public CharSequence getSearchPrefixText() {
        return this.F.getText();
    }

    @nrf({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.k1;
    }

    @l1b
    @nrf({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.H.getText();
    }

    @kya
    public Toolbar getToolbar() {
        return this.m;
    }

    public void hide() {
        if (this.q1.equals(c.HIDDEN) || this.q1.equals(c.HIDING)) {
            return;
        }
        this.g1.j();
        setModalForAccessibility(false);
    }

    public void inflateMenu(@jba int i) {
        this.m.inflateMenu(i);
    }

    public boolean isAnimatedNavigationIcon() {
        return this.l1;
    }

    public boolean isAutoShowKeyboard() {
        return this.n1;
    }

    public boolean isMenuItemsAnimated() {
        return this.m1;
    }

    public boolean isSetupWithSearchBar() {
        return this.j1 != null;
    }

    public boolean isShowing() {
        return this.q1.equals(c.SHOWN) || this.q1.equals(c.SHOWING);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isUseWindowInsetsController() {
        return this.o1;
    }

    public boolean k() {
        return this.k1 == 48;
    }

    public void l() {
        if (this.n1) {
            requestFocusAndShowKeyboard();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        updateSoftInputMode();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.a);
        setVisible(savedState.b == 0);
    }

    @Override // android.view.View
    @kya
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.a = text == null ? null : text.toString();
        savedState.b = this.b.getVisibility();
        return savedState;
    }

    public void removeAllHeaderViews() {
        this.e.removeAllViews();
        this.e.setVisibility(8);
    }

    public void removeHeaderView(@kya View view) {
        this.e.removeView(view);
        if (this.e.getChildCount() == 0) {
            this.e.setVisibility(8);
        }
    }

    public void removeTransitionListener(@kya b bVar) {
        this.i1.remove(bVar);
    }

    public void requestFocusAndShowKeyboard() {
        this.H.postDelayed(new Runnable() { // from class: hae
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$requestFocusAndShowKeyboard$8();
            }
        }, 100L);
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.l1 = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.n1 = z;
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(@l1b CharSequence charSequence) {
        this.H.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.m1 = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.r1 = new HashMap(viewGroup.getChildCount());
        }
        updateChildImportantForAccessibility(viewGroup, z);
        if (z) {
            return;
        }
        this.r1 = null;
    }

    public void setOnMenuItemClickListener(@l1b Toolbar.h hVar) {
        this.m.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(@l1b CharSequence charSequence) {
        this.F.setText(charSequence);
        this.F.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setStatusBarSpacerEnabled(boolean z) {
        this.p1 = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    @nrf({"KotlinPropertyAccess"})
    public void setText(@l1b CharSequence charSequence) {
        this.H.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.m.setTouchscreenBlocksFocus(z);
    }

    public void setTransitionState(@kya c cVar) {
        if (this.q1.equals(cVar)) {
            return;
        }
        c cVar2 = this.q1;
        this.q1 = cVar;
        Iterator it = new LinkedHashSet(this.i1).iterator();
        while (it.hasNext()) {
            ((b) it.next()).onStateChanged(this, cVar2, cVar);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setUseWindowInsetsController(boolean z) {
        this.o1 = z;
    }

    public void setVisible(boolean z) {
        boolean z2 = this.b.getVisibility() == 0;
        this.b.setVisibility(z ? 0 : 8);
        updateNavigationIconProgressIfNeeded();
        if (z2 != z) {
            setModalForAccessibility(z);
        }
        setTransitionState(z ? c.SHOWN : c.HIDDEN);
    }

    public void setupWithSearchBar(@l1b SearchBar searchBar) {
        this.j1 = searchBar;
        this.g1.k(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: kae
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$setupWithSearchBar$7(view);
                }
            });
        }
        updateNavigationIconIfNeeded();
        setUpBackgroundViewElevationOverlay();
    }

    public void show() {
        if (this.q1.equals(c.SHOWN) || this.q1.equals(c.SHOWING)) {
            return;
        }
        this.g1.l();
        setModalForAccessibility(true);
    }

    public void updateSoftInputMode() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.k1 = activityWindow.getAttributes().softInputMode;
        }
    }

    public SearchView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        yp4 yp4Var = this.h1;
        if (yp4Var == null || this.c == null) {
            return;
        }
        this.c.setBackgroundColor(yp4Var.compositeOverlayWithThemeSurfaceColorIfNeeded(f));
    }

    public void setHint(@tkf int i) {
        this.H.setHint(i);
    }

    public void setText(@tkf int i) {
        this.H.setText(i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = t1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.i1 = new LinkedHashSet();
        this.k1 = 16;
        this.q1 = c.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.SearchView, i, i2, new int[0]);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SearchView_headerLayout, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SearchView_android_textAppearance, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.SearchView_android_text);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.SearchView_android_hint);
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.SearchView_searchPrefixText);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchView_useDrawerArrowDrawable, false);
        this.l1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchView_animateNavigationIcon, true);
        this.m1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchView_animateMenuItems, true);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchView_hideNavigationIcon, false);
        this.n1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchView_autoShowKeyboard, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.Q = true;
        this.a = findViewById(R.id.search_view_scrim);
        this.b = (ClippableRoundedCornerLayout) findViewById(R.id.search_view_root);
        this.c = findViewById(R.id.search_view_background);
        this.d = findViewById(R.id.search_view_status_bar_spacer);
        this.e = (FrameLayout) findViewById(R.id.search_view_header_container);
        this.f = (FrameLayout) findViewById(R.id.search_view_toolbar_container);
        this.m = (MaterialToolbar) findViewById(R.id.search_view_toolbar);
        this.C = (Toolbar) findViewById(R.id.search_view_dummy_toolbar);
        this.F = (TextView) findViewById(R.id.search_view_search_prefix);
        this.H = (EditText) findViewById(R.id.search_view_edit_text);
        this.L = (ImageButton) findViewById(R.id.search_view_clear_button);
        this.M = findViewById(R.id.search_view_divider);
        this.N = (TouchObserverFrameLayout) findViewById(R.id.search_view_content_container);
        this.g1 = new com.google.android.material.search.b(this);
        this.h1 = new yp4(context2);
        setUpRootView();
        setUpBackgroundViewElevationOverlay();
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        setUpEditText(resourceId2, string, string2);
        setUpBackButton(z, z2);
        setUpClearButton();
        setUpContentOnTouchListener();
        setUpInsetListeners();
    }
}
