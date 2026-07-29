package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.util.Log;
import androidx.core.app.BundleCompat;

/* JADX INFO: loaded from: classes.dex */
public class gd3 {
    public static final String d = "CustomTabsSessionToken";

    @l1b
    public final ICustomTabsCallback a;

    @l1b
    public final PendingIntent b;

    @l1b
    public final ad3 c;

    public class a extends ad3 {
        public a() {
        }

        @Override // defpackage.ad3
        public void extraCallback(@kya String str, @l1b Bundle bundle) {
            try {
                gd3.this.a.extraCallback(str, bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.ad3
        @kya
        public Bundle extraCallbackWithResult(@kya String str, @l1b Bundle bundle) {
            try {
                return gd3.this.a.extraCallbackWithResult(str, bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
                return null;
            }
        }

        @Override // defpackage.ad3
        public void onMessageChannelReady(@l1b Bundle bundle) {
            try {
                gd3.this.a.onMessageChannelReady(bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.ad3
        public void onNavigationEvent(int i, @l1b Bundle bundle) {
            try {
                gd3.this.a.onNavigationEvent(i, bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.ad3
        public void onPostMessage(@kya String str, @l1b Bundle bundle) {
            try {
                gd3.this.a.onPostMessage(str, bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
            }
        }

        @Override // defpackage.ad3
        public void onRelationshipValidationResult(int i, @kya Uri uri, boolean z, @l1b Bundle bundle) {
            try {
                gd3.this.a.onRelationshipValidationResult(i, uri, z, bundle);
            } catch (RemoteException unused) {
                Log.e(gd3.d, "RemoteException during ICustomTabsCallback transaction");
            }
        }
    }

    public static class b extends ICustomTabsCallback.Stub {
        @Override // android.support.customtabs.ICustomTabsCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void extraCallback(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public Bundle extraCallbackWithResult(String str, Bundle bundle) {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onMessageChannelReady(Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onNavigationEvent(int i, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onPostMessage(String str, Bundle bundle) {
        }

        @Override // android.support.customtabs.ICustomTabsCallback
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
        }
    }

    public gd3(@l1b ICustomTabsCallback iCustomTabsCallback, @l1b PendingIntent pendingIntent) {
        if (iCustomTabsCallback == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.a = iCustomTabsCallback;
        this.b = pendingIntent;
        this.c = iCustomTabsCallback == null ? null : new a();
    }

    @kya
    public static gd3 createMockSessionTokenForTesting() {
        return new gd3(new b(), null);
    }

    private IBinder getCallbackBinderAssertNotNull() {
        ICustomTabsCallback iCustomTabsCallback = this.a;
        if (iCustomTabsCallback != null) {
            return iCustomTabsCallback.asBinder();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }

    @l1b
    public static gd3 getSessionTokenFromIntent(@kya Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            return null;
        }
        IBinder binder = BundleCompat.getBinder(extras, cd3.d);
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(cd3.e);
        if (binder == null && pendingIntent == null) {
            return null;
        }
        return new gd3(binder != null ? ICustomTabsCallback.Stub.asInterface(binder) : null, pendingIntent);
    }

    @l1b
    public IBinder a() {
        ICustomTabsCallback iCustomTabsCallback = this.a;
        if (iCustomTabsCallback == null) {
            return null;
        }
        return iCustomTabsCallback.asBinder();
    }

    @l1b
    public PendingIntent b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gd3)) {
            return false;
        }
        gd3 gd3Var = (gd3) obj;
        PendingIntent pendingIntentB = gd3Var.b();
        PendingIntent pendingIntent = this.b;
        if ((pendingIntent == null) != (pendingIntentB == null)) {
            return false;
        }
        return pendingIntent != null ? pendingIntent.equals(pendingIntentB) : getCallbackBinderAssertNotNull().equals(gd3Var.getCallbackBinderAssertNotNull());
    }

    @l1b
    public ad3 getCallback() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY})
    public boolean hasCallback() {
        return this.a != null;
    }

    @fpd({fpd.a.LIBRARY})
    public boolean hasId() {
        return this.b != null;
    }

    public int hashCode() {
        PendingIntent pendingIntent = this.b;
        return pendingIntent != null ? pendingIntent.hashCode() : getCallbackBinderAssertNotNull().hashCode();
    }

    public boolean isAssociatedWith(@kya fd3 fd3Var) {
        return fd3Var.a().equals(this.a);
    }
}
