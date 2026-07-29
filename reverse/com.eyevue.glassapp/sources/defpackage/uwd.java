package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class uwd {
    public final List<BluetoothGattService> a;

    public class a implements tqc<BluetoothGattService> {
        public final /* synthetic */ UUID a;

        public a(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.tqc
        public boolean test(BluetoothGattService bluetoothGattService) {
            return bluetoothGattService.getUuid().equals(this.a);
        }
    }

    public class b implements Callable<BluetoothGattCharacteristic> {
        public final /* synthetic */ UUID a;

        public b(UUID uuid) {
            this.a = uuid;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public BluetoothGattCharacteristic call() {
            Iterator<BluetoothGattService> it = uwd.this.a.iterator();
            while (it.hasNext()) {
                BluetoothGattCharacteristic characteristic = it.next().getCharacteristic(this.a);
                if (characteristic != null) {
                    return characteristic;
                }
            }
            throw new p21(this.a);
        }
    }

    public class c implements im6<BluetoothGattService, BluetoothGattCharacteristic> {
        public final /* synthetic */ UUID a;

        public c(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public BluetoothGattCharacteristic apply(BluetoothGattService bluetoothGattService) {
            BluetoothGattCharacteristic characteristic = bluetoothGattService.getCharacteristic(this.a);
            if (characteristic != null) {
                return characteristic;
            }
            throw new p21(this.a);
        }
    }

    public class d implements im6<BluetoothGattCharacteristic, BluetoothGattDescriptor> {
        public final /* synthetic */ UUID a;

        public d(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public BluetoothGattDescriptor apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(this.a);
            if (descriptor != null) {
                return descriptor;
            }
            throw new a31(this.a);
        }
    }

    public class e implements im6<BluetoothGattCharacteristic, BluetoothGattDescriptor> {
        public final /* synthetic */ UUID a;

        public e(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public BluetoothGattDescriptor apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(this.a);
            if (descriptor != null) {
                return descriptor;
            }
            throw new a31(this.a);
        }
    }

    public class f implements im6<BluetoothGattService, BluetoothGattCharacteristic> {
        public final /* synthetic */ UUID a;

        public f(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public BluetoothGattCharacteristic apply(BluetoothGattService bluetoothGattService) {
            return bluetoothGattService.getCharacteristic(this.a);
        }
    }

    public uwd(List<BluetoothGattService> list) {
        this.a = list;
    }

    public List<BluetoothGattService> getBluetoothGattServices() {
        return this.a;
    }

    public oxe<BluetoothGattCharacteristic> getCharacteristic(@kya UUID uuid) {
        return oxe.fromCallable(new b(uuid));
    }

    public oxe<BluetoothGattDescriptor> getDescriptor(UUID uuid, UUID uuid2) {
        return getCharacteristic(uuid).map(new d(uuid2));
    }

    public oxe<BluetoothGattService> getService(@kya UUID uuid) {
        return c4b.fromIterable(this.a).filter(new a(uuid)).firstElement().switchIfEmpty(oxe.error(new s31(uuid)));
    }

    public oxe<BluetoothGattCharacteristic> getCharacteristic(@kya UUID uuid, @kya UUID uuid2) {
        return getService(uuid).map(new c(uuid2));
    }

    public oxe<BluetoothGattDescriptor> getDescriptor(UUID uuid, UUID uuid2, UUID uuid3) {
        return getService(uuid).map(new f(uuid2)).map(new e(uuid3));
    }
}
