package com.eyevue.common.widget.recyclerwheelpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import defpackage.d50;
import defpackage.edd;
import defpackage.erh;
import defpackage.l1b;
import defpackage.smd;

/* JADX INFO: loaded from: classes4.dex */
public class RecyclerWheelPicker<T> extends LinearLayout {
    public edd<T> a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerWheelPicker.this.a.F = RecyclerWheelPicker.this.getMeasuredWidth();
            RecyclerWheelPicker recyclerWheelPicker = RecyclerWheelPicker.this;
            recyclerWheelPicker.addView(recyclerWheelPicker.a);
        }
    }

    public RecyclerWheelPicker(Context context) {
        super(context);
        initRoot();
    }

    private final void initRoot() {
        this.a = new edd<>(getContext());
        post(new a());
    }

    private final void setCoreViewLayoutParams(ViewGroup.LayoutParams params) {
        if (params == null) {
            params = new ViewGroup.LayoutParams(-1, -2);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(params);
        layoutParams.width = -1;
        this.a.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
        setCoreViewLayoutParams(params);
    }

    public erh<T> getAdapter() {
        return this.a.a;
    }

    public T getSelected() {
        return this.a.getSelected();
    }

    public int getSelectedIndex() {
        return this.a.getSelectedIndex();
    }

    public void scrollToPosition(int position) {
        this.a.scrollToPosition(position);
    }

    public void setAdapter(erh<T> adapter) {
        this.a.setAdapter((erh) adapter);
    }

    public void setDefaultValue(T t) {
        if (getAdapter() == null) {
            throw new RuntimeException("ERROR:\nsetDefaultValue()必须在设置setAdapter()之后调用\n'adapter' is Null,please use setAdapter() before.");
        }
        this.a.setDefaultValue(t);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        super.setLayoutParams(params);
        setCoreViewLayoutParams(params);
    }

    public void setMaxShowSize(int maxShowSize) {
        this.a.setMaxShowSize(maxShowSize);
    }

    public void setSelectedAreaDrawer(d50 selectedAreaDrawer) {
        this.a.setSelectedAreaDrawer(selectedAreaDrawer);
    }

    public void setSelectedAreaHeight(int selectedAreaHeight) {
        this.a.setSelectedAreaHeight(selectedAreaHeight);
    }

    public void setSelectedBottomAreaDrawer(d50 selectedBottomAreaDrawer) {
        this.a.setSelectedBottomAreaDrawer(selectedBottomAreaDrawer);
    }

    public void setSelectedTopAreaDrawer(d50 selectedTopAreaDrawer) {
        this.a.setSelectedTopAreaDrawer(selectedTopAreaDrawer);
    }

    public RecyclerWheelPicker(Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        initRoot();
    }

    public RecyclerWheelPicker(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initRoot();
    }

    @smd(api = 21)
    public RecyclerWheelPicker(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        initRoot();
    }
}
