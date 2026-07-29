package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.e;
import defpackage.fdg;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lih;
import defpackage.m;
import defpackage.mjh;
import defpackage.vfh;
import defpackage.x8;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class ActionBarContextView extends m {
    public CharSequence H;
    public CharSequence L;
    public View M;
    public View N;
    public View Q;
    public LinearLayout g1;
    public TextView h1;
    public TextView i1;
    public int j1;
    public int k1;
    public boolean l1;
    public int m1;

    public class a implements View.OnClickListener {
        public final /* synthetic */ x8 a;

        public a(x8 x8Var) {
            this.a = x8Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.a.finish();
        }
    }

    public ActionBarContextView(@kya Context context) {
        this(context, null);
    }

    private void initTitle() {
        if (this.g1 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.g1 = linearLayout;
            this.h1 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.i1 = (TextView) this.g1.findViewById(R.id.action_bar_subtitle);
            if (this.j1 != 0) {
                this.h1.setTextAppearance(getContext(), this.j1);
            }
            if (this.k1 != 0) {
                this.i1.setTextAppearance(getContext(), this.k1);
            }
        }
        this.h1.setText(this.H);
        this.i1.setText(this.L);
        boolean zIsEmpty = TextUtils.isEmpty(this.H);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.L);
        this.i1.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.g1.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.g1.getParent() == null) {
            addView(this.g1);
        }
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ void animateToVisibility(int i) {
        super.animateToVisibility(i);
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ boolean canShowOverflowMenu() {
        return super.canShowOverflowMenu();
    }

    public void closeMode() {
        if (this.M == null) {
            killMode();
        }
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ void dismissPopupMenus() {
        super.dismissPopupMenus();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.L;
    }

    public CharSequence getTitle() {
        return this.H;
    }

    @Override // defpackage.m
    public boolean hideOverflowMenu() {
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.hideOverflowMenu();
        }
        return false;
    }

    public void initForMode(x8 x8Var) {
        View view = this.M;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.m1, (ViewGroup) this, false);
            this.M = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.M);
        }
        View viewFindViewById = this.M.findViewById(R.id.action_mode_close_button);
        this.N = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(x8Var));
        e eVar = (e) x8Var.getMenu();
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.dismissPopupMenus();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.d = actionMenuPresenter2;
        actionMenuPresenter2.setReserveOverflow(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        eVar.addMenuPresenter(this.d, this.b);
        ActionMenuView actionMenuView = (ActionMenuView) this.d.getMenuView(this);
        this.c = actionMenuView;
        vfh.setBackground(actionMenuView, null);
        addView(this.c, layoutParams);
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ boolean isOverflowMenuShowPending() {
        return super.isOverflowMenuShowPending();
    }

    @Override // defpackage.m
    public boolean isOverflowMenuShowing() {
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.isOverflowMenuShowing();
        }
        return false;
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ boolean isOverflowReserved() {
        return super.isOverflowReserved();
    }

    public boolean isTitleOptional() {
        return this.l1;
    }

    public void killMode() {
        removeAllViews();
        this.Q = null;
        this.c = null;
        this.d = null;
        View view = this.N;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.hideOverflowMenu();
            this.d.hideSubMenus();
        }
    }

    @Override // defpackage.m, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean zIsLayoutRtl = mjh.isLayoutRtl(this);
        int paddingRight = zIsLayoutRtl ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.M;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
            int i5 = zIsLayoutRtl ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zIsLayoutRtl ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = m.d(paddingRight, i5, zIsLayoutRtl);
            paddingRight = m.d(iD + e(this.M, iD, paddingTop, paddingTop2, zIsLayoutRtl), i6, zIsLayoutRtl);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.g1;
        if (linearLayout != null && this.Q == null && linearLayout.getVisibility() != 8) {
            iE += e(this.g1, iE, paddingTop, paddingTop2, zIsLayoutRtl);
        }
        int i7 = iE;
        View view2 = this.Q;
        if (view2 != null) {
            e(view2, i7, paddingTop, paddingTop2, zIsLayoutRtl);
        }
        int paddingLeft = zIsLayoutRtl ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zIsLayoutRtl);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.M;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.g1;
        if (linearLayout != null && this.Q == null) {
            if (this.l1) {
                this.g1.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.g1.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.g1.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.Q;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.Q.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // defpackage.m, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ void postShowOverflowMenu() {
        super.postShowOverflowMenu();
    }

    @Override // defpackage.m
    public void setContentHeight(int i) {
        this.e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.Q;
        if (view2 != null) {
            removeView(view2);
        }
        this.Q = view;
        if (view != null && (linearLayout = this.g1) != null) {
            removeView(linearLayout);
            this.g1 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.L = charSequence;
        initTitle();
    }

    public void setTitle(CharSequence charSequence) {
        this.H = charSequence;
        initTitle();
        vfh.setAccessibilityPaneTitle(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.l1) {
            requestLayout();
        }
        this.l1 = z;
    }

    @Override // defpackage.m, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // defpackage.m
    public /* bridge */ /* synthetic */ lih setupAnimatorToVisibility(int i, long j) {
        return super.setupAnimatorToVisibility(i, j);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // defpackage.m
    public boolean showOverflowMenu() {
        ActionMenuPresenter actionMenuPresenter = this.d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.showOverflowMenu();
        }
        return false;
    }

    public ActionBarContextView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.ActionMode, i, 0);
        vfh.setBackground(this, fdgVarObtainStyledAttributes.getDrawable(R.styleable.ActionMode_background));
        this.j1 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionMode_titleTextStyle, 0);
        this.k1 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionMode_subtitleTextStyle, 0);
        this.e = fdgVarObtainStyledAttributes.getLayoutDimension(R.styleable.ActionMode_height, 0);
        this.m1 = fdgVarObtainStyledAttributes.getResourceId(R.styleable.ActionMode_closeItemLayout, R.layout.abc_action_mode_close_item_material);
        fdgVarObtainStyledAttributes.recycle();
    }
}
