package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public interface vd7 extends IInterface {

    public static class a implements vd7 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // defpackage.vd7
        public void cancelAllWork(wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void cancelAllWorkByTag(String tag, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void cancelUniqueWork(String name, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void cancelWorkById(String id, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void enqueueContinuation(byte[] request, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void enqueueWorkRequests(byte[] request, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void queryWorkInfo(byte[] request, wd7 callback) throws RemoteException {
        }

        @Override // defpackage.vd7
        public void setProgress(byte[] request, wd7 callback) throws RemoteException {
        }
    }

    public static abstract class b extends Binder implements vd7 {
        public static final String a = "androidx.work.multiprocess.IWorkManagerImpl";
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;
        public static final int f = 5;
        public static final int i = 6;
        public static final int j = 7;
        public static final int k = 8;

        public static class a implements vd7 {
            public static vd7 b;
            public IBinder a;

            public a(IBinder remote) {
                this.a = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // defpackage.vd7
            public void cancelAllWork(wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(6, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().cancelAllWork(callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void cancelAllWorkByTag(String tag, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeString(tag);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(4, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().cancelAllWorkByTag(tag, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void cancelUniqueWork(String name, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeString(name);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(5, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().cancelUniqueWork(name, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void cancelWorkById(String id, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeString(id);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(3, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().cancelWorkById(id, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void enqueueContinuation(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(2, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().enqueueContinuation(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void enqueueWorkRequests(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(1, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().enqueueWorkRequests(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return b.a;
            }

            @Override // defpackage.vd7
            public void queryWorkInfo(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(7, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().queryWorkInfo(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // defpackage.vd7
            public void setProgress(byte[] request, wd7 callback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.a);
                    parcelObtain.writeByteArray(request);
                    parcelObtain.writeStrongBinder(callback != null ? callback.asBinder() : null);
                    if (this.a.transact(8, parcelObtain, null, 1) || b.getDefaultImpl() == null) {
                        return;
                    }
                    b.getDefaultImpl().setProgress(request, callback);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public b() {
            attachInterface(this, a);
        }

        public static vd7 asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof vd7)) ? new a(obj) : (vd7) iInterfaceQueryLocalInterface;
        }

        public static vd7 getDefaultImpl() {
            return a.b;
        }

        public static boolean setDefaultImpl(vd7 impl) {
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
            if (code == 1598968902) {
                reply.writeString(a);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(a);
                    enqueueWorkRequests(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 2:
                    data.enforceInterface(a);
                    enqueueContinuation(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 3:
                    data.enforceInterface(a);
                    cancelWorkById(data.readString(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 4:
                    data.enforceInterface(a);
                    cancelAllWorkByTag(data.readString(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 5:
                    data.enforceInterface(a);
                    cancelUniqueWork(data.readString(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 6:
                    data.enforceInterface(a);
                    cancelAllWork(wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 7:
                    data.enforceInterface(a);
                    queryWorkInfo(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                case 8:
                    data.enforceInterface(a);
                    setProgress(data.createByteArray(), wd7.b.asInterface(data.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }
    }

    void cancelAllWork(wd7 callback) throws RemoteException;

    void cancelAllWorkByTag(String tag, wd7 callback) throws RemoteException;

    void cancelUniqueWork(String name, wd7 callback) throws RemoteException;

    void cancelWorkById(String id, wd7 callback) throws RemoteException;

    void enqueueContinuation(byte[] request, wd7 callback) throws RemoteException;

    void enqueueWorkRequests(byte[] request, wd7 callback) throws RemoteException;

    void queryWorkInfo(byte[] request, wd7 callback) throws RemoteException;

    void setProgress(byte[] request, wd7 callback) throws RemoteException;
}
