package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    public IPostMessageService.Stub a = new a();

    public class a extends IPostMessageService.Stub {
        public a() {
        }

        @Override // android.support.customtabs.IPostMessageService
        public void onMessageChannelReady(@kya ICustomTabsCallback iCustomTabsCallback, @l1b Bundle bundle) throws RemoteException {
            iCustomTabsCallback.onMessageChannelReady(bundle);
        }

        @Override // android.support.customtabs.IPostMessageService
        public void onPostMessage(@kya ICustomTabsCallback iCustomTabsCallback, @kya String str, @l1b Bundle bundle) throws RemoteException {
            iCustomTabsCallback.onPostMessage(str, bundle);
        }
    }

    @Override // android.app.Service
    @kya
    public IBinder onBind(@l1b Intent intent) {
        return this.a;
    }
}
