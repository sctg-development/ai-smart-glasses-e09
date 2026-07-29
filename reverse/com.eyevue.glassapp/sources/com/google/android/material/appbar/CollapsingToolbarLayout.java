package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.R;
import defpackage.a52;
import defpackage.agf;
import defpackage.c04;
import defpackage.fpd;
import defpackage.gx2;
import defpackage.hq9;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.nu7;
import defpackage.pkb;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.qy;
import defpackage.smd;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.vfh;
import defpackage.vth;
import defpackage.w3b;
import defpackage.wja;
import defpackage.wp9;
import defpackage.xhh;
import defpackage.yp4;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public static final int A1 = 1;
    public static final int x1 = R.style.Widget_Design_CollapsingToolbar;
    public static final int y1 = 600;
    public static final int z1 = 0;
    public int C;
    public int F;
    public final Rect H;

    @kya
    public final a52 L;

    @kya
    public final yp4 M;
    public boolean N;
    public boolean Q;
    public boolean a;
    public int b;

    @l1b
    public ViewGroup c;

    @l1b
    public View d;
    public View e;
    public int f;

    @l1b
    public Drawable g1;

    @l1b
    public Drawable h1;
    public int i1;
    public boolean j1;
    public ValueAnimator k1;
    public long l1;
    public int m;
    public final TimeInterpolator m1;
    public final TimeInterpolator n1;
    public int o1;
    public AppBarLayout.g p1;
    public int q1;
    public int r1;

    @l1b
    public vth s1;
    public int t1;
    public boolean u1;
    public int v1;
    public boolean w1;

    public class a implements pkb {
        public a() {
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, @kya vth vthVar) {
            return CollapsingToolbarLayout.this.e(vthVar);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public class d implements AppBarLayout.g {
        public d() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.g, com.google.android.material.appbar.AppBarLayout.b
        public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.q1 = i;
            vth vthVar = collapsingToolbarLayout.s1;
            int systemWindowInsetTop = vthVar != null ? vthVar.getSystemWindowInsetTop() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                c cVar = (c) childAt.getLayoutParams();
                xhh xhhVarD = CollapsingToolbarLayout.d(childAt);
                int i3 = cVar.a;
                if (i3 == 1) {
                    xhhVarD.setTopAndBottomOffset(hq9.clamp(-i, 0, CollapsingToolbarLayout.this.c(childAt)));
                } else if (i3 == 2) {
                    xhhVarD.setTopAndBottomOffset(Math.round((-i) * cVar.b));
                }
            }
            CollapsingToolbarLayout.this.f();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.h1 != null && systemWindowInsetTop > 0) {
                vfh.postInvalidateOnAnimation(collapsingToolbarLayout2);
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int minimumHeight = (height - vfh.getMinimumHeight(CollapsingToolbarLayout.this)) - systemWindowInsetTop;
            float f = minimumHeight;
            CollapsingToolbarLayout.this.L.setFadeModeStartFraction(Math.min(1.0f, (height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.L.setCurrentOffsetY(collapsingToolbarLayout3.q1 + minimumHeight);
            CollapsingToolbarLayout.this.L.setExpansionFraction(Math.abs(i) / f);
        }
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public interface e extends agf {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public CollapsingToolbarLayout(@kya Context context) {
        this(context, null);
    }

    private void animateScrim(int i) {
        ensureToolbar();
        ValueAnimator valueAnimator = this.k1;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.k1 = valueAnimator2;
            valueAnimator2.setInterpolator(i > this.i1 ? this.m1 : this.n1);
            this.k1.addUpdateListener(new b());
        } else if (valueAnimator.isRunning()) {
            this.k1.cancel();
        }
        this.k1.setDuration(this.l1);
        this.k1.setIntValues(this.i1, i);
        this.k1.start();
    }

    private TextUtils.TruncateAt convertEllipsizeToTruncateAt(int i) {
        if (i == 0) {
            return TextUtils.TruncateAt.START;
        }
        if (i != 1) {
            return i != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
        }
        return TextUtils.TruncateAt.MIDDLE;
    }

    @kya
    public static xhh d(@kya View view) {
        xhh xhhVar = (xhh) view.getTag(R.id.view_offset_helper);
        if (xhhVar != null) {
            return xhhVar;
        }
        xhh xhhVar2 = new xhh(view);
        view.setTag(R.id.view_offset_helper, xhhVar2);
        return xhhVar2;
    }

    private void disableLiftOnScrollIfNeeded(AppBarLayout appBarLayout) {
        if (isTitleCollapseFadeMode()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    private void ensureToolbar() {
        if (this.a) {
            ViewGroup viewGroup = null;
            this.c = null;
            this.d = null;
            int i = this.b;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.c = viewGroup2;
                if (viewGroup2 != null) {
                    this.d = findDirectChild(viewGroup2);
                }
            }
            if (this.c == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (isToolbar(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.c = viewGroup;
            }
            updateDummyView();
            this.a = false;
        }
    }

    @kya
    private View findDirectChild(@kya View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private static int getHeightWithMargins(@kya View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private static CharSequence getToolbarTitle(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    private boolean isTitleCollapseFadeMode() {
        return this.r1 == 1;
    }

    private static boolean isToolbar(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean isToolbarChild(View view) {
        View view2 = this.d;
        if (view2 == null || view2 == this) {
            if (view != this.c) {
                return false;
            }
        } else if (view != view2) {
            return false;
        }
        return true;
    }

    private void updateCollapsedBounds(boolean z) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.d;
        if (view == null) {
            view = this.c;
        }
        int iC = c(view);
        c04.getDescendantRect(this, this.e, this.H);
        ViewGroup viewGroup = this.c;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        a52 a52Var = this.L;
        Rect rect = this.H;
        int i = rect.left + (z ? titleMarginEnd : titleMarginStart);
        int i2 = rect.top + iC + titleMarginTop;
        int i3 = rect.right;
        if (!z) {
            titleMarginStart = titleMarginEnd;
        }
        a52Var.setCollapsedBounds(i, i2, i3 - titleMarginStart, (rect.bottom + iC) - titleMarginBottom);
    }

    private void updateContentDescriptionFromTitle() {
        setContentDescription(getTitle());
    }

    private void updateContentScrimBounds(@kya Drawable drawable, int i, int i2) {
        updateContentScrimBounds(drawable, this.c, i, i2);
    }

    private void updateDummyView() {
        View view;
        if (!this.N && (view = this.e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.e);
            }
        }
        if (!this.N || this.c == null) {
            return;
        }
        if (this.e == null) {
            this.e = new View(getContext());
        }
        if (this.e.getParent() == null) {
            this.c.addView(this.e, -1, -1);
        }
    }

    private void updateTextBounds(int i, int i2, int i3, int i4, boolean z) {
        View view;
        if (!this.N || (view = this.e) == null) {
            return;
        }
        boolean z2 = vfh.isAttachedToWindow(view) && this.e.getVisibility() == 0;
        this.Q = z2;
        if (z2 || z) {
            boolean z3 = vfh.getLayoutDirection(this) == 1;
            updateCollapsedBounds(z3);
            this.L.setExpandedBounds(z3 ? this.C : this.f, this.H.top + this.m, (i3 - i) - (z3 ? this.f : this.C), (i4 - i2) - this.F);
            this.L.recalculate(z);
        }
    }

    private void updateTitleFromToolbarIfNeeded() {
        if (this.c != null && this.N && TextUtils.isEmpty(this.L.getText())) {
            setTitle(getToolbarTitle(this.c));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        return new c(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new c(layoutParams);
    }

    public final int c(@kya View view) {
        return ((getHeight() - d(view).getLayoutTop()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((c) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public void draw(@kya Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        ensureToolbar();
        if (this.c == null && (drawable = this.g1) != null && this.i1 > 0) {
            drawable.mutate().setAlpha(this.i1);
            this.g1.draw(canvas);
        }
        if (this.N && this.Q) {
            if (this.c == null || this.g1 == null || this.i1 <= 0 || !isTitleCollapseFadeMode() || this.L.getExpansionFraction() >= this.L.getFadeModeThresholdFraction()) {
                this.L.draw(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.g1.getBounds(), Region.Op.DIFFERENCE);
                this.L.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.h1 == null || this.i1 <= 0) {
            return;
        }
        vth vthVar = this.s1;
        int systemWindowInsetTop = vthVar != null ? vthVar.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.h1.setBounds(0, -this.q1, getWidth(), systemWindowInsetTop - this.q1);
            this.h1.mutate().setAlpha(this.i1);
            this.h1.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.g1 == null || this.i1 <= 0 || !isToolbarChild(view)) {
            z = false;
        } else {
            updateContentScrimBounds(this.g1, view, getWidth(), getHeight());
            this.g1.mutate().setAlpha(this.i1);
            this.g1.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.h1;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.g1;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        a52 a52Var = this.L;
        if (a52Var != null) {
            state |= a52Var.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public vth e(@kya vth vthVar) {
        vth vthVar2 = vfh.getFitsSystemWindows(this) ? vthVar : null;
        if (!w3b.equals(this.s1, vthVar2)) {
            this.s1 = vthVar2;
            requestLayout();
        }
        return vthVar.consumeSystemWindowInsets();
    }

    public final void f() {
        if (this.g1 == null && this.h1 == null) {
            return;
        }
        setScrimsShown(getHeight() + this.q1 < getScrimVisibleHeightTrigger());
    }

    public int getCollapsedTitleGravity() {
        return this.L.getCollapsedTextGravity();
    }

    public float getCollapsedTitleTextSize() {
        return this.L.getCollapsedTextSize();
    }

    @kya
    public Typeface getCollapsedTitleTypeface() {
        return this.L.getCollapsedTypeface();
    }

    @l1b
    public Drawable getContentScrim() {
        return this.g1;
    }

    public int getExpandedTitleGravity() {
        return this.L.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.F;
    }

    public int getExpandedTitleMarginEnd() {
        return this.C;
    }

    public int getExpandedTitleMarginStart() {
        return this.f;
    }

    public int getExpandedTitleMarginTop() {
        return this.m;
    }

    public float getExpandedTitleTextSize() {
        return this.L.getExpandedTextSize();
    }

    @kya
    public Typeface getExpandedTitleTypeface() {
        return this.L.getExpandedTypeface();
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public int getHyphenationFrequency() {
        return this.L.getHyphenationFrequency();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getLineCount() {
        return this.L.getLineCount();
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public float getLineSpacingAdd() {
        return this.L.getLineSpacingAdd();
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public float getLineSpacingMultiplier() {
        return this.L.getLineSpacingMultiplier();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getMaxLines() {
        return this.L.getMaxLines();
    }

    public int getScrimAlpha() {
        return this.i1;
    }

    public long getScrimAnimationDuration() {
        return this.l1;
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.o1;
        if (i >= 0) {
            return i + this.t1 + this.v1;
        }
        vth vthVar = this.s1;
        int systemWindowInsetTop = vthVar != null ? vthVar.getSystemWindowInsetTop() : 0;
        int minimumHeight = vfh.getMinimumHeight(this);
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + systemWindowInsetTop, getHeight()) : getHeight() / 3;
    }

    @l1b
    public Drawable getStatusBarScrim() {
        return this.h1;
    }

    @l1b
    public CharSequence getTitle() {
        if (this.N) {
            return this.L.getText();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.r1;
    }

    @l1b
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.L.getPositionInterpolator();
    }

    @kya
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.L.getTitleTextEllipsize();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isExtraMultilineHeightEnabled() {
        return this.w1;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isForceApplySystemWindowInsetTop() {
        return this.u1;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.L.isRtlTextDirectionHeuristicsEnabled();
    }

    public boolean isTitleEnabled() {
        return this.N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            disableLiftOnScrollIfNeeded(appBarLayout);
            vfh.setFitsSystemWindows(this, vfh.getFitsSystemWindows(appBarLayout));
            if (this.p1 == null) {
                this.p1 = new d();
            }
            appBarLayout.addOnOffsetChangedListener(this.p1);
            vfh.requestApplyInsets(this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(@kya Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.L.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.g gVar = this.p1;
        if (gVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).removeOnOffsetChangedListener(gVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vth vthVar = this.s1;
        if (vthVar != null) {
            int systemWindowInsetTop = vthVar.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!vfh.getFitsSystemWindows(childAt) && childAt.getTop() < systemWindowInsetTop) {
                    vfh.offsetTopAndBottom(childAt, systemWindowInsetTop);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            d(getChildAt(i6)).b();
        }
        updateTextBounds(i, i2, i3, i4, false);
        updateTitleFromToolbarIfNeeded();
        f();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            d(getChildAt(i7)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ensureToolbar();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        vth vthVar = this.s1;
        int systemWindowInsetTop = vthVar != null ? vthVar.getSystemWindowInsetTop() : 0;
        if ((mode == 0 || this.u1) && systemWindowInsetTop > 0) {
            this.t1 = systemWindowInsetTop;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, 1073741824));
        }
        if (this.w1 && this.L.getMaxLines() > 1) {
            updateTitleFromToolbarIfNeeded();
            updateTextBounds(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int expandedLineCount = this.L.getExpandedLineCount();
            if (expandedLineCount > 1) {
                this.v1 = Math.round(this.L.getExpandedTextFullHeight()) * (expandedLineCount - 1);
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.v1, 1073741824));
            }
        }
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            View view = this.d;
            if (view == null || view == this) {
                setMinimumHeight(getHeightWithMargins(viewGroup));
            } else {
                setMinimumHeight(getHeightWithMargins(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.g1;
        if (drawable != null) {
            updateContentScrimBounds(drawable, i, i2);
        }
    }

    public void setCollapsedTitleGravity(int i) {
        this.L.setCollapsedTextGravity(i);
    }

    public void setCollapsedTitleTextAppearance(@qnf int i) {
        this.L.setCollapsedTextAppearance(i);
    }

    public void setCollapsedTitleTextColor(@m92 int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextSize(float f2) {
        this.L.setCollapsedTextSize(f2);
    }

    public void setCollapsedTitleTypeface(@l1b Typeface typeface) {
        this.L.setCollapsedTypeface(typeface);
    }

    public void setContentScrim(@l1b Drawable drawable) {
        Drawable drawable2 = this.g1;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.g1 = drawableMutate;
            if (drawableMutate != null) {
                updateContentScrimBounds(drawableMutate, getWidth(), getHeight());
                this.g1.setCallback(this);
                this.g1.setAlpha(this.i1);
            }
            vfh.postInvalidateOnAnimation(this);
        }
    }

    public void setContentScrimColor(@m92 int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(@ui4 int i) {
        setContentScrim(gx2.getDrawable(getContext(), i));
    }

    public void setExpandedTitleColor(@m92 int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleGravity(int i) {
        this.L.setExpandedTextGravity(i);
    }

    public void setExpandedTitleMargin(int i, int i2, int i3, int i4) {
        this.f = i;
        this.m = i2;
        this.C = i3;
        this.F = i4;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.F = i;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.C = i;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i) {
        this.f = i;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i) {
        this.m = i;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@qnf int i) {
        this.L.setExpandedTextAppearance(i);
    }

    public void setExpandedTitleTextColor(@kya ColorStateList colorStateList) {
        this.L.setExpandedTextColor(colorStateList);
    }

    public void setExpandedTitleTextSize(float f2) {
        this.L.setExpandedTextSize(f2);
    }

    public void setExpandedTitleTypeface(@l1b Typeface typeface) {
        this.L.setExpandedTypeface(typeface);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setExtraMultilineHeightEnabled(boolean z) {
        this.w1 = z;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setForceApplySystemWindowInsetTop(boolean z) {
        this.u1 = z;
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setHyphenationFrequency(int i) {
        this.L.setHyphenationFrequency(i);
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setLineSpacingAdd(float f2) {
        this.L.setLineSpacingAdd(f2);
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setLineSpacingMultiplier(@it5(from = 0.0d) float f2) {
        this.L.setLineSpacingMultiplier(f2);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setMaxLines(int i) {
        this.L.setMaxLines(i);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.L.setRtlTextDirectionHeuristicsEnabled(z);
    }

    public void setScrimAlpha(int i) {
        ViewGroup viewGroup;
        if (i != this.i1) {
            if (this.g1 != null && (viewGroup = this.c) != null) {
                vfh.postInvalidateOnAnimation(viewGroup);
            }
            this.i1 = i;
            vfh.postInvalidateOnAnimation(this);
        }
    }

    public void setScrimAnimationDuration(@nu7(from = 0) long j) {
        this.l1 = j;
    }

    public void setScrimVisibleHeightTrigger(@nu7(from = 0) int i) {
        if (this.o1 != i) {
            this.o1 = i;
            f();
        }
    }

    public void setScrimsShown(boolean z) {
        setScrimsShown(z, vfh.isLaidOut(this) && !isInEditMode());
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public void setStaticLayoutBuilderConfigurer(@l1b e eVar) {
        this.L.setStaticLayoutBuilderConfigurer(eVar);
    }

    public void setStatusBarScrim(@l1b Drawable drawable) {
        Drawable drawable2 = this.h1;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.h1 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.h1.setState(getDrawableState());
                }
                mi4.setLayoutDirection(this.h1, vfh.getLayoutDirection(this));
                this.h1.setVisible(getVisibility() == 0, false);
                this.h1.setCallback(this);
                this.h1.setAlpha(this.i1);
            }
            vfh.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarScrimColor(@m92 int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(@ui4 int i) {
        setStatusBarScrim(gx2.getDrawable(getContext(), i));
    }

    public void setTitle(@l1b CharSequence charSequence) {
        this.L.setText(charSequence);
        updateContentDescriptionFromTitle();
    }

    public void setTitleCollapseMode(int i) {
        this.r1 = i;
        boolean zIsTitleCollapseFadeMode = isTitleCollapseFadeMode();
        this.L.setFadeModeEnabled(zIsTitleCollapseFadeMode);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            disableLiftOnScrollIfNeeded((AppBarLayout) parent);
        }
        if (zIsTitleCollapseFadeMode && this.g1 == null) {
            setContentScrimColor(this.M.compositeOverlayWithThemeSurfaceColorIfNeeded(getResources().getDimension(R.dimen.design_appbar_elevation)));
        }
    }

    public void setTitleEllipsize(@kya TextUtils.TruncateAt truncateAt) {
        this.L.setTitleTextEllipsize(truncateAt);
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.N) {
            this.N = z;
            updateContentDescriptionFromTitle();
            updateDummyView();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@l1b TimeInterpolator timeInterpolator) {
        this.L.setPositionInterpolator(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.h1;
        if (drawable != null && drawable.isVisible() != z) {
            this.h1.setVisible(z, false);
        }
        Drawable drawable2 = this.g1;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.g1.setVisible(z, false);
    }

    @Override // android.view.View
    public boolean verifyDrawable(@kya Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.g1 || drawable == this.h1;
    }

    public CollapsingToolbarLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    private void updateContentScrimBounds(@kya Drawable drawable, @l1b View view, int i, int i2) {
        if (isTitleCollapseFadeMode() && view != null && this.N) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    public void setCollapsedTitleTextColor(@kya ColorStateList colorStateList) {
        this.L.setCollapsedTextColor(colorStateList);
    }

    public void setScrimsShown(boolean z, boolean z2) {
        if (this.j1 != z) {
            if (z2) {
                animateScrim(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.j1 = z;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = x1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.a = true;
        this.H = new Rect();
        this.o1 = -1;
        this.t1 = 0;
        this.v1 = 0;
        Context context2 = getContext();
        a52 a52Var = new a52(this);
        this.L = a52Var;
        a52Var.setTextSizeInterpolator(qy.e);
        a52Var.setRtlTextDirectionHeuristicsEnabled(false);
        this.M = new yp4(context2);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.CollapsingToolbarLayout, i, i2, new int[0]);
        a52Var.setExpandedTextGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        a52Var.setCollapsedTextGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.F = dimensionPixelSize;
        this.C = dimensionPixelSize;
        this.m = dimensionPixelSize;
        this.f = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.N = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(R.styleable.CollapsingToolbarLayout_title));
        a52Var.setExpandedTextAppearance(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        a52Var.setCollapsedTextAppearance(androidx.appcompat.R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            a52Var.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            a52Var.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_titleTextEllipsize)) {
            setTitleEllipsize(convertEllipsizeToTruncateAt(typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_titleTextEllipsize, -1)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_expandedTitleTextColor)) {
            a52Var.setExpandedTextColor(qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.CollapsingToolbarLayout_expandedTitleTextColor));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor)) {
            a52Var.setCollapsedTextColor(qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.CollapsingToolbarLayout_collapsedTitleTextColor));
        }
        this.o1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_maxLines)) {
            a52Var.setMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_maxLines, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CollapsingToolbarLayout_titlePositionInterpolator)) {
            a52Var.setPositionInterpolator(AnimationUtils.loadInterpolator(context2, typedArrayObtainStyledAttributes.getResourceId(R.styleable.CollapsingToolbarLayout_titlePositionInterpolator, 0)));
        }
        this.l1 = typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        this.m1 = wja.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, qy.c);
        this.n1 = wja.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, qy.d);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(R.styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(R.styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.u1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.w1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        vfh.setOnApplyWindowInsetsListener(this, new a());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public static class c extends FrameLayout.LayoutParams {
        public static final float c = 0.5f;
        public static final int d = 0;
        public static final int e = 1;
        public static final int f = 2;
        public int a;
        public float b;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CollapsingToolbarLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getInt(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            setParallaxMultiplier(typedArrayObtainStyledAttributes.getFloat(R.styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public int getCollapseMode() {
            return this.a;
        }

        public float getParallaxMultiplier() {
            return this.b;
        }

        public void setCollapseMode(int i) {
            this.a = i;
        }

        public void setParallaxMultiplier(float f2) {
            this.b = f2;
        }

        public c(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = 0.5f;
        }

        public c(int i, int i2, int i3) {
            super(i, i2, i3);
            this.a = 0;
            this.b = 0.5f;
        }

        public c(@kya ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
            this.b = 0.5f;
        }

        public c(@kya ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0;
            this.b = 0.5f;
        }

        @smd(19)
        public c(@kya FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
            this.b = 0.5f;
        }

        @smd(19)
        public c(@kya c cVar) {
            super((FrameLayout.LayoutParams) cVar);
            this.a = 0;
            this.b = 0.5f;
            this.a = cVar.a;
            this.b = cVar.b;
        }
    }
}
