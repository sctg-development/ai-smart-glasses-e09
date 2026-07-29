package defpackage;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
@f4h
public final class jhc {
    public final Object a;

    @k07("lock")
    @l1b
    public Looper b;

    @k07("lock")
    @l1b
    public HandlerThread c;

    @k07("lock")
    public int d;

    public jhc() {
        this(null);
    }

    public Looper obtainLooper() {
        Looper looper;
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    r80.checkState(this.d == 0 && this.c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.c = handlerThread;
                    handlerThread.start();
                    this.b = this.c.getLooper();
                }
                this.d++;
                looper = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public void releaseLooper() {
        HandlerThread handlerThread;
        synchronized (this.a) {
            try {
                r80.checkState(this.d > 0);
                int i = this.d - 1;
                this.d = i;
                if (i == 0 && (handlerThread = this.c) != null) {
                    handlerThread.quit();
                    this.c = null;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public jhc(@l1b Looper looper) {
        this.a = new Object();
        this.b = looper;
        this.c = null;
        this.d = 0;
    }
}
