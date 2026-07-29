package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface hd7 extends IInterface {

    public static class a implements hd7 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // defpackage.hd7
        public void interrupt(byte[] request, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.hd7
        public void startWork(byte[] request, wd7 callback) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements hd7 {
        public static final String a = "androidx.work.multiprocess.IListenableWorkerImpl";
        public static final int b = 1;
        public static final int c = 2;

        public static class a implements hd7 {
            public static hd7 b;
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

            @Override // defpackage.hd7
            public void interrupt(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(2, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().interrupt(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.hd7
            public void startWork(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(1, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().startWork(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static hd7 asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof hd7)) ? new a(obj) : (hd7) iInterfaceQueryLocalInterface;
        }

        public static hd7 getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(hd7 impl) {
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
                startWork(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                return true;
            }
            if (code == 2) {
                data.enforceInterface(a);
                interrupt(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                return true;
            }
            if (code != 1598968902) {
                return super.onTransact(code, data, reply, flags);
            }
            reply.writeString(a);
            return true;
        }
    }

    void interrupt(byte[] request, wd7 callback) throws RemoteException;

    void startWork(byte[] request, wd7 callback) throws RemoteException;
}
