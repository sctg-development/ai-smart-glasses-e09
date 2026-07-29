package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class o3i extends u1i implements a4i {
    public o3i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a4i
    public final void c(Bundle bundle, w8i w8iVar) throws RemoteException {
        Parcel parcelA = a();
        s2i.c(parcelA, bundle);
        parcelA.writeStrongBinder(w8iVar);
        b(3, parcelA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a4i
    public final void d(Bundle bundle, c4i c4iVar) throws RemoteException {
        Parcel parcelA = a();
        s2i.c(parcelA, bundle);
        parcelA.writeStrongBinder(c4iVar);
        b(2, parcelA);
    }
}
