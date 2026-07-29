package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class f71 extends g71 {
    public static final int H = 12289;
    public static final int I = 12290;
    public static final int J = 12291;
    public static final int K = 12292;
    public static final int L = 12293;
    public static final int M = 2000;
    public static final long N = 25000;
    public final xd1 A;
    public final Queue<o21> B;
    public c C;
    public ofe D;
    public long E;
    public volatile BluetoothDevice F;
    public final BluetoothGattCallback G;
    public final Map<String, b31> z;

    public class a implements ofe.a {
        public a() {
        }

        @Override // ofe.a
        public int getBleMtu(BluetoothDevice bluetoothDevice) {
            return f71.this.getBleMtu(bluetoothDevice);
        }

        @Override // ofe.a
        public boolean writeBleData(q31 q31Var) {
            return f71.this.writeBleData(q31Var);
        }
    }

    public class b extends BluetoothGattCallback {
        public b() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            f71.this.a(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue());
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @smd(api = 33)
        public void onCharacteristicRead(@kya BluetoothGatt bluetoothGatt, @kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya byte[] bArr, int i) {
            f71.this.A.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
            f71.this.a(bluetoothGatt, bluetoothGattCharacteristic, bArr, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            UUID uuid = bluetoothGattCharacteristic.getService().getUuid();
            UUID uuid2 = bluetoothGattCharacteristic.getUuid();
            byte[] value = bluetoothGattCharacteristic.getValue();
            f71 f71Var = f71.this;
            n48.i(f71Var.a, "onCharacteristicWrite", oc2.formatString(">>> device = %s, service = %s, characteristic = %s, status = %d,\n data : [%s].", f71Var.k(bluetoothGatt.getDevice(), false), x9h.read16BitUUID(uuid), x9h.read16BitUUID(uuid2), Integer.valueOf(i), mj1.byte2HexStr(value)));
            f71.this.a(device, uuid, uuid2, i, value);
            f71.this.A.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            f71 f71Var = f71.this;
            n48.i(f71Var.a, "onConnectionStateChange", oc2.formatString("device: %s, status = %d, newState = %d.", f71Var.j(device), Integer.valueOf(i), Integer.valueOf(i2)));
            f71.this.a(bluetoothGatt, i, i2);
        }

        @smd(api = 26)
        public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i, int i2, int i3, int i4) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            f71 f71Var = f71.this;
            n48.w(f71Var.a, "onConnectionUpdated", oc2.formatString("device: %s, interval = %d, latency = %d, timeout = %d, status = %d.", f71Var.j(device), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)));
            f71.this.A.onConnectionUpdated(bluetoothGatt, i, i2, i3, i4);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            f71.this.A.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
            UUID uuid;
            UUID uuid2;
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattDescriptor == null || bluetoothGattDescriptor.getCharacteristic() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            f71.this.A.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i);
            BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
            if (characteristic != null) {
                uuid = characteristic.getUuid();
                uuid2 = characteristic.getService().getUuid();
            } else {
                uuid = null;
                uuid2 = null;
            }
            n48.d(f71.this.a, "onDescriptorWrite", oc2.formatString("device: %s, serviceUUID: %s, characteristicUuid: %s, status = %d.", device, x9h.read16BitUUID(uuid2), x9h.read16BitUUID(uuid), Integer.valueOf(i)));
            f71.this.a(device, uuid2, uuid, i == 0);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            int i3 = i - 3;
            n48.i(f71.this.a, "onMtuChanged", "device : " + f71.this.j(device) + ", real mtu = " + i3 + ", status = " + i2);
            f71.this.A.onMtuChanged(bluetoothGatt, i, i2);
            f71 f71Var = f71.this;
            f71Var.a(device, i3, i2, f71Var.f.hasMessages(12291));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @smd(api = 26)
        public void onPhyRead(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
            n48.d(f71.this.a, "onPhyRead", oc2.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            f71.this.A.onPhyRead(bluetoothGatt, i, i2, i3);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @smd(api = 26)
        public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i, int i2, int i3) {
            n48.d(f71.this.a, "onPhyUpdate", oc2.formatString("txPhy = %d, rxPhy = %d, status = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)));
            f71.this.A.onPhyUpdate(bluetoothGatt, i, i2, i3);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            f71.this.l(12290);
            c81.printBleGattServices(f71.this.b, device, bluetoothGatt, i);
            f71.this.a(bluetoothGatt, i);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @smd(api = 33)
        public void onDescriptorRead(@kya BluetoothGatt bluetoothGatt, @kya BluetoothGattDescriptor bluetoothGattDescriptor, int i, @kya byte[] bArr) {
            f71.this.A.onDescriptorRead(bluetoothGatt, bluetoothGattDescriptor, i, bArr);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        @smd(api = 33)
        public void onCharacteristicChanged(@kya BluetoothGatt bluetoothGatt, @kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya byte[] bArr) {
            f71.this.A.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, bArr);
            f71.this.a(bluetoothGatt, bluetoothGattCharacteristic, bArr);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            if (bluetoothGatt == null || bluetoothGatt.getDevice() == null || bluetoothGattCharacteristic == null || bluetoothGattCharacteristic.getService() == null) {
                return;
            }
            f71.this.a(bluetoothGatt, bluetoothGattCharacteristic, bluetoothGattCharacteristic.getValue(), i);
        }
    }

    public class c extends BroadcastReceiver {
        private c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                if (bluetoothDevice2 == null) {
                    return;
                }
                n48.d(f71.this.a, "ACTION_ACL_CONNECTED", "device : " + f71.this.j(bluetoothDevice2));
                return;
            }
            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED") && (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null) {
                n48.d(f71.this.a, "ACTION_ACL_DISCONNECTED", "device : " + f71.this.j(bluetoothDevice));
                if (f71.this.f(bluetoothDevice)) {
                    n48.d(f71.this.a, "ACTION_ACL_DISCONNECTED", oc2.formatString("Ready to disconnect device[%s].", bluetoothDevice));
                    f71.this.disconnectBLEDevice(bluetoothDevice);
                }
            }
        }

        public /* synthetic */ c(f71 f71Var, a aVar) {
            this();
        }
    }

    public f71(Context context) {
        super(context);
        this.G = new b();
        this.z = Collections.synchronizedMap(new HashMap());
        this.B = new LinkedList();
        this.A = new xd1();
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i) {
        c(12291, bluetoothDevice, a81.z);
        boolean zRequestMtu = bluetoothGatt.requestMtu(i + 3);
        n48.d(this.a, "requestBleMtu", oc2.formatString("Request MTU operation result: %s", Boolean.valueOf(zRequestMtu)));
        if (zRequestMtu) {
            return;
        }
        b(bluetoothDevice);
    }

    @nrf({"MissingPermission"})
    private BluetoothGatt b(@kya BluetoothDevice bluetoothDevice, @kya s21 s21Var) {
        BluetoothGatt bluetoothGattConnectGatt;
        Context context = this.b;
        int transport = s21Var.getTransport();
        int preferredPhy = s21Var.getPreferredPhy();
        n48.d(this.a, "connectBluetoothGatt", "transport : " + c81.printTransport(transport) + ", preferredPhy : " + preferredPhy);
        try {
            int i = Build.VERSION.SDK_INT;
            if (i > 26) {
                bluetoothGattConnectGatt = bluetoothDevice.connectGatt(context, false, this.G, transport, preferredPhy, this.f);
            } else {
                bluetoothGattConnectGatt = i == 26 ? bluetoothDevice.connectGatt(context, false, this.G, transport, preferredPhy) : bluetoothDevice.connectGatt(context, false, this.G, transport);
            }
        } catch (Exception e) {
            e.printStackTrace();
            bluetoothGattConnectGatt = null;
        }
        if (bluetoothGattConnectGatt != null) {
            return bluetoothGattConnectGatt;
        }
        n48.i(this.a, "connectBluetoothGatt", "Failed to connect ble.");
        return null;
    }

    private void c(BluetoothDevice bluetoothDevice) {
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE == null) {
            return;
        }
        a(bluetoothDevice, b31VarE.getConnectParam().isNeedChangeBleMtu() && b31VarE.getConnectParam().getRequestMtu() > 20);
    }

    @nrf({"MissingPermission"})
    private void d() {
        for (BluetoothDevice bluetoothDevice : getConnectedBleDevices()) {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt != null) {
                if (c81.isBluetoothEnable()) {
                    deviceGatt.disconnect();
                    a(deviceGatt);
                }
                this.A.onBleConnection(bluetoothDevice, 0);
            }
        }
        this.z.clear();
        g();
    }

    private long e() {
        return Calendar.getInstance().getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(BluetoothDevice bluetoothDevice) {
        Iterator<BluetoothDevice> it = getConnectedBleDevices().iterator();
        while (it.hasNext()) {
            if (c81.deviceEquals(it.next(), bluetoothDevice)) {
                return true;
            }
        }
        return false;
    }

    private void g(BluetoothDevice bluetoothDevice) {
        n48.d(this.a, "reconnectBleDevice", oc2.formatString("Prepare to reconnect the device[%s].", j(bluetoothDevice)));
        this.F = bluetoothDevice;
        c(12293, bluetoothDevice, a81.z);
        i(bluetoothDevice);
    }

    private void h(BluetoothDevice bluetoothDevice) {
        b31 b31VarRemove;
        if (bluetoothDevice == null || (b31VarRemove = this.z.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        BluetoothGatt bluetoothGatt = b31VarRemove.getBluetoothGatt();
        if (bluetoothGatt != null) {
            a(bluetoothGatt);
        }
        b31VarRemove.setBluetoothGatt(null).setUsing(false).setBleMtu(20).setConnection(0);
    }

    private void i(BluetoothDevice bluetoothDevice) {
        if (disconnectBLEDevice(bluetoothDevice)) {
            return;
        }
        a(bluetoothDevice, 0);
    }

    public void addOnBtBleListener(ykb ykbVar) {
        this.A.addCallback(ykbVar);
    }

    public boolean connectBLEDevice(BluetoothDevice bluetoothDevice, s21 s21Var) {
        if (f("connectBLEDevice", bluetoothDevice) || s21Var == null) {
            return false;
        }
        n48.d(this.a, "connectBLEDevice", oc2.formatString("device: %s, %s.", j(bluetoothDevice), s21Var));
        if (isConnectedBLEDevice(bluetoothDevice)) {
            n48.i(this.a, "connectBLEDevice", "Device is connected.");
            this.A.onBleConnection(bluetoothDevice, 2);
            return true;
        }
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        if (connectingBleDevice != null) {
            n48.i(this.a, "connectBLEDevice", oc2.formatString("Connecting BLE[%s].", j(connectingBleDevice)));
            if (c81.deviceEquals(connectingBleDevice, bluetoothDevice)) {
                return true;
            }
            n48.i(this.a, "connectBLEDevice", oc2.formatString("Disconnect the currently connected device(%s) and connect the new device(%s).", connectingBleDevice, bluetoothDevice));
            this.F = bluetoothDevice;
            c(12293, bluetoothDevice, a81.z);
            if (disconnectBLEDevice(connectingBleDevice)) {
                return true;
            }
        }
        this.E = e();
        b31 b31VarA = a(bluetoothDevice, s21Var);
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (usingBleDevice != null && !c81.deviceEquals(usingBleDevice, bluetoothDevice)) {
            n48.i(this.a, "connectBLEDevice", oc2.formatString("The device is different from the currently connected device, so disconnect the currently connected device[%s].", j(usingBleDevice)));
            this.F = bluetoothDevice;
            c(12293, bluetoothDevice, a81.z);
            if (disconnectBLEDevice(usingBleDevice)) {
                return true;
            }
        }
        c(H, bluetoothDevice, s21Var.getTimeout());
        a(bluetoothDevice, 1);
        BluetoothGatt bluetoothGattB = b(bluetoothDevice, s21Var);
        if (bluetoothGattB == null) {
            a(bluetoothDevice, 0);
            return false;
        }
        n48.d(this.a, "connectBLEDevice", "start connect ble. startTime : " + this.E);
        b31VarA.setBluetoothGatt(bluetoothGattB);
        return true;
    }

    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        if (f("disconnectBLEDevice", bluetoothDevice)) {
            return false;
        }
        n48.d(this.a, "disconnectBLEDevice", "device : " + j(bluetoothDevice));
        try {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (!c81.deviceEquals(getConnectingBleDevice(), bluetoothDevice)) {
                if (deviceGatt == null) {
                    return false;
                }
                c(12292, bluetoothDevice, a81.z);
                deviceGatt.disconnect();
                return true;
            }
            n48.i(this.a, "disconnectBLEDevice", "Stop connecting deice. gatt = " + deviceGatt);
            if (deviceGatt != null) {
                deviceGatt.disconnect();
                a(deviceGatt);
            }
            a(bluetoothDevice, 0);
            return true;
        } catch (Exception e) {
            n48.w(this.a, "disconnectBLEDevice", "IO Exception : " + e);
            return false;
        }
    }

    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE == null || !b31VarE.isConnected()) {
            return 0;
        }
        return b31VarE.getBleMtu();
    }

    public List<BluetoothDevice> getConnectedBleDevices() {
        ArrayList arrayList = new ArrayList();
        for (b31 b31Var : this.z.values()) {
            if (b31Var.isConnected()) {
                arrayList.add(b31Var.getDevice());
            }
        }
        return arrayList;
    }

    public BluetoothDevice getConnectingBleDevice() {
        for (b31 b31Var : this.z.values()) {
            if (b31Var.getConnection() == 1) {
                return b31Var.getDevice();
            }
        }
        return null;
    }

    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE == null) {
            return null;
        }
        return b31VarE.getBluetoothGatt();
    }

    public BluetoothDevice getUsingBleDevice() {
        for (b31 b31Var : this.z.values()) {
            if (b31Var.isConnected() && b31Var.isUsing()) {
                return b31Var.getDevice();
            }
        }
        return null;
    }

    public boolean isBleConnecting() {
        return getConnectingBleDevice() != null;
    }

    public boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return f(bluetoothDevice);
    }

    @Override // defpackage.g71, defpackage.j71, defpackage.b71
    public void release() {
        disconnectBLEDevice(getConnectingBleDevice());
        d();
        b();
        this.B.clear();
        this.A.release();
        super.release();
    }

    public void removeOnBtBleListener(ykb ykbVar) {
        this.A.removeCallback(ykbVar);
    }

    public boolean requestBleMtu(final BluetoothDevice bluetoothDevice, final int i) {
        if (f("requestBleMtu", bluetoothDevice)) {
            return false;
        }
        final BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            n48.w(this.a, "requestBleMtu", "BluetoothGatt is null.");
            return false;
        }
        n48.d(this.a, "requestBleMtu", oc2.formatString("Start requesting MTU[%d].", Integer.valueOf(i + 3)));
        m(new Runnable() { // from class: c71
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(bluetoothDevice, deviceGatt, i);
            }
        });
        return true;
    }

    public void sendBleData(q31 q31Var) {
        a(new r31(q31Var));
    }

    public boolean switchBleCharacteristic(BluetoothGatt bluetoothGatt, o21 o21Var) {
        byte[] bArr;
        boolean zA = false;
        if (o21Var == null) {
            n48.w(this.a, "switchBleCharacteristic", "Invalid parameter.");
            return false;
        }
        if (bluetoothGatt == null) {
            n48.w(this.a, "switchBleCharacteristic", "BluetoothGatt is null.");
            return false;
        }
        if (f("switchBleCharacteristic", bluetoothGatt.getDevice())) {
            return false;
        }
        n48.d(this.a, "switchBleCharacteristic", "" + o21Var);
        BluetoothGattService service = bluetoothGatt.getService(o21Var.getServiceUUID());
        if (service == null) {
            n48.w(this.a, "switchBleCharacteristic", "GattService is null.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(o21Var.getCharacteristicUUID());
        if (characteristic == null) {
            n48.w(this.a, "switchBleCharacteristic", "GattCharacteristic is null.");
            return false;
        }
        BluetoothGattDescriptor bluetoothGattDescriptorA = a(characteristic, o21Var.getRequiredProperty());
        if (bluetoothGattDescriptorA == null) {
            n48.w(this.a, "switchBleCharacteristic", "GattDescriptor is null.");
            return false;
        }
        try {
            zA = bluetoothGatt.setCharacteristicNotification(characteristic, o21Var.isEnable());
        } catch (RuntimeException e) {
            n48.w(this.a, "switchBleCharacteristic", "Exception : " + e.getMessage());
        }
        if (zA) {
            if (o21Var.isEnable()) {
                bArr = o21Var.getRequiredProperty() == 32 ? BluetoothGattDescriptor.ENABLE_INDICATION_VALUE : BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
            } else {
                bArr = BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
            }
            zA = a(bluetoothGatt, bluetoothGattDescriptorA, bArr, 0, o21Var.getRetryLimit(), false);
        } else {
            n48.d(this.a, "switchBleCharacteristic", "BluetoothGatt#setCharacteristicNotification is failed.");
        }
        n48.d(this.a, "switchBleCharacteristic", "result : " + zA);
        return zA;
    }

    public void switchConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (c81.deviceEquals(usingBleDevice, bluetoothDevice) || bluetoothDevice == null) {
            return;
        }
        b31 b31VarE = e(usingBleDevice);
        if (b31VarE != null) {
            b31VarE.setUsing(false);
        }
        b31 b31VarE2 = e(bluetoothDevice);
        if (b31VarE2 != null) {
            b31VarE2.setUsing(true);
            this.A.onSwitchBleDevice(bluetoothDevice);
        }
    }

    @nrf({"MissingPermission", "WrongConstant"})
    public synchronized boolean writeBleData(q31 q31Var) {
        boolean zWriteCharacteristic = false;
        if (q31Var == null) {
            n48.w(this.a, "writeBleData", "BleSendParam is null.");
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(q31Var.getDevice());
        if (deviceGatt == null) {
            n48.w(this.a, "writeBleData", "Bluetooth gatt is close.");
            return false;
        }
        BluetoothGattService service = deviceGatt.getService(q31Var.getServiceUUID());
        if (service == null) {
            n48.w(this.a, "writeBleData", "Unable to find service");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(q31Var.getCharacteristicUUID());
        if (characteristic == null) {
            n48.w(this.a, "writeBleData", "Characteristic value not found.");
            return false;
        }
        if ((characteristic.getProperties() & 76) == 0) {
            n48.w(this.a, "writeBleData", "No available feature values.");
            return false;
        }
        byte[] data = q31Var.getData();
        if (data.length == 0) {
            n48.w(this.a, "writeBleData", "Data is null.");
            return false;
        }
        try {
            characteristic.setValue(data);
            int writeType = q31Var.getWriteType();
            if (writeType != 0 && writeType != characteristic.getWriteType()) {
                characteristic.setWriteType(writeType);
            }
            zWriteCharacteristic = deviceGatt.writeCharacteristic(characteristic);
        } catch (Exception e) {
            n48.w(this.a, "writeBleData", "IO Exception : " + e);
        }
        n48.d(this.a, "writeBleData", "Send data : " + zWriteCharacteristic);
        return zWriteCharacteristic;
    }

    private b31 e(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.z.get(bluetoothDevice.getAddress());
    }

    private void f() {
        if (this.D == null) {
            ofe ofeVar = new ofe(new a(), new uu2() { // from class: e71
                @Override // defpackage.uu2
                public final void accept(Object obj) {
                    this.a.a((k9g) obj);
                }
            });
            this.D = ofeVar;
            ofeVar.start();
        }
    }

    private b31 a(BluetoothDevice bluetoothDevice, s21 s21Var) {
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE != null) {
            return b31VarE;
        }
        b31 b31Var = new b31(bluetoothDevice, s21Var);
        this.z.put(bluetoothDevice.getAddress(), b31Var);
        return b31Var;
    }

    @Override // defpackage.b71
    public void g(boolean z) {
        super.g(z);
        if (z) {
            return;
        }
        n48.i(this.a, "ACTION_STATE_CHANGED", "Bluetooth is off.");
        d();
    }

    private void a(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || !oc2.checkHasConnectPermission(this.b)) {
            return;
        }
        c81.refreshBleDeviceCache(this.b, bluetoothGatt);
        bluetoothGatt.close();
    }

    private void g() {
        ofe ofeVar = this.D;
        if (ofeVar != null) {
            ofeVar.stopThread();
        }
    }

    @Override // defpackage.j71, defpackage.b71
    public boolean d(@kya Message message) {
        BluetoothDevice bluetoothDevice;
        b31 b31VarE;
        BluetoothGatt bluetoothGatt;
        BluetoothDevice bluetoothDevice2;
        BluetoothGatt deviceGatt;
        BluetoothDevice bluetoothDevice3;
        b31 b31VarE2;
        switch (message.what) {
            case H /* 12289 */:
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj;
                n48.d(this.a, "MSG_CONNECT_BLE_TIMEOUT", "device : " + j(bluetoothDevice4));
                i(bluetoothDevice4);
                break;
                break;
            case 12290:
                Object obj2 = message.obj;
                if (!(obj2 instanceof BluetoothDevice) || (b31VarE = e((bluetoothDevice = (BluetoothDevice) obj2))) == null || (bluetoothGatt = b31VarE.getBluetoothGatt()) == null) {
                    return false;
                }
                n48.d(this.a, "MSG_DISCOVERY_SERVICE_TIMEOUT", "device : " + j(bluetoothDevice));
                List<BluetoothGattService> services = bluetoothGatt.getServices();
                if (services != null && !services.isEmpty()) {
                    a(bluetoothGatt, 0);
                } else if (b31VarE.isOverRetryLimit()) {
                    i(bluetoothDevice);
                } else {
                    g(bluetoothDevice);
                }
                break;
            case 12291:
                Object obj3 = message.obj;
                if (!(obj3 instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice5 = (BluetoothDevice) obj3;
                n48.d(this.a, "MSG_ADJUST_BLE_MTU_TIMEOUT", "device: " + j(bluetoothDevice5));
                b(bluetoothDevice5);
                break;
                break;
            case 12292:
                Object obj4 = message.obj;
                if (!(obj4 instanceof BluetoothDevice) || (deviceGatt = getDeviceGatt((bluetoothDevice2 = (BluetoothDevice) obj4))) == null) {
                    return false;
                }
                n48.d(this.a, "MSG_DISCONNECT_BLE_TIMEOUT", "device: " + j(bluetoothDevice2));
                a(deviceGatt);
                a(bluetoothDevice2, 0);
                break;
                break;
            case 12293:
                Object obj5 = message.obj;
                if (!(obj5 instanceof BluetoothDevice) || (b31VarE2 = e((bluetoothDevice3 = (BluetoothDevice) obj5))) == null) {
                    return false;
                }
                s21 connectParam = b31VarE2.getConnectParam();
                n48.d(this.a, "MSG_RECONNECT_BLE", "device: " + j(bluetoothDevice3));
                if (!connectBLEDevice(bluetoothDevice3, connectParam)) {
                    a(bluetoothDevice3, 0);
                }
                break;
                break;
        }
        return super.d(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, int i, int i2, boolean z) {
        l(12291);
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE != null && i2 == 0) {
            b31VarE.setBleMtu(i);
        }
        this.A.onMtuChanged(getDeviceGatt(bluetoothDevice), i, i2);
        if (b31VarE != null && b31VarE.getConnection() == 1 && z) {
            a(bluetoothDevice, false);
        }
    }

    private void b(BluetoothDevice bluetoothDevice) {
        a(bluetoothDevice, 20, 0, true);
    }

    private void b() {
        Context context;
        c cVar = this.C;
        if (cVar == null || (context = this.b) == null) {
            return;
        }
        context.unregisterReceiver(cVar);
        this.C = null;
    }

    private void a(BluetoothDevice bluetoothDevice, boolean z) {
        n48.d(this.a, "dealWithBleConnected", "device : " + bluetoothDevice + ", isNeedChangeMtu = " + z);
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE == null) {
            return;
        }
        if (z) {
            int requestMtu = b31VarE.getConnectParam().getRequestMtu();
            if (b31VarE.isConnectATT()) {
                b31VarE.setBleMtu(requestMtu);
                this.A.onMtuChanged(b31VarE.getBluetoothGatt(), requestMtu, 0);
                a(bluetoothDevice, false);
                return;
            } else if (requestBleMtu(bluetoothDevice, requestMtu)) {
                return;
            }
        }
        a(bluetoothDevice, 2);
    }

    private BluetoothGattDescriptor a(@l1b BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (bluetoothGattCharacteristic == null || (i & bluetoothGattCharacteristic.getProperties()) == 0) {
            return null;
        }
        return bluetoothGattCharacteristic.getDescriptor(h71.C);
    }

    @nrf({"MissingPermission"})
    private boolean a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (bluetoothGatt == null || bluetoothGattDescriptor == null) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(2);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @nrf({"MissingPermission"})
    private boolean a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr, int i, int i2, boolean z) {
        boolean value = !z ? bluetoothGattDescriptor.setValue(bArr) : z;
        if (!value) {
            return value;
        }
        boolean zA = a(bluetoothGatt, bluetoothGattDescriptor);
        n48.d(this.a, "tryToWriteDescriptor", "writeDescriptorWorkaround : " + zA);
        if (!zA) {
            int i3 = i + 1;
            if (i3 > i2) {
                n48.d(this.a, "tryToWriteDescriptor", oc2.formatString("The number of failures exceeded the limit(%d).", Integer.valueOf(i2)));
                return false;
            }
            n48.d(this.a, "tryToWriteDescriptor", "retryCount : " + i3);
            SystemClock.sleep(100L);
            a(bluetoothGatt, bluetoothGattDescriptor, bArr, i3, i2, true);
        }
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(k9g k9gVar) {
        ofe ofeVar;
        if (k9gVar.getState() == 0 && (ofeVar = this.D) != null && ofeVar.getId() == k9gVar.getId()) {
            this.D = null;
        }
    }

    private void a(@kya r31 r31Var) {
        wkb callback;
        if (((this.D == null || !f(r31Var.getDevice())) ? false : this.D.addSendTask(r31Var)) || (callback = r31Var.getCallback()) == null) {
            return;
        }
        callback.onResult(r31Var.getDevice(), r31Var.getServiceUUID(), r31Var.getCharacteristicUUID(), false, r31Var.getData());
    }

    private void d(final BluetoothDevice bluetoothDevice) {
        if (this.B.isEmpty()) {
            n48.d(this.a, "enableBleCharacteristic", "characteristicsTaskQueue is empty.");
            c(bluetoothDevice);
            return;
        }
        final o21 o21VarPeek = this.B.peek();
        n48.d(this.a, "enableBleCharacteristic", "next task. " + o21VarPeek);
        m(new Runnable() { // from class: d71
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(bluetoothDevice, o21VarPeek);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i, byte[] bArr) {
        ofe ofeVar = this.D;
        if (ofeVar == null || !ofeVar.isRunning()) {
            return;
        }
        this.D.wakeupSendThread(new r31(bluetoothDevice, uuid, uuid2, bArr).setStatus(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, o21 o21Var) {
        if (switchBleCharacteristic(getDeviceGatt(bluetoothDevice), o21Var)) {
            return;
        }
        n48.d(this.a, "enableBleCharacteristic", "Failed to enable characteristic.");
        i(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothGatt bluetoothGatt, int i) {
        BluetoothDevice device;
        b31 b31VarE;
        BluetoothGattCharacteristic characteristic;
        this.A.onServicesDiscovered(bluetoothGatt, i);
        if (bluetoothGatt == null || bluetoothGatt.getServices() == null || bluetoothGatt.getDevice() == null || (b31VarE = e((device = bluetoothGatt.getDevice()))) == null) {
            return;
        }
        this.B.clear();
        List<o21> bleCharacteristicList = b31VarE.getConnectParam().getBleCharacteristicList();
        if (bleCharacteristicList.isEmpty()) {
            n48.d(this.a, "onBleServiceDiscovery", "none character list. Callback connection successful.");
            c(device);
            return;
        }
        boolean z = false;
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            for (o21 o21Var : bleCharacteristicList) {
                if (x9h.equalUUID(bluetoothGattService.getUuid(), o21Var.getServiceUUID()) && (characteristic = bluetoothGattService.getCharacteristic(o21Var.getCharacteristicUUID())) != null && (characteristic.getProperties() & o21Var.getRequiredProperty()) != 0) {
                    boolean zHasProperty = o21Var.hasProperty(16);
                    boolean zHasProperty2 = o21Var.hasProperty(32);
                    if (zHasProperty || zHasProperty2) {
                        this.B.add(o21Var);
                    }
                    z = true;
                }
            }
        }
        n48.d(this.a, "onBleServiceDiscovery", "isServiceFound : " + z);
        if (!z) {
            i(device);
        } else {
            d(device);
        }
    }

    private void a(BluetoothDevice bluetoothDevice, int i) {
        b31 b31VarE = e(bluetoothDevice);
        if (b31VarE == null) {
            return;
        }
        int connection = b31VarE.getConnection();
        n48.d(this.a, "notifyBleConnectStatus", "previousState = " + c81.printBtConnectionState(connection) + ", state = " + c81.printBtConnectionState(i) + ",\n " + b31VarE);
        if (connection == i) {
            return;
        }
        if (i != 1) {
            if (c81.deviceEquals(bluetoothDevice, getConnectingBleDevice())) {
                l(H);
            }
            if (c81.deviceEquals(bluetoothDevice, this.F)) {
                l(12293);
                this.F = null;
            }
            this.E = 0L;
            this.B.clear();
        }
        b31VarE.setConnection(i);
        BluetoothDevice usingBleDevice = getUsingBleDevice();
        if (i == 0) {
            h(bluetoothDevice);
            List<BluetoothDevice> connectedBleDevices = getConnectedBleDevices();
            if (connectedBleDevices.isEmpty()) {
                g();
            } else if (c81.deviceEquals(usingBleDevice, bluetoothDevice)) {
                switchConnectedBleDevice(connectedBleDevices.get(connectedBleDevices.size() - 1));
            }
        } else if (i == 2) {
            if (usingBleDevice == null) {
                switchConnectedBleDevice(bluetoothDevice);
            }
            f();
        }
        this.A.onBleConnection(bluetoothDevice, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @nrf({"MissingPermission"})
    public void a(@kya BluetoothGatt bluetoothGatt, int i, int i2) {
        b31 b31VarE;
        this.A.onConnectionStateChange(bluetoothGatt, i, i2);
        BluetoothDevice device = bluetoothGatt.getDevice();
        if (f("handleBleConnection", device) || (b31VarE = e(device)) == null) {
            return;
        }
        if (i == 0 && i2 == 2) {
            b31VarE.setBluetoothGatt(bluetoothGatt);
            c(12290, device, a81.z);
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            n48.d(this.a, "handleBleConnection", "discoverServices : " + zDiscoverServices);
            if (zDiscoverServices) {
                return;
            }
            l(12290);
            i(device);
            return;
        }
        boolean z = true;
        if (i2 == 1) {
            a(device, 1);
            return;
        }
        if (i2 == 0) {
            l(12292);
            boolean zE = e(12293);
            if (zE) {
                l(12293);
            }
            a(bluetoothGatt);
            b31VarE.setBluetoothGatt(null).setBleMtu(20);
            long jE = e();
            long j = this.E;
            boolean z2 = j > 0;
            boolean z3 = z2 && jE > j + N;
            if (i != 0) {
                n48.i(this.a, "handleBleConnection", "Error :(0x" + Integer.toHexString(i) + "): " + fq6.parseConnectionError(i));
            }
            if (!b31VarE.isConnected()) {
                if (!zE && (i != 133 || !b31VarE.getConnectParam().isReconnect() || !b31VarE.getConnectParam().canRetry() || !z2 || z3)) {
                    z = false;
                }
                n48.d(this.a, "handleBleConnection", "mac : " + device + ", needReconnect : " + zE + ", canTimeout : " + z2 + ", timeout : " + z3 + ", isAllowReconnect = " + z);
                if (z) {
                    n48.d(this.a, "handleBleConnection", "retry connect ble.");
                    this.B.clear();
                    if (this.F != null && !c81.deviceEquals(this.F, device)) {
                        n48.d(this.a, "handleBleConnection", "Successfully disconnected the previous device.");
                        a(device, 0);
                    } else {
                        b31VarE.setConnection(0);
                    }
                    BluetoothDevice bluetoothDevice = this.F;
                    if (bluetoothDevice != null) {
                        device = bluetoothDevice;
                    }
                    c(12293, device, 2000L);
                    return;
                }
            }
            n48.d(this.a, "handleBleConnection", "callback device is disconnected.");
            a(device, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z) {
        o21 o21VarPeek;
        if (!this.B.isEmpty() && (o21VarPeek = this.B.peek()) != null && o21VarPeek.getServiceUUID().equals(uuid) && o21VarPeek.getCharacteristicUUID().equals(uuid2)) {
            if (!z) {
                if (o21VarPeek.isOverLimit()) {
                    n48.i(this.a, "onBleNotificationStatus", "Failed to enable characteristic.");
                    i(bluetoothDevice);
                    return;
                }
            } else {
                this.B.poll();
            }
            d(bluetoothDevice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        n48.i(this.a, "onCharacteristicChanged", oc2.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", k(bluetoothGatt.getDevice(), false), x9h.read16BitUUID(bluetoothGattCharacteristic.getService().getUuid()), x9h.read16BitUUID(bluetoothGattCharacteristic.getUuid()), mj1.byte2HexStr(bArr)));
        this.A.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        n48.i(this.a, "onCharacteristicRead", oc2.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", k(bluetoothGatt.getDevice(), false), x9h.read16BitUUID(bluetoothGattCharacteristic.getService().getUuid()), x9h.read16BitUUID(bluetoothGattCharacteristic.getUuid()), mj1.byte2HexStr(bArr)));
        this.A.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i);
    }

    private void a() {
        if (this.C != null || this.b == null) {
            return;
        }
        this.C = new c(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        this.b.registerReceiver(this.C, intentFilter);
    }
}
