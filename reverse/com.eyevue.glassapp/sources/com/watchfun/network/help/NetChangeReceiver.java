package com.watchfun.network.help;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.iua;

/* JADX INFO: loaded from: classes5.dex */
public class NetChangeReceiver extends BroadcastReceiver {
    public a a;

    public interface a {
        void onChangeListener(int i);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            int netWorkState = iua.getNetWorkState(context);
            a aVar = this.a;
            if (aVar != null) {
                aVar.onChangeListener(netWorkState);
            }
        }
    }

    public void setNetChangeListener(a aVar) {
        this.a = aVar;
    }
}
