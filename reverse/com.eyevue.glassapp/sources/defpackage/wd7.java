package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface wd7 extends IInterface {

    public static class a implements wd7 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // defpackage.wd7
        public void onFailure(String error) throws RemoteException {
        }

        @Override // defpackage.wd7
        public void onSuccess(byte[] response) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements wd7 {
        public static final String a = "androidx.work.multiprocess.IWorkManagerImplCallback";
        public static final int b = 1;
        public static final int c = 2;

        public static class a implements wd7 {
            public static wd7 b;
            public IBinder a;

            public a(IBinder remote) {
                this.a = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public String getInterfaceDescriptor() {
                return b.a;
            }

            @Override // defpackage.wd7
            public void onFailure(String error) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeString(error);
                    if (this.a.transact(2, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().onFailure(error);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.wd7
            public void onSuccess(byte[] response) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(response);
                    if (this.a.transact(1, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().onSuccess(response);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static wd7 asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof wd7)) ? new a(obj) : (wd7) iInterfaceQueryLocalInterface;
        }

        public static wd7 getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(wd7 impl) {
            if (a.b != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            a.b = impl;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                data.enforceInterface(a);
                onSuccess(data.createByteArray());
                return true;
            }
            if (code == 2) {
                data.enforceInterface(a);
                onFailure(data.readString());
                return true;
            }
            if (code != 1598968902) {
                return super.onTransact(code, data, reply, flags);
            }
            reply.writeString(a);
            return true;
        }
    }

    void onFailure(String error) throws RemoteException;

    void onSuccess(byte[] response) throws RemoteException;
}
