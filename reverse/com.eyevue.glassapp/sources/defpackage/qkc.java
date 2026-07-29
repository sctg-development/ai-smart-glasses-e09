package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class qkc {
    public static final int d = 8;
    public final long a;

    @dza
    public final List<rkc> b;

    @dza
    public final MotionEvent c;

    public qkc(long j, @dza List<rkc> list, @dza MotionEvent motionEvent) {
        this.a = j;
        this.b = list;
        this.c = motionEvent;
    }

    @dza
    public final MotionEvent getMotionEvent() {
        return this.c;
    }

    @dza
    public final List<rkc> getPointers() {
        return this.b;
    }

    public final long getUptime() {
        return this.a;
    }
}
