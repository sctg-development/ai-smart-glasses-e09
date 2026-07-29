package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import com.eyevue.glassapp.bluetooth.ota.ConfigHelper;
import com.eyevue.glassapp.bluetooth.ota.OnBTEventCallback;
import com.eyevue.glassapp.bluetooth.ota.ble.BluetoothHelper;
import com.eyevue.glassapp.bluetooth.ota.spp.SppManager;
import com.eyevue.glassapp.utils.AppUtil;
import com.jieli.jl_bt_ota.impl.RcspAuth;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@ddf(parameters = 0)
public final class r2b extends a81 {
    public static final int Q = 8;

    @dza
    public final ConfigHelper N;

    @dza
    public final BluetoothHelper O;

    @dza
    public final a P;

    public static final class a extends OnBTEventCallback {
        public a() {
        }

        @Override // com.eyevue.glassapp.bluetooth.ota.OnBTEventCallback
        public void onBleMtuChange(BluetoothDevice bluetoothDevice, int i, int i2) {
            super.onBleMtuChange(bluetoothDevice, i, i2);
            r2b r2bVar = r2b.this;
            r2bVar.onMtuChanged(r2bVar.O.getConnectedGatt(), i, i2);
        }

        @Override // com.eyevue.glassapp.bluetooth.ota.OnBTEventCallback
        public void onDeviceConnection(BluetoothDevice bluetoothDevice, int i, int i2) {
            super.onDeviceConnection(bluetoothDevice, i, i2);
            int iChangeConnectStatus = AppUtil.changeConnectStatus(i2);
            n48.i(r2b.this.a, "onDeviceConnection", "device : " + r2b.this.printDeviceInfo(bluetoothDevice) + ", way = " + i + ", status ：" + i2 + ", change status : " + iChangeConnectStatus);
            r2b.this.onBtDeviceConnection(bluetoothDevice, iChangeConnectStatus);
        }

        @Override // com.eyevue.glassapp.bluetooth.ota.OnBTEventCallback
        public void onReceiveData(BluetoothDevice bluetoothDevice, int i, UUID uuid, byte[] bArr) {
            super.onReceiveData(bluetoothDevice, i, uuid, bArr);
            if (i != 1 || t08.areEqual(SppManager.UUID_SPP, uuid)) {
                r2b.this.onReceiveDeviceData(bluetoothDevice, bArr);
            } else {
                n48.d(r2b.this.a, "onReceiveData", "skip spec");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2b(@dza Context context) {
        super(context);
        t08.checkNotNullParameter(context, "context");
        ConfigHelper companion = ConfigHelper.Companion.getInstance();
        this.N = companion;
        BluetoothHelper companion2 = BluetoothHelper.Companion.getInstance();
        this.O = companion2;
        a aVar = new a();
        this.P = aVar;
        s71 s71Var = new s71();
        s71Var.setPriority(!companion.isBleWay() ? 1 : 0);
        s71Var.setUseReconnect(companion.isUseCustomReConnectWay() && companion.isHidDevice());
        s71Var.setUseAuthDevice(true);
        s71Var.setMtu(500);
        s71Var.setNeedChangeMtu(false);
        s71Var.setUseJLServer(false);
        s71Var.setBleScanMode(2);
        configure(s71Var);
        RcspAuth.setAuthTimeout(5000L);
        companion2.registerCallback(aVar);
        if (companion2.isConnected()) {
            onBtDeviceConnection(companion2.getConnectedDevice(), 1);
            if (companion.isBleWay()) {
                onMtuChanged(companion2.getConnectedGatt(), companion2.getBleMtu() + 3, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return c81.printBtDeviceInfo(this.b, bluetoothDevice);
    }

    @Override // defpackage.tc7
    public void connectBluetoothDevice(@k1b BluetoothDevice bluetoothDevice) {
        if (this.O.connectBleDevice(bluetoothDevice)) {
            return;
        }
        onBtDeviceConnection(bluetoothDevice, 2);
    }

    @Override // defpackage.tc7
    public void disconnectBluetoothDevice(@k1b BluetoothDevice bluetoothDevice) {
        this.O.disconnectDevice(bluetoothDevice);
    }

    @Override // defpackage.tc7
    @k1b
    public BluetoothGatt getConnectedBluetoothGatt() {
        return this.O.getConnectedGatt();
    }

    @Override // defpackage.tc7
    @k1b
    public BluetoothDevice getConnectedDevice() {
        return this.O.getConnectedDevice();
    }

    @Override // defpackage.a81, defpackage.ud7
    public void release() {
        super.release();
        this.O.unregisterCallback(this.P);
        this.O.destroy();
    }

    @Override // defpackage.tc7
    public boolean sendDataToDevice(@k1b BluetoothDevice bluetoothDevice, @k1b byte[] bArr) {
        return this.O.writeDataToDevice(bluetoothDevice, bArr);
    }

    public final void setReconnectAddr(@k1b String str) {
    }
}
