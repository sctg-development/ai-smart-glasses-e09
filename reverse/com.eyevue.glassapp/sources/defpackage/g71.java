package defpackage;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class g71 extends j71 {
    public BluetoothHeadset v;
    public BluetoothA2dp w;
    public b x;
    public final BluetoothProfile.ServiceListener y;

    public class a implements BluetoothProfile.ServiceListener {
        public a() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            n48.i(g71.this.a, "onServiceConnected", "profile : " + i);
            if (2 == i) {
                g71.this.w = (BluetoothA2dp) bluetoothProfile;
            } else if (1 == i) {
                g71.this.v = (BluetoothHeadset) bluetoothProfile;
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i) {
            n48.i(g71.this.a, "onServiceDisconnected", "profile : " + i);
            if (2 == i) {
                g71.this.w = null;
            } else if (1 == i) {
                g71.this.v = null;
            }
        }
    }

    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action;
            BluetoothDevice bluetoothDevice;
            if (intent == null || (action = intent.getAction()) == null || action.isEmpty() || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.device.action.UUID":
                    Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.bluetooth.device.extra.UUID");
                    if (parcelableArrayExtra == null) {
                        n48.i(g71.this.a, "ACTION_UUID", "No uuids.");
                        break;
                    } else {
                        ParcelUuid[] parcelUuidArr = new ParcelUuid[parcelableArrayExtra.length];
                        for (int i = 0; i < parcelableArrayExtra.length; i++) {
                            parcelUuidArr[i] = ParcelUuid.fromString(parcelableArrayExtra[i].toString());
                            n48.d(g71.this.a, "ACTION_UUID", "uuid : " + parcelUuidArr[i].toString());
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    if (-1 != intExtra) {
                        n48.i(g71.this.a, "HFP#ACTION_CONNECTION_STATE_CHANGED", "device : " + g71.this.j(bluetoothDevice) + ", state : " + c81.printBtConnectionState(intExtra));
                        g71.this.a(bluetoothDevice, 1, intExtra);
                        break;
                    }
                    break;
                case "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED":
                    int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    if (-1 != intExtra2) {
                        n48.i(g71.this.a, "A2DP#ACTION_CONNECTION_STATE_CHANGED", "device : " + g71.this.j(bluetoothDevice) + ", state : " + c81.printBtConnectionState(intExtra2));
                        g71.this.a(bluetoothDevice, 2, intExtra2);
                        break;
                    }
                    break;
            }
        }

        public /* synthetic */ b(g71 g71Var, a aVar) {
            this();
        }
    }

    public g71(Context context) {
        super(context);
        this.y = new a();
        init(context);
        a();
    }

    private boolean a(String str, BluetoothDevice bluetoothDevice) {
        if (f(str, bluetoothDevice)) {
            return true;
        }
        if (this.w != null) {
            return false;
        }
        n48.w(this.a, str, "No a2dp manager.");
        return true;
    }

    private boolean b(String str, BluetoothDevice bluetoothDevice) {
        if (f(str, bluetoothDevice)) {
            return true;
        }
        if (this.v != null) {
            return false;
        }
        n48.w(this.a, str, "No hfp manager.");
        return true;
    }

    private void init(Context context) {
        BluetoothAdapter bluetoothAdapter;
        if (context == null || (bluetoothAdapter = this.c) == null) {
            return;
        }
        boolean profileProxy = false;
        if (this.w == null) {
            try {
                profileProxy = bluetoothAdapter.getProfileProxy(context, this.y, 2);
            } catch (Exception e) {
                n48.w(this.a, "init", "init a2dp manager error. " + e);
            }
            if (!profileProxy) {
                n48.e(this.a, "init", "Failed to obtain a2dp manager.");
            }
        }
        if (this.v == null) {
            try {
                profileProxy = this.c.getProfileProxy(context, this.y, 1);
            } catch (Exception e2) {
                n48.w(this.a, "init", "init hfp manager error. " + e2);
            }
            if (profileProxy) {
                return;
            }
            n48.e(this.a, "init", "Failed to obtain hfp manager.");
        }
    }

    public boolean deviceHasA2dp(BluetoothDevice bluetoothDevice) {
        return c81.deviceHasProfile(this.b, bluetoothDevice, h71.E);
    }

    public boolean deviceHasHfp(BluetoothDevice bluetoothDevice) {
        return c81.deviceHasProfile(this.b, bluetoothDevice, h71.D);
    }

    @nrf({"MissingPermission"})
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        boolean zDisconnectFromHfp;
        if (f("disconnectByProfiles", bluetoothDevice)) {
            return false;
        }
        n48.d(this.a, "disconnectByProfiles", "device : " + j(bluetoothDevice));
        if (bluetoothDevice.getType() == 2) {
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        if (iIsConnectedByA2dp == 2) {
            zDisconnectFromHfp = disconnectFromA2dp(bluetoothDevice);
            n48.i(this.a, "disconnectByProfiles", "disconnectFromA2dp : " + zDisconnectFromHfp);
        } else {
            zDisconnectFromHfp = false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        if (iIsConnectedByHfp == 2) {
            zDisconnectFromHfp = disconnectFromHfp(bluetoothDevice);
            n48.i(this.a, "disconnectByProfiles", "disconnectFromHfp : " + zDisconnectFromHfp);
        }
        if (iIsConnectedByA2dp != 0 || iIsConnectedByHfp != 0) {
            return zDisconnectFromHfp;
        }
        n48.d(this.a, "disconnectByProfiles", "Classic Bluetooth is disconnected.");
        this.d.onA2dpStatus(bluetoothDevice, 0);
        this.d.onHfpStatus(bluetoothDevice, 0);
        this.d.onBtDeviceConnection(bluetoothDevice, 0);
        return true;
    }

    public boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        if (a("disconnectFromA2dp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        n48.d(this.a, "disconnectFromA2dp", "deviceA2dpStatus : " + c81.printBtConnectionState(iIsConnectedByA2dp));
        if (iIsConnectedByA2dp == 0) {
            n48.d(this.a, "disconnectFromA2dp", "A2dp is disconnected.");
            return true;
        }
        boolean zDisconnectDeviceA2dp = iIsConnectedByA2dp == 2 ? c81.disconnectDeviceA2dp(this.b, this.w, bluetoothDevice) : false;
        n48.d(this.a, "disconnectFromA2dp", " -------------> " + zDisconnectDeviceA2dp);
        return zDisconnectDeviceA2dp;
    }

    public boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        if (b("disconnectFromHfp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        n48.d(this.a, "disconnectFromHfp", "deviceHfpStatus : " + c81.printBtConnectionState(iIsConnectedByHfp));
        if (iIsConnectedByHfp == 0) {
            n48.i(this.a, "disconnectFromHfp", "Hfp is disconnected");
            return true;
        }
        boolean zDisconnectDeviceHfp = iIsConnectedByHfp == 2 ? c81.disconnectDeviceHfp(this.b, this.v, bluetoothDevice) : false;
        n48.i(this.a, "disconnectFromHfp", " ----> " + zDisconnectDeviceHfp);
        return zDisconnectDeviceHfp;
    }

    public BluetoothHeadset getBluetoothHfp() {
        return this.v;
    }

    public List<BluetoothDevice> getDevicesConnectedByProfile() {
        if (!oc2.checkHasConnectPermission(this.b)) {
            return null;
        }
        BluetoothHeadset bluetoothHeadset = this.v;
        List<BluetoothDevice> connectedDevices = bluetoothHeadset != null ? bluetoothHeadset.getConnectedDevices() : null;
        ArrayList arrayList = connectedDevices != null ? new ArrayList(connectedDevices) : null;
        BluetoothA2dp bluetoothA2dp = this.w;
        if (bluetoothA2dp != null) {
            connectedDevices = bluetoothA2dp.getConnectedDevices();
        }
        if (connectedDevices != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.addAll(connectedDevices);
        }
        return arrayList;
    }

    public BluetoothA2dp getmBluetoothA2dp() {
        return this.w;
    }

    @nrf({"MissingPermission"})
    public int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        if (a("isConnectedByA2dp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.w.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    n48.d(this.a, "isConnectedByA2dp", " ----> Connected");
                    return 2;
                }
            }
        }
        int connectionState = this.w.getConnectionState(bluetoothDevice);
        n48.d(this.a, "isConnectedByA2dp", "state : " + c81.printBtConnectionState(connectionState));
        return connectionState;
    }

    @nrf({"MissingPermission"})
    public int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        if (b("isConnectedByHfp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.v.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    n48.d(this.a, "isConnectedByHfp", "Hfp service is connected.");
                    return 2;
                }
            }
        }
        int connectionState = this.v.getConnectionState(bluetoothDevice);
        n48.d(this.a, "isConnectedByHfp", "state : " + c81.printBtConnectionState(connectionState));
        return connectionState;
    }

    @nrf({"MissingPermission"})
    public int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        if (f("isConnectedByProfile", bluetoothDevice)) {
            return 0;
        }
        BluetoothHeadset bluetoothHeadset = this.v;
        if (bluetoothHeadset == null || this.w == null) {
            n48.w(this.a, "isConnectedByProfile", "No hfp manager or a2dp manager.");
            return 0;
        }
        List<BluetoothDevice> connectedDevices = bluetoothHeadset.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    n48.d(this.a, "isConnectedByProfile", "Hfp service is connected.");
                    return 2;
                }
            }
        }
        List<BluetoothDevice> connectedDevices2 = this.w.getConnectedDevices();
        if (connectedDevices2 != null) {
            Iterator<BluetoothDevice> it2 = connectedDevices2.iterator();
            while (it2.hasNext()) {
                if (it2.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    n48.d(this.a, "isConnectedByProfile", "A2dp service is connected.");
                    return 2;
                }
            }
        }
        return 0;
    }

    @Override // defpackage.j71, defpackage.b71
    public void release() {
        BluetoothAdapter bluetoothAdapter;
        BluetoothAdapter bluetoothAdapter2;
        b();
        BluetoothA2dp bluetoothA2dp = this.w;
        if (bluetoothA2dp != null && (bluetoothAdapter2 = this.c) != null) {
            bluetoothAdapter2.closeProfileProxy(2, bluetoothA2dp);
            this.w = null;
        }
        BluetoothHeadset bluetoothHeadset = this.v;
        if (bluetoothHeadset != null && (bluetoothAdapter = this.c) != null) {
            bluetoothAdapter.closeProfileProxy(1, bluetoothHeadset);
            this.v = null;
        }
        super.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    public void a(BluetoothDevice bluetoothDevice, int i, int i2) {
        boolean z = false;
        if (i == 1) {
            this.d.onHfpStatus(bluetoothDevice, i2);
            if (i2 != 0) {
                if (i2 == 2) {
                    int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
                    if (!deviceHasA2dp(bluetoothDevice) || iIsConnectedByA2dp == 2) {
                        z = true;
                    }
                }
            } else if (isConnectedByA2dp(bluetoothDevice) == 0) {
                z = true;
            }
        } else if (i == 2) {
            this.d.onA2dpStatus(bluetoothDevice, i2);
            if (i2 != 0) {
                if (i2 == 2) {
                    int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
                    if (!deviceHasHfp(bluetoothDevice) || iIsConnectedByHfp == 2) {
                        z = true;
                    }
                }
            } else if (isConnectedByHfp(bluetoothDevice) == 0) {
                z = true;
            }
        }
        n48.d(this.a, "handleProfileStatus", "isCallBtStatus : " + z);
        if (z) {
            this.d.onBtDeviceConnection(bluetoothDevice, i2);
        }
    }

    private void b() {
        Context context;
        b bVar = this.x;
        if (bVar == null || (context = this.b) == null) {
            return;
        }
        context.unregisterReceiver(bVar);
        this.x = null;
    }

    public boolean disconnectFromA2dp(String str) {
        return disconnectFromA2dp(c81.getRemoteDevice(str));
    }

    public boolean disconnectFromHfp(String str) {
        return disconnectFromHfp(c81.getRemoteDevice(str));
    }

    private void a() {
        if (this.x != null || this.b == null) {
            return;
        }
        this.x = new b(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.UUID");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        this.b.registerReceiver(this.x, intentFilter);
    }
}
