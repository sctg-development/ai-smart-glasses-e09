package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
@mkh
public interface zmc {
    void getWindowVisibleDisplayFrame(@dza View view, @dza Rect rect);

    void setGestureExclusionRects(@dza View view, int i, int i2);

    void updateViewLayout(@dza WindowManager windowManager, @dza View view, @dza ViewGroup.LayoutParams layoutParams);
}
