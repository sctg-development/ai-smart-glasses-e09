package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import defpackage.di9;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.hq9;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qy;
import defpackage.rq1;
import defpackage.sq1;
import defpackage.za2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements rq1 {
    public static final String j = "CarouselLayoutManager";
    public int a;
    public int b;
    public int c;

    @kya
    public sq1 f;

    @l1b
    public com.google.android.material.carousel.b g;

    @l1b
    public com.google.android.material.carousel.a h;
    public boolean d = false;
    public final c e = new c();
    public int i = 0;

    public class a extends LinearSmoothScroller {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        public int calculateDxToMakeVisible(View view, int i) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return (int) (CarouselLayoutManager.this.a - carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.g.b(), CarouselLayoutManager.this.getPosition(view)));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
        @l1b
        public PointF computeScrollVectorForPosition(int i) {
            if (CarouselLayoutManager.this.g == null) {
                return null;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return new PointF(carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.g.b(), i) - CarouselLayoutManager.this.a, 0.0f);
        }
    }

    public static final class b {
        public View a;
        public float b;
        public d c;

        public b(View view, float f, d dVar) {
            this.a = view;
            this.b = f;
            this.c = dVar;
        }
    }

    public static class c extends RecyclerView.ItemDecoration {
        public final Paint a;
        public List<com.google.android.material.carousel.a.c> b;

        public c() {
            Paint paint = new Paint();
            this.a = paint;
            this.b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        public void a(List<com.google.android.material.carousel.a.c> list) {
            this.b = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(@kya Canvas canvas, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
            super.onDrawOver(canvas, recyclerView, state);
            this.a.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
            for (com.google.android.material.carousel.a.c cVar : this.b) {
                this.a.setColor(za2.blendARGB(-65281, -16776961, cVar.c));
                canvas.drawLine(cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).getParentTop(), cVar.b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).getParentBottom(), this.a);
            }
        }
    }

    public static class d {
        public final com.google.android.material.carousel.a.c a;
        public final com.google.android.material.carousel.a.c b;

        public d(com.google.android.material.carousel.a.c cVar, com.google.android.material.carousel.a.c cVar2) {
            fqc.checkArgument(cVar.a <= cVar2.a);
            this.a = cVar;
            this.b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        setCarouselStrategy(new com.google.android.material.carousel.c());
    }

    private void addAndLayoutView(View view, int i, float f) {
        float fD = this.h.d() / 2.0f;
        addView(view, i);
        layoutDecoratedWithMargins(view, (int) (f - fD), getParentTop(), (int) (f + fD), getParentBottom());
    }

    private int addEnd(int i, int i2) {
        return isLayoutRtl() ? i - i2 : i + i2;
    }

    private int addStart(int i, int i2) {
        return isLayoutRtl() ? i + i2 : i - i2;
    }

    private void addViewsEnd(RecyclerView.Recycler recycler, RecyclerView.State state, int i) {
        int iCalculateChildStartForFill = calculateChildStartForFill(i);
        while (i < state.getItemCount()) {
            b bVarMakeChildCalculations = makeChildCalculations(recycler, iCalculateChildStartForFill, i);
            if (isLocOffsetOutOfFillBoundsEnd(bVarMakeChildCalculations.b, bVarMakeChildCalculations.c)) {
                return;
            }
            iCalculateChildStartForFill = addEnd(iCalculateChildStartForFill, (int) this.h.d());
            if (!isLocOffsetOutOfFillBoundsStart(bVarMakeChildCalculations.b, bVarMakeChildCalculations.c)) {
                addAndLayoutView(bVarMakeChildCalculations.a, -1, bVarMakeChildCalculations.b);
            }
            i++;
        }
    }

    private void addViewsStart(RecyclerView.Recycler recycler, int i) {
        int iCalculateChildStartForFill = calculateChildStartForFill(i);
        while (i >= 0) {
            b bVarMakeChildCalculations = makeChildCalculations(recycler, iCalculateChildStartForFill, i);
            if (isLocOffsetOutOfFillBoundsStart(bVarMakeChildCalculations.b, bVarMakeChildCalculations.c)) {
                return;
            }
            iCalculateChildStartForFill = addStart(iCalculateChildStartForFill, (int) this.h.d());
            if (!isLocOffsetOutOfFillBoundsEnd(bVarMakeChildCalculations.b, bVarMakeChildCalculations.c)) {
                addAndLayoutView(bVarMakeChildCalculations.a, 0, bVarMakeChildCalculations.b);
            }
            i--;
        }
    }

    private float calculateChildOffsetCenterForLocation(View view, float f, d dVar) {
        com.google.android.material.carousel.a.c cVar = dVar.a;
        float f2 = cVar.b;
        com.google.android.material.carousel.a.c cVar2 = dVar.b;
        float fLerp = qy.lerp(f2, cVar2.b, cVar.a, cVar2.a, f);
        if (dVar.b != this.h.c() && dVar.a != this.h.h()) {
            return fLerp;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float fD = (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) / this.h.d();
        com.google.android.material.carousel.a.c cVar3 = dVar.b;
        return fLerp + ((f - cVar3.a) * ((1.0f - cVar3.c) + fD));
    }

    private int calculateChildStartForFill(int i) {
        return addEnd(getParentStart() - this.a, (int) (this.h.d() * i));
    }

    private int calculateEndHorizontalScroll(RecyclerView.State state, com.google.android.material.carousel.b bVar) {
        boolean zIsLayoutRtl = isLayoutRtl();
        com.google.android.material.carousel.a aVarC = zIsLayoutRtl ? bVar.c() : bVar.d();
        com.google.android.material.carousel.a.c cVarA = zIsLayoutRtl ? aVarC.a() : aVarC.f();
        float itemCount = (((state.getItemCount() - 1) * aVarC.d()) + getPaddingEnd()) * (zIsLayoutRtl ? -1.0f : 1.0f);
        float parentStart = cVarA.a - getParentStart();
        float parentEnd = getParentEnd() - cVarA.a;
        if (Math.abs(parentStart) > Math.abs(itemCount)) {
            return 0;
        }
        return (int) ((itemCount - parentStart) + parentEnd);
    }

    private static int calculateShouldHorizontallyScrollBy(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        if (i5 < i3) {
            return i3 - i2;
        }
        return i5 > i4 ? i4 - i2 : i;
    }

    private int calculateStartHorizontalScroll(com.google.android.material.carousel.b bVar) {
        boolean zIsLayoutRtl = isLayoutRtl();
        com.google.android.material.carousel.a aVarD = zIsLayoutRtl ? bVar.d() : bVar.c();
        return (int) (((getPaddingStart() * (zIsLayoutRtl ? 1 : -1)) + getParentStart()) - addStart((int) (zIsLayoutRtl ? aVarD.f() : aVarD.a()).a, (int) (aVarD.d() / 2.0f)));
    }

    private void fill(RecyclerView.Recycler recycler, RecyclerView.State state) {
        removeAndRecycleOutOfBoundsViews(recycler);
        if (getChildCount() == 0) {
            addViewsStart(recycler, this.i - 1);
            addViewsEnd(recycler, state, this.i);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            addViewsStart(recycler, position - 1);
            addViewsEnd(recycler, state, position2 + 1);
        }
        validateChildOrderIfDebugging();
    }

    private float getDecoratedCenterXWithMargins(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return rect.centerX();
    }

    private float getMaskedItemSizeForLocOffset(float f, d dVar) {
        com.google.android.material.carousel.a.c cVar = dVar.a;
        float f2 = cVar.d;
        com.google.android.material.carousel.a.c cVar2 = dVar.b;
        return qy.lerp(f2, cVar2.d, cVar.b, cVar2.b, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getParentBottom() {
        return getHeight() - getPaddingBottom();
    }

    private int getParentEnd() {
        if (isLayoutRtl()) {
            return 0;
        }
        return getWidth();
    }

    private int getParentStart() {
        if (isLayoutRtl()) {
            return getWidth();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getParentTop() {
        return getPaddingTop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getScrollOffsetForPosition(com.google.android.material.carousel.a aVar, int i) {
        return isLayoutRtl() ? (int) (((getContainerWidth() - aVar.f().a) - (i * aVar.d())) - (aVar.d() / 2.0f)) : (int) (((i * aVar.d()) - aVar.a().a) + (aVar.d() / 2.0f));
    }

    private static d getSurroundingKeylineRange(List<com.google.android.material.carousel.a.c> list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        float f3 = -3.4028235E38f;
        float f4 = Float.MAX_VALUE;
        float f5 = Float.MAX_VALUE;
        for (int i5 = 0; i5 < list.size(); i5++) {
            com.google.android.material.carousel.a.c cVar = list.get(i5);
            float f6 = z ? cVar.b : cVar.a;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f4) {
                i3 = i5;
                f4 = fAbs;
            }
            if (f6 <= f5) {
                i2 = i5;
                f5 = f6;
            }
            if (f6 > f3) {
                i4 = i5;
                f3 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new d(list.get(i), list.get(i3));
    }

    private boolean isLayoutRtl() {
        return getLayoutDirection() == 1;
    }

    private boolean isLocOffsetOutOfFillBoundsEnd(float f, d dVar) {
        int iAddStart = addStart((int) f, (int) (getMaskedItemSizeForLocOffset(f, dVar) / 2.0f));
        if (isLayoutRtl()) {
            if (iAddStart >= 0) {
                return false;
            }
        } else if (iAddStart <= getContainerWidth()) {
            return false;
        }
        return true;
    }

    private boolean isLocOffsetOutOfFillBoundsStart(float f, d dVar) {
        int iAddEnd = addEnd((int) f, (int) (getMaskedItemSizeForLocOffset(f, dVar) / 2.0f));
        if (isLayoutRtl()) {
            if (iAddEnd <= getContainerWidth()) {
                return false;
            }
        } else if (iAddEnd >= 0) {
            return false;
        }
        return true;
    }

    private void logChildrenIfDebugging() {
        if (this.d && Log.isLoggable(j, 3)) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                float decoratedCenterXWithMargins = getDecoratedCenterXWithMargins(childAt);
                StringBuilder sb = new StringBuilder();
                sb.append("item position ");
                sb.append(getPosition(childAt));
                sb.append(", center:");
                sb.append(decoratedCenterXWithMargins);
                sb.append(", child index:");
                sb.append(i);
            }
        }
    }

    private b makeChildCalculations(RecyclerView.Recycler recycler, float f, int i) {
        float fD = this.h.d() / 2.0f;
        View viewForPosition = recycler.getViewForPosition(i);
        measureChildWithMargins(viewForPosition, 0, 0);
        float fAddEnd = addEnd((int) f, (int) fD);
        d surroundingKeylineRange = getSurroundingKeylineRange(this.h.e(), fAddEnd, false);
        float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(viewForPosition, fAddEnd, surroundingKeylineRange);
        updateChildMaskForLocation(viewForPosition, fAddEnd, surroundingKeylineRange);
        return new b(viewForPosition, fCalculateChildOffsetCenterForLocation, surroundingKeylineRange);
    }

    private void offsetChildLeftAndRight(View view, float f, float f2, Rect rect) {
        float fAddEnd = addEnd((int) f, (int) f2);
        d surroundingKeylineRange = getSurroundingKeylineRange(this.h.e(), fAddEnd, false);
        float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(view, fAddEnd, surroundingKeylineRange);
        updateChildMaskForLocation(view, fAddEnd, surroundingKeylineRange);
        super.getDecoratedBoundsWithMargins(view, rect);
        view.offsetLeftAndRight((int) (fCalculateChildOffsetCenterForLocation - (rect.left + f2)));
    }

    private void removeAndRecycleOutOfBoundsViews(RecyclerView.Recycler recycler) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float decoratedCenterXWithMargins = getDecoratedCenterXWithMargins(childAt);
            if (!isLocOffsetOutOfFillBoundsStart(decoratedCenterXWithMargins, getSurroundingKeylineRange(this.h.e(), decoratedCenterXWithMargins, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, recycler);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float decoratedCenterXWithMargins2 = getDecoratedCenterXWithMargins(childAt2);
            if (!isLocOffsetOutOfFillBoundsEnd(decoratedCenterXWithMargins2, getSurroundingKeylineRange(this.h.e(), decoratedCenterXWithMargins2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, recycler);
            }
        }
    }

    private int scrollBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        int iCalculateShouldHorizontallyScrollBy = calculateShouldHorizontallyScrollBy(i, this.a, this.b, this.c);
        this.a += iCalculateShouldHorizontallyScrollBy;
        updateCurrentKeylineStateForScrollOffset();
        float fD = this.h.d() / 2.0f;
        int iCalculateChildStartForFill = calculateChildStartForFill(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            offsetChildLeftAndRight(getChildAt(i2), iCalculateChildStartForFill, fD, rect);
            iCalculateChildStartForFill = addEnd(iCalculateChildStartForFill, (int) this.h.d());
        }
        fill(recycler, state);
        return iCalculateShouldHorizontallyScrollBy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateChildMaskForLocation(View view, float f, d dVar) {
        if (view instanceof di9) {
            com.google.android.material.carousel.a.c cVar = dVar.a;
            float f2 = cVar.c;
            com.google.android.material.carousel.a.c cVar2 = dVar.b;
            ((di9) view).setMaskXPercentage(qy.lerp(f2, cVar2.c, cVar.a, cVar2.a, f));
        }
    }

    private void updateCurrentKeylineStateForScrollOffset() {
        int i = this.c;
        int i2 = this.b;
        if (i <= i2) {
            this.h = isLayoutRtl() ? this.g.d() : this.g.c();
        } else {
            this.h = this.g.getShiftedState(this.a, i2, i);
        }
        this.e.a(this.h.e());
    }

    private void validateChildOrderIfDebugging() {
        if (!this.d || getChildCount() < 1) {
            return;
        }
        int i = 0;
        while (i < getChildCount() - 1) {
            int position = getPosition(getChildAt(i));
            int i2 = i + 1;
            int position2 = getPosition(getChildAt(i2));
            if (position > position2) {
                logChildrenIfDebugging();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i + "] had adapter position [" + position + "] and child at index [" + i2 + "] had adapter position [" + position2 + "].");
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(@kya RecyclerView.State state) {
        return (int) this.g.b().d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(@kya RecyclerView.State state) {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(@kya RecyclerView.State state) {
        return this.c - this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // defpackage.rq1
    public int getContainerWidth() {
        return getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void getDecoratedBoundsWithMargins(@kya View view, @kya Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterX = rect.centerX();
        float fWidth = (rect.width() - getMaskedItemSizeForLocOffset(fCenterX, getSurroundingKeylineRange(this.h.e(), fCenterX, true))) / 2.0f;
        rect.set((int) (rect.left + fWidth), rect.top, (int) (rect.right - fWidth), rect.bottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(@kya View view, int i, int i2) {
        if (!(view instanceof di9)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i3 = i + rect.left + rect.right;
        int i4 = i2 + rect.top + rect.bottom;
        com.google.android.material.carousel.b bVar = this.g;
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, (int) (bVar != null ? bVar.b().d() : ((ViewGroup.MarginLayoutParams) layoutParams).width), canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(@kya AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() <= 0) {
            removeAndRecycleAllViews(recycler);
            this.i = 0;
            return;
        }
        boolean zIsLayoutRtl = isLayoutRtl();
        boolean z = this.g == null;
        if (z) {
            View viewForPosition = recycler.getViewForPosition(0);
            measureChildWithMargins(viewForPosition, 0, 0);
            com.google.android.material.carousel.a aVarB = this.f.b(this, viewForPosition);
            if (zIsLayoutRtl) {
                aVarB = com.google.android.material.carousel.a.j(aVarB);
            }
            this.g = com.google.android.material.carousel.b.a(this, aVarB);
        }
        int iCalculateStartHorizontalScroll = calculateStartHorizontalScroll(this.g);
        int iCalculateEndHorizontalScroll = calculateEndHorizontalScroll(state, this.g);
        int i = zIsLayoutRtl ? iCalculateEndHorizontalScroll : iCalculateStartHorizontalScroll;
        this.b = i;
        if (zIsLayoutRtl) {
            iCalculateEndHorizontalScroll = iCalculateStartHorizontalScroll;
        }
        this.c = iCalculateEndHorizontalScroll;
        if (z) {
            this.a = iCalculateStartHorizontalScroll;
        } else {
            int i2 = this.a;
            this.a = i2 + calculateShouldHorizontallyScrollBy(0, i2, i, iCalculateEndHorizontalScroll);
        }
        this.i = hq9.clamp(this.i, 0, state.getItemCount());
        updateCurrentKeylineStateForScrollOffset();
        detachAndScrapAttachedViews(recycler);
        fill(recycler, state);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (getChildCount() == 0) {
            this.i = 0;
        } else {
            this.i = getPosition(getChildAt(0));
        }
        validateChildOrderIfDebugging();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(@kya RecyclerView recyclerView, @kya View view, @kya Rect rect, boolean z, boolean z2) {
        com.google.android.material.carousel.b bVar = this.g;
        if (bVar == null) {
            return false;
        }
        int scrollOffsetForPosition = getScrollOffsetForPosition(bVar.b(), getPosition(view)) - this.a;
        if (z2 || scrollOffsetForPosition == 0) {
            return false;
        }
        recyclerView.scrollBy(scrollOffsetForPosition, 0);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollHorizontally()) {
            return scrollBy(i, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        com.google.android.material.carousel.b bVar = this.g;
        if (bVar == null) {
            return;
        }
        this.a = getScrollOffsetForPosition(bVar.b(), i);
        this.i = hq9.clamp(i, 0, Math.max(0, getItemCount() - 1));
        updateCurrentKeylineStateForScrollOffset();
        requestLayout();
    }

    public void setCarouselStrategy(@kya sq1 sq1Var) {
        this.f = sq1Var;
        this.g = null;
        requestLayout();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setDebuggingEnabled(@kya RecyclerView recyclerView, boolean z) {
        this.d = z;
        recyclerView.removeItemDecoration(this.e);
        if (z) {
            recyclerView.addItemDecoration(this.e);
        }
        recyclerView.invalidateItemDecorations();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        a aVar = new a(recyclerView.getContext());
        aVar.setTargetPosition(i);
        startSmoothScroll(aVar);
    }
}
