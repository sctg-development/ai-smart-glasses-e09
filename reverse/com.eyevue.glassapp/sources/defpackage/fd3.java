package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.ICustomTabsCallback;
import android.support.customtabs.ICustomTabsService;
import android.widget.RemoteViews;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fd3 {
    public static final String f = "CustomTabsSession";
    public final Object a = new Object();
    public final ICustomTabsService b;
    public final ICustomTabsCallback c;
    public final ComponentName d;

    @l1b
    public final PendingIntent e;

    public static class a extends ICustomTabsService.Stub {
        @Override // android.support.customtabs.ICustomTabsService
        public Bundle extraCommand(String str, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean mayLaunchUrl(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle, List<Bundle> list) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSession(ICustomTabsCallback iCustomTabsCallback) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean newSessionWithExtras(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public int postMessage(ICustomTabsCallback iCustomTabsCallback, String str, Bundle bundle) throws RemoteException {
            return 0;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean receiveFile(ICustomTabsCallback iCustomTabsCallback, Uri uri, int i, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannel(ICustomTabsCallback iCustomTabsCallback, Uri uri) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean requestPostMessageChannelWithExtras(ICustomTabsCallback iCustomTabsCallback, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean updateVisuals(ICustomTabsCallback iCustomTabsCallback, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean validateRelationship(ICustomTabsCallback iCustomTabsCallback, int i, Uri uri, Bundle bundle) throws RemoteException {
            return false;
        }

        @Override // android.support.customtabs.ICustomTabsService
        public boolean warmup(long j) throws RemoteException {
            return false;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static class b {

        @l1b
        public final ad3 a;

        @l1b
        public final PendingIntent b;

        public b(@l1b ad3 ad3Var, @l1b PendingIntent pendingIntent) {
            this.a = ad3Var;
            this.b = pendingIntent;
        }

        @l1b
        public ad3 a() {
            return this.a;
        }

        @l1b
        public PendingIntent b() {
            return this.b;
        }
    }

    public fd3(ICustomTabsService iCustomTabsService, ICustomTabsCallback iCustomTabsCallback, ComponentName componentName, @l1b PendingIntent pendingIntent) {
        this.b = iCustomTabsService;
        this.c = iCustomTabsCallback;
        this.d = componentName;
        this.e = pendingIntent;
    }

    private void addIdToBundle(Bundle bundle) {
        PendingIntent pendingIntent = this.e;
        if (pendingIntent != null) {
            bundle.putParcelable(cd3.e, pendingIntent);
        }
    }

    private Bundle createBundleWithId(@l1b Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        addIdToBundle(bundle2);
        return bundle2;
    }

    @kya
    @mkh
    public static fd3 createMockSessionForTesting(@kya ComponentName componentName) {
        return new fd3(new a(), new gd3.b(), componentName, null);
    }

    public IBinder a() {
        return this.c.asBinder();
    }

    public ComponentName b() {
        return this.d;
    }

    @l1b
    public PendingIntent c() {
        return this.e;
    }

    public boolean mayLaunchUrl(@l1b Uri uri, @l1b Bundle bundle, @l1b List<Bundle> list) {
        try {
            return this.b.mayLaunchUrl(this.c, uri, createBundleWithId(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public int postMessage(@kya String str, @l1b Bundle bundle) {
        int iPostMessage;
        Bundle bundleCreateBundleWithId = createBundleWithId(bundle);
        synchronized (this.a) {
            try {
                try {
                    iPostMessage = this.b.postMessage(this.c, str, bundleCreateBundleWithId);
                } catch (RemoteException unused) {
                    return -2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iPostMessage;
    }

    public boolean receiveFile(@kya Uri uri, int i, @l1b Bundle bundle) {
        try {
            return this.b.receiveFile(this.c, uri, i, createBundleWithId(bundle));
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean requestPostMessageChannel(@kya Uri uri) {
        try {
            return this.e != null ? this.b.requestPostMessageChannelWithExtras(this.c, uri, createBundleWithId(null)) : this.b.requestPostMessageChannel(this.c, uri);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean setActionButton(@kya Bitmap bitmap, @kya String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(cd3.t, bitmap);
        bundle.putString(cd3.u, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(cd3.q, bundle);
        addIdToBundle(bundle);
        try {
            return this.b.updateVisuals(this.c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean setSecondaryToolbarViews(@l1b RemoteViews remoteViews, @l1b int[] iArr, @l1b PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(cd3.G, remoteViews);
        bundle.putIntArray(cd3.H, iArr);
        bundle.putParcelable(cd3.I, pendingIntent);
        addIdToBundle(bundle);
        try {
            return this.b.updateVisuals(this.c, bundle);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Deprecated
    public boolean setToolbarItem(int i, @kya Bitmap bitmap, @kya String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(cd3.O, i);
        bundle.putParcelable(cd3.t, bitmap);
        bundle.putString(cd3.u, str);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(cd3.q, bundle);
        addIdToBundle(bundle2);
        try {
            return this.b.updateVisuals(this.c, bundle2);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean validateRelationship(int i, @kya Uri uri, @l1b Bundle bundle) {
        if (i >= 1 && i <= 2) {
            try {
                return this.b.validateRelationship(this.c, i, uri, createBundleWithId(bundle));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }
}
