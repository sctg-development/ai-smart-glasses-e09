package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g3i extends n2i implements h3i {
    public g3i() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // defpackage.n2i
    public final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 2) {
            Bundle bundle = (Bundle) s2i.a(parcel, Bundle.CREATOR);
            s2i.b(parcel);
            e(bundle);
            return true;
        }
        if (i == 3) {
            Bundle bundle2 = (Bundle) s2i.a(parcel, Bundle.CREATOR);
            s2i.b(parcel);
            c(bundle2);
            return true;
        }
        if (i == 4) {
            Bundle bundle3 = (Bundle) s2i.a(parcel, Bundle.CREATOR);
            s2i.b(parcel);
            d(bundle3);
            return true;
        }
        if (i != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) s2i.a(parcel, Bundle.CREATOR);
        s2i.b(parcel);
        b(bundle4);
        return true;
    }
}
