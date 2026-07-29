package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class TouchObserverFrameLayout extends FrameLayout {

    @l1b
    public View.OnTouchListener a;

    public TouchObserverFrameLayout(@kya Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.a;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnTouchListener(@l1b View.OnTouchListener onTouchListener) {
        this.a = onTouchListener;
    }

    public TouchObserverFrameLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TouchObserverFrameLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
