package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zq6 {
    public final GestureDetector a;

    public zq6(@kya Context context, @kya GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean isLongpressEnabled() {
        return this.a.isLongpressEnabled();
    }

    public boolean onTouchEvent(@kya MotionEvent motionEvent) {
        return this.a.onTouchEvent(motionEvent);
    }

    @nrf({"KotlinPropertyAccess"})
    public void setIsLongpressEnabled(boolean z) {
        this.a.setIsLongpressEnabled(z);
    }

    public void setOnDoubleTapListener(@l1b GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.a.setOnDoubleTapListener(onDoubleTapListener);
    }

    public zq6(@kya Context context, @kya GestureDetector.OnGestureListener onGestureListener, @l1b Handler handler) {
        this.a = new GestureDetector(context, onGestureListener, handler);
    }
}
