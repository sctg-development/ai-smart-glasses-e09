package defpackage;

import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fg1 extends Binder {
    public static final int b;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public final qk7<Bundle> a;

    static {
        b = Build.VERSION.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public fg1(List<Bundle> list) {
        this.a = qk7.copyOf((Collection) list);
    }

    @mkh
    public static qk7<Bundle> a(IBinder iBinder) {
        int i;
        qk7.a aVarBuilder = qk7.builder();
        int i2 = 0;
        int i3 = 1;
        while (i3 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i2);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i = parcelObtain2.readInt();
                        if (i == 1) {
                            aVarBuilder.add((Bundle) r80.checkNotNull(parcelObtain2.readBundle()));
                            i2++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i3 = i;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        return aVarBuilder.build();
    }

    public static qk7<Bundle> getList(IBinder iBinder) {
        return iBinder instanceof fg1 ? ((fg1) iBinder).a : a(iBinder);
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, @l1b Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        int size = this.a.size();
        int i3 = parcel.readInt();
        while (i3 < size && parcel2.dataSize() < b) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.a.get(i3));
            i3++;
        }
        parcel2.writeInt(i3 < size ? 2 : 0);
        return true;
    }
}
