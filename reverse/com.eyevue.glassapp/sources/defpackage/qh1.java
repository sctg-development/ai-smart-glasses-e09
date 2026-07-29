package defpackage;

import android.bluetooth.BluetoothGattDescriptor;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class qh1 {

    public class a implements tqc<ph1<UUID>> {
        public final /* synthetic */ UUID a;

        public a(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.tqc
        public boolean test(ph1<UUID> ph1Var) {
            return ph1Var.a.equals(this.a);
        }
    }

    public class b implements im6<ph1<?>, byte[]> {
        @Override // defpackage.im6
        public byte[] apply(ph1<?> ph1Var) {
            return ph1Var.b;
        }
    }

    public class c implements tqc<ph1<BluetoothGattDescriptor>> {
        public final /* synthetic */ BluetoothGattDescriptor a;

        public c(BluetoothGattDescriptor bluetoothGattDescriptor) {
            this.a = bluetoothGattDescriptor;
        }

        @Override // defpackage.tqc
        public boolean test(ph1<BluetoothGattDescriptor> ph1Var) {
            return ph1Var.a.equals(this.a);
        }
    }

    private qh1() {
    }

    public static tqc<? super ph1<UUID>> characteristicUUIDPredicate(UUID uuid) {
        return new a(uuid);
    }

    public static tqc<? super ph1<BluetoothGattDescriptor>> descriptorPredicate(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return new c(bluetoothGattDescriptor);
    }

    public static im6<ph1<?>, byte[]> getBytesFromAssociation() {
        return new b();
    }
}
