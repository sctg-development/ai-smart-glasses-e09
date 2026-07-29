package defpackage;

import android.app.NotificationManager;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class c0b {
    private c0b() {
    }

    @kya
    @smd(23)
    public static Parcelable[] a(NotificationManager notificationManager) {
        return notificationManager.getActiveNotifications();
    }
}
