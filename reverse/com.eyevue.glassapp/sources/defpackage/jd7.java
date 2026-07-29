package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface jd7 extends IInterface {
    public static final String h = "androidx.room.IMultiInstanceInvalidationService";

    public static class a implements jd7 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // defpackage.jd7
        public void broadcastInvalidation(int i, String[] strArr) throws RemoteException {
        }

        @Override // defpackage.jd7
        public int registerCallback(id7 id7Var, String str) throws RemoteException {
            return 0;
        }

        @Override // defpackage.jd7
        public void unregisterCallback(id7 id7Var, int i) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements jd7 {
        public static final int a = 1;
        public static final int b = 2;
        public static final int c = 3;

        public static class a implements jd7 {
            public IBinder a;

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.jd7
            public void broadcastInvalidation(int i, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(jd7.h);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStringArray(strArr);
                    this.a.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return jd7.h;
            }

            @Override // defpackage.jd7
            public int registerCallback(id7 id7Var, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(jd7.h);
                    parcelObtain.writeStrongInterface(id7Var);
                    parcelObtain.writeString(str);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.jd7
            public void unregisterCallback(id7 id7Var, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(jd7.h);
                    parcelObtain.writeStrongInterface(id7Var);
                    parcelObtain.writeInt(i);
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, jd7.h);
        }

        public static jd7 asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(jd7.h);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof jd7)) ? new a(iBinder) : (jd7) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(jd7.h);
            }
            if (i == 1598968902) {
                parcel2.writeString(jd7.h);
                return true;
            }
            if (i == 1) {
                int iRegisterCallback = registerCallback(id7.b.asInterface(parcel.readStrongBinder()), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iRegisterCallback);
            } else if (i == 2) {
                unregisterCallback(id7.b.asInterface(parcel.readStrongBinder()), parcel.readInt());
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                broadcastInvalidation(parcel.readInt(), parcel.createStringArray());
            }
            return true;
        }
    }

    void broadcastInvalidation(int i, String[] strArr) throws RemoteException;

    int registerCallback(id7 id7Var, String str) throws RemoteException;

    void unregisterCallback(id7 id7Var, int i) throws RemoteException;
}
