package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class c3i extends u1i implements f3i {
    public c3i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3i
    public final void c(Bundle bundle, w8i w8iVar) throws RemoteException {
        Parcel parcelA = a();
        s2i.c(parcelA, bundle);
        parcelA.writeStrongBinder(w8iVar);
        b(6, parcelA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3i
    public final void d(Bundle bundle, h3i h3iVar) throws RemoteException {
        Parcel parcelA = a();
        s2i.c(parcelA, bundle);
        parcelA.writeStrongBinder(h3iVar);
        b(3, parcelA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3i
    public final void e(Bundle bundle, h3i h3iVar) throws RemoteException {
        Parcel parcelA = a();
        s2i.c(parcelA, bundle);
        parcelA.writeStrongBinder(h3iVar);
        b(2, parcelA);
    }
}
