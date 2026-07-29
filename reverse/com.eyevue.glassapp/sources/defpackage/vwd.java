package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class vwd {
    public final e6e a;
    public final l71 b;
    public final i74 c;
    public final usa d;
    public final l1d<jwd.d> e = l1d.create();
    public final c<uwd> f = new c<>();
    public final c<ph1<UUID>> g = new c<>();
    public final c<ph1<UUID>> h = new c<>();
    public final vfd<hu1> i = l1d.create().toSerialized();
    public final c<ph1<BluetoothGattDescriptor>> j = new c<>();
    public final c<ph1<BluetoothGattDescriptor>> k = new c<>();
    public final c<Integer> l = new c<>();
    public final c<Integer> m = new c<>();
    public final c<gs2> n = new c<>();
    public final im6<i31, c4b<?>> o = new a();
    public final BluetoothGattCallback p = new b();

    public class a implements im6<i31, c4b<?>> {
        public a() {
        }

        @Override // defpackage.im6
        public c4b<?> apply(i31 i31Var) {
            return c4b.error(i31Var);
        }
    }

    public class b extends BluetoothGattCallback {
        public b() {
        }

        private boolean isDisconnectedOrDisconnecting(int i) {
            return i == 0 || i == 3;
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            h69.logCallback("onCharacteristicChanged", bluetoothGatt, bluetoothGattCharacteristic, true);
            vwd.this.d.a(bluetoothGatt, bluetoothGattCharacteristic);
            super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            if (vwd.this.i.hasObservers()) {
                vwd.this.i.accept(new hu1(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()), bluetoothGattCharacteristic.getValue()));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            h69.logCallback("onCharacteristicRead", bluetoothGatt, i, bluetoothGattCharacteristic, true);
            vwd.this.d.g(bluetoothGatt, bluetoothGattCharacteristic, i);
            super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (!vwd.this.g.a() || vwd.c(vwd.this.g, bluetoothGatt, bluetoothGattCharacteristic, i, j31.d)) {
                return;
            }
            vwd.this.g.a.accept(new ph1<>(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            h69.logCallback("onCharacteristicWrite", bluetoothGatt, i, bluetoothGattCharacteristic, false);
            vwd.this.d.k(bluetoothGatt, bluetoothGattCharacteristic, i);
            super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
            if (!vwd.this.h.a() || vwd.c(vwd.this.h, bluetoothGatt, bluetoothGattCharacteristic, i, j31.e)) {
                return;
            }
            vwd.this.h.a.accept(new ph1<>(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            h69.logCallback("onConnectionStateChange", bluetoothGatt, i, i2);
            vwd.this.d.b(bluetoothGatt, i, i2);
            super.onConnectionStateChange(bluetoothGatt, i, i2);
            vwd.this.b.updateBluetoothGatt(bluetoothGatt);
            if (isDisconnectedOrDisconnecting(i2)) {
                vwd.this.c.onDisconnectedException(new c31(bluetoothGatt.getDevice().getAddress(), i));
            } else if (i != 0) {
                vwd.this.c.onGattConnectionStateException(new i31(bluetoothGatt, i, j31.b));
            }
            vwd.this.e.accept(vwd.a(i2));
        }

        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4) {
            h69.logConnectionUpdateCallback("onConnectionUpdated", bluetoothGatt, i4, i, i2, i3);
            vwd.this.d.f(bluetoothGatt, i, i2, i3, i4);
            if (!vwd.this.n.a() || vwd.b(vwd.this.n, bluetoothGatt, i4, j31.m)) {
                return;
            }
            vwd.this.n.a.accept(new hs2(i, i2, i3));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            h69.logCallback("onDescriptorRead", bluetoothGatt, i, bluetoothGattDescriptor, true);
            vwd.this.d.c(bluetoothGatt, bluetoothGattDescriptor, i);
            super.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i);
            if (!vwd.this.j.a() || vwd.d(vwd.this.j, bluetoothGatt, bluetoothGattDescriptor, i, j31.h)) {
                return;
            }
            vwd.this.j.a.accept(new ph1<>(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            h69.logCallback("onDescriptorWrite", bluetoothGatt, i, bluetoothGattDescriptor, false);
            vwd.this.d.d(bluetoothGatt, bluetoothGattDescriptor, i);
            super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            if (!vwd.this.k.a() || vwd.d(vwd.this.k, bluetoothGatt, bluetoothGattDescriptor, i, j31.i)) {
                return;
            }
            vwd.this.k.a.accept(new ph1<>(bluetoothGattDescriptor, bluetoothGattDescriptor.getValue()));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            h69.logCallback("onMtuChanged", bluetoothGatt, i2, i);
            vwd.this.d.e(bluetoothGatt, i, i2);
            super.onMtuChanged(bluetoothGatt, i, i2);
            if (!vwd.this.m.a() || vwd.b(vwd.this.m, bluetoothGatt, i2, j31.l)) {
                return;
            }
            vwd.this.m.a.accept(Integer.valueOf(i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt bluetoothGatt, int i, int i2) {
            h69.logCallback("onReadRemoteRssi", bluetoothGatt, i2, i);
            vwd.this.d.h(bluetoothGatt, i, i2);
            super.onReadRemoteRssi(bluetoothGatt, i, i2);
            if (!vwd.this.l.a() || vwd.b(vwd.this.l, bluetoothGatt, i2, j31.k)) {
                return;
            }
            vwd.this.l.a.accept(Integer.valueOf(i));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i) {
            h69.logCallback("onReliableWriteCompleted", bluetoothGatt, i);
            vwd.this.d.i(bluetoothGatt, i);
            super.onReliableWriteCompleted(bluetoothGatt, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            h69.logCallback("onServicesDiscovered", bluetoothGatt, i);
            vwd.this.d.j(bluetoothGatt, i);
            super.onServicesDiscovered(bluetoothGatt, i);
            if (!vwd.this.f.a() || vwd.b(vwd.this.f, bluetoothGatt, i, j31.c)) {
                return;
            }
            vwd.this.f.a.accept(new uwd(bluetoothGatt.getServices()));
        }
    }

    public static class c<T> {
        public final l1d<T> a = l1d.create();
        public final l1d<i31> b = l1d.create();

        public boolean a() {
            return this.a.hasObservers() || this.b.hasObservers();
        }
    }

    @jp7
    public vwd(@esa(p02.g.d) e6e e6eVar, l71 l71Var, i74 i74Var, usa usaVar) {
        this.a = e6eVar;
        this.b = l71Var;
        this.c = i74Var;
        this.d = usaVar;
    }

    public static jwd.d a(int i) {
        if (i == 1) {
            return jwd.d.CONNECTING;
        }
        if (i != 2) {
            return i != 3 ? jwd.d.DISCONNECTED : jwd.d.DISCONNECTING;
        }
        return jwd.d.CONNECTED;
    }

    public static boolean b(c<?> cVar, BluetoothGatt bluetoothGatt, int i, j31 j31Var) {
        return isException(i) && propagateStatusError(cVar, new i31(bluetoothGatt, i, j31Var));
    }

    public static boolean c(c<?> cVar, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i, j31 j31Var) {
        return isException(i) && propagateStatusError(cVar, new g31(bluetoothGatt, bluetoothGattCharacteristic, i, j31Var));
    }

    public static boolean d(c<?> cVar, BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i, j31 j31Var) {
        return isException(i) && propagateStatusError(cVar, new h31(bluetoothGatt, bluetoothGattDescriptor, i, j31Var));
    }

    private static boolean isException(int i) {
        return i != 0;
    }

    private static boolean propagateStatusError(c<?> cVar, i31 i31Var) {
        cVar.b.accept(i31Var);
        return true;
    }

    private <T> c4b<T> withDisconnectionHandling(c<T> cVar) {
        return c4b.merge(this.c.asErrorOnlyObservable(), cVar.a, cVar.b.flatMap(this.o));
    }

    public BluetoothGattCallback getBluetoothGattCallback() {
        return this.p;
    }

    public c4b<gs2> getConnectionParametersUpdates() {
        return withDisconnectionHandling(this.n).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<hu1> getOnCharacteristicChanged() {
        return c4b.merge(this.c.asErrorOnlyObservable(), this.i).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<ph1<UUID>> getOnCharacteristicRead() {
        return withDisconnectionHandling(this.g).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<ph1<UUID>> getOnCharacteristicWrite() {
        return withDisconnectionHandling(this.h).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<jwd.d> getOnConnectionStateChange() {
        return this.e.delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<ph1<BluetoothGattDescriptor>> getOnDescriptorRead() {
        return withDisconnectionHandling(this.j).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<ph1<BluetoothGattDescriptor>> getOnDescriptorWrite() {
        return withDisconnectionHandling(this.k).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<Integer> getOnMtuChanged() {
        return withDisconnectionHandling(this.m).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<Integer> getOnRssiRead() {
        return withDisconnectionHandling(this.l).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public c4b<uwd> getOnServicesDiscovered() {
        return withDisconnectionHandling(this.f).delay(0L, TimeUnit.SECONDS, this.a);
    }

    public <T> c4b<T> observeDisconnect() {
        return this.c.asErrorOnlyObservable();
    }

    public void setHiddenNativeCallback(l77 l77Var) {
        this.d.m(l77Var);
    }

    public void setNativeCallback(BluetoothGattCallback bluetoothGattCallback) {
        this.d.l(bluetoothGattCallback);
    }
}
