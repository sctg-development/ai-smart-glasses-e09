package defpackage;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class no3 implements xs2 {
    public static final String a = "ConnectivityMonitor";
    public static final String b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // defpackage.xs2
    @kya
    public vs2 build(@kya Context context, @kya vs2.a aVar) {
        boolean z = gx2.checkSelfPermission(context, b) == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z ? new mo3(context, aVar) : new b1b();
    }
}
