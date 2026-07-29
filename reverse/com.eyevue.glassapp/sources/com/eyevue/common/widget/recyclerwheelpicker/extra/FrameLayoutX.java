package com.eyevue.common.widget.recyclerwheelpicker.extra;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import defpackage.l1b;
import defpackage.smd;
import defpackage.yta;

/* JADX INFO: loaded from: classes4.dex */
public class FrameLayoutX extends FrameLayout implements yta {
    public FrameLayoutX(Context context) {
        super(context);
        init();
    }

    private void init() {
        setNestedScrollingEnabled(true);
    }

    public FrameLayoutX(Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public FrameLayoutX(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @smd(api = 21)
    public FrameLayoutX(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }
}
