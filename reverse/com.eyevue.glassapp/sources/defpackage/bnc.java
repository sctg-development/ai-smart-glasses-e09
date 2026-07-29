package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public class bnc implements zmc {
    @Override // defpackage.zmc
    public void getWindowVisibleDisplayFrame(@dza View view, @dza Rect rect) {
        view.getWindowVisibleDisplayFrame(rect);
    }

    @Override // defpackage.zmc
    public void setGestureExclusionRects(@dza View view, int i, int i2) {
    }

    @Override // defpackage.zmc
    public void updateViewLayout(@dza WindowManager windowManager, @dza View view, @dza ViewGroup.LayoutParams layoutParams) {
        windowManager.updateViewLayout(view, layoutParams);
    }
}
