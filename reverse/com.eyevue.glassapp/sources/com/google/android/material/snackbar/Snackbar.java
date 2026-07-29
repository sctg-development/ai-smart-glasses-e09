package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.tkf;
import defpackage.vn1;
import defpackage.zw2;

/* JADX INFO: loaded from: classes4.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {
    public static final int[] W;
    public static final int[] X;

    @l1b
    public final AccessibilityManager T;
    public boolean U;

    @l1b
    public BaseTransientBottomBar.s<Snackbar> V;

    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context) {
            super(context);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(@l1b Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(@l1b Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(@l1b ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(@l1b View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class a extends BaseTransientBottomBar.s<Snackbar> {
        public static final int f = 0;
        public static final int g = 1;
        public static final int h = 2;
        public static final int i = 3;
        public static final int j = 4;

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s
        public void onDismissed(Snackbar snackbar, int i2) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s
        public void onShown(Snackbar snackbar) {
        }
    }

    static {
        int i = R.attr.snackbarButtonStyle;
        W = new int[]{i};
        X = new int[]{i, R.attr.snackbarTextViewStyle};
    }

    private Snackbar(@kya Context context, @kya ViewGroup viewGroup, @kya View view, @kya zw2 zw2Var) {
        super(context, viewGroup, view, zw2Var);
        this.T = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @Deprecated
    public static boolean I(@kya Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(W);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    @l1b
    private static ViewGroup findSuitableParent(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private Button getActionView() {
        return getContentLayout().getActionView();
    }

    private SnackbarContentLayout getContentLayout() {
        return (SnackbarContentLayout) this.i.getChildAt(0);
    }

    private TextView getMessageView() {
        return getContentLayout().getMessageView();
    }

    private static boolean hasSnackbarContentStyleAttrs(@kya Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(X);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAction$0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        v(1);
    }

    @kya
    public static Snackbar make(@kya View view, @kya CharSequence charSequence, int i) {
        return makeInternal(null, view, charSequence, i);
    }

    @kya
    private static Snackbar makeInternal(@l1b Context context, @kya View view, @kya CharSequence charSequence, int i) {
        ViewGroup viewGroupFindSuitableParent = findSuitableParent(view);
        if (viewGroupFindSuitableParent == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupFindSuitableParent.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(hasSnackbarContentStyleAttrs(context) ? R.layout.mtrl_layout_snackbar_include : R.layout.design_layout_snackbar_include, viewGroupFindSuitableParent, false);
        Snackbar snackbar = new Snackbar(context, viewGroupFindSuitableParent, snackbarContentLayout, snackbarContentLayout);
        snackbar.setText(charSequence);
        snackbar.setDuration(i);
        return snackbar;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public int getDuration() {
        int duration = super.getDuration();
        if (duration == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.T.getRecommendedTimeoutMillis(duration, (this.U ? 4 : 0) | 3);
        }
        if (this.U && this.T.isTouchExplorationEnabled()) {
            return -2;
        }
        return duration;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public boolean isShown() {
        return super.isShown();
    }

    @vn1
    @kya
    public Snackbar setAction(@tkf int i, View.OnClickListener onClickListener) {
        return setAction(getContext().getText(i), onClickListener);
    }

    @vn1
    @kya
    public Snackbar setActionTextColor(ColorStateList colorStateList) {
        getActionView().setTextColor(colorStateList);
        return this;
    }

    @vn1
    @kya
    public Snackbar setBackgroundTint(@m92 int i) {
        return setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @vn1
    @kya
    public Snackbar setBackgroundTintList(@l1b ColorStateList colorStateList) {
        this.i.setBackgroundTintList(colorStateList);
        return this;
    }

    @vn1
    @kya
    public Snackbar setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        this.i.setBackgroundTintMode(mode);
        return this;
    }

    @vn1
    @kya
    @Deprecated
    public Snackbar setCallback(@l1b a aVar) {
        BaseTransientBottomBar.s<Snackbar> sVar = this.V;
        if (sVar != null) {
            removeCallback(sVar);
        }
        if (aVar != null) {
            addCallback(aVar);
        }
        this.V = aVar;
        return this;
    }

    @vn1
    @kya
    public Snackbar setMaxInlineActionWidth(@a64 int i) {
        getContentLayout().setMaxInlineActionWidth(i);
        return this;
    }

    @vn1
    @kya
    public Snackbar setText(@kya CharSequence charSequence) {
        getMessageView().setText(charSequence);
        return this;
    }

    @vn1
    @kya
    public Snackbar setTextColor(ColorStateList colorStateList) {
        getMessageView().setTextColor(colorStateList);
        return this;
    }

    @vn1
    @kya
    public Snackbar setTextMaxLines(int i) {
        getMessageView().setMaxLines(i);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void show() {
        super.show();
    }

    @kya
    public static Snackbar make(@kya Context context, @kya View view, @kya CharSequence charSequence, int i) {
        return makeInternal(context, view, charSequence, i);
    }

    @vn1
    @kya
    public Snackbar setAction(@l1b CharSequence charSequence, @l1b final View.OnClickListener onClickListener) {
        Button actionView = getActionView();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.U = false;
        } else {
            this.U = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: x5f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$setAction$0(onClickListener, view);
                }
            });
        }
        return this;
    }

    @vn1
    @kya
    public Snackbar setActionTextColor(@m92 int i) {
        getActionView().setTextColor(i);
        return this;
    }

    @vn1
    @kya
    public Snackbar setText(@tkf int i) {
        return setText(getContext().getText(i));
    }

    @vn1
    @kya
    public Snackbar setTextColor(@m92 int i) {
        getMessageView().setTextColor(i);
        return this;
    }

    @kya
    public static Snackbar make(@kya View view, @tkf int i, int i2) {
        return make(view, view.getResources().getText(i), i2);
    }
}
