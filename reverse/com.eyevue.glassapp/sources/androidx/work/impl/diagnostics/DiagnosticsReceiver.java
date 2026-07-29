package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.ListenableWorker;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.bxh;
import defpackage.fpd;
import defpackage.gob;
import defpackage.kya;
import defpackage.l1b;
import defpackage.u59;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = u59.tagWithPrefix("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(@kya Context context, @l1b Intent intent) {
        if (intent == null) {
            return;
        }
        u59.get().debug(a, "Requesting diagnostics", new Throwable[0]);
        try {
            bxh.getInstance(context).enqueue(gob.from((Class<? extends ListenableWorker>) DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            u59.get().error(a, "WorkManager is not initialized", e);
        }
    }
}
