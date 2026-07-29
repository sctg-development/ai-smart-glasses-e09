package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a81 implements tc7, ud7 {
    public static final long A = 1000;
    public static final long B = 5000;
    public static final int C = 4660;
    public static final int D = 4661;
    public static final int E = 4662;
    public static final int F = 4663;
    public static final int G = 4664;
    public static final int H = 4665;
    public static final int I = 4672;
    public static final int J = 4673;
    public static final int K = 4674;
    public static final int L = 1;
    public static final int M = 2;
    public static boolean x = true;
    public static long y = 2097152;
    public static final long z = 6000;
    public final String a;
    public final Context b;
    public final com.jieli.jl_bt_ota.impl.a c;
    public final x7d d;
    public final z61 e;
    public final i24 f;
    public final ke1 g;
    public final Map<String, Integer> h;
    public final erb i;
    public zkb j;
    public td7 k;
    public volatile boolean l;
    public long m;
    public long n;
    public long o;
    public int p;
    public int q;
    public final brb r;
    public vad s;
    public final Handler t;
    public final ykb u;
    public final xkb v;
    public final jnb w;

    public class a implements qc7<Boolean> {
        public final /* synthetic */ BluetoothDevice a;

        public a(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("readyToReconnectDevice", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Boolean bool) {
            a81.this.t.removeMessages(a81.H);
            a81 a81Var = a81.this;
            a81Var.a(this.a, a81Var.s);
        }
    }

    public class b implements qc7<Integer> {
        public b() {
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradeStep03", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Integer num) {
            n48.i(a81.this.a, "upgradeStep03", "Step3. Request to enter upgrade mode. Result : " + num);
            if (num.intValue() == 0) {
                a81.this.j();
                return;
            }
            onError(q2b.buildError(pw4.s, "Device is not allowed to enter the upgrade mode : " + num));
        }
    }

    public class c implements qc7<byte[]> {
        public final /* synthetic */ int a;
        public final /* synthetic */ dq5 b;

        public c(int i, dq5 dq5Var) {
            this.a = i;
            this.b = dq5Var;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            ep0Var.setCmdSn(this.b.getId()).setCmdSn(this.b.getOpCodeSn());
            a81.this.a("upgradeStep04", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(byte[] bArr) {
            int length = bArr != null ? bArr.length : 0;
            String string = oc2.formatString("read data, offset : %s, data len : %s.", oc2.formatInt(this.a), oc2.formatInt(length));
            n48.i(a81.this.a, "upgradeStep04", string);
            if (length <= 0) {
                onError(q2b.buildError(pw4.v, string));
                return;
            }
            this.b.setParam(new gq5(bArr));
            this.b.setStatus(0);
            a81.this.d.sendCommandResponse(this.b);
            a81.this.j();
        }
    }

    public class d implements qc7<Integer> {

        public class a implements qc7<Boolean> {
            public a() {
            }

            @Override // defpackage.qc7
            public void onError(ep0 ep0Var) {
            }

            @Override // defpackage.qc7
            public void onSuccess(Boolean bool) {
                a81.this.g();
            }
        }

        public class b implements qc7<Boolean> {
            public final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            @Override // defpackage.qc7
            public void onError(ep0 ep0Var) {
                a81.this.a("upgradeStep05", new ep0(pw4.M, this.a), true);
            }

            @Override // defpackage.qc7
            public void onSuccess(Boolean bool) {
                onError(q2b.buildError(0));
            }
        }

        public d() {
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradeStep05", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Integer num) {
            n48.i(a81.this.a, "upgradeStep05", "Step05. Check upgrade status. Result : " + oc2.formatInt(num.intValue()));
            BluetoothDevice targetDevice = a81.this.getTargetDevice();
            dyf deviceInfo = a81.this.getDeviceInfo();
            boolean z = false;
            if (num.intValue() == 0) {
                a81.this.b(false);
                if (deviceInfo != null) {
                    a81.this.r.removeAddress(deviceInfo.getUid(), deviceInfo.getPid());
                }
                if (a81.this.getBluetoothOption().isPriorityCallbackOtaFinish()) {
                    a81.this.c();
                } else {
                    a81.this.t.removeMessages(a81.I);
                    a81.this.t.sendEmptyMessageDelayed(a81.I, 500L);
                }
                a81.this.d.rebootDevice(new a());
                return;
            }
            if (num.intValue() != 128) {
                if (num.intValue() != 254) {
                    onError(x7d.convertCmdE6Error(num.intValue()));
                    return;
                }
                a81.this.i();
                if (deviceInfo == null || !deviceInfo.isSupportReuseSpaceOTA() || deviceInfo.getExpandMode() != 2) {
                    a81.this.c(targetDevice, 2);
                    return;
                } else {
                    a81.this.d.rebootDevice(new b(a81.this.a(targetDevice, deviceInfo.isMandatoryUpgrade())));
                    return;
                }
            }
            a81.this.i();
            if (deviceInfo != null && deviceInfo.isSupportDoubleBackup()) {
                z = true;
            }
            n48.i(a81.this.a, "upgradeStep05", "download resource finish. isSupportDoubleBackup : " + z);
            if (z) {
                a81.this.m();
            } else {
                a81.this.c(targetDevice, 1);
            }
        }
    }

    public class e implements qc7<Integer> {
        public e() {
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("exitUpdateMode", ep0Var, true);
        }

        @Override // defpackage.qc7
        public void onSuccess(Integer num) {
            n48.d(a81.this.a, "exitUpdateMode", "onSuccess >>> " + num);
            if (num.intValue() == 0) {
                a81.this.a();
                return;
            }
            onError(q2b.buildError(pw4.s, num.intValue(), "Device return a bad code : " + num));
        }
    }

    public class f extends ykb {
        public f() {
        }

        @Override // defpackage.ykb
        public void onBleConnection(BluetoothDevice bluetoothDevice, int i) {
            if (a81.this.getBluetoothOption().isAutoConnectBle()) {
                a81 a81Var = a81.this;
                a81Var.onBtDeviceConnection(bluetoothDevice, a81Var.a(i));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            byte[] value;
            if (!a81.this.getBluetoothOption().isAutoConnectBle() || bluetoothGatt == null) {
                return;
            }
            BluetoothDevice device = bluetoothGatt.getDevice();
            if (!c81.deviceEquals(device, a81.this.getTargetDevice()) || (value = bluetoothGattCharacteristic.getValue()) == null || value.length == 0) {
                return;
            }
            a81.this.onReceiveDeviceData(device, value);
        }
    }

    public class g extends xkb {
        public g() {
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i) {
            a81.this.g.onA2dpStatus(bluetoothDevice, i);
            a81.this.a(bluetoothDevice, 2, i);
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onAdapterStatus(boolean z, boolean z2) {
            a81.this.g.onAdapterStatus(z, z2);
            if (z) {
                return;
            }
            a81.this.a("onAdapterStatus", q2b.buildError(4099));
            BluetoothDevice targetDevice = a81.this.getTargetDevice();
            if (targetDevice != null) {
                a81.this.b(targetDevice, 0);
            }
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onDiscovery(BluetoothDevice bluetoothDevice, p31 p31Var) {
            a81.this.g.onDiscovery(bluetoothDevice, p31Var);
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onDiscoveryStatus(boolean z, boolean z2) {
            a81.this.g.onDiscoveryStatus(z, z2);
        }

        @Override // defpackage.xkb, defpackage.uc7
        public void onHfpStatus(BluetoothDevice bluetoothDevice, int i) {
            a81.this.g.onHfpStatus(bluetoothDevice, i);
            a81.this.a(bluetoothDevice, 1, i);
        }
    }

    public class h extends jnb {
        public h() {
        }

        @Override // defpackage.jnb
        public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i) {
            if (i != 1) {
                a81.this.b(bluetoothDevice, i);
            }
        }

        @Override // defpackage.jnb
        public void onMandatoryUpgrade(BluetoothDevice bluetoothDevice) {
            a81.this.g.onMandatoryUpgrade(bluetoothDevice);
        }

        @Override // defpackage.jnb
        public void onRcspCommand(BluetoothDevice bluetoothDevice, sb2 sb2Var) {
            a81.this.g.onReceiveCommand(bluetoothDevice, sb2Var);
            if (bluetoothDevice == null || sb2Var == null) {
                return;
            }
            if (sb2Var.isResponseCmd()) {
                a81.this.b(bluetoothDevice, sb2Var);
            } else {
                a81.this.a(bluetoothDevice, sb2Var);
            }
        }

        @Override // defpackage.jnb
        public void onRcspError(BluetoothDevice bluetoothDevice, ep0 ep0Var) {
            a81.this.g.onError(ep0Var);
        }

        @Override // defpackage.jnb
        public void onRcspInit(BluetoothDevice bluetoothDevice, boolean z) {
            if (z) {
                a81.this.b(bluetoothDevice, 1);
            } else {
                a81.this.i(bluetoothDevice);
            }
        }
    }

    public class i implements Handler.Callback {
        public i() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            int i = message.what;
            if (i == 4664) {
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                n48.i(a81.this.a, "WAIT_EDR_DISCONNECT", "sppDevice :" + a81.this.Q(bluetoothDevice));
                a81.this.d(bluetoothDevice);
            } else if (i != 4665) {
                switch (i) {
                    case 4660:
                        a81.this.a("RECEIVE_CMD_TIMEOUT", q2b.buildError(pw4.r));
                        break;
                    case 4661:
                        Object obj2 = message.obj;
                        if (!(obj2 instanceof BluetoothDevice)) {
                            return false;
                        }
                        BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
                        n48.i(a81.this.a, "CHANGE_BLE_MTU_TIMEOUT", "device : " + a81.this.Q(bluetoothDevice2));
                        a81.this.g(bluetoothDevice2);
                        break;
                        break;
                    case a81.E /* 4662 */:
                        boolean zIsOTA = a81.this.isOTA();
                        BluetoothDevice targetDevice = a81.this.getTargetDevice();
                        boolean zF = a81.this.f(targetDevice);
                        boolean zIsWaitingForUpdate = a81.this.f.isWaitingForUpdate();
                        vad vadVar = a81.this.s;
                        a81 a81Var = a81.this;
                        n48.i(a81Var.a, "OTA_RECONNECT_DEVICE", oc2.formatString("device : %s, isOTA = %s, isWaitingForUpdate = %s, isConnectedDevice = %s\n %s", a81Var.Q(targetDevice), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate), Boolean.valueOf(zF), vadVar));
                        if (zIsOTA && zIsWaitingForUpdate) {
                            if (zF || vadVar == null) {
                                n48.w(a81.this.a, "OTA_RECONNECT_DEVICE", "Is the implementation of getConnectedDevice() incorrect?");
                            } else {
                                a81 a81Var2 = a81.this;
                                a81Var2.a(a81Var2.f.getReconnectAddress(), vadVar.getFlag() == 1);
                                if (a81.this.getBluetoothOption().isUseReconnect()) {
                                    a81.this.t.removeMessages(a81.J);
                                    a81.this.t.sendEmptyMessageDelayed(a81.J, i24.n);
                                } else {
                                    a81.this.f.startReconnectTask();
                                }
                                a81.this.a((vad) null);
                            }
                        }
                        break;
                    default:
                        switch (i) {
                            case a81.I /* 4672 */:
                                n48.d(a81.this.a, "CALLBACK_OTA_FINISH", "---->");
                                a81.this.c();
                                break;
                            case a81.J /* 4673 */:
                                a81.this.a("OTA_RECONNECT_DEVICE_TIMEOUT", q2b.buildError(pw4.I));
                                break;
                            case a81.K /* 4674 */:
                                Object obj3 = message.obj;
                                if (!(obj3 instanceof BluetoothDevice)) {
                                    return false;
                                }
                                BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj3;
                                n48.d(a81.this.a, "DISCONNECT_DEVICE_TIMEOUT", "device : " + bluetoothDevice3);
                                a81.this.onBtDeviceConnection(bluetoothDevice3, 0);
                                break;
                                break;
                        }
                        break;
                }
            } else {
                n48.i(a81.this.a, "WAIT_DEVICE_DISCONNECT", "----> " + a81.this.s);
                a81 a81Var3 = a81.this;
                a81Var3.a(a81Var3.getTargetDevice(), a81.this.s);
            }
            return true;
        }
    }

    public class j implements vc7 {
        public j() {
        }

        @Override // defpackage.vc7
        public void setOnBtListener(zkb zkbVar) {
            a81.this.j = zkbVar;
        }

        @Override // defpackage.vc7
        public boolean writeData(BluetoothDevice bluetoothDevice, byte[] bArr) {
            return a81.this.b(bluetoothDevice, bArr);
        }
    }

    public class k implements qc7<dyf> {
        public final /* synthetic */ qc7 a;

        public k(qc7 qc7Var) {
            this.a = qc7Var;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            oc2.callbackError(a81.this.a, "queryMandatoryUpdate", this.a, ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(dyf dyfVar) {
            a81.this.queryMandatoryUpdate(this.a);
        }
    }

    public class l implements qc7<Boolean> {
        public final /* synthetic */ BluetoothDevice a;

        public l(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("startOTA", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Boolean bool) {
            a81.this.j(this.a);
        }
    }

    public class m implements qc7<dyf> {
        public final /* synthetic */ BluetoothDevice a;

        public m(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradePrepare", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(dyf dyfVar) {
            a81.this.k(this.a);
        }
    }

    public class n implements qc7<ci5> {
        public final /* synthetic */ BluetoothDevice a;

        public n(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradeStep01", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(ci5 ci5Var) {
            n48.i(a81.this.a, "upgradeStep01", oc2.formatString("Step01. Query upgrade file information, %s", ci5Var));
            a81.this.a(this.a, 0.0f);
            a81.this.c(this.a, ci5Var.getOffset(), ci5Var.getLen());
        }
    }

    public class o implements qc7<byte[]> {
        public final /* synthetic */ BluetoothDevice a;

        public o(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradeStep02", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(byte[] bArr) {
            a81.this.a(this.a, bArr);
        }
    }

    public class p implements qc7<Integer> {
        public final /* synthetic */ BluetoothDevice a;

        public p(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("upgradeStep02", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Integer num) {
            n48.i(a81.this.a, "inquiryDeviceCanOTA", oc2.formatString("Step2.Check if the device can be upgraded. Result : %d", num));
            if (num.intValue() == 0) {
                a81.this.b(this.a);
            } else {
                onError(x7d.convertCmdE2Error(num.intValue()));
            }
        }
    }

    public class q implements qc7<Integer> {
        public final /* synthetic */ BluetoothDevice a;

        public q(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a81.this.a("readyToReconnectDevice", ep0Var);
        }

        @Override // defpackage.qc7
        public void onSuccess(Integer num) {
            n48.d(a81.this.a, "changeCommunicationWay", "onSuccess : " + num);
            a81.this.t.removeMessages(a81.H);
            if (a81.this.f.isWaitingForUpdate()) {
                a81.this.f.setReconnectUseADV(num.intValue() == 1);
            }
            if (a81.this.s != null) {
                a81.this.s.setFlag(num.intValue());
                a81 a81Var = a81.this;
                a81Var.a(this.a, a81Var.s);
            }
        }
    }

    public a81(Context context) {
        String simpleName = getClass().getSimpleName();
        this.a = simpleName;
        this.h = new HashMap();
        this.l = false;
        this.m = 20000L;
        this.n = 0L;
        this.o = 0L;
        this.p = 0;
        this.q = 0;
        this.t = new Handler(Looper.getMainLooper(), new i());
        f fVar = new f();
        this.u = fVar;
        g gVar = new g();
        this.v = gVar;
        h hVar = new h();
        this.w = hVar;
        this.b = (Context) oc2.checkNotNull(context, "Context can not be null.");
        this.r = new brb(context);
        if (!z61.isInit()) {
            z61.init(context);
        }
        z61 z61Var = z61.getInstance();
        this.e = z61Var;
        com.jieli.jl_bt_ota.impl.a aVar = new com.jieli.jl_bt_ota.impl.a(context, new j());
        this.c = aVar;
        n48.i(simpleName, "init", oc2.formatString("Lib version name = %s(%d)", m48.getLibVersionName(), Integer.valueOf(m48.getLibVersionCode())));
        this.d = new x7d(aVar);
        this.g = new ke1();
        this.i = new erb();
        this.f = new i24(context, this);
        z61Var.addOnBtAssistantCallback(gVar);
        z61Var.addOnBtBleListener(fVar);
        aVar.registerOnRcspCallback(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i2) {
        if (i2 != 1) {
            return i2 != 2 ? 0 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(BluetoothDevice bluetoothDevice) {
        Integer num;
        return (bluetoothDevice == null || (num = this.h.get(bluetoothDevice.getAddress())) == null || num.intValue() != 1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(BluetoothDevice bluetoothDevice) {
        zkb zkbVar = this.j;
        if (zkbVar != null) {
            zkbVar.onConnection(bluetoothDevice, 1);
        }
    }

    private void h(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        if (this.t.hasMessages(4661)) {
            n48.w(this.a, "startChangeMtu", "Adjusting the MTU for BLE");
            return;
        }
        s71 bluetoothOption = getBluetoothOption();
        boolean zD = (!bluetoothOption.isNeedChangeMtu() || bluetoothOption.getMtu() <= 20) ? false : d(bluetoothDevice, bluetoothOption.getMtu());
        n48.d(this.a, "startChangeMtu", "requestBleMtu : " + zD);
        if (!zD) {
            g(bluetoothDevice);
            return;
        }
        this.t.removeMessages(4661);
        Handler handler = this.t;
        handler.sendMessageDelayed(handler.obtainMessage(4661, bluetoothDevice), 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(BluetoothDevice bluetoothDevice) {
        this.t.removeMessages(K);
        Handler handler = this.t;
        handler.sendMessageDelayed(handler.obtainMessage(K, bluetoothDevice), z);
        disconnectBluetoothDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        if (a("startReceiveCmdTimeout")) {
            return;
        }
        long timeout_ms = getTimeout_ms();
        if (timeout_ms <= 0) {
            return;
        }
        this.t.removeMessages(4660);
        this.t.sendEmptyMessageDelayed(4660, timeout_ms);
    }

    private void k() {
        this.t.removeMessages(4660);
    }

    private void l() {
        if (this.f.isWaitingForUpdate()) {
            this.f.stopReconnectTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (a("upgradeStep03")) {
            return;
        }
        this.d.enterUpdateMode(new b());
    }

    private void n() {
        if (a("upgradeStep05")) {
            return;
        }
        this.d.queryUpdateResult(new d());
    }

    public String Q(BluetoothDevice bluetoothDevice) {
        return c81.printBtDeviceInfo(this.b, bluetoothDevice);
    }

    public void R(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.t.post(runnable);
        }
    }

    @Override // defpackage.tc7
    public void addOnRcspCallback(jnb jnbVar) {
        this.c.registerOnRcspCallback(jnbVar);
    }

    @Override // defpackage.ud7
    public void cancelOTA() {
        a(false);
    }

    @Override // defpackage.ud7
    public void configure(s71 s71Var) {
        n48.d(this.a, "configure", "" + s71Var);
        this.e.configure(s71Var);
        this.c.configure(s71Var);
    }

    @Override // defpackage.ud7
    public s71 getBluetoothOption() {
        return this.c.getBluetoothOption();
    }

    @Override // defpackage.ud7
    public dyf getDeviceInfo() {
        return getDeviceInfo(getTargetDevice());
    }

    public BluetoothDevice getTargetDevice() {
        return this.c.getTargetDevice();
    }

    public long getTimeout_ms() {
        return this.m;
    }

    public long getTotalTime() {
        return this.o;
    }

    public int getUpdateContentSize() {
        return this.p;
    }

    public boolean isOTA() {
        return this.l;
    }

    @Override // defpackage.tc7
    public void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i2) {
        if (bluetoothDevice == null) {
            n48.i(this.a, "onBtDeviceConnection", "BluetoothDevice is null.");
            return;
        }
        Integer num = this.h.get(bluetoothDevice.getAddress());
        if (num != null && num.intValue() == i2) {
            n48.i(this.a, "onBtDeviceConnection", "Same status : " + cff.printConnectionState(i2));
            return;
        }
        if (i2 == 0) {
            this.h.remove(bluetoothDevice.getAddress());
        } else {
            this.h.put(bluetoothDevice.getAddress(), Integer.valueOf(i2));
        }
        this.g.onBtDeviceConnection(bluetoothDevice, i2);
        n48.i(this.a, "onBtDeviceConnection", "device : " + Q(bluetoothDevice) + ", " + cff.printConnectionState(i2));
        if (i2 != 3) {
            this.t.removeMessages(J);
        }
        if (i2 == 1) {
            boolean zE = e(bluetoothDevice);
            n48.d(this.a, "onBtDeviceConnection", "isConnectedBLE : " + zE);
            if (zE) {
                h(bluetoothDevice);
                return;
            }
        }
        zkb zkbVar = this.j;
        if (zkbVar != null) {
            zkbVar.onConnection(bluetoothDevice, i2);
        }
    }

    @Override // defpackage.tc7
    public void onError(ep0 ep0Var) {
        this.g.onError(ep0Var);
        a("errorEventCallback", ep0Var);
    }

    @Override // defpackage.tc7
    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i2, int i3) {
        if (bluetoothGatt == null) {
            return;
        }
        int i4 = i3 == 0 ? i2 - 3 : 20;
        n48.i(this.a, "onMtuChanged", "bleMtu : " + i4);
        b(bluetoothGatt.getDevice(), i4, i3);
    }

    @Override // defpackage.tc7
    public void onReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bluetoothDevice == null || bArr == null) {
            return;
        }
        n48.d(this.a, "onReceiveDeviceData", "device : " + bluetoothDevice + ", recv data : " + mj1.byte2HexStr(bArr));
        zkb zkbVar = this.j;
        if (zkbVar != null) {
            zkbVar.onReceivedData(bluetoothDevice, bArr);
        }
    }

    @Override // defpackage.ud7
    public void queryMandatoryUpdate(qc7<dyf> qc7Var) {
        BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null) {
            oc2.callbackError(this.a, "queryMandatoryUpdate", qc7Var, q2b.buildError(pw4.h));
            return;
        }
        dyf deviceInfo = getDeviceInfo(targetDevice);
        n48.i(this.a, "queryMandatoryUpdate", "cache deviceInfo : " + deviceInfo);
        if (deviceInfo == null) {
            this.c.syncDeviceInfo(new k(qc7Var));
            return;
        }
        if (!deviceInfo.isMandatoryUpgrade() && deviceInfo.getRequestOtaFlag() != 1) {
            oc2.callbackError(this.a, "queryMandatoryUpdate", qc7Var, q2b.buildError(0, "Device is connected."));
            return;
        }
        if (qc7Var != null) {
            qc7Var.onSuccess(deviceInfo);
        }
        this.g.onMandatoryUpgrade(targetDevice);
    }

    @Override // defpackage.tc7
    public void registerBluetoothCallback(yd1 yd1Var) {
        this.g.addCallback(yd1Var);
    }

    @Override // defpackage.ud7
    public void release() {
        n48.i(this.a, "release", "clazz : " + this);
        a(true);
        h();
        this.h.clear();
        this.f.release();
        this.g.release();
        this.t.removeCallbacksAndMessages(null);
        this.c.unregisterOnRcspCallback(this.w);
        this.c.release();
        this.e.removeOnBtBleListener(this.u);
        this.e.removeOnBtAssistantCallback(this.v);
        this.e.release();
    }

    @Override // defpackage.tc7
    public void removeRcspCallback(jnb jnbVar) {
        this.c.unregisterOnRcspCallback(jnbVar);
    }

    public void resetTotalTime() {
        this.o = 0L;
    }

    public void setReconnectAddress(String str) {
        if (this.f.isWaitingForUpdate() && mj1.checkBluetoothAddress(str)) {
            this.f.setReconnectAddress(str);
        }
    }

    public void setTimeout_ms(long j2) {
        this.m = j2;
    }

    @Override // defpackage.ud7
    public void startOTA(td7 td7Var) {
        BluetoothDevice targetDevice = getTargetDevice();
        if (targetDevice == null) {
            n48.w(this.a, "startOTA", "Bluetooth device is disconnected.");
            if (td7Var != null) {
                td7Var.onError(q2b.buildError(pw4.h));
                return;
            }
            return;
        }
        if (isOTA()) {
            n48.w(this.a, "startOTA", "OTA in progress.");
            if (td7Var != null) {
                td7Var.onError(q2b.buildError(pw4.z));
                return;
            }
            return;
        }
        b(true);
        this.k = td7Var;
        s71 bluetoothOption = getBluetoothOption();
        n48.d(this.a, "startOTA", "device : " + Q(targetDevice) + ", " + bluetoothOption);
        b();
        this.i.init(getBluetoothOption(), new l(targetDevice));
    }

    @Override // defpackage.tc7
    public void unregisterBluetoothCallback(yd1 yd1Var) {
        this.g.removeCallback(yd1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(vad vadVar) {
        this.s = vadVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z2) {
        this.l = z2;
    }

    private int c(BluetoothDevice bluetoothDevice) {
        int singleBackupOtaWay;
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null || deviceInfo.isSupportDoubleBackup()) {
            return getBluetoothOption().getPriority();
        }
        if (deviceInfo.isMandatoryUpgrade() || (singleBackupOtaWay = deviceInfo.getSingleBackupOtaWay()) == 1) {
            return 0;
        }
        if (singleBackupOtaWay == 2) {
            return 1;
        }
        if (deviceInfo.getSdkType() >= 2) {
            return 0;
        }
        return getBluetoothOption().getPriority();
    }

    @nrf({"MissingPermission"})
    private boolean d(BluetoothDevice bluetoothDevice, int i2) {
        if (!oc2.checkHasConnectPermission(this.b)) {
            n48.i(this.a, "requestBleMtu", "Missing connect permission");
            return false;
        }
        BluetoothGatt connectedBluetoothGatt = getConnectedBluetoothGatt();
        if (connectedBluetoothGatt == null) {
            n48.i(this.a, "requestBleMtu", "getConnectedBluetoothGatt is null.");
            return false;
        }
        if (!c81.deviceEquals(connectedBluetoothGatt.getDevice(), bluetoothDevice)) {
            n48.i(this.a, "requestBleMtu", "Device is not match.");
            return false;
        }
        n48.d(this.a, "requestBleMtu", "requestMtu is started. mtu : " + i2);
        if (connectedBluetoothGatt.requestMtu(i2 + 3)) {
            return true;
        }
        n48.i(this.a, "requestBleMtu", "Failed to request BLE MTU. callback old mtu.");
        b(bluetoothDevice, 20, pw4.i);
        return false;
    }

    private boolean e() {
        return f(getTargetDevice());
    }

    public dyf getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.c.getDeviceInfo(bluetoothDevice);
    }

    private String a(BluetoothDevice bluetoothDevice, int i2) {
        String bleAddr;
        String address = bluetoothDevice.getAddress();
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && !deviceInfo.isSupportDoubleBackup()) {
            if (!deviceInfo.isMandatoryUpgrade() && i2 != 0) {
                bleAddr = deviceInfo.getEdrAddr();
            } else {
                bleAddr = deviceInfo.getBleAddr();
            }
            if (mj1.checkBluetoothAddress(bleAddr) && !bleAddr.equals(address)) {
                return bleAddr;
            }
        }
        return address;
    }

    private void b(BluetoothDevice bluetoothDevice, int i2, int i3) {
        this.g.onBleDataBlockChanged(bluetoothDevice, i2, i3);
        n48.i(this.a, "onBleDataBlockChanged", oc2.formatString("device : %s, block : %d, status : %d", Q(bluetoothDevice), Integer.valueOf(i2), Integer.valueOf(i3)));
        if (this.t.hasMessages(4661)) {
            this.t.removeMessages(4661);
            g(bluetoothDevice);
        }
    }

    private boolean e(BluetoothDevice bluetoothDevice) {
        if (!f(bluetoothDevice)) {
            return false;
        }
        BluetoothGatt connectedBluetoothGatt = getConnectedBluetoothGatt();
        return (connectedBluetoothGatt != null && c81.deviceEquals(connectedBluetoothGatt.getDevice(), bluetoothDevice)) || getBluetoothOption().getPriority() == 0;
    }

    private boolean f() {
        dyf deviceInfo = getDeviceInfo();
        return deviceInfo != null && deviceInfo.isSupportDoubleBackup();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(BluetoothDevice bluetoothDevice) {
        if (a("upgradeStep01")) {
            return;
        }
        this.d.readUpgradeFileFlag(new n(bluetoothDevice));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.t.hasMessages(I)) {
            this.t.removeMessages(I);
            this.t.sendEmptyMessage(I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.q = 0;
        this.p = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(BluetoothDevice bluetoothDevice) {
        if (a("upgradePrepare")) {
            return;
        }
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            this.c.syncDeviceInfo(new m(bluetoothDevice));
            return;
        }
        if (deviceInfo.isMandatoryUpgrade()) {
            this.r.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 1, 0, bluetoothDevice.getAddress());
        } else {
            String bleAddr = deviceInfo.getBleAddr();
            if (!mj1.checkBluetoothAddress(bleAddr) && e(bluetoothDevice)) {
                bleAddr = bluetoothDevice.getAddress();
            }
            this.r.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 0, bleAddr);
            String edrAddr = deviceInfo.getEdrAddr();
            if (!mj1.checkBluetoothAddress(edrAddr) && !e(bluetoothDevice)) {
                edrAddr = bluetoothDevice.getAddress();
            }
            this.r.saveAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 1, edrAddr);
        }
        k(bluetoothDevice);
    }

    private void c(boolean z2) {
        if (this.n > 0) {
            this.o = oc2.getCurrentTime() - this.n;
            if (z2) {
                this.n = 0L;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, vad vadVar) {
        n48.d(this.a, "startReConnectTask", oc2.formatString("device : %s, ReconnectParam = %s", Q(bluetoothDevice), vadVar));
        if (bluetoothDevice == null || vadVar == null) {
            return;
        }
        boolean zF = f(bluetoothDevice);
        n48.i(this.a, "startReConnectTask", "isConnectedDevice = " + zF);
        if (!zF) {
            d();
            return;
        }
        boolean zE = e(bluetoothDevice);
        n48.i(this.a, "startReConnectTask", "isBLEConnected = " + zE);
        if (zE) {
            n48.d(this.a, "startReConnectTask", "Waiting for ble disconnect... ");
            d();
            return;
        }
        boolean z2 = this.e.isConnectedByProfile(bluetoothDevice) == 2;
        n48.d(this.a, "startReConnectTask", "isEDRConnected : " + z2);
        if (!z2) {
            n48.d(this.a, "startReConnectTask", "handleBrEdrDisconnect >>> ");
            d(bluetoothDevice);
            return;
        }
        this.t.removeMessages(G);
        Handler handler = this.t;
        handler.sendMessageDelayed(handler.obtainMessage(G, bluetoothDevice), z);
        boolean zDisconnectByProfiles = this.e.disconnectByProfiles(bluetoothDevice);
        n48.i(this.a, "startReConnectTask", "disconnectEdrRet : " + zDisconnectByProfiles);
        if (zDisconnectByProfiles) {
            return;
        }
        n48.i(this.a, "startReConnectTask", "Failed to disconnect Classic device.");
        boolean zRemoveBond = c81.removeBond(this.b, bluetoothDevice);
        n48.i(this.a, "startReConnectTask", "removeBond >>> " + zRemoveBond);
        if (zRemoveBond) {
            return;
        }
        d(bluetoothDevice);
    }

    private float b(int i2) {
        int i3 = this.p;
        if (i3 <= 0) {
            return 0.0f;
        }
        float f2 = (i2 * 100.0f) / i3;
        if (f2 >= 100.0f) {
            return 99.9f;
        }
        return f2;
    }

    private void b() {
        n48.i(this.a, "callbackStartOTA", "");
        resetTotalTime();
        final td7 td7Var = this.k;
        if (td7Var != null) {
            R(new Runnable() { // from class: t71
                @Override // java.lang.Runnable
                public final void run() {
                    td7Var.onStartOTA();
                }
            });
        }
    }

    private void h() {
        b(false);
        this.k = null;
        k();
        i();
        c(true);
        a((vad) null);
        this.i.release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        final td7 td7Var = this.k;
        n48.i(this.a, "callbackStopOTA", "callback : " + td7Var);
        h();
        if (td7Var != null) {
            R(new Runnable() { // from class: u71
                @Override // java.lang.Runnable
                public final void run() {
                    td7Var.onStopOTA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(BluetoothDevice bluetoothDevice) {
        this.t.removeMessages(G);
        boolean zIsWaitingForUpdate = this.f.isWaitingForUpdate();
        n48.i(this.a, "handleBrEdrDisconnect", "isWaitingForUpdate : " + zIsWaitingForUpdate);
        if (zIsWaitingForUpdate) {
            if (f(bluetoothDevice)) {
                i(bluetoothDevice);
            } else {
                d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(BluetoothDevice bluetoothDevice) {
        if (a("checkUpgradeEnvironment")) {
            return;
        }
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        n48.d(this.a, "checkUpgradeEnvironment", oc2.formatString("device : %s, %s", Q(bluetoothDevice), deviceInfo));
        if (deviceInfo == null) {
            a("checkUpgradeEnvironment", q2b.buildError(pw4.h));
            return;
        }
        l();
        if (deviceInfo.isSupportDoubleBackup()) {
            m();
            return;
        }
        if (deviceInfo.isNeedBootLoader()) {
            a(bluetoothDevice);
            j();
        } else if (deviceInfo.isMandatoryUpgrade()) {
            m();
        } else {
            c(bluetoothDevice, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(BluetoothDevice bluetoothDevice, int i2, int i3) {
        if (a("upgradeStep02")) {
            return;
        }
        if (i3 < 0 || i2 < 0) {
            a("upgradeStep02", q2b.buildError(4097, oc2.formatString("upgradeStep02: offset = %d, len = %d", Integer.valueOf(i2), Integer.valueOf(i3))));
        } else if (i2 == 0 && i3 == 0) {
            a(bluetoothDevice, new byte[]{mj1.intToByte(getBluetoothOption().getPriority())});
        } else {
            this.i.readOtaData(i2, i3, new o(bluetoothDevice));
        }
    }

    private void d() {
        this.t.removeMessages(E);
        this.t.sendEmptyMessageDelayed(E, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(BluetoothDevice bluetoothDevice, int i2) {
        dyf deviceInfo;
        if (a("readyToReconnectDevice") || (deviceInfo = getDeviceInfo()) == null) {
            return;
        }
        int iC = c(bluetoothDevice);
        int i3 = (x && i2 == 1) ? 1 : 0;
        String strA = a(bluetoothDevice, iC);
        String strA2 = a(bluetoothDevice, deviceInfo.isMandatoryUpgrade());
        if (i2 == 2 && mj1.checkBluetoothAddress(strA2)) {
            strA = strA2;
        }
        a(new vad(bluetoothDevice.getAddress(), iC, strA).setFlag(i3));
        f8d f8dVar = new f8d(iC, strA, i3 == 1);
        this.f.setReConnectDevMsg(f8dVar);
        n48.d(this.a, "readyToReconnectDevice", "flag = " + i3 + ", way = " + i2 + ", " + f8dVar);
        this.t.removeMessages(H);
        this.t.sendEmptyMessageDelayed(H, z);
        if (i2 == 1) {
            this.d.changeCommunicationWay(iC, i3, new q(bluetoothDevice));
        } else if (i2 == 2) {
            if (deviceInfo.isMandatoryUpgrade() && getBluetoothOption().getPriority() != 0) {
                getBluetoothOption().setPriority(0);
            }
            this.d.rebootDevice(new a(bluetoothDevice));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x009a  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00db  */
    /* JADX WARN: Code duplicated, block: B:31:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x010b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0133  */
    /* JADX WARN: Code duplicated, block: B:40:0x013e  */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0038, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x00b6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x010b, please report this as an issue */
    public void b(BluetoothDevice bluetoothDevice, int i2) {
        vad vadVar;
        boolean zIsMandatoryUpgrade;
        boolean zIsOTA = isOTA();
        boolean zIsWaitingForUpdate = this.f.isWaitingForUpdate();
        n48.i(this.a, "notifyConnectionStatus", oc2.formatString("device : %s, state: %s\n isOTA : %s, isWaitingForUpdate : %s.", Q(bluetoothDevice), cff.printConnectionState(i2), Boolean.valueOf(zIsOTA), Boolean.valueOf(zIsWaitingForUpdate)));
        if (i2 != 0) {
            boolean z2 = true;
            if (i2 == 1) {
                dyf deviceInfo = getDeviceInfo(bluetoothDevice);
                n48.i(this.a, "notifyConnectionStatus", "handle connected event. " + deviceInfo);
                zIsMandatoryUpgrade = deviceInfo.isMandatoryUpgrade();
                boolean zIsSupportReuseSpaceOTA = deviceInfo.isSupportReuseSpaceOTA();
                int expandMode = deviceInfo.getExpandMode();
                if (!zIsMandatoryUpgrade && (!zIsSupportReuseSpaceOTA || expandMode != 3)) {
                    z2 = false;
                }
                l();
                n48.i(this.a, "notifyConnectionStatus", "isForceOTA : " + z2 + ", isMandatoryUpgrade : " + zIsMandatoryUpgrade + ", isSupportReuseSpaceOTA : " + zIsSupportReuseSpaceOTA + ", expandMode : " + expandMode);
                if (z2) {
                    a(bluetoothDevice);
                    if (zIsOTA && zIsWaitingForUpdate) {
                        a(bluetoothDevice, 0.0f);
                        n48.d(this.a, "notifyConnectionStatus", "Reconnect device successfully, continue ...");
                        if (getBluetoothOption().isAutoConnectBle()) {
                            n48.d(this.a, "notifyConnectionStatus", "onConnection : " + cff.printConnectionState(i2));
                            this.g.onConnection(bluetoothDevice, i2);
                        }
                        if (zIsMandatoryUpgrade) {
                            m();
                            return;
                        } else {
                            k(bluetoothDevice);
                            return;
                        }
                    }
                } else if (zIsOTA) {
                    n48.d(this.a, "notifyConnectionStatus", "The device is functioning properly. However, the cache status is currently being upgraded, so the upgrade call is complete.");
                    c();
                }
            } else if (i2 == 2) {
                n48.w(this.a, "notifyConnectionStatus", "handle disconnect event.");
                this.t.removeMessages(F);
                this.t.removeMessages(K);
                k();
                g();
                if (zIsOTA) {
                    if (zIsWaitingForUpdate) {
                        vadVar = this.s;
                        n48.i(this.a, "notifyConnectionStatus", com.blankj.utilcode.util.f.z + vadVar);
                        this.t.removeMessages(G);
                        this.t.removeMessages(H);
                        if (vadVar != null) {
                            n48.i(this.a, "notifyConnectionStatus", "device communication channel is disconnect. ready reconnect task. ");
                            d();
                            return;
                        }
                    } else {
                        a("notifyConnectionStatus", q2b.buildError(pw4.h));
                    }
                }
            } else if (i2 == 4) {
                dyf deviceInfo2 = getDeviceInfo(bluetoothDevice);
                n48.i(this.a, "notifyConnectionStatus", "handle connected event. " + deviceInfo2);
                zIsMandatoryUpgrade = deviceInfo2.isMandatoryUpgrade();
                boolean zIsSupportReuseSpaceOTA2 = deviceInfo2.isSupportReuseSpaceOTA();
                int expandMode2 = deviceInfo2.getExpandMode();
                if (!zIsMandatoryUpgrade) {
                    z2 = false;
                }
                l();
                n48.i(this.a, "notifyConnectionStatus", "isForceOTA : " + z2 + ", isMandatoryUpgrade : " + zIsMandatoryUpgrade + ", isSupportReuseSpaceOTA : " + zIsSupportReuseSpaceOTA2 + ", expandMode : " + expandMode2);
                if (z2) {
                    a(bluetoothDevice);
                    if (zIsOTA) {
                        a(bluetoothDevice, 0.0f);
                        n48.d(this.a, "notifyConnectionStatus", "Reconnect device successfully, continue ...");
                        if (getBluetoothOption().isAutoConnectBle()) {
                            n48.d(this.a, "notifyConnectionStatus", "onConnection : " + cff.printConnectionState(i2));
                            this.g.onConnection(bluetoothDevice, i2);
                        }
                        if (zIsMandatoryUpgrade) {
                            m();
                            return;
                        } else {
                            k(bluetoothDevice);
                            return;
                        }
                    }
                } else if (zIsOTA) {
                    n48.d(this.a, "notifyConnectionStatus", "The device is functioning properly. However, the cache status is currently being upgraded, so the upgrade call is complete.");
                    c();
                }
            }
        } else {
            n48.w(this.a, "notifyConnectionStatus", "handle disconnect event.");
            this.t.removeMessages(F);
            this.t.removeMessages(K);
            k();
            g();
            if (zIsOTA) {
                if (zIsWaitingForUpdate) {
                    vadVar = this.s;
                    n48.i(this.a, "notifyConnectionStatus", com.blankj.utilcode.util.f.z + vadVar);
                    this.t.removeMessages(G);
                    this.t.removeMessages(H);
                    if (vadVar != null) {
                        n48.i(this.a, "notifyConnectionStatus", "device communication channel is disconnect. ready reconnect task. ");
                        d();
                        return;
                    }
                } else {
                    a("notifyConnectionStatus", q2b.buildError(pw4.h));
                }
            }
        }
        n48.i(this.a, "notifyConnectionStatus", oc2.formatString("onConnection :: device : %s, state: %s", Q(bluetoothDevice), cff.printConnectionState(i2)));
        this.g.onConnection(bluetoothDevice, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(BluetoothDevice bluetoothDevice, boolean z2) {
        byte[] bArrAddressCovertToByteArray;
        if (bluetoothDevice == null) {
            return null;
        }
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            String address = this.r.getAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 0);
            if (mj1.checkBluetoothAddress(address)) {
                return address;
            }
            String address2 = this.r.getAddress(deviceInfo.getUid(), deviceInfo.getPid(), 0, 1);
            if (mj1.checkBluetoothAddress(address2)) {
                return address2;
            }
        }
        String address3 = bluetoothDevice.getAddress();
        if (!z2 || (bArrAddressCovertToByteArray = c81.addressCovertToByteArray(address3)) == null) {
            return address3;
        }
        int iByteToInt = mj1.byteToInt(bArrAddressCovertToByteArray[bArrAddressCovertToByteArray.length - 1]) - 1;
        if (iByteToInt < 0) {
            iByteToInt = 255;
        }
        bArrAddressCovertToByteArray[bArrAddressCovertToByteArray.length - 1] = mj1.intToByte(iByteToInt);
        return c81.hexDataCovetToAddress(bArrAddressCovertToByteArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final boolean z2) {
        if (a("callbackReconnectEvent")) {
            return;
        }
        n48.i(this.a, "callbackReconnectEvent", "address : " + str + ", " + z2);
        final td7 td7Var = this.k;
        if (td7Var != null) {
            R(new Runnable() { // from class: z71
                @Override // java.lang.Runnable
                public final void run() {
                    td7Var.onNeedReconnect(str, z2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, float f2) {
        dyf deviceInfo;
        if (a("callbackProgress") || (deviceInfo = getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        a((deviceInfo.isSupportReuseSpaceOTA() && deviceInfo.getExpandMode() == 3) ? 1 : !deviceInfo.isNeedBootLoader(), f2);
    }

    private void a(final int i2, final float f2) {
        if (a("callbackProgress")) {
            return;
        }
        n48.d(this.a, "callbackProgress", "type = " + i2 + ", progress = " + f2);
        c(false);
        final td7 td7Var = this.k;
        if (td7Var != null) {
            R(new Runnable() { // from class: w71
                @Override // java.lang.Runnable
                public final void run() {
                    td7Var.onProgress(i2, f2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        final td7 td7Var = this.k;
        n48.w(this.a, "callbackCancelOTA", "callback : " + td7Var);
        h();
        if (td7Var != null) {
            R(new Runnable() { // from class: v71
                @Override // java.lang.Runnable
                public final void run() {
                    td7Var.onCancelOTA();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, ep0 ep0Var) {
        a(str, ep0Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, final ep0 ep0Var, boolean z2) {
        if (ep0Var == null) {
            return;
        }
        if (z2 || !a("callbackError")) {
            final td7 td7Var = this.k;
            n48.e(this.a, "callbackError", oc2.formatString("(%s) ---> %s", str, ep0Var));
            h();
            if (td7Var != null) {
                R(new Runnable() { // from class: x71
                    @Override // java.lang.Runnable
                    public final void run() {
                        td7Var.onError(ep0Var);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(BluetoothDevice bluetoothDevice, sb2 sb2Var) {
        if (bluetoothDevice == null || sb2Var == null || sb2Var.getStatus() != 0) {
            return;
        }
        int id = sb2Var.getId();
        if (id == 209) {
            noe noeVar = (noe) ((koe) sb2Var).getResponse();
            if (noeVar != null) {
                this.c.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, noeVar.getRealMtu());
                return;
            }
            return;
        }
        if (id != 227) {
            if (id != 231) {
                return;
            }
            n48.i(this.a, "handleResponseCommand", "reboot >>> ");
            disconnectBluetoothDevice(bluetoothDevice);
            return;
        }
        dv4 dv4Var = (dv4) ((cv4) sb2Var).getResponse();
        if (dv4Var == null || dv4Var.getCanUpdateFlag() != 0) {
            return;
        }
        a(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, int i2, int i3) {
        if (bluetoothDevice == null || i3 != 0) {
            return;
        }
        boolean z2 = true;
        if (i2 != 1 ? !(i2 != 2 || this.e.isConnectedByHfp(bluetoothDevice) == 0) : this.e.isConnectedByA2dp(bluetoothDevice) != 0) {
            z2 = false;
        }
        boolean zHasMessages = this.t.hasMessages(G);
        n48.d(this.a, "handleBrEdrProfileStatus", "isBrEdrDisconnect : " + z2 + ", isWaitingEdrDisconnectTask : " + zHasMessages);
        if (z2 && zHasMessages) {
            d(bluetoothDevice);
        }
    }

    private void a(BluetoothDevice bluetoothDevice) {
        if (this.c.getDeviceStatusCache().getMaxReceiveMtu(bluetoothDevice) < 530) {
            this.c.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, 530);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        this.d.inquiryDeviceCanOTA(bArr, new p(bluetoothDevice));
    }

    private void a(dq5 dq5Var, int i2, int i3) {
        if (a("upgradeStep04")) {
            return;
        }
        k();
        if (i2 == 0 && i3 == 0) {
            n48.i(this.a, "upgradeStep04", "Read data completed.");
            dq5Var.setParam(null);
            dq5Var.setStatus(0);
            this.d.sendCommandResponse(dq5Var);
            n();
            return;
        }
        this.i.readOtaData(i2, i3, new c(i2, dq5Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (getBluetoothOption().isAutoConnectBle() && this.e.isConnectedBLEDevice(bluetoothDevice)) {
            o21 o21Var = getBluetoothOption().getBleConnectParam().getBleWriteCharacteristicList().get(0);
            this.e.sendBleData(new q31(bluetoothDevice, o21Var.getServiceUUID(), o21Var.getCharacteristicUUID(), bArr, new wkb() { // from class: y71
                @Override // defpackage.wkb
                public final void onResult(BluetoothDevice bluetoothDevice2, UUID uuid, UUID uuid2, boolean z2, byte[] bArr2) {
                    this.a.a(bluetoothDevice2, uuid, uuid2, z2, bArr2);
                }
            }));
            return true;
        }
        return sendDataToDevice(bluetoothDevice, bArr);
    }

    private void a(boolean z2) {
        if (a("exitUpdateMode")) {
            return;
        }
        boolean zF = f();
        n48.d(this.a, "exitUpdateMode", "isRelease : " + z2 + ", isSupportDoubleBackup : " + zF);
        if (!zF) {
            n48.i(this.a, "exitUpdateMode", oc2.formatString("device[%s] is single flash ota, so ota progress cannot be interrupted.", getTargetDevice()));
        } else {
            b(false);
            this.d.exitUpdateMode(new e());
        }
        if (z2) {
            a("exitUpdateMode", q2b.buildError(pw4.R));
        }
    }

    private boolean a(String str) {
        if (isOTA()) {
            return false;
        }
        n48.w(this.a, str, "OTA process has exited.");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(BluetoothDevice bluetoothDevice, sb2 sb2Var) {
        ep0 ep0VarBuildError;
        if (bluetoothDevice == null || sb2Var == null) {
            return;
        }
        int i2 = 0;
        boolean z2 = sb2Var.getType() == 2 || sb2Var.getType() == 3;
        int id = sb2Var.getId();
        if (id == 194) {
            boolean zIsOTA = isOTA();
            boolean zHasMessages = this.t.hasMessages(F);
            n48.d(this.a, "Receive C2 Command", "0xC2 : isOTA = " + zIsOTA + ", hasStopAdvNotify = " + zHasMessages);
            if (!zIsOTA || zHasMessages) {
                return;
            }
            this.t.sendEmptyMessageDelayed(F, 5000L);
            this.d.stopADVInfo(null);
            return;
        }
        if (id == 209) {
            koe koeVar = (koe) sb2Var;
            moe moeVar = (moe) koeVar.getParam();
            if (moeVar == null) {
                n48.d(this.a, "Receive D1 command", "0xD1 : command is error.");
                if (z2) {
                    koeVar.setStatus(1);
                    this.d.sendCommandResponse(koeVar);
                    return;
                }
                return;
            }
            int mtu = moeVar.getMtu();
            int maxReceiveMtu = this.c.getDeviceStatusCache().getMaxReceiveMtu(bluetoothDevice);
            if (mtu >= 530) {
                this.c.getDeviceStatusCache().updateDeviceMaxReceiveMtu(bluetoothDevice, mtu);
            } else {
                mtu = maxReceiveMtu;
            }
            if (z2) {
                moeVar.setMtu(mtu);
                koeVar.setStatus(0);
                this.d.sendCommandResponse(koeVar);
                return;
            }
            return;
        }
        if (id != 232) {
            if (id == 228) {
                l15 l15Var = (l15) sb2Var;
                if (isOTA()) {
                    a();
                }
                l15Var.setParam(null);
                l15Var.setStatus(0);
                this.d.sendCommandResponse(l15Var);
                return;
            }
            if (id != 229) {
                return;
            }
            k();
            dq5 dq5Var = (dq5) sb2Var;
            if (a("Receive E5 command")) {
                dq5Var.setParam(null);
                dq5Var.setStatus(1);
                this.d.sendCommandResponse(dq5Var);
                return;
            }
            eq5 eq5Var = (eq5) dq5Var.getParam();
            if (eq5Var == null) {
                n48.d(this.a, "Receive E5 Command", "0xE5 : command is error.");
                dq5Var.setStatus(1);
                this.d.sendCommandResponse(dq5Var);
                a("Receive E5 command", q2b.buildError(12293, "E5 command"));
                return;
            }
            int nextUpdateBlockOffsetAddr = eq5Var.getNextUpdateBlockOffsetAddr();
            int nextUpdateBlockLen = eq5Var.getNextUpdateBlockLen();
            if (this.p > 0) {
                int i3 = this.q + nextUpdateBlockLen;
                this.q = i3;
                a(bluetoothDevice, b(i3));
            }
            a(dq5Var, nextUpdateBlockOffsetAddr, nextUpdateBlockLen);
            return;
        }
        y0b y0bVar = (y0b) sb2Var;
        if (!a("Receive E8 command ")) {
            z0b z0bVar = (z0b) y0bVar.getParam();
            if (z0bVar == null) {
                n48.w(this.a, "Receive E8 Command", "0xE8 : command is error.");
                ep0VarBuildError = q2b.buildError(12293, "E8 command");
            } else {
                n48.w(this.a, "Receive E8 Command", "0xE8 : " + z0bVar);
                int contentSize = z0bVar.getContentSize();
                if (contentSize < 0) {
                    n48.w(this.a, "Receive E8 Command", "0xE8 : length = " + contentSize);
                    ep0VarBuildError = q2b.buildError(4097, "Update content size : " + contentSize);
                } else {
                    this.n = oc2.getCurrentTime();
                    int currentProgress = z0bVar.getCurrentProgress();
                    this.q = currentProgress;
                    this.p = contentSize;
                    a(bluetoothDevice, b(currentProgress));
                }
            }
            i2 = 1;
            y0bVar.setStatus(i2);
            y0bVar.setParam(null);
            this.d.sendCommandResponse(y0bVar);
            if (ep0VarBuildError != null) {
                a("Receive E8 command", ep0VarBuildError);
            }
        }
        i2 = 1;
        ep0VarBuildError = null;
        y0bVar.setStatus(i2);
        y0bVar.setParam(null);
        this.d.sendCommandResponse(y0bVar);
        if (ep0VarBuildError != null) {
            a("Receive E8 command", ep0VarBuildError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z2, byte[] bArr) {
        n48.d(this.a, "writeBleData", oc2.formatString("(%s) | UUID(%s : %s) | (%s) ---> \n %s", bluetoothDevice, x9h.read16BitUUID(uuid), x9h.read16BitUUID(uuid2), Boolean.valueOf(z2), mj1.byte2HexStr(bArr)));
    }
}
