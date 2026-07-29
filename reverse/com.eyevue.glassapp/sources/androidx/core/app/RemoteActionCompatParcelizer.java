package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.bdh;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(bdh bdhVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.mIcon = (IconCompat) bdhVar.readVersionedParcelable(remoteActionCompat.mIcon, 1);
        remoteActionCompat.mTitle = bdhVar.readCharSequence(remoteActionCompat.mTitle, 2);
        remoteActionCompat.mContentDescription = bdhVar.readCharSequence(remoteActionCompat.mContentDescription, 3);
        remoteActionCompat.mActionIntent = (PendingIntent) bdhVar.readParcelable(remoteActionCompat.mActionIntent, 4);
        remoteActionCompat.mEnabled = bdhVar.readBoolean(remoteActionCompat.mEnabled, 5);
        remoteActionCompat.mShouldShowIcon = bdhVar.readBoolean(remoteActionCompat.mShouldShowIcon, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, bdh bdhVar) {
        bdhVar.setSerializationFlags(false, false);
        bdhVar.writeVersionedParcelable(remoteActionCompat.mIcon, 1);
        bdhVar.writeCharSequence(remoteActionCompat.mTitle, 2);
        bdhVar.writeCharSequence(remoteActionCompat.mContentDescription, 3);
        bdhVar.writeParcelable(remoteActionCompat.mActionIntent, 4);
        bdhVar.writeBoolean(remoteActionCompat.mEnabled, 5);
        bdhVar.writeBoolean(remoteActionCompat.mShouldShowIcon, 6);
    }
}
