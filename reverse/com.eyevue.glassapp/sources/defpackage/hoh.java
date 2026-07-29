package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes3.dex */
public final class hoh {
    public static final String e = "WakeLockManager";
    public static final String f = "ExoPlayer:WakeLockManager";
    public final a a;
    public final h27 b;
    public boolean c;
    public boolean d;

    public static final class a {
        public final Context a;

        @l1b
        public PowerManager.WakeLock b;

        public a(Context context) {
            this.a = context;
        }

        @nrf({"WakelockTimeout"})
        public void updateWakeLock(boolean z, boolean z2) {
            if (z && this.b == null) {
                PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
                if (powerManager == null) {
                    q49.w(hoh.e, "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, hoh.f);
                    this.b = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
            PowerManager.WakeLock wakeLock = this.b;
            if (wakeLock == null) {
                return;
            }
            if (z && z2) {
                wakeLock.acquire();
            } else {
                wakeLock.release();
            }
        }
    }

    public hoh(Context context, Looper looper, v22 v22Var) {
        this.a = new a(context.getApplicationContext());
        this.b = v22Var.createHandler(looper, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnabled$0(boolean z, boolean z2) {
        this.a.updateWakeLock(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setStayAwake$1(boolean z) {
        this.a.updateWakeLock(true, z);
    }

    public void setEnabled(final boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        final boolean z2 = this.d;
        this.b.post(new Runnable() { // from class: goh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setEnabled$0(z, z2);
            }
        });
    }

    public void setStayAwake(final boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        if (this.c) {
            this.b.post(new Runnable() { // from class: foh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setStayAwake$1(z);
                }
            });
        }
    }
}
