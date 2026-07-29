package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.blankj.utilcode.util.NetworkUtils;

/* JADX INFO: loaded from: classes5.dex */
public class eva {
    public Context a;
    public b b = new b();
    public c c;

    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                eva.this.handleNetworkChange();
            }
        }
    }

    public interface c {
        void onNetworkConnected();

        void onNetworkDisconnected();
    }

    public eva(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNetworkChange() {
        if (isNetworkAvailable(this.a)) {
            c cVar = this.c;
            if (cVar != null) {
                cVar.onNetworkConnected();
                return;
            }
            return;
        }
        c cVar2 = this.c;
        if (cVar2 != null) {
            cVar2.onNetworkDisconnected();
        }
    }

    public static boolean isNetworkAvailable(Context context) {
        return NetworkUtils.isConnected();
    }

    public void registerNetworkReceiver() {
        this.a.registerReceiver(this.b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public void setNetworkStateListener(c cVar) {
        this.c = cVar;
    }

    public void unregisterNetworkReceiver() {
        this.a.unregisterReceiver(this.b);
    }
}
