package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class fhg {
    public static fhg e;
    public zu0 a;
    public bv0 b;
    public fva c;
    public cif d;

    private fhg(@kya Context context, @kya pyf taskExecutor) {
        Context applicationContext = context.getApplicationContext();
        this.a = new zu0(applicationContext, taskExecutor);
        this.b = new bv0(applicationContext, taskExecutor);
        this.c = new fva(applicationContext, taskExecutor);
        this.d = new cif(applicationContext, taskExecutor);
    }

    @kya
    public static synchronized fhg getInstance(Context context, pyf taskExecutor) {
        try {
            if (e == null) {
                e = new fhg(context, taskExecutor);
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    @mkh
    public static synchronized void setInstance(@kya fhg trackers) {
        e = trackers;
    }

    @kya
    public zu0 getBatteryChargingTracker() {
        return this.a;
    }

    @kya
    public bv0 getBatteryNotLowTracker() {
        return this.b;
    }

    @kya
    public fva getNetworkStateTracker() {
        return this.c;
    }

    @kya
    public cif getStorageNotLowTracker() {
        return this.d;
    }
}
