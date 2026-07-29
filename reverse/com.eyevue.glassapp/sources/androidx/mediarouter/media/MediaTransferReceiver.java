package androidx.mediarouter.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.fpd;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaTransferReceiver extends BroadcastReceiver {
    @fpd({fpd.a.LIBRARY})
    public static boolean isDeclared(@kya Context context) {
        Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
        intent.setPackage(context.getPackageName());
        return context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@kya Context context, @kya Intent intent) {
    }
}
