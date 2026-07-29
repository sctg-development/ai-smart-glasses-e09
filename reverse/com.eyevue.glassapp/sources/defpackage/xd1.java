package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public class xd1 extends vo0<ykb> {
    public void onBleConnection(final BluetoothDevice bluetoothDevice, final int i) {
        a(new vo0.b() { // from class: qd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onBleConnection(bluetoothDevice, i);
            }
        });
    }

    public void onCharacteristicChanged(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        a(new vo0.b() { // from class: sd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
            }
        });
    }

    public void onCharacteristicRead(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final int i) {
        a(new vo0.b() { // from class: vd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i);
            }
        });
    }

    public void onCharacteristicWrite(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final int i) {
        a(new vo0.b() { // from class: id1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
            }
        });
    }

    public void onConnectionStateChange(final BluetoothGatt bluetoothGatt, final int i, final int i2) {
        a(new vo0.b() { // from class: jd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onConnectionStateChange(bluetoothGatt, i, i2);
            }
        });
    }

    public void onConnectionUpdated(final BluetoothGatt bluetoothGatt, final int i, final int i2, final int i3, final int i4) {
        a(new vo0.b() { // from class: md1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onConnectionUpdatedCallback(bluetoothGatt, i, i2, i3, i4);
            }
        });
    }

    public void onDescriptorRead(final BluetoothGatt bluetoothGatt, final BluetoothGattDescriptor bluetoothGattDescriptor, final int i) {
        a(new vo0.b() { // from class: kd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i);
            }
        });
    }

    public void onDescriptorWrite(final BluetoothGatt bluetoothGatt, final BluetoothGattDescriptor bluetoothGattDescriptor, final int i) {
        a(new vo0.b() { // from class: hd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            }
        });
    }

    public void onMtuChanged(final BluetoothGatt bluetoothGatt, final int i, final int i2) {
        a(new vo0.b() { // from class: wd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onMtuChanged(bluetoothGatt, i, i2);
            }
        });
    }

    @smd(api = 26)
    public void onPhyRead(final BluetoothGatt bluetoothGatt, final int i, final int i2, final int i3) {
        a(new vo0.b() { // from class: od1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onPhyRead(bluetoothGatt, i, i2, i3);
            }
        });
    }

    @smd(api = 26)
    public void onPhyUpdate(final BluetoothGatt bluetoothGatt, final int i, final int i2, final int i3) {
        a(new vo0.b() { // from class: pd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onPhyUpdate(bluetoothGatt, i, i2, i3);
            }
        });
    }

    public void onServicesDiscovered(final BluetoothGatt bluetoothGatt, final int i) {
        a(new vo0.b() { // from class: ld1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onServicesDiscovered(bluetoothGatt, i);
            }
        });
    }

    public void onSwitchBleDevice(final BluetoothDevice bluetoothDevice) {
        a(new vo0.b() { // from class: nd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onSwitchBleDevice(bluetoothDevice);
            }
        });
    }

    @smd(api = 33)
    public void onCharacteristicChanged(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr) {
        a(new vo0.b() { // from class: rd1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
            }
        });
    }

    @smd(api = 33)
    public void onCharacteristicRead(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr, final int i) {
        a(new vo0.b() { // from class: ud1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
            }
        });
    }

    @smd(api = 33)
    public void onDescriptorRead(final BluetoothGatt bluetoothGatt, final BluetoothGattDescriptor bluetoothGattDescriptor, final int i, final byte[] bArr) {
        a(new vo0.b() { // from class: td1
            @Override // vo0.b
            public final void onHandle(Object obj) {
                ((ykb) obj).onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i, bArr);
            }
        });
    }
}
