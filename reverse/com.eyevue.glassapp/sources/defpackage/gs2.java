package defpackage;

import android.support.v4.media.MediaDescriptionCompat;

/* JADX INFO: loaded from: classes5.dex */
public interface gs2 {
    @nu7(from = MediaDescriptionCompat.BT_FOLDER_TYPE_YEARS, to = 3200)
    int getConnectionInterval();

    @nu7(from = 0, to = 499)
    int getSlaveLatency();

    @nu7(from = gy.g, to = 3200)
    int getSupervisionTimeout();
}
