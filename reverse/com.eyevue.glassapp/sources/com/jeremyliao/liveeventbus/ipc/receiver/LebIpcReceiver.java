package com.jeremyliao.liveeventbus.ipc.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.k28;
import defpackage.oy8;
import defpackage.rvc;

/* JADX INFO: loaded from: classes5.dex */
public class LebIpcReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (k28.a.equals(intent.getAction())) {
            try {
                String stringExtra = intent.getStringExtra(k28.b);
                Object objCreateFrom = rvc.getManager().createFrom(intent);
                if (stringExtra == null || objCreateFrom == null) {
                    return;
                }
                oy8.get(stringExtra).post(objCreateFrom);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
