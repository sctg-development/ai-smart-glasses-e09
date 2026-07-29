package com.google.android.gms.internal.fido;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public interface zzm extends IInterface {
    void zzb(Status status, @l1b PendingIntent pendingIntent) throws RemoteException;
}
