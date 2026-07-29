package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.trusted.ITrustedWebActivityCallback;

/* JADX INFO: loaded from: classes.dex */
public class tsg {
    public final ITrustedWebActivityCallback a;

    private tsg(@kya ITrustedWebActivityCallback iTrustedWebActivityCallback) {
        this.a = iTrustedWebActivityCallback;
    }

    @l1b
    public static tsg a(@l1b IBinder iBinder) {
        ITrustedWebActivityCallback iTrustedWebActivityCallbackAsInterface = iBinder == null ? null : ITrustedWebActivityCallback.Stub.asInterface(iBinder);
        if (iTrustedWebActivityCallbackAsInterface == null) {
            return null;
        }
        return new tsg(iTrustedWebActivityCallbackAsInterface);
    }

    public void runExtraCallback(@kya String str, @kya Bundle bundle) throws RemoteException {
        this.a.onExtraCallback(str, bundle);
    }
}
