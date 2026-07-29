package defpackage;

import android.os.RemoteException;
import androidx.core.app.unusedapprestrictions.IUnusedAppRestrictionsBackportCallback;

/* JADX INFO: loaded from: classes.dex */
public class n4h {
    public IUnusedAppRestrictionsBackportCallback a;

    @fpd({fpd.a.LIBRARY})
    public n4h(@kya IUnusedAppRestrictionsBackportCallback iUnusedAppRestrictionsBackportCallback) {
        this.a = iUnusedAppRestrictionsBackportCallback;
    }

    public void onResult(boolean z, boolean z2) throws RemoteException {
        this.a.onIsPermissionRevocationEnabledForAppResult(z, z2);
    }
}
