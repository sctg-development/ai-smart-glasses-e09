package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.IPostMessageService;
import android.util.Log;
import androidx.browser.customtabs.PostMessageService;

/* JADX INFO: loaded from: classes.dex */
public abstract class tnc implements snc, ServiceConnection {
    public static final String f = "PostMessageServConn";
    public final Object a = new Object();
    public final ICustomTabsCallback b;

    @l1b
    public IPostMessageService c;

    @l1b
    public String d;
    public boolean e;

    public tnc(@kya gd3 gd3Var) {
        IBinder iBinderA = gd3Var.a();
        if (iBinderA == null) {
            throw new IllegalArgumentException("Provided session must have binder.");
        }
        this.b = ICustomTabsCallback.Stub.asInterface(iBinderA);
    }

    private boolean isBoundToService() {
        return this.c != null;
    }

    private boolean notifyMessageChannelReadyInternal(@l1b Bundle bundle) {
        if (this.c == null) {
            return false;
        }
        synchronized (this.a) {
            try {
                try {
                    this.c.onMessageChannelReady(this.b, bundle);
                } catch (RemoteException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public boolean bindSessionToPostMessageService(@kya Context context, @kya String str) {
        Intent intent = new Intent();
        intent.setClassName(str, PostMessageService.class.getName());
        boolean zBindService = context.bindService(intent, this, 1);
        if (!zBindService) {
            Log.w(f, "Could not bind to PostMessageService in client.");
        }
        return zBindService;
    }

    @fpd({fpd.a.LIBRARY})
    public void cleanup(@kya Context context) {
        if (isBoundToService()) {
            unbindFromContext(context);
        }
    }

    public final boolean notifyMessageChannelReady(@l1b Bundle bundle) {
        this.e = true;
        return notifyMessageChannelReadyInternal(bundle);
    }

    @Override // defpackage.snc
    @fpd({fpd.a.LIBRARY})
    public void onDisconnectChannel(@kya Context context) {
        unbindFromContext(context);
    }

    @Override // defpackage.snc
    @fpd({fpd.a.LIBRARY})
    public final boolean onNotifyMessageChannelReady(@l1b Bundle bundle) {
        return notifyMessageChannelReady(bundle);
    }

    @Override // defpackage.snc
    @fpd({fpd.a.LIBRARY})
    public final boolean onPostMessage(@kya String str, @l1b Bundle bundle) {
        return postMessage(str, bundle);
    }

    public void onPostMessageServiceConnected() {
        if (this.e) {
            notifyMessageChannelReadyInternal(null);
        }
    }

    public void onPostMessageServiceDisconnected() {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@kya ComponentName componentName, @kya IBinder iBinder) {
        this.c = IPostMessageService.Stub.asInterface(iBinder);
        onPostMessageServiceConnected();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@kya ComponentName componentName) {
        this.c = null;
        onPostMessageServiceDisconnected();
    }

    public final boolean postMessage(@kya String str, @l1b Bundle bundle) {
        if (this.c == null) {
            return false;
        }
        synchronized (this.a) {
            try {
                try {
                    this.c.onPostMessage(this.b, str, bundle);
                } catch (RemoteException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @fpd({fpd.a.LIBRARY})
    public void setPackageName(@kya String str) {
        this.d = str;
    }

    public void unbindFromContext(@kya Context context) {
        if (isBoundToService()) {
            context.unbindService(this);
            this.c = null;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public boolean bindSessionToPostMessageService(@kya Context context) {
        String str = this.d;
        if (str != null) {
            return bindSessionToPostMessageService(context, str);
        }
        throw new IllegalStateException("setPackageName must be called before bindSessionToPostMessageService.");
    }
}
