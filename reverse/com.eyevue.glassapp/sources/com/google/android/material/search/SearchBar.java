package com.google.android.material.search;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.a64;
import defpackage.ej9;
import defpackage.j6;
import defpackage.j7g;
import defpackage.jba;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.mpe;
import defpackage.qnf;
import defpackage.r20;
import defpackage.rp9;
import defpackage.sg9;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ueg;
import defpackage.vfh;
import defpackage.vn1;
import defpackage.wp9;

/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {
    public static final int c2 = R.style.Widget_Material3_SearchBar;
    public static final int d2 = 53;
    public static final String e2 = "http://schemas.android.com/apk/res-auto";
    public final TextView N1;
    public final boolean O1;
    public final boolean P1;
    public final com.google.android.material.search.a Q1;
    public final Drawable R1;
    public final boolean S1;
    public final boolean T1;

    @l1b
    public View U1;

    @l1b
    public Integer V1;

    @l1b
    public Drawable W1;
    public int X1;
    public boolean Y1;
    public rp9 Z1;

    @l1b
    public final AccessibilityManager a2;
    public final j6.e b2;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;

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
        }

        public SavedState(Parcel parcel, @l1b ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            j6.addTouchExplorationStateChangeListener(SearchBar.this.a2, SearchBar.this.b2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            j6.removeTouchExplorationStateChangeListener(SearchBar.this.a2, SearchBar.this.b2);
        }
    }

    public static abstract class b {
        public void onAnimationEnd() {
        }

        public void onAnimationStart() {
        }
    }

    public SearchBar(@kya Context context) {
        this(context, null);
    }

    private int defaultIfZero(int i, int i2) {
        return i == 0 ? i2 : i;
    }

    private ColorStateList getCompatBackgroundColorStateList(@m92 int i, @m92 int i2) {
        int[][] iArr = {new int[]{16842919}, new int[]{android.R.attr.state_focused}, new int[0]};
        int iLayer = ej9.layer(i, i2);
        return new ColorStateList(iArr, new int[]{iLayer, iLayer, i});
    }

    private void initBackground(mpe mpeVar, float f, float f2, @m92 int i) {
        rp9 rp9Var = new rp9(mpeVar);
        this.Z1 = rp9Var;
        rp9Var.initializeElevationOverlay(getContext());
        this.Z1.setElevation(f);
        if (f2 >= 0.0f) {
            this.Z1.setStroke(f2, i);
        }
        int color = ej9.getColor(this, R.attr.colorSurface);
        int color2 = ej9.getColor(this, R.attr.colorControlHighlight);
        this.Z1.setFillColor(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(color2);
        rp9 rp9Var2 = this.Z1;
        vfh.setBackground(this, new RippleDrawable(colorStateListValueOf, rp9Var2, rp9Var2));
    }

    private void initNavigationIcon() {
        setNavigationIcon(getNavigationIcon() == null ? this.R1 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    private void initTextView(@qnf int i, String str, String str2) {
        if (i != -1) {
            j7g.setTextAppearance(this.N1, i);
        }
        setText(str);
        setHint(str2);
        if (getNavigationIcon() == null) {
            sg9.setMarginStart((ViewGroup.MarginLayoutParams) this.N1.getLayoutParams(), getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(boolean z) {
        setFocusableInTouchMode(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOnLoadAnimation$1() {
        this.Q1.t(this);
    }

    private void layoutCenterView() {
        View view = this.U1;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i = measuredWidth2 + measuredWidth;
        int measuredHeight = this.U1.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        layoutChild(this.U1, measuredWidth2, measuredHeight2, i, measuredHeight2 + measuredHeight);
    }

    private void layoutChild(View view, int i, int i2, int i3, int i4) {
        if (vfh.getLayoutDirection(this) == 1) {
            view.layout(getMeasuredWidth() - i3, i2, getMeasuredWidth() - i, i4);
        } else {
            view.layout(i, i2, i3, i4);
        }
    }

    @l1b
    private Drawable maybeTintNavigationIcon(@l1b Drawable drawable) {
        int color;
        if (!this.S1 || drawable == null) {
            return drawable;
        }
        Integer num = this.V1;
        if (num != null) {
            color = num.intValue();
        } else {
            color = ej9.getColor(this, drawable == this.R1 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface);
        }
        Drawable drawableWrap = mi4.wrap(drawable.mutate());
        mi4.setTint(drawableWrap, color);
        return drawableWrap;
    }

    private void measureCenterView(int i, int i2) {
        View view = this.U1;
        if (view != null) {
            view.measure(i, i2);
        }
    }

    private void setDefaultMargins() {
        if (this.P1 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_vertical);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = defaultIfZero(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = defaultIfZero(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = defaultIfZero(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = defaultIfZero(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton navigationIconButton = ueg.getNavigationIconButton(this);
        if (navigationIconButton == null) {
            return;
        }
        navigationIconButton.setClickable(!z);
        navigationIconButton.setFocusable(!z);
        Drawable background = navigationIconButton.getBackground();
        if (background != null) {
            this.W1 = background;
        }
        navigationIconButton.setBackgroundDrawable(z ? null : this.W1);
    }

    private void setOrClearDefaultScrollFlags() {
        if (getLayoutParams() instanceof AppBarLayout.e) {
            AppBarLayout.e eVar = (AppBarLayout.e) getLayoutParams();
            if (this.Y1) {
                if (eVar.getScrollFlags() == 0) {
                    eVar.setScrollFlags(53);
                }
            } else if (eVar.getScrollFlags() == 53) {
                eVar.setScrollFlags(0);
            }
        }
    }

    private void setupTouchExplorationStateChangeListener() {
        AccessibilityManager accessibilityManager = this.a2;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.a2.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new a());
        }
    }

    private void validateAttributes(@l1b AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", CommonWebViewActivity.N) != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    public void addCollapseAnimationListener(@kya AnimatorListenerAdapter animatorListenerAdapter) {
        this.Q1.h(animatorListenerAdapter);
    }

    public void addExpandAnimationListener(@kya AnimatorListenerAdapter animatorListenerAdapter) {
        this.Q1.i(animatorListenerAdapter);
    }

    public void addOnLoadAnimationCallback(@kya b bVar) {
        this.Q1.j(bVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.O1 && this.U1 == null && !(view instanceof ActionMenuView)) {
            this.U1 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i, layoutParams);
    }

    public void clearText() {
        this.N1.setText("");
    }

    @vn1
    public boolean collapse(@kya View view) {
        return collapse(view, null);
    }

    @vn1
    public boolean expand(@kya View view) {
        return expand(view, null);
    }

    @l1b
    public View getCenterView() {
        return this.U1;
    }

    public float getCompatElevation() {
        rp9 rp9Var = this.Z1;
        return rp9Var != null ? rp9Var.getElevation() : vfh.getElevation(this);
    }

    public float getCornerSize() {
        return this.Z1.getTopLeftCornerResolvedSize();
    }

    @l1b
    public CharSequence getHint() {
        return this.N1.getHint();
    }

    public int getMenuResId() {
        return this.X1;
    }

    @m92
    public int getStrokeColor() {
        return this.Z1.getStrokeColor().getDefaultColor();
    }

    @a64
    public float getStrokeWidth() {
        return this.Z1.getStrokeWidth();
    }

    @l1b
    public CharSequence getText() {
        return this.N1.getText();
    }

    @kya
    public TextView getTextView() {
        return this.N1;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void inflateMenu(@jba int i) {
        super.inflateMenu(i);
        this.X1 = i;
    }

    public boolean isCollapsing() {
        return this.Q1.k();
    }

    public boolean isDefaultScrollFlagsEnabled() {
        return this.Y1;
    }

    public boolean isExpanding() {
        return this.Q1.l();
    }

    public boolean isOnLoadAnimationFadeInEnabled() {
        return this.Q1.m();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this, this.Z1);
        setDefaultMargins();
        setOrClearDefaultScrollFlags();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        layoutCenterView();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureCenterView(i, i2);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setText(savedState.a);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @kya
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.a = text == null ? null : text.toString();
        return savedState;
    }

    public boolean removeCollapseAnimationListener(@kya AnimatorListenerAdapter animatorListenerAdapter) {
        return this.Q1.n(animatorListenerAdapter);
    }

    public boolean removeExpandAnimationListener(@kya AnimatorListenerAdapter animatorListenerAdapter) {
        return this.Q1.o(animatorListenerAdapter);
    }

    public boolean removeOnLoadAnimationCallback(@kya b bVar) {
        return this.Q1.p(bVar);
    }

    public void setCenterView(@l1b View view) {
        View view2 = this.U1;
        if (view2 != null) {
            removeView(view2);
            this.U1 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.Y1 = z;
        setOrClearDefaultScrollFlags();
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f) {
        super.setElevation(f);
        rp9 rp9Var = this.Z1;
        if (rp9Var != null) {
            rp9Var.setElevation(f);
        }
    }

    public void setHint(@l1b CharSequence charSequence) {
        this.N1.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@l1b Drawable drawable) {
        super.setNavigationIcon(maybeTintNavigationIcon(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.T1) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.Q1.q(z);
    }

    public void setStrokeColor(@m92 int i) {
        if (getStrokeColor() != i) {
            this.Z1.setStrokeColor(ColorStateList.valueOf(i));
        }
    }

    public void setStrokeWidth(@a64 float f) {
        if (getStrokeWidth() != f) {
            this.Z1.setStrokeWidth(f);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@l1b CharSequence charSequence) {
        this.N1.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public void startOnLoadAnimation() {
        post(new Runnable() { // from class: v9e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startOnLoadAnimation$1();
            }
        });
    }

    public void stopOnLoadAnimation() {
        this.Q1.u(this);
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
        public boolean m;

        public ScrollingViewBehavior() {
            this.m = false;
        }

        private void setAppBarLayoutTransparent(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.setTargetElevation(0.0f);
        }

        @Override // defpackage.z57
        public boolean g() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya View view2) {
            boolean zOnDependentViewChanged = super.onDependentViewChanged(coordinatorLayout, view, view2);
            if (!this.m && (view2 instanceof AppBarLayout)) {
                this.m = true;
                setAppBarLayoutTransparent((AppBarLayout) view2);
            }
            return zOnDependentViewChanged;
        }

        public ScrollingViewBehavior(@kya Context context, @l1b AttributeSet attributeSet) {
            super(context, attributeSet);
            this.m = false;
        }
    }

    public SearchBar(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    @vn1
    public boolean collapse(@kya View view, @l1b AppBarLayout appBarLayout) {
        return collapse(view, appBarLayout, false);
    }

    @vn1
    public boolean expand(@kya View view, @l1b AppBarLayout appBarLayout) {
        return expand(view, appBarLayout, false);
    }

    public void setHint(@tkf int i) {
        this.N1.setHint(i);
    }

    public void setText(@tkf int i) {
        this.N1.setText(i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = c2;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.X1 = -1;
        this.b2 = new j6.e() { // from class: w9e
            @Override // j6.e
            public final void onTouchExplorationStateChanged(boolean z) {
                this.a.lambda$new$0(z);
            }
        };
        Context context2 = getContext();
        validateAttributes(attributeSet);
        this.R1 = r20.getDrawable(context2, R.drawable.ic_search_black_24);
        this.Q1 = new com.google.android.material.search.a();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.SearchBar, i, i2, new int[0]);
        mpe mpeVarBuild = mpe.builder(context2, attributeSet, i, i2).build();
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.SearchBar_elevation, 0.0f);
        this.P1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchBar_defaultMarginsEnabled, true);
        this.Y1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchBar_defaultScrollFlagsEnabled, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchBar_hideNavigationIcon, false);
        this.T1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchBar_forceDefaultNavigationOnClickListener, false);
        this.S1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SearchBar_tintNavigationIcon, true);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SearchBar_navigationIconTint)) {
            this.V1 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.SearchBar_navigationIconTint, -1));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SearchBar_android_textAppearance, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.SearchBar_android_text);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.SearchBar_android_hint);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.SearchBar_strokeWidth, -1.0f);
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.SearchBar_strokeColor, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (!z) {
            initNavigationIcon();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.O1 = true;
        this.N1 = (TextView) findViewById(R.id.search_bar_text_view);
        vfh.setElevation(this, dimension);
        initTextView(resourceId, string, string2);
        initBackground(mpeVarBuild, dimension, dimension2, color);
        this.a2 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setupTouchExplorationStateChangeListener();
    }

    @vn1
    public boolean collapse(@kya View view, @l1b AppBarLayout appBarLayout, boolean z) {
        if ((view.getVisibility() != 0 || isCollapsing()) && !isExpanding()) {
            return false;
        }
        this.Q1.r(this, view, appBarLayout, z);
        return true;
    }

    @vn1
    public boolean expand(@kya View view, @l1b AppBarLayout appBarLayout, boolean z) {
        if ((view.getVisibility() == 0 || isExpanding()) && !isCollapsing()) {
            return false;
        }
        this.Q1.s(this, view, appBarLayout, z);
        return true;
    }
}
