package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class cuf implements v22 {
    @Override // defpackage.v22
    public h27 createHandler(Looper looper, @l1b Handler.Callback callback) {
        return new guf(new Handler(looper, callback));
    }

    @Override // defpackage.v22
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.v22
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.v22
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // defpackage.v22
    public void onThreadBlocked() {
    }

    @Override // defpackage.v22
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}
