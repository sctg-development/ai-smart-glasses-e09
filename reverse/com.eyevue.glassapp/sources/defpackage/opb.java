package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public interface opb {
    is2 provideConnectionPriorityChangeOperation(int i, long j, TimeUnit timeUnit);

    iu1 provideLongWriteOperation(BluetoothGattCharacteristic bluetoothGattCharacteristic, jwd.e eVar, jwd.f fVar, i4c i4cVar, byte[] bArr);

    @smd(21)
    ila provideMtuChangeOperation(int i);

    lu1 provideReadCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic);

    n04 provideReadDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor);

    t8d provideRssiReadOperation();

    qle provideServiceDiscoveryOperation(long j, TimeUnit timeUnit);

    mu1 provideWriteCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr);

    q04 provideWriteDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr);
}
