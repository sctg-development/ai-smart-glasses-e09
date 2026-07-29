package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.ba2;
import defpackage.ep4;
import defpackage.fj4;
import defpackage.fpd;
import defpackage.i7;
import defpackage.ikc;
import defpackage.j7g;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lub;
import defpackage.m92;
import defpackage.mi4;
import defpackage.nrf;
import defpackage.qp9;
import defpackage.qy;
import defpackage.r20;
import defpackage.r81;
import defpackage.rp9;
import defpackage.sg9;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.veg;
import defpackage.vfh;
import defpackage.vn1;
import defpackage.wd5;
import defpackage.wja;
import defpackage.wmc;
import defpackage.wp9;
import defpackage.zj8;
import defpackage.zrd;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {

    @a64(unit = 0)
    public static final int Q1 = 72;

    @a64(unit = 0)
    public static final int R1 = 8;

    @a64(unit = 0)
    public static final int S1 = 48;

    @a64(unit = 0)
    public static final int T1 = 56;

    @a64(unit = 0)
    public static final int U1 = 16;
    public static final int V1 = -1;
    public static final int W1 = 300;
    public static final int X1 = -1;
    public static final String Z1 = "TabLayout";
    public static final int a2 = 0;
    public static final int b2 = 1;
    public static final int c2 = 2;
    public static final int d2 = 0;
    public static final int e2 = 1;
    public static final int f2 = 0;
    public static final int g2 = 1;
    public static final int h2 = 2;
    public static final int i2 = 0;
    public static final int j2 = 1;
    public static final int k2 = 2;
    public static final int l2 = 3;
    public static final int m2 = 0;
    public static final int n2 = 1;
    public static final int o2 = 2;
    public boolean A1;
    public com.google.android.material.tabs.a B1;
    public int C;
    public final TimeInterpolator C1;

    @l1b
    public c D1;
    public final ArrayList<c> E1;
    public final int F;

    @l1b
    public c F1;
    public ValueAnimator G1;
    public final int H;

    @l1b
    public ViewPager H1;

    @l1b
    public lub I1;
    public DataSetObserver J1;
    public m K1;
    public int L;
    public b L1;
    public ColorStateList M;
    public boolean M1;
    public ColorStateList N;
    public int N1;
    public final wmc.a<TabView> O1;
    public ColorStateList Q;
    public int a;
    public final ArrayList<i> b;

    @l1b
    public i c;

    @kya
    public final h d;
    public int e;
    public int f;

    @kya
    public Drawable g1;
    public int h1;
    public PorterDuff.Mode i1;
    public float j1;
    public float k1;
    public float l1;
    public int m;
    public final int m1;
    public int n1;
    public final int o1;
    public final int p1;
    public final int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;
    public int v1;
    public boolean w1;
    public boolean x1;
    public int y1;
    public int z1;
    public static final int P1 = R.style.Widget_Design_TabLayout;
    public static final wmc.a<i> Y1 = new wmc.c(16);

    public final class TabView extends LinearLayout {

        @l1b
        public ImageView C;

        @l1b
        public Drawable F;
        public int H;
        public i a;
        public TextView b;
        public ImageView c;

        @l1b
        public View d;

        @l1b
        public com.google.android.material.badge.a e;

        @l1b
        public View f;

        @l1b
        public TextView m;

        public class a implements View.OnLayoutChangeListener {
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (this.a.getVisibility() == 0) {
                    TabView.this.tryUpdateBadgeDrawableBounds(this.a);
                }
            }
        }

        public TabView(Context context) {
            super(context);
            this.H = 2;
            updateBackgroundDrawable(context);
            vfh.setPaddingRelative(this, TabLayout.this.e, TabLayout.this.f, TabLayout.this.m, TabLayout.this.C);
            setGravity(17);
            setOrientation(!TabLayout.this.w1 ? 1 : 0);
            setClickable(true);
            vfh.setPointerIcon(this, ikc.getSystemIcon(getContext(), 1002));
        }

        private void addOnLayoutChangeListener(@l1b View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float approximateLineWidth(@kya Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }

        private void clipViewToPaddingForBadge(boolean z) {
            setClipChildren(z);
            setClipToPadding(z);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z);
                viewGroup.setClipToPadding(z);
            }
        }

        @kya
        private FrameLayout createPreApi18BadgeAnchorRoot() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void drawBackground(@kya Canvas canvas) {
            Drawable drawable = this.F;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.F.draw(canvas);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @l1b
        public com.google.android.material.badge.a getBadge() {
            return this.e;
        }

        @l1b
        private FrameLayout getCustomParentForBadge(@kya View view) {
            if ((view == this.c || view == this.b) && com.google.android.material.badge.b.a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @kya
        public com.google.android.material.badge.a getOrCreateBadge() {
            if (this.e == null) {
                this.e = com.google.android.material.badge.a.create(getContext());
            }
            tryUpdateBadgeAnchor();
            com.google.android.material.badge.a aVar = this.e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasBadgeDrawable() {
            return this.e != null;
        }

        private void inflateAndAddDefaultIconView() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.b.a) {
                FrameLayout frameLayoutCreatePreApi18BadgeAnchorRoot = createPreApi18BadgeAnchorRoot();
                addView(frameLayoutCreatePreApi18BadgeAnchorRoot, 0);
                viewGroup = frameLayoutCreatePreApi18BadgeAnchorRoot;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_icon, viewGroup, false);
            this.c = imageView;
            viewGroup.addView(imageView, 0);
        }

        private void inflateAndAddDefaultTextView() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.b.a) {
                FrameLayout frameLayoutCreatePreApi18BadgeAnchorRoot = createPreApi18BadgeAnchorRoot();
                addView(frameLayoutCreatePreApi18BadgeAnchorRoot);
                viewGroup = frameLayoutCreatePreApi18BadgeAnchorRoot;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.design_layout_tab_text, viewGroup, false);
            this.b = textView;
            viewGroup.addView(textView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeBadge() {
            if (this.d != null) {
                tryRemoveBadgeFromAnchor();
            }
            this.e = null;
        }

        private void tryAttachBadgeToAnchor(@l1b View view) {
            if (hasBadgeDrawable() && view != null) {
                clipViewToPaddingForBadge(false);
                com.google.android.material.badge.b.attachBadgeDrawable(this.e, view, getCustomParentForBadge(view));
                this.d = view;
            }
        }

        private void tryRemoveBadgeFromAnchor() {
            if (hasBadgeDrawable()) {
                clipViewToPaddingForBadge(true);
                View view = this.d;
                if (view != null) {
                    com.google.android.material.badge.b.detachBadgeDrawable(this.e, view);
                    this.d = null;
                }
            }
        }

        private void tryUpdateBadgeAnchor() {
            i iVar;
            i iVar2;
            if (hasBadgeDrawable()) {
                if (this.f != null) {
                    tryRemoveBadgeFromAnchor();
                    return;
                }
                if (this.c != null && (iVar2 = this.a) != null && iVar2.getIcon() != null) {
                    View view = this.d;
                    ImageView imageView = this.c;
                    if (view == imageView) {
                        tryUpdateBadgeDrawableBounds(imageView);
                        return;
                    } else {
                        tryRemoveBadgeFromAnchor();
                        tryAttachBadgeToAnchor(this.c);
                        return;
                    }
                }
                if (this.b == null || (iVar = this.a) == null || iVar.getTabLabelVisibility() != 1) {
                    tryRemoveBadgeFromAnchor();
                    return;
                }
                View view2 = this.d;
                TextView textView = this.b;
                if (view2 == textView) {
                    tryUpdateBadgeDrawableBounds(textView);
                } else {
                    tryRemoveBadgeFromAnchor();
                    tryAttachBadgeToAnchor(this.b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tryUpdateBadgeDrawableBounds(@kya View view) {
            if (hasBadgeDrawable() && view == this.d) {
                com.google.android.material.badge.b.setBadgeDrawableBounds(this.e, view, getCustomParentForBadge(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateBackgroundDrawable(Context context) {
            GradientDrawable gradientDrawable;
            int i = TabLayout.this.m1;
            if (i != 0) {
                Drawable drawable = r20.getDrawable(context, i);
                this.F = drawable;
                if (drawable != null && drawable.isStateful()) {
                    this.F.setState(getDrawableState());
                }
            } else {
                this.F = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            Drawable rippleDrawable = gradientDrawable2;
            if (TabLayout.this.Q != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList colorStateListConvertToRippleDrawableColor = zrd.convertToRippleDrawableColor(TabLayout.this.Q);
                boolean z = TabLayout.this.A1;
                if (z) {
                    gradientDrawable = gradientDrawable2;
                    gradientDrawable = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListConvertToRippleDrawableColor, gradientDrawable, z ? null : gradientDrawable3);
            }
            vfh.setBackground(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        private void updateTextAndIcon(@l1b TextView textView, @l1b ImageView imageView, boolean z) {
            boolean z2;
            i iVar = this.a;
            Drawable drawableMutate = (iVar == null || iVar.getIcon() == null) ? null : mi4.wrap(this.a.getIcon()).mutate();
            if (drawableMutate != null) {
                mi4.setTintList(drawableMutate, TabLayout.this.N);
                PorterDuff.Mode mode = TabLayout.this.i1;
                if (mode != null) {
                    mi4.setTintMode(drawableMutate, mode);
                }
            }
            i iVar2 = this.a;
            CharSequence text = iVar2 != null ? iVar2.getText() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(text);
            if (textView != null) {
                if (!zIsEmpty) {
                    z2 = this.a.g == 1;
                }
                textView.setText(!zIsEmpty ? text : null);
                textView.setVisibility(z2 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z2 = false;
            }
            if (z && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iDpToPx = (z2 && imageView.getVisibility() == 0) ? (int) jjh.dpToPx(getContext(), 8) : 0;
                if (TabLayout.this.w1) {
                    if (iDpToPx != sg9.getMarginEnd(marginLayoutParams)) {
                        sg9.setMarginEnd(marginLayoutParams, iDpToPx);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iDpToPx != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDpToPx;
                    sg9.setMarginEnd(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            i iVar3 = this.a;
            CharSequence charSequence = iVar3 != null ? iVar3.d : null;
            if (zIsEmpty) {
                text = charSequence;
            }
            veg.setTooltipText(this, text);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.F;
            if ((drawable == null || !drawable.isStateful()) ? false : this.F.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.b, this.c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.b, this.c, this.f};
            int iMax = 0;
            int iMin = 0;
            boolean z = false;
            for (int i = 0; i < 3; i++) {
                View view = viewArr[i];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                    z = true;
                }
            }
            return iMax - iMin;
        }

        @l1b
        public i getTab() {
            return this.a;
        }

        public void i() {
            setTab(null);
            setSelected(false);
        }

        public final void j() {
            l();
            i iVar = this.a;
            setSelected(iVar != null && iVar.isSelected());
        }

        public final void k() {
            setOrientation(!TabLayout.this.w1 ? 1 : 0);
            TextView textView = this.m;
            if (textView == null && this.C == null) {
                updateTextAndIcon(this.b, this.c, true);
            } else {
                updateTextAndIcon(textView, this.C, false);
            }
        }

        public final void l() {
            ViewParent parent;
            i iVar = this.a;
            View customView = iVar != null ? iVar.getCustomView() : null;
            if (customView != null) {
                ViewParent parent2 = customView.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(customView);
                    }
                    View view = this.f;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f);
                    }
                    addView(customView);
                }
                this.f = customView;
                TextView textView = this.b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) customView.findViewById(android.R.id.text1);
                this.m = textView2;
                if (textView2 != null) {
                    this.H = j7g.getMaxLines(textView2);
                }
                this.C = (ImageView) customView.findViewById(android.R.id.icon);
            } else {
                View view2 = this.f;
                if (view2 != null) {
                    removeView(view2);
                    this.f = null;
                }
                this.m = null;
                this.C = null;
            }
            if (this.f == null) {
                if (this.c == null) {
                    inflateAndAddDefaultIconView();
                }
                if (this.b == null) {
                    inflateAndAddDefaultTextView();
                    this.H = j7g.getMaxLines(this.b);
                }
                j7g.setTextAppearance(this.b, TabLayout.this.F);
                if (!isSelected() || TabLayout.this.L == -1) {
                    j7g.setTextAppearance(this.b, TabLayout.this.H);
                } else {
                    j7g.setTextAppearance(this.b, TabLayout.this.L);
                }
                ColorStateList colorStateList = TabLayout.this.M;
                if (colorStateList != null) {
                    this.b.setTextColor(colorStateList);
                }
                updateTextAndIcon(this.b, this.c, true);
                tryUpdateBadgeAnchor();
                addOnLayoutChangeListener(this.c);
                addOnLayoutChangeListener(this.b);
            } else {
                TextView textView3 = this.m;
                if (textView3 != null || this.C != null) {
                    updateTextAndIcon(textView3, this.C, false);
                }
            }
            if (iVar == null || TextUtils.isEmpty(iVar.d)) {
                return;
            }
            setContentDescription(iVar.d);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            com.google.android.material.badge.a aVar = this.e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.e.getContentDescription()));
            }
            i7 i7VarWrap = i7.wrap(accessibilityNodeInfo);
            i7VarWrap.setCollectionItemInfo(i7.g.obtain(0, 1, this.a.getPosition(), 1, false, isSelected()));
            if (isSelected()) {
                i7VarWrap.setClickable(false);
                i7VarWrap.removeAction(i7.a.j);
            }
            i7VarWrap.setRoleDescription(getResources().getString(R.string.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.n1, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.b != null) {
                float f = TabLayout.this.j1;
                int i3 = this.H;
                ImageView imageView = this.c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.l1;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.b.getTextSize();
                int lineCount = this.b.getLineCount();
                int maxLines = j7g.getMaxLines(this.b);
                if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                    if (TabLayout.this.v1 != 1 || f <= textSize || lineCount != 1 || ((layout = this.b.getLayout()) != null && approximateLineWidth(layout, 0, f) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.b.setTextSize(0, f);
                        this.b.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.a.select();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            isSelected();
            super.setSelected(z);
            TextView textView = this.b;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.f;
            if (view != null) {
                view.setSelected(z);
            }
        }

        public void setTab(@l1b i iVar) {
            if (iVar != this.a) {
                this.a = iVar;
                j();
            }
        }
    }

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    public class b implements ViewPager.i {
        public boolean a;

        public b() {
        }

        public void a(boolean z) {
            this.a = z;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void onAdapterChanged(@kya ViewPager viewPager, @l1b lub lubVar, @l1b lub lubVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.H1 == viewPager) {
                tabLayout.j(lubVar2, this.a);
            }
        }
    }

    @Deprecated
    public interface c<T extends i> {
        void onTabReselected(T t);

        void onTabSelected(T t);

        void onTabUnselected(T t);
    }

    public @interface d {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public interface f extends c<i> {
    }

    public class g extends DataSetObserver {
        public g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.h();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.h();
        }
    }

    public class h extends LinearLayout {
        public ValueAnimator a;
        public int b;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ View a;
            public final /* synthetic */ View b;

            public a(View view, View view2) {
                this.a = view;
                this.b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
                h.this.tweenIndicatorPosition(this.a, this.b, valueAnimator.getAnimatedFraction());
            }
        }

        public h(Context context) {
            super(context);
            this.b = -1;
            setWillNotDraw(false);
        }

        private void jumpIndicatorToIndicatorPosition() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.a == -1) {
                tabLayout.a = tabLayout.getSelectedTabPosition();
            }
            jumpIndicatorToPosition(TabLayout.this.a);
        }

        private void jumpIndicatorToPosition(int i) {
            if (TabLayout.this.N1 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i);
                com.google.android.material.tabs.a aVar = TabLayout.this.B1;
                TabLayout tabLayout = TabLayout.this;
                aVar.c(tabLayout, childAt, tabLayout.g1);
                TabLayout.this.a = i;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void jumpIndicatorToSelectedPosition() {
            jumpIndicatorToPosition(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void tweenIndicatorPosition(View view, View view2, float f) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.g1;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.g1.getBounds().bottom);
            } else {
                com.google.android.material.tabs.a aVar = TabLayout.this.B1;
                TabLayout tabLayout = TabLayout.this;
                aVar.d(tabLayout, view, view2, f, tabLayout.g1);
            }
            vfh.postInvalidateOnAnimation(this);
        }

        private void updateOrRecreateIndicatorAnimation(boolean z, int i, int i2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.a == i) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                jumpIndicatorToSelectedPosition();
                return;
            }
            TabLayout.this.a = i;
            a aVar = new a(childAt, childAt2);
            if (!z) {
                this.a.removeAllUpdateListeners();
                this.a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.a = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.C1);
            valueAnimator.setDuration(i2);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        public void c(int i, int i2) {
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.a != i) {
                this.a.cancel();
            }
            updateOrRecreateIndicatorAnimation(true, i, i2);
        }

        public boolean d() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(@kya Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.g1.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.g1.getIntrinsicHeight();
            }
            int i = TabLayout.this.u1;
            if (i == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i != 1) {
                height = 0;
                if (i != 2) {
                    iHeight = i != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.g1.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.g1.getBounds();
                TabLayout.this.g1.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.g1.draw(canvas);
            }
            super.draw(canvas);
        }

        public void e(int i, float f) {
            TabLayout.this.a = Math.round(i + f);
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.a.cancel();
            }
            tweenIndicatorPosition(getChildAt(i), getChildAt(i + 1), f);
        }

        public void f(int i) {
            Rect bounds = TabLayout.this.g1.getBounds();
            TabLayout.this.g1.setBounds(bounds.left, 0, bounds.right, i);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                jumpIndicatorToIndicatorPosition();
            } else {
                updateOrRecreateIndicatorAnimation(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z = true;
            if (tabLayout.s1 == 1 || tabLayout.v1 == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) jjh.dpToPx(getContext(), 16)) * 2)) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z2 = true;
                        }
                    }
                    z = z2;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.s1 = 0;
                    tabLayout2.l(false);
                }
                if (z) {
                    super.onMeasure(i, i2);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    public static class m implements ViewPager.j {

        @kya
        public final WeakReference<TabLayout> a;
        public int b;
        public int c;

        public m(TabLayout tabLayout) {
            this.a = new WeakReference<>(tabLayout);
        }

        public void a() {
            this.c = 0;
            this.b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i) {
            this.b = this.c;
            this.c = i;
            TabLayout tabLayout = this.a.get();
            if (tabLayout != null) {
                tabLayout.m(this.c);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout != null) {
                int i3 = this.c;
                tabLayout.k(i, f, i3 != 2 || this.b == 1, (i3 == 2 && this.b == 0) ? false : true, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i) {
            TabLayout tabLayout = this.a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.c;
            tabLayout.selectTab(tabLayout.getTabAt(i), i2 == 0 || (i2 == 2 && this.b == 0));
        }
    }

    public static class n implements f {
        public final ViewPager a;

        public n(ViewPager viewPager) {
            this.a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabReselected(i iVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabSelected(@kya i iVar) {
            this.a.setCurrentItem(iVar.getPosition());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void onTabUnselected(i iVar) {
        }
    }

    public TabLayout(@kya Context context) {
        this(context, null);
    }

    private void addTabFromItemView(@kya TabItem tabItem) {
        i iVarNewTab = newTab();
        CharSequence charSequence = tabItem.a;
        if (charSequence != null) {
            iVarNewTab.setText(charSequence);
        }
        Drawable drawable = tabItem.b;
        if (drawable != null) {
            iVarNewTab.setIcon(drawable);
        }
        int i3 = tabItem.c;
        if (i3 != 0) {
            iVarNewTab.setCustomView(i3);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            iVarNewTab.setContentDescription(tabItem.getContentDescription());
        }
        addTab(iVarNewTab);
    }

    private void addTabView(@kya i iVar) {
        TabView tabView = iVar.i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.d.addView(tabView, iVar.getPosition(), createLayoutParamsForTabs());
    }

    private void addViewInternal(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        addTabFromItemView((TabItem) view);
    }

    private void animateToTab(int i3) {
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() == null || !vfh.isLaidOut(this) || this.d.d()) {
            setScrollPosition(i3, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iCalculateScrollXForTab = calculateScrollXForTab(i3, 0.0f);
        if (scrollX != iCalculateScrollXForTab) {
            ensureScrollAnimator();
            this.G1.setIntValues(scrollX, iCalculateScrollXForTab);
            this.G1.start();
        }
        this.d.c(i3, this.t1);
    }

    private void applyGravityForModeScrollable(int i3) {
        if (i3 == 0) {
            Log.w(Z1, "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i3 == 1) {
            this.d.setGravity(1);
            return;
        } else if (i3 != 2) {
            return;
        }
        this.d.setGravity(8388611);
    }

    private void applyModeAndGravity() {
        int i3 = this.v1;
        vfh.setPaddingRelative(this.d, (i3 == 0 || i3 == 2) ? Math.max(0, this.r1 - this.e) : 0, 0, 0, 0);
        int i4 = this.v1;
        if (i4 == 0) {
            applyGravityForModeScrollable(this.s1);
        } else if (i4 == 1 || i4 == 2) {
            if (this.s1 == 2) {
                Log.w(Z1, "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.d.setGravity(1);
        }
        l(true);
    }

    private int calculateScrollXForTab(int i3, float f3) {
        View childAt;
        int i4 = this.v1;
        if ((i4 != 0 && i4 != 2) || (childAt = this.d.getChildAt(i3)) == null) {
            return 0;
        }
        int i5 = i3 + 1;
        View childAt2 = i5 < this.d.getChildCount() ? this.d.getChildAt(i5) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i6 = (int) ((width + width2) * 0.5f * f3);
        return vfh.getLayoutDirection(this) == 0 ? left + i6 : left - i6;
    }

    private void configureTab(@kya i iVar, int i3) {
        iVar.f(i3);
        this.b.add(i3, iVar);
        int size = this.b.size();
        int i4 = -1;
        for (int i5 = i3 + 1; i5 < size; i5++) {
            if (this.b.get(i5).getPosition() == this.a) {
                i4 = i5;
            }
            this.b.get(i5).f(i5);
        }
        this.a = i4;
    }

    @kya
    private static ColorStateList createColorStateList(int i3, int i4) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i4, i3});
    }

    @kya
    private LinearLayout.LayoutParams createLayoutParamsForTabs() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        updateTabViewLayoutParams(layoutParams);
        return layoutParams;
    }

    @kya
    private TabView createTabView(@kya i iVar) {
        wmc.a<TabView> aVar = this.O1;
        TabView tabViewAcquire = aVar != null ? aVar.acquire() : null;
        if (tabViewAcquire == null) {
            tabViewAcquire = new TabView(getContext());
        }
        tabViewAcquire.setTab(iVar);
        tabViewAcquire.setFocusable(true);
        tabViewAcquire.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(iVar.d)) {
            tabViewAcquire.setContentDescription(iVar.c);
        } else {
            tabViewAcquire.setContentDescription(iVar.d);
        }
        return tabViewAcquire;
    }

    private void dispatchTabReselected(@kya i iVar) {
        for (int size = this.E1.size() - 1; size >= 0; size--) {
            this.E1.get(size).onTabReselected(iVar);
        }
    }

    private void dispatchTabSelected(@kya i iVar) {
        for (int size = this.E1.size() - 1; size >= 0; size--) {
            this.E1.get(size).onTabSelected(iVar);
        }
    }

    private void dispatchTabUnselected(@kya i iVar) {
        for (int size = this.E1.size() - 1; size >= 0; size--) {
            this.E1.get(size).onTabUnselected(iVar);
        }
    }

    private void ensureScrollAnimator() {
        if (this.G1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.G1 = valueAnimator;
            valueAnimator.setInterpolator(this.C1);
            this.G1.setDuration(this.t1);
            this.G1.addUpdateListener(new a());
        }
    }

    @a64(unit = 0)
    private int getDefaultHeight() {
        int size = this.b.size();
        for (int i3 = 0; i3 < size; i3++) {
            i iVar = this.b.get(i3);
            if (iVar != null && iVar.getIcon() != null && !TextUtils.isEmpty(iVar.getText())) {
                if (!this.w1) {
                    return 72;
                }
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i3 = this.o1;
        if (i3 != -1) {
            return i3;
        }
        int i4 = this.v1;
        if (i4 == 0 || i4 == 2) {
            return this.q1;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private boolean isScrollingEnabled() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    private void removeTabViewAt(int i3) {
        TabView tabView = (TabView) this.d.getChildAt(i3);
        this.d.removeViewAt(i3);
        if (tabView != null) {
            tabView.i();
            this.O1.release(tabView);
        }
        requestLayout();
    }

    private void setSelectedTabView(int i3) {
        int childCount = this.d.getChildCount();
        if (i3 < childCount) {
            int i4 = 0;
            while (i4 < childCount) {
                View childAt = this.d.getChildAt(i4);
                if ((i4 != i3 || childAt.isSelected()) && (i4 == i3 || !childAt.isSelected())) {
                    childAt.setSelected(i4 == i3);
                    childAt.setActivated(i4 == i3);
                } else {
                    childAt.setSelected(i4 == i3);
                    childAt.setActivated(i4 == i3);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).l();
                    }
                }
                i4++;
            }
        }
    }

    private void updateAllTabs() {
        int size = this.b.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.b.get(i3).g();
        }
    }

    private void updateTabViewLayoutParams(@kya LinearLayout.LayoutParams layoutParams) {
        if (this.v1 == 1 && this.s1 == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    public void addOnTabSelectedListener(@kya f fVar) {
        addOnTabSelectedListener((c) fVar);
    }

    public void addTab(@kya i iVar) {
        addTab(iVar, this.b.isEmpty());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        addViewInternal(view);
    }

    public void clearOnTabSelectedListeners() {
        this.E1.clear();
    }

    public i g() {
        i iVarAcquire = Y1.acquire();
        return iVarAcquire == null ? new i() : iVarAcquire;
    }

    public int getSelectedTabPosition() {
        i iVar = this.c;
        if (iVar != null) {
            return iVar.getPosition();
        }
        return -1;
    }

    @l1b
    public i getTabAt(int i3) {
        if (i3 < 0 || i3 >= getTabCount()) {
            return null;
        }
        return this.b.get(i3);
    }

    public int getTabCount() {
        return this.b.size();
    }

    public int getTabGravity() {
        return this.s1;
    }

    @l1b
    public ColorStateList getTabIconTint() {
        return this.N;
    }

    public int getTabIndicatorAnimationMode() {
        return this.z1;
    }

    public int getTabIndicatorGravity() {
        return this.u1;
    }

    public int getTabMaxWidth() {
        return this.n1;
    }

    public int getTabMode() {
        return this.v1;
    }

    @l1b
    public ColorStateList getTabRippleColor() {
        return this.Q;
    }

    @kya
    public Drawable getTabSelectedIndicator() {
        return this.g1;
    }

    @l1b
    public ColorStateList getTabTextColors() {
        return this.M;
    }

    public void h() {
        int currentItem;
        removeAllTabs();
        lub lubVar = this.I1;
        if (lubVar != null) {
            int count = lubVar.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                addTab(newTab().setText(this.I1.getPageTitle(i3)), false);
            }
            ViewPager viewPager = this.H1;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            selectTab(getTabAt(currentItem));
        }
    }

    public boolean hasUnboundedRipple() {
        return this.A1;
    }

    public boolean i(i iVar) {
        return Y1.release(iVar);
    }

    public boolean isInlineLabel() {
        return this.w1;
    }

    public boolean isTabIndicatorFullWidth() {
        return this.x1;
    }

    public void j(@l1b lub lubVar, boolean z) {
        DataSetObserver dataSetObserver;
        lub lubVar2 = this.I1;
        if (lubVar2 != null && (dataSetObserver = this.J1) != null) {
            lubVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.I1 = lubVar;
        if (z && lubVar != null) {
            if (this.J1 == null) {
                this.J1 = new g();
            }
            lubVar.registerDataSetObserver(this.J1);
        }
        h();
    }

    public void k(int i3, float f3, boolean z, boolean z2, boolean z3) {
        int iRound = Math.round(i3 + f3);
        if (iRound < 0 || iRound >= this.d.getChildCount()) {
            return;
        }
        if (z2) {
            this.d.e(i3, f3);
        }
        ValueAnimator valueAnimator = this.G1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.G1.cancel();
        }
        int iCalculateScrollXForTab = calculateScrollXForTab(i3, f3);
        int scrollX = getScrollX();
        boolean z4 = (i3 < getSelectedTabPosition() && iCalculateScrollXForTab >= scrollX) || (i3 > getSelectedTabPosition() && iCalculateScrollXForTab <= scrollX) || i3 == getSelectedTabPosition();
        if (vfh.getLayoutDirection(this) == 1) {
            z4 = (i3 < getSelectedTabPosition() && iCalculateScrollXForTab <= scrollX) || (i3 > getSelectedTabPosition() && iCalculateScrollXForTab >= scrollX) || i3 == getSelectedTabPosition();
        }
        if (z4 || this.N1 == 1 || z3) {
            if (i3 < 0) {
                iCalculateScrollXForTab = 0;
            }
            scrollTo(iCalculateScrollXForTab, 0);
        }
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    public void l(boolean z) {
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            childAt.setMinimumWidth(getTabMinWidth());
            updateTabViewLayoutParams((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    public void m(int i3) {
        this.N1 = i3;
    }

    @kya
    public i newTab() {
        i iVarG = g();
        iVarG.h = this;
        iVarG.i = createTabView(iVarG);
        if (iVarG.j != -1) {
            iVarG.i.setId(iVarG.j);
        }
        return iVarG;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this);
        if (this.H1 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                setupWithViewPager((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.M1) {
            setupWithViewPager(null);
            this.M1 = false;
        }
    }

    @Override // android.view.View
    public void onDraw(@kya Canvas canvas) {
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            if (childAt instanceof TabView) {
                ((TabView) childAt).drawBackground(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        i7.wrap(accessibilityNodeInfo).setCollectionInfo(i7.f.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return isScrollingEnabled() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int iRound = Math.round(jjh.dpToPx(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i4);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i4) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iDpToPx = this.p1;
            if (iDpToPx <= 0) {
                iDpToPx = (int) (size - jjh.dpToPx(getContext(), 56));
            }
            this.n1 = iDpToPx;
        }
        super.onMeasure(i3, i4);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i5 = this.v1;
            if (i5 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i5 != 1) {
                if (i5 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || isScrollingEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void removeAllTabs() {
        for (int childCount = this.d.getChildCount() - 1; childCount >= 0; childCount--) {
            removeTabViewAt(childCount);
        }
        Iterator<i> it = this.b.iterator();
        while (it.hasNext()) {
            i next = it.next();
            it.remove();
            next.e();
            i(next);
        }
        this.c = null;
    }

    public void removeOnTabSelectedListener(@kya f fVar) {
        removeOnTabSelectedListener((c) fVar);
    }

    public void removeTab(@kya i iVar) {
        if (iVar.h != this) {
            throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
        }
        removeTabAt(iVar.getPosition());
    }

    public void removeTabAt(int i3) {
        i iVar = this.c;
        int position = iVar != null ? iVar.getPosition() : 0;
        removeTabViewAt(i3);
        i iVarRemove = this.b.remove(i3);
        if (iVarRemove != null) {
            iVarRemove.e();
            i(iVarRemove);
        }
        int size = this.b.size();
        int i4 = -1;
        for (int i5 = i3; i5 < size; i5++) {
            if (this.b.get(i5).getPosition() == this.a) {
                i4 = i5;
            }
            this.b.get(i5).f(i5);
        }
        this.a = i4;
        if (position == i3) {
            selectTab(this.b.isEmpty() ? null : this.b.get(Math.max(0, i3 - 1)));
        }
    }

    public void selectTab(@l1b i iVar) {
        selectTab(iVar, true);
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f3) {
        super.setElevation(f3);
        sp9.setElevation(this, f3);
    }

    public void setInlineLabel(boolean z) {
        if (this.w1 != z) {
            this.w1 = z;
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).k();
                }
            }
            applyModeAndGravity();
        }
    }

    public void setInlineLabelResource(@r81 int i3) {
        setInlineLabel(getResources().getBoolean(i3));
    }

    @Deprecated
    public void setOnTabSelectedListener(@l1b f fVar) {
        setOnTabSelectedListener((c) fVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        ensureScrollAnimator();
        this.G1.addListener(animatorListener);
    }

    public void setScrollPosition(int i3, float f3, boolean z) {
        setScrollPosition(i3, f3, z, true);
    }

    public void setSelectedTabIndicator(@l1b Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = mi4.wrap(drawable).mutate();
        this.g1 = drawableMutate;
        fj4.setTint(drawableMutate, this.h1);
        int intrinsicHeight = this.y1;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.g1.getIntrinsicHeight();
        }
        this.d.f(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(@m92 int i3) {
        this.h1 = i3;
        fj4.setTint(this.g1, i3);
        l(false);
    }

    public void setSelectedTabIndicatorGravity(int i3) {
        if (this.u1 != i3) {
            this.u1 = i3;
            vfh.postInvalidateOnAnimation(this.d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i3) {
        this.y1 = i3;
        this.d.f(i3);
    }

    public void setTabGravity(int i3) {
        if (this.s1 != i3) {
            this.s1 = i3;
            applyModeAndGravity();
        }
    }

    public void setTabIconTint(@l1b ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            updateAllTabs();
        }
    }

    public void setTabIconTintResource(@ba2 int i3) {
        setTabIconTint(r20.getColorStateList(getContext(), i3));
    }

    public void setTabIndicatorAnimationMode(int i3) {
        this.z1 = i3;
        if (i3 == 0) {
            this.B1 = new com.google.android.material.tabs.a();
            return;
        }
        if (i3 == 1) {
            this.B1 = new ep4();
        } else {
            if (i3 == 2) {
                this.B1 = new wd5();
                return;
            }
            throw new IllegalArgumentException(i3 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.x1 = z;
        this.d.jumpIndicatorToSelectedPosition();
        vfh.postInvalidateOnAnimation(this.d);
    }

    public void setTabMode(int i3) {
        if (i3 != this.v1) {
            this.v1 = i3;
            applyModeAndGravity();
        }
    }

    public void setTabRippleColor(@l1b ColorStateList colorStateList) {
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).updateBackgroundDrawable(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ba2 int i3) {
        setTabRippleColor(r20.getColorStateList(getContext(), i3));
    }

    public void setTabTextColors(@l1b ColorStateList colorStateList) {
        if (this.M != colorStateList) {
            this.M = colorStateList;
            updateAllTabs();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@l1b lub lubVar) {
        j(lubVar, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                View childAt = this.d.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).updateBackgroundDrawable(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@r81 int i3) {
        setUnboundedRipple(getResources().getBoolean(i3));
    }

    public void setupWithViewPager(@l1b ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public static class i {
        public static final int k = -1;

        @l1b
        public Object a;

        @l1b
        public Drawable b;

        @l1b
        public CharSequence c;

        @l1b
        public CharSequence d;

        @l1b
        public View f;

        @l1b
        public TabLayout h;

        @kya
        public TabView i;
        public int e = -1;

        @d
        public int g = 1;
        public int j = -1;

        public void e() {
            this.h = null;
            this.i = null;
            this.a = null;
            this.b = null;
            this.j = -1;
            this.c = null;
            this.d = null;
            this.e = -1;
            this.f = null;
        }

        public void f(int i) {
            this.e = i;
        }

        public void g() {
            TabView tabView = this.i;
            if (tabView != null) {
                tabView.j();
            }
        }

        @l1b
        public com.google.android.material.badge.a getBadge() {
            return this.i.getBadge();
        }

        @l1b
        public CharSequence getContentDescription() {
            TabView tabView = this.i;
            if (tabView == null) {
                return null;
            }
            return tabView.getContentDescription();
        }

        @l1b
        public View getCustomView() {
            return this.f;
        }

        @l1b
        public Drawable getIcon() {
            return this.b;
        }

        public int getId() {
            return this.j;
        }

        @kya
        public com.google.android.material.badge.a getOrCreateBadge() {
            return this.i.getOrCreateBadge();
        }

        public int getPosition() {
            return this.e;
        }

        @d
        public int getTabLabelVisibility() {
            return this.g;
        }

        @l1b
        public Object getTag() {
            return this.a;
        }

        @l1b
        public CharSequence getText() {
            return this.c;
        }

        public boolean isSelected() {
            TabLayout tabLayout = this.h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.e;
        }

        public void removeBadge() {
            this.i.removeBadge();
        }

        public void select() {
            TabLayout tabLayout = this.h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.selectTab(this);
        }

        @vn1
        @kya
        public i setContentDescription(@tkf int i) {
            TabLayout tabLayout = this.h;
            if (tabLayout != null) {
                return setContentDescription(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @vn1
        @kya
        public i setCustomView(@l1b View view) {
            this.f = view;
            g();
            return this;
        }

        @vn1
        @kya
        public i setIcon(@l1b Drawable drawable) {
            this.b = drawable;
            TabLayout tabLayout = this.h;
            if (tabLayout.s1 == 1 || tabLayout.v1 == 2) {
                tabLayout.l(true);
            }
            g();
            if (com.google.android.material.badge.b.a && this.i.hasBadgeDrawable() && this.i.e.isVisible()) {
                this.i.invalidate();
            }
            return this;
        }

        @vn1
        @kya
        public i setId(int i) {
            this.j = i;
            TabView tabView = this.i;
            if (tabView != null) {
                tabView.setId(i);
            }
            return this;
        }

        @vn1
        @kya
        public i setTabLabelVisibility(@d int i) {
            this.g = i;
            TabLayout tabLayout = this.h;
            if (tabLayout.s1 == 1 || tabLayout.v1 == 2) {
                tabLayout.l(true);
            }
            g();
            if (com.google.android.material.badge.b.a && this.i.hasBadgeDrawable() && this.i.e.isVisible()) {
                this.i.invalidate();
            }
            return this;
        }

        @vn1
        @kya
        public i setTag(@l1b Object obj) {
            this.a = obj;
            return this;
        }

        @vn1
        @kya
        public i setText(@l1b CharSequence charSequence) {
            if (TextUtils.isEmpty(this.d) && !TextUtils.isEmpty(charSequence)) {
                this.i.setContentDescription(charSequence);
            }
            this.c = charSequence;
            g();
            return this;
        }

        @vn1
        @kya
        public i setCustomView(@zj8 int i) {
            return setCustomView(LayoutInflater.from(this.i.getContext()).inflate(i, (ViewGroup) this.i, false));
        }

        @vn1
        @kya
        public i setContentDescription(@l1b CharSequence charSequence) {
            this.d = charSequence;
            g();
            return this;
        }

        @vn1
        @kya
        public i setText(@tkf int i) {
            TabLayout tabLayout = this.h;
            if (tabLayout != null) {
                return setText(tabLayout.getResources().getText(i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @vn1
        @kya
        public i setIcon(@ui4 int i) {
            TabLayout tabLayout = this.h;
            if (tabLayout != null) {
                return setIcon(r20.getDrawable(tabLayout.getContext(), i));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
    }

    public TabLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.tabStyle);
    }

    @Deprecated
    public void addOnTabSelectedListener(@l1b c cVar) {
        if (this.E1.contains(cVar)) {
            return;
        }
        this.E1.add(cVar);
    }

    public void addTab(@kya i iVar, int i3) {
        addTab(iVar, i3, this.b.isEmpty());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3) {
        addViewInternal(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void removeOnTabSelectedListener(@l1b c cVar) {
        this.E1.remove(cVar);
    }

    public void selectTab(@l1b i iVar, boolean z) {
        i iVar2 = this.c;
        if (iVar2 == iVar) {
            if (iVar2 != null) {
                dispatchTabReselected(iVar);
                animateToTab(iVar.getPosition());
                return;
            }
            return;
        }
        int position = iVar != null ? iVar.getPosition() : -1;
        if (z) {
            if ((iVar2 == null || iVar2.getPosition() == -1) && position != -1) {
                setScrollPosition(position, 0.0f, true);
            } else {
                animateToTab(position);
            }
            if (position != -1) {
                setSelectedTabView(position);
            }
        }
        this.c = iVar;
        if (iVar2 != null && iVar2.h != null) {
            dispatchTabUnselected(iVar2);
        }
        if (iVar != null) {
            dispatchTabSelected(iVar);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(@l1b c cVar) {
        c cVar2 = this.D1;
        if (cVar2 != null) {
            removeOnTabSelectedListener(cVar2);
        }
        this.D1 = cVar;
        if (cVar != null) {
            addOnTabSelectedListener(cVar);
        }
    }

    public void setScrollPosition(int i3, float f3, boolean z, boolean z2) {
        k(i3, f3, z, z2, true);
    }

    public void setupWithViewPager(@l1b ViewPager viewPager, boolean z) {
        setupWithViewPager(viewPager, z, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@kya Context context, @l1b AttributeSet attributeSet, int i3) {
        int i4 = P1;
        super(wp9.wrap(context, attributeSet, i3, i4), attributeSet, i3);
        this.a = -1;
        this.b = new ArrayList<>();
        this.L = -1;
        this.h1 = 0;
        this.n1 = Integer.MAX_VALUE;
        this.y1 = -1;
        this.E1 = new ArrayList<>();
        this.O1 = new wmc.b(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        h hVar = new h(context2);
        this.d = hVar;
        super.addView(hVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.TabLayout, i3, i4, R.styleable.TabLayout_tabTextAppearance);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            rp9 rp9Var = new rp9();
            rp9Var.setFillColor(ColorStateList.valueOf(colorDrawable.getColor()));
            rp9Var.initializeElevationOverlay(context2);
            rp9Var.setElevation(vfh.getElevation(this));
            vfh.setBackground(this, rp9Var);
        }
        setSelectedTabIndicator(qp9.getDrawable(context2, typedArrayObtainStyledAttributes, R.styleable.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayObtainStyledAttributes.getColor(R.styleable.TabLayout_tabIndicatorColor, 0));
        hVar.f(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayObtainStyledAttributes.getBoolean(R.styleable.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabPadding, 0);
        this.C = dimensionPixelSize;
        this.m = dimensionPixelSize;
        this.f = dimensionPixelSize;
        this.e = dimensionPixelSize;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingTop, this.f);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingEnd, this.m);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabPaddingBottom, this.C);
        if (t7g.isMaterial3Theme(context2)) {
            this.F = R.attr.textAppearanceTitleSmall;
        } else {
            this.F = R.attr.textAppearanceButton;
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.TabLayout_tabTextAppearance, R.style.TextAppearance_Design_Tab);
        this.H = resourceId;
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.TextAppearance);
        try {
            this.j1 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, 0);
            this.M = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes2, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.TabLayout_tabSelectedTextAppearance)) {
                this.L = typedArrayObtainStyledAttributes.getResourceId(R.styleable.TabLayout_tabSelectedTextAppearance, resourceId);
            }
            int i5 = this.L;
            if (i5 != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(i5, androidx.appcompat.R.styleable.TextAppearance);
                try {
                    this.k1 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(androidx.appcompat.R.styleable.TextAppearance_android_textSize, (int) this.j1);
                    ColorStateList colorStateList = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes3, androidx.appcompat.R.styleable.TextAppearance_android_textColor);
                    if (colorStateList != null) {
                        this.M = createColorStateList(this.M.getDefaultColor(), colorStateList.getColorForState(new int[]{android.R.attr.state_selected}, colorStateList.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes3.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes3.recycle();
                    throw th;
                }
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.TabLayout_tabTextColor)) {
                this.M = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.TabLayout_tabTextColor);
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.TabLayout_tabSelectedTextColor)) {
                this.M = createColorStateList(this.M.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(R.styleable.TabLayout_tabSelectedTextColor, 0));
            }
            this.N = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.TabLayout_tabIconTint);
            this.i1 = jjh.parseTintMode(typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabIconTintMode, -1), null);
            this.Q = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.TabLayout_tabRippleColor);
            this.t1 = typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabIndicatorAnimationDuration, 300);
            this.C1 = wja.resolveThemeInterpolator(context2, R.attr.motionEasingEmphasizedInterpolator, qy.b);
            this.o1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabMinWidth, -1);
            this.p1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabMaxWidth, -1);
            this.m1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.TabLayout_tabBackground, 0);
            this.r1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.TabLayout_tabContentStart, 0);
            this.v1 = typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabMode, 1);
            this.s1 = typedArrayObtainStyledAttributes.getInt(R.styleable.TabLayout_tabGravity, 0);
            this.w1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TabLayout_tabInlineLabel, false);
            this.A1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TabLayout_tabUnboundedRipple, false);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.l1 = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.q1 = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            applyModeAndGravity();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    private void setupWithViewPager(@l1b ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.H1;
        if (viewPager2 != null) {
            m mVar = this.K1;
            if (mVar != null) {
                viewPager2.removeOnPageChangeListener(mVar);
            }
            b bVar = this.L1;
            if (bVar != null) {
                this.H1.removeOnAdapterChangeListener(bVar);
            }
        }
        c cVar = this.F1;
        if (cVar != null) {
            removeOnTabSelectedListener(cVar);
            this.F1 = null;
        }
        if (viewPager != null) {
            this.H1 = viewPager;
            if (this.K1 == null) {
                this.K1 = new m(this);
            }
            this.K1.a();
            viewPager.addOnPageChangeListener(this.K1);
            n nVar = new n(viewPager);
            this.F1 = nVar;
            addOnTabSelectedListener((c) nVar);
            lub adapter = viewPager.getAdapter();
            if (adapter != null) {
                j(adapter, z);
            }
            if (this.L1 == null) {
                this.L1 = new b();
            }
            this.L1.a(z);
            viewPager.addOnAdapterChangeListener(this.L1);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.H1 = null;
            j(null, false);
        }
        this.M1 = z2;
    }

    public void addTab(@kya i iVar, boolean z) {
        addTab(iVar, this.b.size(), z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    public void addTab(@kya i iVar, int i3, boolean z) {
        if (iVar.h == this) {
            configureTab(iVar, i3);
            addTabView(iVar);
            if (z) {
                iVar.select();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        addViewInternal(view);
    }

    public void setTabTextColors(int i3, int i4) {
        setTabTextColors(createColorStateList(i3, i4));
    }

    public void setSelectedTabIndicator(@ui4 int i3) {
        if (i3 != 0) {
            setSelectedTabIndicator(r20.getDrawable(getContext(), i3));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }
}
