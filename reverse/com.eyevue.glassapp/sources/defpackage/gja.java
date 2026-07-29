package defpackage;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class gja {

    @dza
    public static final gja a = new gja();

    private gja() {
    }

    @la4
    /* JADX INFO: renamed from: toRawOffset-dBAh8RU, reason: not valid java name */
    public final long m1963toRawOffsetdBAh8RU(@dza MotionEvent motionEvent, int i) {
        return oib.Offset(motionEvent.getRawX(i), motionEvent.getRawY(i));
    }
}
