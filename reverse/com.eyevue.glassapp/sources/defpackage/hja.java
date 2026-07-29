package defpackage;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class hja {

    @dza
    public static final hja a = new hja();

    private hja() {
    }

    @la4
    public final boolean isValidMotionEvent(@dza MotionEvent motionEvent, int i) {
        float rawX = motionEvent.getRawX(i);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
