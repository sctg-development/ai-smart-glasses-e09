package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public interface snc {
    void onDisconnectChannel(@kya Context context);

    boolean onNotifyMessageChannelReady(@l1b Bundle bundle);

    boolean onPostMessage(@kya String str, @l1b Bundle bundle);
}
