package android.support.v4.app;

import androidx.core.app.RemoteActionCompat;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(bdh bdhVar) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(bdhVar);
    }

    public static void write(RemoteActionCompat remoteActionCompat, bdh bdhVar) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat, bdhVar);
    }
}
