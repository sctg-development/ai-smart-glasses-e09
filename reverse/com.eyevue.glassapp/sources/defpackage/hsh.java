package defpackage;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class hsh {
    public static final String e = "WifiLockManager";
    public static final String f = "ExoPlayer:WifiLockManager";
    public final a a;
    public final h27 b;
    public boolean c;
    public boolean d;

    public static final class a {
        public final Context a;

        @l1b
        public WifiManager.WifiLock b;

        public a(Context context) {
            this.a = context;
        }

        public void updateWifiLock(boolean z, boolean z2) {
            if (z && this.b == null) {
                WifiManager wifiManager = (WifiManager) this.a.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    q49.w(hsh.e, "WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, hsh.f);
                    this.b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.b;
            if (wifiLock == null) {
                return;
            }
            if (z && z2) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    public hsh(Context context, Looper looper, v22 v22Var) {
        this.a = new a(context.getApplicationContext());
        this.b = v22Var.createHandler(looper, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEnabled$0(boolean z, boolean z2) {
        this.a.updateWifiLock(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setStayAwake$1(boolean z) {
        this.a.updateWifiLock(true, z);
    }

    public void setEnabled(final boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        final boolean z2 = this.d;
        this.b.post(new Runnable() { // from class: fsh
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
            this.b.post(new Runnable() { // from class: gsh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setStayAwake$1(z);
                }
            });
        }
    }
}
