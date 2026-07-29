package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportService;
import androidx.core.content.UnusedAppRestrictionsBackportService;

/* JADX INFO: loaded from: classes.dex */
public class o4h implements ServiceConnection {

    @kya
    public fnd<Integer> b;
    public final Context c;

    @l1b
    @mkh
    public IUnusedAppRestrictionsBackportService a = null;
    public boolean d = false;

    public class a extends IUnusedAppRestrictionsBackportCallback.Stub {
        public a() {
        }

        @Override // androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback
        public void onIsPermissionRevocationEnabledForAppResult(boolean z, boolean z2) throws RemoteException {
            if (!z) {
                o4h.this.b.set(0);
                Log.e(vtb.a, "Unable to retrieve the permission revocation setting from the backport");
            } else if (z2) {
                o4h.this.b.set(3);
            } else {
                o4h.this.b.set(2);
            }
        }
    }

    public o4h(@kya Context context) {
        this.c = context;
    }

    private IUnusedAppRestrictionsBackportCallback getBackportCallback() {
        return new a();
    }

    public void connectAndFetchResult(@kya fnd<Integer> fndVar) {
        if (this.d) {
            throw new IllegalStateException("Each UnusedAppRestrictionsBackportServiceConnection can only be bound once.");
        }
        this.d = true;
        this.b = fndVar;
        this.c.bindService(new Intent(UnusedAppRestrictionsBackportService.b).setPackage(vtb.getPermissionRevocationVerifierApp(this.c.getPackageManager())), this, 1);
    }

    public void disconnectFromService() {
        if (!this.d) {
            throw new IllegalStateException("bindService must be called before unbind");
        }
        this.d = false;
        this.c.unbindService(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IUnusedAppRestrictionsBackportService iUnusedAppRestrictionsBackportServiceAsInterface = IUnusedAppRestrictionsBackportService.Stub.asInterface(iBinder);
        this.a = iUnusedAppRestrictionsBackportServiceAsInterface;
        try {
            iUnusedAppRestrictionsBackportServiceAsInterface.isPermissionRevocationEnabledForApp(getBackportCallback());
        } catch (RemoteException unused) {
            this.b.set(0);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.a = null;
    }
}
