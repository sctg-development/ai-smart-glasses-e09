package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.p002firebaseauthapi.zze;

/* JADX INFO: loaded from: classes5.dex */
public final class nai {
    public static Logger h = new Logger("TokenRefresher", "FirebaseAuth:");
    public final jl5 a;

    @mkh
    public volatile long b;

    @mkh
    public volatile long c;

    @mkh
    public long d;

    @mkh
    public HandlerThread e;

    @mkh
    public Handler f;

    @mkh
    public Runnable g;

    public nai(jl5 jl5Var) {
        h.v("Initializing TokenRefresher", new Object[0]);
        jl5 jl5Var2 = (jl5) Preconditions.checkNotNull(jl5Var);
        this.a = jl5Var2;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        this.e = handlerThread;
        handlerThread.start();
        this.f = new zze(this.e.getLooper());
        this.g = new tai(this, jl5Var2.getName());
        this.d = 300000L;
    }

    public final void b() {
        long j;
        int i = (int) this.c;
        if (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) {
            j = 2 * this.c;
        } else {
            j = i != 960 ? 30L : 960L;
        }
        this.c = j;
        this.b = DefaultClock.getInstance().currentTimeMillis() + (this.c * 1000);
        h.v("Scheduling refresh for " + this.b, new Object[0]);
        this.f.postDelayed(this.g, this.c * 1000);
    }

    public final void zzb() {
        this.f.removeCallbacks(this.g);
    }

    public final void zzc() {
        h.v("Scheduling refresh for " + (this.b - this.d), new Object[0]);
        zzb();
        this.c = Math.max((this.b - DefaultClock.getInstance().currentTimeMillis()) - this.d, 0L) / 1000;
        this.f.postDelayed(this.g, this.c * 1000);
    }
}
