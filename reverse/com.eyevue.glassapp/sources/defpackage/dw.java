package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dw implements bgh {
    public static final int b = 8;

    @dza
    public final ViewConfiguration a;

    public dw(@dza ViewConfiguration viewConfiguration) {
        this.a = viewConfiguration;
    }

    @Override // defpackage.bgh
    public long getDoubleTapMinTimeMillis() {
        return 40L;
    }

    @Override // defpackage.bgh
    public long getDoubleTapTimeoutMillis() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // defpackage.bgh
    public float getHandwritingGestureLineMargin() {
        return Build.VERSION.SDK_INT >= 34 ? gw.a.getScaledHandwritingGestureLineMargin(this.a) : super.getHandwritingGestureLineMargin();
    }

    @Override // defpackage.bgh
    public float getHandwritingSlop() {
        return Build.VERSION.SDK_INT >= 34 ? gw.a.getScaledHandwritingSlop(this.a) : super.getHandwritingSlop();
    }

    @Override // defpackage.bgh
    public long getLongPressTimeoutMillis() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // defpackage.bgh
    public float getMaximumFlingVelocity() {
        return this.a.getScaledMaximumFlingVelocity();
    }

    @Override // defpackage.bgh
    public float getTouchSlop() {
        return this.a.getScaledTouchSlop();
    }
}
