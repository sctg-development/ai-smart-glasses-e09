package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class w59 {
    public static final String c = "FirebaseCrashlytics";
    public static final w59 d = new w59(c);
    public final String a;
    public int b = 4;

    public w59(String str) {
        this.a = str;
    }

    private boolean canLog(int i) {
        return this.b <= i || Log.isLoggable(this.a, i);
    }

    public static w59 getLogger() {
        return d;
    }

    public void d(String str, Throwable th) {
        canLog(3);
    }

    public void e(String str, Throwable th) {
        if (canLog(6)) {
            Log.e(this.a, str, th);
        }
    }

    public void i(String str, Throwable th) {
        if (canLog(4)) {
            Log.i(this.a, str, th);
        }
    }

    public void log(int i, String str) {
        log(i, str, false);
    }

    public void v(String str, Throwable th) {
        canLog(2);
    }

    public void w(String str, Throwable th) {
        if (canLog(5)) {
            Log.w(this.a, str, th);
        }
    }

    public void d(String str) {
        d(str, null);
    }

    public void log(int i, String str, boolean z) {
        if (z || canLog(i)) {
            Log.println(i, this.a, str);
        }
    }

    public void v(String str) {
        v(str, null);
    }

    public void e(String str) {
        e(str, null);
    }

    public void i(String str) {
        i(str, null);
    }

    public void w(String str) {
        w(str, null);
    }
}
