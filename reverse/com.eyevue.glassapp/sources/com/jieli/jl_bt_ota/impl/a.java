package com.jieli.jl_bt_ota.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import defpackage.ar0;
import defpackage.c81;
import defpackage.dyf;
import defpackage.ed7;
import defpackage.ep0;
import defpackage.jad;
import defpackage.jnb;
import defpackage.llb;
import defpackage.n48;
import defpackage.nc2;
import defpackage.oc2;
import defpackage.od7;
import defpackage.pw4;
import defpackage.q24;
import defpackage.q2b;
import defpackage.qc7;
import defpackage.qfe;
import defpackage.s71;
import defpackage.sb2;
import defpackage.tb2;
import defpackage.us6;
import defpackage.v5f;
import defpackage.vb2;
import defpackage.vc7;
import defpackage.vo0;
import defpackage.w7d;
import defpackage.wr6;
import defpackage.y32;
import defpackage.yc7;
import defpackage.yr6;
import defpackage.zc7;
import defpackage.zkb;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class a implements od7 {
    public final String a;
    public final Context b;
    public final vc7 c;
    public final RcspAuth d;
    public final q24 e;
    public final h f;
    public s71 g;
    public volatile BluetoothDevice h;
    public volatile zc7 i;
    public yc7 j;

    /* JADX INFO: renamed from: com.jieli.jl_bt_ota.impl.a$a, reason: collision with other inner class name */
    public class C0270a implements RcspAuth.d {
        public C0270a() {
        }

        @Override // com.jieli.jl_bt_ota.impl.RcspAuth.d
        public void onAuthFailed(BluetoothDevice bluetoothDevice, int i, String str) {
            if (i == 40977) {
                onAuthSuccess(bluetoothDevice);
                return;
            }
            a.this.e.updateDeviceIsAuth(bluetoothDevice, false);
            a.this.f.onRcspError(bluetoothDevice, q2b.buildError(pw4.N, i, str));
            a.this.f.onRcspInit(bluetoothDevice, false);
        }

        @Override // com.jieli.jl_bt_ota.impl.RcspAuth.d
        public void onAuthSuccess(BluetoothDevice bluetoothDevice) {
            a.this.e.updateDeviceIsAuth(bluetoothDevice, true);
            a.this.a(bluetoothDevice);
        }

        @Override // com.jieli.jl_bt_ota.impl.RcspAuth.d
        public void onInitResult(boolean z) {
            n48.d(a.this.a, "onInitResult", "" + z);
        }
    }

    public class b implements zkb {
        public b() {
        }

        @Override // defpackage.zkb
        public void onConnection(BluetoothDevice bluetoothDevice, int i) {
            a.this.a(bluetoothDevice, i);
        }

        @Override // defpackage.zkb
        public void onReceivedData(BluetoothDevice bluetoothDevice, byte[] bArr) {
            a.this.a(bluetoothDevice, bArr);
        }
    }

    public class c implements qc7<dyf> {
        public final /* synthetic */ qc7 a;

        /* JADX INFO: renamed from: com.jieli.jl_bt_ota.impl.a$c$a, reason: collision with other inner class name */
        public class C0271a implements qc7<String> {
            public final /* synthetic */ dyf a;

            public C0271a(dyf dyfVar) {
                this.a = dyfVar;
            }

            @Override // defpackage.qc7
            public void onError(ep0 ep0Var) {
                qc7 qc7Var = c.this.a;
                if (qc7Var != null) {
                    qc7Var.onSuccess(this.a);
                }
            }

            @Override // defpackage.qc7
            public void onSuccess(String str) {
                qc7 qc7Var = c.this.a;
                if (qc7Var != null) {
                    qc7Var.onSuccess(this.a);
                }
            }
        }

        public c(qc7 qc7Var) {
            this.a = qc7Var;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            qc7 qc7Var = this.a;
            if (qc7Var != null) {
                qc7Var.onError(ep0Var);
            }
        }

        @Override // defpackage.qc7
        public void onSuccess(dyf dyfVar) {
            if (dyfVar.isSupportMD5()) {
                a.this.a(new C0271a(dyfVar));
                return;
            }
            qc7 qc7Var = this.a;
            if (qc7Var != null) {
                qc7Var.onSuccess(dyfVar);
            }
        }
    }

    public class d implements ed7<dyf, us6> {
        public d() {
        }

        @Override // defpackage.ed7
        public int hasResult(us6 us6Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public dyf handleResult(us6 us6Var) {
            if (us6Var == null) {
                return null;
            }
            dyf dyfVar = (dyf) us6Var.getResponse();
            a.this.e.updateDeviceTargetInfo(a.this.getTargetDevice(), dyfVar);
            return dyfVar;
        }
    }

    public class e implements llb {
        public e() {
        }

        @Override // defpackage.llb
        public void onRCSPError(BluetoothDevice bluetoothDevice, ep0 ep0Var) {
            a.this.f.onRcspError(bluetoothDevice, ep0Var);
        }

        @Override // defpackage.llb
        public void onReceivedCmd(BluetoothDevice bluetoothDevice, sb2 sb2Var) {
            a.this.f.onRcspCommand(bluetoothDevice, sb2Var);
        }
    }

    public class f implements qc7<dyf> {
        public final /* synthetic */ BluetoothDevice a;

        public f(BluetoothDevice bluetoothDevice) {
            this.a = bluetoothDevice;
        }

        @Override // defpackage.qc7
        public void onError(ep0 ep0Var) {
            a.this.f.onRcspError(this.a, ep0Var);
            a.this.f.onRcspInit(this.a, false);
        }

        @Override // defpackage.qc7
        public void onSuccess(dyf dyfVar) {
            a.this.a(this.a, dyfVar);
        }
    }

    public class g implements ed7<String, wr6> {
        public g() {
        }

        @Override // defpackage.ed7
        public int hasResult(wr6 wr6Var) {
            return 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.ed7
        public String handleResult(wr6 wr6Var) {
            if (wr6Var == null || wr6Var.getResponse() == 0) {
                return "";
            }
            String md5 = ((yr6) wr6Var.getResponse()).getMd5();
            a.this.e.updateDeviceMD5(a.this.getTargetDevice(), md5);
            return md5;
        }
    }

    public static final class h extends vo0<jnb> {
        private h() {
        }

        public void onConnectStateChange(final BluetoothDevice bluetoothDevice, final int i) {
            a(new vo0.b() { // from class: z7d
                @Override // vo0.b
                public final void onHandle(Object obj) {
                    ((jnb) obj).onConnectStateChange(bluetoothDevice, i);
                }
            });
        }

        public void onMandatoryUpgrade(final BluetoothDevice bluetoothDevice) {
            a(new vo0.b() { // from class: b8d
                @Override // vo0.b
                public final void onHandle(Object obj) {
                    ((jnb) obj).onMandatoryUpgrade(bluetoothDevice);
                }
            });
        }

        public void onRcspCommand(final BluetoothDevice bluetoothDevice, final sb2 sb2Var) {
            a(new vo0.b() { // from class: c8d
                @Override // vo0.b
                public final void onHandle(Object obj) {
                    ((jnb) obj).onRcspCommand(bluetoothDevice, sb2Var);
                }
            });
        }

        public void onRcspError(final BluetoothDevice bluetoothDevice, final ep0 ep0Var) {
            a(new vo0.b() { // from class: a8d
                @Override // vo0.b
                public final void onHandle(Object obj) {
                    ((jnb) obj).onRcspError(bluetoothDevice, ep0Var);
                }
            });
        }

        public void onRcspInit(final BluetoothDevice bluetoothDevice, final boolean z) {
            a(new vo0.b() { // from class: d8d
                @Override // vo0.b
                public final void onHandle(Object obj) {
                    ((jnb) obj).onRcspInit(bluetoothDevice, z);
                }
            });
        }

        public /* synthetic */ h(C0270a c0270a) {
            this();
        }
    }

    public a(Context context, vc7 vc7Var) {
        this(context, vc7Var, s71.createDefault());
    }

    private void b(BluetoothDevice bluetoothDevice) {
        if (c81.deviceEquals(bluetoothDevice, getTargetDevice())) {
            d(null);
        }
        this.e.removeDeviceStatus(bluetoothDevice);
        a();
    }

    private void d(BluetoothDevice bluetoothDevice) {
        this.h = bluetoothDevice;
    }

    @Override // defpackage.od7
    public void configure(s71 s71Var) {
        if (s71Var == null) {
            return;
        }
        this.g = s71Var;
        this.j = s71Var.getSnGenerator();
    }

    @Override // defpackage.od7
    public s71 getBluetoothOption() {
        return this.g;
    }

    @Override // defpackage.od7
    public dyf getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.e.getDeviceInfo(bluetoothDevice);
    }

    public q24 getDeviceStatusCache() {
        return this.e;
    }

    @Override // defpackage.od7
    public BluetoothDevice getTargetDevice() {
        return this.h;
    }

    public boolean isDeviceAuthPass(BluetoothDevice bluetoothDevice) {
        return !this.g.isUseAuthDevice() || this.e.isAuthBtDevice(bluetoothDevice);
    }

    @Override // defpackage.od7
    public void registerOnRcspCallback(jnb jnbVar) {
        this.f.addCallback(jnbVar);
    }

    @Override // defpackage.od7
    public void release() {
        this.d.destroy();
        this.e.clear();
        this.f.release();
        yc7 yc7Var = this.j;
        if (yc7Var != null) {
            if (yc7Var instanceof v5f) {
                ((v5f) yc7Var).destroy();
            }
            this.j = null;
        }
    }

    @Override // defpackage.od7
    public <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandAsync(BluetoothDevice bluetoothDevice, T t, int i, vb2<T> vb2Var) {
        a(bluetoothDevice, t, 1, i, vb2Var);
    }

    @Override // defpackage.od7
    public <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(BluetoothDevice bluetoothDevice, T t, vb2<T> vb2Var) {
        a(bluetoothDevice, t, 0, getBluetoothOption().getTimeoutMs(), vb2Var);
    }

    public <T extends sb2<? extends ar0, ? extends nc2>> void sendRcspCommand(T t, vb2<T> vb2Var) {
        sendCommandAsync(getTargetDevice(), t, getBluetoothOption().getTimeoutMs(), vb2Var);
    }

    public void syncDeviceInfo(qc7<dyf> qc7Var) {
        sendRcspCommand(tb2.buildGetTargetInfoCmdForAll(), new y32("getDeviceInfo", new c(qc7Var), new d()));
    }

    @Override // defpackage.od7
    public void unregisterOnRcspCallback(jnb jnbVar) {
        this.f.removeCallback(jnbVar);
    }

    public a(Context context, vc7 vc7Var, s71 s71Var) {
        this.a = getClass().getSimpleName();
        this.b = (Context) oc2.checkNotNull(context);
        final vc7 vc7Var2 = (vc7) oc2.checkNotNull(vc7Var);
        this.c = vc7Var2;
        configure(s71Var);
        Objects.requireNonNull(vc7Var2);
        this.d = new RcspAuth(context, new RcspAuth.c() { // from class: y7d
            @Override // com.jieli.jl_bt_ota.impl.RcspAuth.c
            public final boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
                return vc7Var2.writeData(bluetoothDevice, bArr);
            }
        }, new C0270a());
        this.e = new q24();
        this.f = new h(null);
        vc7Var2.setOnBtListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, int i) {
        this.f.onConnectStateChange(bluetoothDevice, i);
        if (i != 0) {
            if (i == 1) {
                a(bluetoothDevice);
                return;
            } else if (i != 2) {
                return;
            }
        }
        b(bluetoothDevice);
    }

    private int c(BluetoothDevice bluetoothDevice) {
        if (this.j == null) {
            this.j = new v5f();
        }
        return this.j.getRcspCmdSeq(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (!isDeviceAuthPass(bluetoothDevice)) {
            this.d.handleAuthData(bluetoothDevice, bArr);
            return;
        }
        if (this.i == null) {
            n48.i(this.a, "onReceiveDeviceData", "No data processor.");
            return;
        }
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        jad jadVar = new jad(bluetoothDevice, bArr);
        if (deviceInfo != null && deviceInfo.getSendMtu() > 0) {
            jadVar.setDeviceSendMtu(deviceInfo.getSendMtu());
        }
        this.i.addRecvData(jadVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice) {
        d(bluetoothDevice);
        if (!isDeviceAuthPass(bluetoothDevice)) {
            this.d.stopAuth(bluetoothDevice, false);
            if (this.d.startAuth(bluetoothDevice)) {
                return;
            }
            this.f.onRcspError(bluetoothDevice, q2b.buildError(pw4.N));
            return;
        }
        if (this.i == null) {
            this.i = new w7d(this.c, new e());
        }
        syncDeviceInfo(new f(bluetoothDevice));
    }

    private void a() {
        n48.i(this.a, "releaseDataHandler", "dataHandler : " + this.i);
        if (this.i == null) {
            return;
        }
        this.i.release();
        this.i = null;
    }

    private <T extends sb2<? extends ar0, ? extends nc2>> void a(BluetoothDevice bluetoothDevice, T t, int i, int i2, vb2<T> vb2Var) {
        if (bluetoothDevice == null) {
            bluetoothDevice = getTargetDevice();
        }
        if (bluetoothDevice == null) {
            a(q2b.buildError(pw4.h), (vb2<?>) vb2Var);
            return;
        }
        if (t == null) {
            a(q2b.buildError(4097), (vb2<?>) vb2Var);
            return;
        }
        if (!isDeviceAuthPass(bluetoothDevice)) {
            a(q2b.buildError(pw4.N), (vb2<?>) vb2Var);
            return;
        }
        zc7 zc7Var = this.i;
        if (zc7Var == null) {
            a(q2b.buildError(pw4.h, "No data processor."), (vb2<?>) vb2Var);
            return;
        }
        if (i == 1) {
            t.setOpCodeSn(c(bluetoothDevice));
        }
        qfe<?> qfeVar = new qfe<>(bluetoothDevice, i, t, i2, vb2Var);
        dyf deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null && deviceInfo.getReceiveMtu() > 0) {
            qfeVar.setDeviceReceiveMtu(deviceInfo.getReceiveMtu());
        }
        zc7Var.addSendData(qfeVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(qc7<String> qc7Var) {
        sendRcspCommand(new wr6(), new y32("getMD5", qc7Var, new g()));
    }

    private void a(ep0 ep0Var, vb2<?> vb2Var) {
        if (ep0Var == null) {
            return;
        }
        n48.w(this.a, "cbCommandError", "callback : " + vb2Var + ", " + ep0Var);
        if (vb2Var != null) {
            vb2Var.onErrCode(ep0Var);
        } else {
            this.f.onRcspError(getTargetDevice(), ep0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice, dyf dyfVar) {
        if (bluetoothDevice == null || dyfVar == null) {
            return;
        }
        if (!dyfVar.isMandatoryUpgrade() && (!dyfVar.isSupportReuseSpaceOTA() || dyfVar.getExpandMode() != 3)) {
            this.f.onRcspInit(bluetoothDevice, true);
        } else {
            this.f.onRcspInit(bluetoothDevice, true);
            this.f.onMandatoryUpgrade(bluetoothDevice);
        }
    }
}
