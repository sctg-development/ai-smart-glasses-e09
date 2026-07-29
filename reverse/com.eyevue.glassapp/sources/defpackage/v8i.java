package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v8i extends n2i implements w8i {
    public v8i() {
        super("com.google.android.play.core.integrity.protocol.IRequestDialogCallback");
    }

    @Override // defpackage.n2i
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 2) {
            return false;
        }
        Bundle bundle = (Bundle) s2i.a(parcel, Bundle.CREATOR);
        s2i.b(parcel);
        b(bundle);
        return true;
    }
}
