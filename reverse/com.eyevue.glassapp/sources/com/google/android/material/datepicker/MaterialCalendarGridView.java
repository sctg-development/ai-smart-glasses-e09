package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.R;
import defpackage.awb;
import defpackage.g6;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s7h;
import defpackage.vfh;
import defpackage.vl1;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class MaterialCalendarGridView extends GridView {
    public final Calendar a;
    public final boolean b;

    public class a extends g6 {
        public a() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setCollectionInfo(null);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    private void gainFocus(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter().g());
        } else if (i == 130) {
            setSelection(getAdapter().b());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    private View getChildAtPosition(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    private static int horizontalMidPoint(@kya View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean skipMonth(@l1b Long l, @l1b Long l2, @l1b Long l3, @l1b Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@kya Canvas canvas) {
        int iA;
        int iHorizontalMidPoint;
        int iA2;
        int iHorizontalMidPoint2;
        int width;
        int i;
        int right;
        int right2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        b adapter = getAdapter();
        DateSelector<?> dateSelector = adapter.b;
        vl1 vl1Var = adapter.d;
        int iMax = Math.max(adapter.b(), getFirstVisiblePosition());
        int iMin = Math.min(adapter.g(), getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        Iterator<awb<Long, Long>> it = dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            awb<Long, Long> next = it.next();
            Long l = next.a;
            if (l == null) {
                materialCalendarGridView = this;
            } else if (next.b != null) {
                Long l2 = l;
                long jLongValue = l2.longValue();
                Long l3 = next.b;
                long jLongValue2 = l3.longValue();
                if (!skipMonth(item, item2, l2, l3)) {
                    boolean zIsLayoutRtl = jjh.isLayoutRtl(this);
                    if (jLongValue < item.longValue()) {
                        if (adapter.d(iMax)) {
                            right2 = 0;
                        } else {
                            right2 = !zIsLayoutRtl ? materialCalendarGridView.getChildAtPosition(iMax - 1).getRight() : materialCalendarGridView.getChildAtPosition(iMax - 1).getLeft();
                        }
                        iHorizontalMidPoint = right2;
                        iA = iMax;
                    } else {
                        materialCalendarGridView.a.setTimeInMillis(jLongValue);
                        iA = adapter.a(materialCalendarGridView.a.get(5));
                        iHorizontalMidPoint = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(iA));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        if (adapter.e(iMin)) {
                            right = getWidth();
                        } else {
                            right = !zIsLayoutRtl ? materialCalendarGridView.getChildAtPosition(iMin).getRight() : materialCalendarGridView.getChildAtPosition(iMin).getLeft();
                        }
                        iHorizontalMidPoint2 = right;
                        iA2 = iMin;
                    } else {
                        materialCalendarGridView.a.setTimeInMillis(jLongValue2);
                        iA2 = adapter.a(materialCalendarGridView.a.get(5));
                        iHorizontalMidPoint2 = horizontalMidPoint(materialCalendarGridView.getChildAtPosition(iA2));
                    }
                    int itemId = (int) adapter.getItemId(iA);
                    int i2 = iMax;
                    int i3 = iMin;
                    int itemId2 = (int) adapter.getItemId(iA2);
                    while (itemId <= itemId2) {
                        int numColumns = getNumColumns() * itemId;
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View childAtPosition = materialCalendarGridView.getChildAtPosition(numColumns);
                        int top = childAtPosition.getTop() + vl1Var.a.e();
                        b bVar = adapter;
                        int bottom = childAtPosition.getBottom() - vl1Var.a.b();
                        if (zIsLayoutRtl) {
                            int i4 = iA2 > numColumns2 ? 0 : iHorizontalMidPoint2;
                            width = numColumns > iA ? getWidth() : iHorizontalMidPoint;
                            i = i4;
                        } else {
                            i = numColumns > iA ? 0 : iHorizontalMidPoint;
                            width = iA2 > numColumns2 ? getWidth() : iHorizontalMidPoint2;
                        }
                        canvas.drawRect(i, top, width, bottom, vl1Var.h);
                        itemId++;
                        materialCalendarGridView = this;
                        it = it;
                        adapter = bVar;
                    }
                    materialCalendarGridView = this;
                    iMax = i2;
                    iMin = i3;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            gainFocus(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().b()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.b) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().b()) {
            super.setSelection(getAdapter().b());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof b)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), b.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = s7h.p();
        if (MaterialDatePicker.h(getContext())) {
            setNextFocusLeftId(R.id.cancel_button);
            setNextFocusRightId(R.id.confirm_button);
        }
        this.b = MaterialDatePicker.i(getContext());
        vfh.setAccessibilityDelegate(this, new a());
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @kya
    public b getAdapter() {
        return (b) super.getAdapter();
    }
}
