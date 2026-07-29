package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import defpackage.b0i;
import defpackage.fpd;
import defpackage.g1g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mpe;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.rjc;
import defpackage.rp9;
import defpackage.t7g;
import defpackage.tkf;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.z1g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class a extends Drawable implements z1g.b {
    public static final int Q = 8388661;
    public static final int X = 8388659;
    public static final int Y = 8388693;
    public static final int Z = 8388691;
    public static final int g1 = 9;

    @qnf
    public static final int h1 = R.style.Widget_MaterialComponents_Badge;

    @qb0
    public static final int i1 = R.attr.badgeStyle;
    public static final String j1 = "+";
    public static final int k1 = 0;
    public static final int l1 = 1;
    public static final int m1 = -1;
    public int C;
    public float F;
    public float H;
    public float L;

    @l1b
    public WeakReference<View> M;

    @l1b
    public WeakReference<FrameLayout> N;

    @kya
    public final WeakReference<Context> a;

    @kya
    public final rp9 b;

    @kya
    public final z1g c;

    @kya
    public final Rect d;

    @kya
    public final BadgeState e;
    public float f;
    public float m;

    /* JADX INFO: renamed from: com.google.android.material.badge.a$a, reason: collision with other inner class name */
    public class RunnableC0243a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ FrameLayout b;

        public RunnableC0243a(View view, FrameLayout frameLayout) {
            this.a = view;
            this.b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.updateBadgeCoordinates(this.a, this.b);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private a(@kya Context context, @b0i int i, @qb0 int i2, @qnf int i3, @l1b BadgeState.State state) {
        this.a = new WeakReference<>(context);
        t7g.checkMaterialTheme(context);
        this.d = new Rect();
        z1g z1gVar = new z1g(this);
        this.c = z1gVar;
        z1gVar.getTextPaint().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i, i2, i3, state);
        this.e = badgeState;
        this.b = new rp9(mpe.builder(context, badgeState.x() ? badgeState.k() : badgeState.h(), badgeState.x() ? badgeState.j() : badgeState.g()).build());
        restoreState();
    }

    @kya
    public static a a(@kya Context context, @kya BadgeState.State state) {
        return new a(context, 0, i1, h1, state);
    }

    private void calculateCenterAndBounds(@kya Rect rect, @kya View view) {
        float f = !hasNumber() ? this.e.c : this.e.d;
        this.F = f;
        if (f != -1.0f) {
            this.L = f;
            this.H = f;
        } else {
            this.L = Math.round((!hasNumber() ? this.e.f : this.e.h) / 2.0f);
            this.H = Math.round((!hasNumber() ? this.e.e : this.e.g) / 2.0f);
        }
        if (getNumber() > 9) {
            this.H = Math.max(this.H, (this.c.getTextWidth(getBadgeText()) / 2.0f) + this.e.i);
        }
        int totalVerticalOffsetForState = getTotalVerticalOffsetForState();
        int iF = this.e.f();
        if (iF == 8388691 || iF == 8388693) {
            this.m = rect.bottom - totalVerticalOffsetForState;
        } else {
            this.m = rect.top + totalVerticalOffsetForState;
        }
        int totalHorizontalOffsetForState = getTotalHorizontalOffsetForState();
        int iF2 = this.e.f();
        if (iF2 == 8388659 || iF2 == 8388691) {
            this.f = vfh.getLayoutDirection(view) == 0 ? (rect.left - this.H) + totalHorizontalOffsetForState : (rect.right + this.H) - totalHorizontalOffsetForState;
        } else {
            this.f = vfh.getLayoutDirection(view) == 0 ? (rect.right + this.H) - totalHorizontalOffsetForState : (rect.left - this.H) + totalHorizontalOffsetForState;
        }
    }

    @kya
    public static a create(@kya Context context) {
        return new a(context, 0, i1, h1, null);
    }

    @kya
    public static a createFromResource(@kya Context context, @b0i int i) {
        return new a(context, i, i1, h1, null);
    }

    private void drawText(Canvas canvas) {
        Rect rect = new Rect();
        String badgeText = getBadgeText();
        this.c.getTextPaint().getTextBounds(badgeText, 0, badgeText.length(), rect);
        canvas.drawText(badgeText, this.f, this.m + (rect.height() / 2), this.c.getTextPaint());
    }

    @kya
    private String getBadgeText() {
        if (getNumber() <= this.C) {
            return NumberFormat.getInstance(this.e.s()).format(getNumber());
        }
        Context context = this.a.get();
        return context == null ? "" : String.format(this.e.s(), context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.C), "+");
    }

    private int getTotalHorizontalOffsetForState() {
        int iO = hasNumber() ? this.e.o() : this.e.p();
        if (this.e.l == 1) {
            iO += hasNumber() ? this.e.k : this.e.j;
        }
        return iO + this.e.b();
    }

    private int getTotalVerticalOffsetForState() {
        int iV = hasNumber() ? this.e.v() : this.e.w();
        if (this.e.l == 0) {
            iV -= Math.round(this.L);
        }
        return iV + this.e.c();
    }

    private void onAlphaUpdated() {
        this.c.getTextPaint().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void onBackgroundColorUpdated() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.e.e());
        if (this.b.getFillColor() != colorStateListValueOf) {
            this.b.setFillColor(colorStateListValueOf);
            invalidateSelf();
        }
    }

    private void onBadgeGravityUpdated() {
        WeakReference<View> weakReference = this.M;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.M.get();
        WeakReference<FrameLayout> weakReference2 = this.N;
        updateBadgeCoordinates(view, weakReference2 != null ? weakReference2.get() : null);
    }

    private void onBadgeShapeAppearanceUpdated() {
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        this.b.setShapeAppearanceModel(mpe.builder(context, this.e.x() ? this.e.k() : this.e.h(), this.e.x() ? this.e.j() : this.e.g()).build());
        invalidateSelf();
    }

    private void onBadgeTextAppearanceUpdated() {
        g1g g1gVar;
        Context context = this.a.get();
        if (context == null || this.c.getTextAppearance() == (g1gVar = new g1g(context, this.e.u()))) {
            return;
        }
        this.c.setTextAppearance(g1gVar, context);
        onBadgeTextColorUpdated();
        updateCenterAndBounds();
        invalidateSelf();
    }

    private void onBadgeTextColorUpdated() {
        this.c.getTextPaint().setColor(this.e.i());
        invalidateSelf();
    }

    private void onMaxCharacterCountUpdated() {
        updateMaxBadgeNumber();
        this.c.setTextWidthDirty(true);
        updateCenterAndBounds();
        invalidateSelf();
    }

    private void onNumberUpdated() {
        this.c.setTextWidthDirty(true);
        onBadgeShapeAppearanceUpdated();
        updateCenterAndBounds();
        invalidateSelf();
    }

    private void onVisibilityUpdated() {
        boolean zY = this.e.y();
        setVisible(zY, false);
        if (!com.google.android.material.badge.b.a || getCustomBadgeParent() == null || zY) {
            return;
        }
        ((ViewGroup) getCustomBadgeParent().getParent()).invalidate();
    }

    private void restoreState() {
        onBadgeShapeAppearanceUpdated();
        onBadgeTextAppearanceUpdated();
        onMaxCharacterCountUpdated();
        onNumberUpdated();
        onAlphaUpdated();
        onBackgroundColorUpdated();
        onBadgeTextColorUpdated();
        onBadgeGravityUpdated();
        updateCenterAndBounds();
        onVisibilityUpdated();
    }

    private void tryWrapAnchorInCompatParent(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R.id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.N;
            if (weakReference == null || weakReference.get() != viewGroup) {
                updateAnchorParentToNotClip(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R.id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.N = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC0243a(view, frameLayout));
            }
        }
    }

    private static void updateAnchorParentToNotClip(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void updateCenterAndBounds() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.M;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.N;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || com.google.android.material.badge.b.a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        calculateCenterAndBounds(rect2, view);
        com.google.android.material.badge.b.updateBadgeBounds(this.d, this.f, this.m, this.H, this.L);
        float f = this.F;
        if (f != -1.0f) {
            this.b.setCornerSize(f);
        }
        if (rect.equals(this.d)) {
            return;
        }
        this.b.setBounds(this.d);
    }

    private void updateMaxBadgeNumber() {
        this.C = ((int) Math.pow(10.0d, ((double) getMaxCharacterCount()) - 1.0d)) - 1;
    }

    public int b() {
        return this.e.b();
    }

    @v1d
    public int c() {
        return this.e.c();
    }

    public void clearNumber() {
        if (hasNumber()) {
            this.e.a();
            onNumberUpdated();
        }
    }

    @kya
    public BadgeState.State d() {
        return this.e.t();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.b.draw(canvas);
        if (hasNumber()) {
            drawText(canvas);
        }
    }

    public void e(int i) {
        this.e.z(i);
        updateCenterAndBounds();
    }

    public void f(@v1d int i) {
        this.e.A(i);
        updateCenterAndBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.e.d();
    }

    @m92
    public int getBackgroundColor() {
        return this.b.getFillColor().getDefaultColor();
    }

    public int getBadgeGravity() {
        return this.e.f();
    }

    @kya
    public Locale getBadgeNumberLocale() {
        return this.e.s();
    }

    @m92
    public int getBadgeTextColor() {
        return this.c.getTextPaint().getColor();
    }

    @l1b
    public CharSequence getContentDescription() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!hasNumber()) {
            return this.e.m();
        }
        if (this.e.n() == 0 || (context = this.a.get()) == null) {
            return null;
        }
        return getNumber() <= this.C ? context.getResources().getQuantityString(this.e.n(), getNumber(), Integer.valueOf(getNumber())) : context.getString(this.e.l(), Integer.valueOf(this.C));
    }

    @l1b
    public FrameLayout getCustomBadgeParent() {
        WeakReference<FrameLayout> weakReference = this.N;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getHorizontalOffset() {
        return this.e.p();
    }

    @v1d
    public int getHorizontalOffsetWithText() {
        return this.e.o();
    }

    @v1d
    public int getHorizontalOffsetWithoutText() {
        return this.e.p();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    public int getMaxCharacterCount() {
        return this.e.q();
    }

    public int getNumber() {
        if (hasNumber()) {
            return this.e.r();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int getVerticalOffset() {
        return this.e.w();
    }

    @v1d
    public int getVerticalOffsetWithText() {
        return this.e.v();
    }

    @v1d
    public int getVerticalOffsetWithoutText() {
        return this.e.w();
    }

    public boolean hasNumber() {
        return this.e.x();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, z1g.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // z1g.b
    @fpd({fpd.a.LIBRARY_GROUP})
    public void onTextSizeChange() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.e.B(i);
        onAlphaUpdated();
    }

    public void setBackgroundColor(@m92 int i) {
        this.e.C(i);
        onBackgroundColorUpdated();
    }

    public void setBadgeGravity(int i) {
        if (this.e.f() != i) {
            this.e.D(i);
            onBadgeGravityUpdated();
        }
    }

    public void setBadgeNumberLocale(@kya Locale locale) {
        if (locale.equals(this.e.s())) {
            return;
        }
        this.e.Q(locale);
        invalidateSelf();
    }

    public void setBadgeTextColor(@m92 int i) {
        if (this.c.getTextPaint().getColor() != i) {
            this.e.G(i);
            onBadgeTextColorUpdated();
        }
    }

    public void setBadgeWithTextShapeAppearance(@qnf int i) {
        this.e.I(i);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithTextShapeAppearanceOverlay(@qnf int i) {
        this.e.H(i);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithoutTextShapeAppearance(@qnf int i) {
        this.e.F(i);
        onBadgeShapeAppearanceUpdated();
    }

    public void setBadgeWithoutTextShapeAppearanceOverlay(@qnf int i) {
        this.e.E(i);
        onBadgeShapeAppearanceUpdated();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void setContentDescriptionExceedsMaxBadgeNumberStringResource(@tkf int i) {
        this.e.J(i);
    }

    public void setContentDescriptionNumberless(CharSequence charSequence) {
        this.e.K(charSequence);
    }

    public void setContentDescriptionQuantityStringsResource(@rjc int i) {
        this.e.L(i);
    }

    public void setHorizontalOffset(int i) {
        setHorizontalOffsetWithoutText(i);
        setHorizontalOffsetWithText(i);
    }

    public void setHorizontalOffsetWithText(@v1d int i) {
        this.e.M(i);
        updateCenterAndBounds();
    }

    public void setHorizontalOffsetWithoutText(@v1d int i) {
        this.e.N(i);
        updateCenterAndBounds();
    }

    public void setMaxCharacterCount(int i) {
        if (this.e.q() != i) {
            this.e.O(i);
            onMaxCharacterCountUpdated();
        }
    }

    public void setNumber(int i) {
        int iMax = Math.max(0, i);
        if (this.e.r() != iMax) {
            this.e.P(iMax);
            onNumberUpdated();
        }
    }

    public void setTextAppearance(@qnf int i) {
        this.e.R(i);
        onBadgeTextAppearanceUpdated();
    }

    public void setVerticalOffset(int i) {
        setVerticalOffsetWithoutText(i);
        setVerticalOffsetWithText(i);
    }

    public void setVerticalOffsetWithText(@v1d int i) {
        this.e.S(i);
        updateCenterAndBounds();
    }

    public void setVerticalOffsetWithoutText(@v1d int i) {
        this.e.T(i);
        updateCenterAndBounds();
    }

    public void setVisible(boolean z) {
        this.e.U(z);
        onVisibilityUpdated();
    }

    @Deprecated
    public void updateBadgeCoordinates(@kya View view, @l1b ViewGroup viewGroup) {
        if (!(viewGroup instanceof FrameLayout)) {
            throw new IllegalArgumentException("customBadgeParent must be a FrameLayout");
        }
        updateBadgeCoordinates(view, (FrameLayout) viewGroup);
    }

    public void updateBadgeCoordinates(@kya View view) {
        updateBadgeCoordinates(view, (FrameLayout) null);
    }

    public void updateBadgeCoordinates(@kya View view, @l1b FrameLayout frameLayout) {
        this.M = new WeakReference<>(view);
        boolean z = com.google.android.material.badge.b.a;
        if (z && frameLayout == null) {
            tryWrapAnchorInCompatParent(view);
        } else {
            this.N = new WeakReference<>(frameLayout);
        }
        if (!z) {
            updateAnchorParentToNotClip(view);
        }
        updateCenterAndBounds();
        invalidateSelf();
    }
}
