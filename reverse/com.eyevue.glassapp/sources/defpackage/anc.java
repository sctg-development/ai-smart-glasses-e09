package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class anc extends bnc {
    @Override // defpackage.bnc, defpackage.zmc
    public void setGestureExclusionRects(@dza View view, int i, int i2) {
        view.setSystemGestureExclusionRects(t82.mutableListOf(new Rect(0, 0, i, i2)));
    }
}
