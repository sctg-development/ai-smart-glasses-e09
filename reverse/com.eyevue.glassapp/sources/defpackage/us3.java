package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class us3 implements gvd {
    public final Handler a;

    public us3() {
        this.a = w17.createAsync(Looper.getMainLooper());
    }

    @Override // defpackage.gvd
    public void cancel(@kya Runnable runnable) {
        this.a.removeCallbacks(runnable);
    }

    @kya
    public Handler getHandler() {
        return this.a;
    }

    @Override // defpackage.gvd
    public void scheduleWithDelay(long delayInMillis, @kya Runnable runnable) {
        this.a.postDelayed(runnable, delayInMillis);
    }

    @mkh
    public us3(@kya Handler handler) {
        this.a = handler;
    }
}
