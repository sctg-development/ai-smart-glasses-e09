package defpackage;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
@smd(34)
public final class t00 {

    @dza
    public static final t00 a = new t00();

    private t00() {
    }

    @la4
    @dza
    public final BackEvent createOnBackEvent(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    @la4
    public final float progress(@dza BackEvent backEvent) {
        t08.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    @la4
    public final int swipeEdge(@dza BackEvent backEvent) {
        t08.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    @la4
    public final float touchX(@dza BackEvent backEvent) {
        t08.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    @la4
    public final float touchY(@dza BackEvent backEvent) {
        t08.checkNotNullParameter(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
