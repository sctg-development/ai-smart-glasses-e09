package com.eyevue.glassapp.view.setting;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.HexConvert;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.ota.ble.BleManager;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.helper.WifiApConnector;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.utils.photo.FileUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.base.BaseApplication;
import defpackage.b15;
import defpackage.bj7;
import defpackage.dyf;
import defpackage.e0b;
import defpackage.ep0;
import defpackage.f97;
import defpackage.grb;
import defpackage.gx2;
import defpackage.hv6;
import defpackage.irb;
import defpackage.iv6;
import defpackage.jrb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m09;
import defpackage.na;
import defpackage.ox8;
import defpackage.pt4;
import defpackage.qc7;
import defpackage.r2b;
import defpackage.r59;
import defpackage.rc4;
import defpackage.rf4;
import defpackage.s21;
import defpackage.s71;
import defpackage.spd;
import defpackage.sv6;
import defpackage.td7;
import defpackage.te4;
import defpackage.y6c;
import defpackage.yd1;
import defpackage.yi5;
import defpackage.zn0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueTOtaActivity extends BaseActivity<na> {
    public static final String A1 = "192.168.169.1";
    public static final int B1 = 5007;
    public static final int C1 = 10000;
    public static final int D1 = 120000;
    public static final byte E1 = -96;
    public static final byte F1 = -95;
    public static final String G1 = "Upgrade_ok";
    public static final String H1 = "Upgrade_err";
    public static final int I1 = 3001;
    public static final String J1 = " [测试]";
    public static final int K1 = 2;
    public static final int L1 = 1;
    public static final String z1 = "EyevueTOtaActivity";
    public boolean C;
    public boolean F;
    public boolean H;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean Q;
    public int X;
    public int Y;
    public boolean Z;
    public String a;
    public String b;
    public String c;
    public rf4 d;
    public int e;
    public String f;
    public boolean g1;
    public boolean h1;
    public String i1;
    public Uri j1;
    public boolean l1;
    public String m;
    public r2b m1;
    public jrb n1;
    public grb o1;
    public m09 p1;
    public sv6 q1;
    public WifiManager r1;
    public WifiApConnector s1;
    public Socket t1;
    public boolean u1;
    public long k1 = -1;
    public Handler v1 = new Handler(Looper.getMainLooper());
    public final yd1 w1 = new d();
    public Runnable x1 = new f();
    public ModBleResponse.OnWifiOtaResultListener y1 = new h();

    public class a implements m09.a {
        public a() {
        }

        @Override // m09.a
        public void onOk() {
        }
    }

    public class b implements com.blankj.utilcode.util.h.f {
        public b() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
            EyevueTOtaActivity.this.dismissLocationDialog();
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            EyevueTOtaActivity.this.dismissLocationDialog();
        }
    }

    public class c implements com.blankj.utilcode.util.h.f {
        public c() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            EyevueTOtaActivity.this.showOtaDialog();
        }
    }

    public class d extends yd1 {

        public class a implements qc7<dyf> {
            public a() {
            }

            @Override // defpackage.qc7
            public void onError(ep0 baseError) {
                r59.e(EyevueTOtaActivity.z1, "正常升级：" + baseError.getMessage() + ":::" + baseError.getCode() + ":::" + baseError.getSubCode());
                if (baseError.getCode() == 0 && baseError.getSubCode() == 0) {
                    dyf deviceInfo = EyevueTOtaActivity.this.m1.getDeviceInfo();
                    r59.e(EyevueTOtaActivity.z1, "正常升级：" + deviceInfo.getVersionCode() + com.blankj.utilcode.util.f.z + deviceInfo.getVersionName() + com.blankj.utilcode.util.f.z + deviceInfo.getProjectCode());
                    EyevueTOtaActivity.this.L = true;
                    if (EyevueTOtaActivity.this.F) {
                        EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
                        eyevueTOtaActivity.startBleOta(eyevueTOtaActivity.m);
                    }
                }
            }

            @Override // defpackage.qc7
            public void onSuccess(dyf deviceInfo) {
                r59.e(EyevueTOtaActivity.z1, "强制升级：" + deviceInfo.getVersionCode() + com.blankj.utilcode.util.f.z + deviceInfo.getVersionName() + com.blankj.utilcode.util.f.z + deviceInfo.getProjectCode());
                EyevueTOtaActivity.this.L = true;
                EyevueTOtaActivity.this.g1 = true;
                if (EyevueTOtaActivity.this.F) {
                    EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
                    eyevueTOtaActivity.startBleOta(eyevueTOtaActivity.m);
                }
            }
        }

        public d() {
        }

        @Override // defpackage.yd1, defpackage.sc7
        public void onConnection(BluetoothDevice device, int status) {
            r59.e(EyevueTOtaActivity.z1, "OTA连接状态：" + status + " ，设备mac：" + hv6.b + ":::目标mac" + device.getAddress());
            if (status == 1 && !EyevueTOtaActivity.this.m1.isOTA()) {
                EyevueTOtaActivity.this.m1.queryMandatoryUpdate(new a());
            }
        }
    }

    public class e implements td7 {
        public e() {
        }

        @Override // defpackage.td7
        public void onCancelOTA() {
            r59.e(EyevueTOtaActivity.z1, "杰里ota，onCancelOTA");
            EyevueTOtaActivity.this.H = false;
            EyevueTOtaActivity.this.M = false;
        }

        @Override // defpackage.td7
        public void onError(ep0 error) {
            r59.e(EyevueTOtaActivity.z1, "OTA错误：" + error.getMessage() + "::::" + error.getCode() + "::" + error.getSubCode() + ":::" + error.getOpCode());
            if (error.getSubCode() != 16392) {
                EyevueTOtaActivity.this.showOtaFailView();
            }
        }

        @Override // defpackage.td7
        public void onNeedReconnect(String addr, boolean isNewReconnectWay) {
            r59.e(EyevueTOtaActivity.z1, "onNeedReconnect:" + addr + "，是否新的方式：" + isNewReconnectWay + "，是否需要回连：" + EyevueTOtaActivity.this.m1.getBluetoothOption().isUseReconnect());
            if (EyevueTOtaActivity.this.m1.getBluetoothOption().isUseReconnect()) {
                BleManager.getInstance().reconnectDevice(addr, isNewReconnectWay);
            }
        }

        @Override // defpackage.td7
        public void onProgress(int type, float progress) {
            EyevueTOtaActivity.this.N = true;
            int i = (int) progress;
            if (type == 0) {
                int i2 = EyevueTOtaActivity.this.Q ? EyevueTOtaActivity.this.Y + (i / 4) : i / 2;
                EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
                eyevueTOtaActivity.showOtaProgressView(eyevueTOtaActivity.getString(R.string.string_updateing), i2);
            } else {
                if (type != 1 || progress <= 0.0f) {
                    return;
                }
                int i3 = EyevueTOtaActivity.this.Q ? EyevueTOtaActivity.this.Y + 25 + (i / 4) : (i / 2) + 50;
                EyevueTOtaActivity eyevueTOtaActivity2 = EyevueTOtaActivity.this;
                eyevueTOtaActivity2.showOtaProgressView(eyevueTOtaActivity2.getString(R.string.string_updateing), i3);
            }
        }

        @Override // defpackage.td7
        public void onStartOTA() {
            r59.e(EyevueTOtaActivity.z1, "杰里ota，onStartOTA");
            EyevueTOtaActivity.this.N = true;
            EyevueTOtaActivity.this.Z = false;
        }

        @Override // defpackage.td7
        public void onStopOTA() {
            EyevueTOtaActivity.this.showOtaSuccessView();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r59.e(EyevueTOtaActivity.z1, "wifi名称返回超时");
            EyevueTOtaActivity.this.showOtaFailView();
        }
    }

    public class g implements WifiApConnector.WifiApCallback {
        public g() {
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onApWifiConnected() {
            EyevueTOtaActivity.this.v1.removeCallbacks(EyevueTOtaActivity.this.x1);
            r59.e(EyevueTOtaActivity.z1, "T系列 AP-WiFi连接成功,isDownloadSuccess：" + EyevueTOtaActivity.this.F);
            EyevueTOtaActivity.this.C = true;
            if (EyevueTOtaActivity.this.F) {
                EyevueTOtaActivity.this.startSelectedWifiOta();
            }
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onError(String message) {
            EyevueTOtaActivity.this.v1.removeCallbacks(EyevueTOtaActivity.this.x1);
            r59.e(EyevueTOtaActivity.z1, "T系列 AP-WiFi连接失败: " + message);
            if (EyevueTOtaActivity.this.M || EyevueTOtaActivity.this.N || EyevueTOtaActivity.this.Z || EyevueTOtaActivity.this.u1) {
                return;
            }
            EyevueTOtaActivity.this.C = false;
            EyevueTOtaActivity.this.showOtaFailView();
        }
    }

    public class h implements ModBleResponse.OnWifiOtaResultListener {
        public h() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiOtaResultListener
        public void onResult(boolean isSuccess) {
            r59.e(EyevueTOtaActivity.z1, "wifi ota结果:" + isSuccess);
            if (isSuccess) {
                EyevueTOtaActivity.this.onWifiOtaSuccess();
            } else {
                EyevueTOtaActivity.this.showOtaFailView();
            }
        }
    }

    public class i extends te4 {
        public final /* synthetic */ String b;

        public i(final String val$finalDeletePath) {
            this.b = val$finalDeletePath;
        }

        @Override // ox8.a
        public void connected(@kya rf4 task, int blockCount, long currentOffset, long totalLength) {
        }

        @Override // ox8.a
        public void progress(@kya rf4 task, long currentOffset, long totalLength) {
            int progressPercentage = EyevueTOtaActivity.this.getProgressPercentage(currentOffset, totalLength);
            if (EyevueTOtaActivity.this.Q) {
                progressPercentage /= 2;
            }
            EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
            eyevueTOtaActivity.X = eyevueTOtaActivity.Y + progressPercentage;
            EyevueTOtaActivity eyevueTOtaActivity2 = EyevueTOtaActivity.this;
            eyevueTOtaActivity2.showOtaProgressView(eyevueTOtaActivity2.getString(R.string.string_downloading), EyevueTOtaActivity.this.X);
        }

        @Override // ox8.a
        public void retry(@kya rf4 task, @kya spd cause) {
        }

        @Override // ox8.a
        public void taskEnd(@kya rf4 task, @kya pt4 cause, @l1b Exception realCause, @kya ox8.b model) {
            StringBuilder sb = new StringBuilder();
            sb.append("下载结果：");
            sb.append(task.getId());
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(task.getUrl());
            sb.append(com.blankj.utilcode.util.f.z);
            sb.append(cause.name());
            sb.append(":::");
            sb.append(realCause == null ? "" : realCause.getMessage());
            r59.e(EyevueTOtaActivity.z1, sb.toString());
            if (cause != pt4.COMPLETED) {
                EyevueTOtaActivity.this.F = false;
                boolean zDelete = TextUtils.isEmpty(this.b) ? false : yi5.delete(this.b);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ota下载失败：");
                sb2.append(task.getId());
                sb2.append(com.blankj.utilcode.util.f.z);
                sb2.append(task.getUrl());
                sb2.append(com.blankj.utilcode.util.f.z);
                sb2.append(cause.name());
                sb2.append(":::");
                sb2.append(realCause != null ? realCause.getMessage() : "");
                sb2.append(":::删除失败文件:");
                sb2.append(zDelete);
                r59.e(EyevueTOtaActivity.z1, sb2.toString());
                EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
                eyevueTOtaActivity.showOtaFailView(eyevueTOtaActivity.getString(R.string.string_download_fail));
                return;
            }
            if (EyevueTOtaActivity.this.Q && !task.getUrl().equals(EyevueTOtaActivity.this.a)) {
                EyevueTOtaActivity.this.Y = 50;
                EyevueTOtaActivity eyevueTOtaActivity2 = EyevueTOtaActivity.this;
                eyevueTOtaActivity2.downloadOtaFile(eyevueTOtaActivity2.a);
                return;
            }
            EyevueTOtaActivity.this.F = true;
            if (EyevueTOtaActivity.this.e != 2) {
                if (EyevueTOtaActivity.this.e == 1 && EyevueTOtaActivity.this.L) {
                    EyevueTOtaActivity eyevueTOtaActivity3 = EyevueTOtaActivity.this;
                    eyevueTOtaActivity3.startBleOta(eyevueTOtaActivity3.m);
                    return;
                }
                return;
            }
            if (EyevueTOtaActivity.this.C) {
                EyevueTOtaActivity eyevueTOtaActivity4 = EyevueTOtaActivity.this;
                eyevueTOtaActivity4.startWifiOta(eyevueTOtaActivity4.f);
            } else {
                ((na) ((BaseActivity) EyevueTOtaActivity.this).binding).M.setText(EyevueTOtaActivity.this.getString(R.string.string_wifi_connecting));
                EyevueTOtaActivity.this.openWifiOTA();
            }
        }

        @Override // ox8.a
        public void taskStart(@kya rf4 task, @kya ox8.b model) {
        }
    }

    public class j implements grb.c {
        public j() {
        }

        @Override // grb.c
        public void onAgree() {
            EyevueTOtaActivity.this.Y = 0;
            EyevueTOtaActivity.this.X = 0;
            if (!TextUtils.isEmpty(EyevueTOtaActivity.this.b)) {
                EyevueTOtaActivity eyevueTOtaActivity = EyevueTOtaActivity.this;
                eyevueTOtaActivity.showOtaProgressView(eyevueTOtaActivity.getString(R.string.string_downloading), 0);
                EyevueTOtaActivity eyevueTOtaActivity2 = EyevueTOtaActivity.this;
                eyevueTOtaActivity2.downloadOtaFile(eyevueTOtaActivity2.b);
                return;
            }
            if (TextUtils.isEmpty(EyevueTOtaActivity.this.a)) {
                return;
            }
            EyevueTOtaActivity eyevueTOtaActivity3 = EyevueTOtaActivity.this;
            eyevueTOtaActivity3.showOtaProgressView(eyevueTOtaActivity3.getString(R.string.string_downloading), 0);
            EyevueTOtaActivity eyevueTOtaActivity4 = EyevueTOtaActivity.this;
            eyevueTOtaActivity4.downloadOtaFile(eyevueTOtaActivity4.a);
        }

        @Override // grb.c
        public void onDisagree() {
        }
    }

    public class k implements jrb.b {
        public k() {
        }

        @Override // jrb.b
        public void onAgree() {
        }
    }

    private byte[] buildFileSizePacket(long fileLength) {
        byte[] bArr = new byte[20];
        for (int i2 = 16; i2 < 20; i2++) {
            bArr[i2] = (byte) (255 & fileLength);
            fileLength >>= 8;
        }
        return bArr;
    }

    private void closeCurrentSocket() {
        Socket socket = this.t1;
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException e2) {
                r59.e(z1, "关闭OTA socket失败: " + e2.getMessage());
            }
            this.t1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectWifi(String ssid, String password) {
        this.s1.connectApwifi(ssid, password, new g());
    }

    private void disconnectApWifi() {
        this.C = false;
        WifiApConnector wifiApConnector = this.s1;
        if (wifiApConnector != null) {
            wifiApConnector.disconnectAp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLocationDialog() {
        m09 m09Var = this.p1;
        if (m09Var != null) {
            if (m09Var.isShowing()) {
                this.p1.dismiss();
            }
            this.p1 = null;
        }
    }

    private void dismissOpenWifiDialog() {
        sv6 sv6Var = this.q1;
        if (sv6Var != null) {
            if (sv6Var.isShowing()) {
                this.q1.dismiss();
            }
            this.q1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadOtaFile(String url) {
        String str;
        this.H = true;
        String lastPathSegment = Uri.parse(url).getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            str = "";
        } else if (lastPathSegment.endsWith(".bin")) {
            str = FileUtils.getOtaOutputPath() + rc4.b + lastPathSegment;
            this.f = str;
            this.l1 = true;
        } else {
            str = FileUtils.getOtaOutputPath() + rc4.b + lastPathSegment;
            this.m = str;
        }
        rf4 rf4VarBuild = new rf4.a(url, FileUtils.getOtaOutputPath(), lastPathSegment).setMinIntervalMillisCallbackProcess(500).setPriority(10).setReadBufferSize(32768).setFlushBufferSize(131072).setSyncBufferSize(131072).setSyncBufferIntervalMillis(200).setConnectionCount(1).setPassIfAlreadyCompleted(true).build();
        this.d = rf4VarBuild;
        rf4VarBuild.enqueue(new i(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: executeTcpWifiOta, reason: merged with bridge method [inline-methods] */
    public void lambda$startWifiOta$2(File file) {
        try {
            try {
                Socket socket = new Socket();
                try {
                    this.t1 = socket;
                    socket.connect(new InetSocketAddress(A1, B1), 10000);
                    socket.setSoTimeout(D1);
                    OutputStream outputStream = socket.getOutputStream();
                    InputStream inputStream = socket.getInputStream();
                    outputStream.write(-96);
                    outputStream.flush();
                    waitHandshakeAck(inputStream);
                    byte[] bArrBuildFileSizePacket = buildFileSizePacket(file.length());
                    r59.e(z1, "文件上传大小：" + HexConvert.byte2HexStr(bArrBuildFileSizePacket) + "::" + file.getAbsolutePath());
                    outputStream.write(bArrBuildFileSizePacket);
                    outputStream.flush();
                    uploadOtaFile(file, outputStream);
                    String strWaitUpgradeResult = waitUpgradeResult(inputStream);
                    r59.e(z1, "T系列 OTA返回结果: " + strWaitUpgradeResult);
                    if (strWaitUpgradeResult.contains(H1)) {
                        r59.e(z1, "T系列 OTA失败返回: " + strWaitUpgradeResult);
                        showOtaFailView();
                    } else if (strWaitUpgradeResult.contains(G1)) {
                        this.u1 = true;
                        r59.e(z1, "T系列 OTA上传完成，等待BLE回调确认最终结果");
                    }
                    socket.close();
                    closeCurrentSocket();
                } catch (Throwable th) {
                    try {
                        socket.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                r59.e(z1, "T系列 OTA异常: " + e2.getMessage());
                showOtaFailView();
            }
        } catch (Throwable th3) {
            closeCurrentSocket();
            throw th3;
        }
    }

    private int getWifiOtaEndProgress() {
        return this.Q ? 50 : 100;
    }

    private int getWifiOtaStartProgress() {
        return 25;
    }

    private void handleSelectedTestWifiFile(@kya Intent data) throws Throwable {
        Uri data2 = data.getData();
        if (data2 == null) {
            ToastUtils.showShort("选择测试文件失败");
            return;
        }
        try {
            getContentResolver().takePersistableUriPermission(data2, data.getFlags() & 3);
        } catch (Exception e2) {
            r59.e(z1, "持久化测试文件权限失败: " + e2.getMessage());
        }
        try {
            this.j1 = data2;
            long jResolveUriFileSize = resolveUriFileSize(data2);
            this.k1 = jResolveUriFileSize;
            if (jResolveUriFileSize <= 0) {
                throw new IOException("测试文件大小无效");
            }
            String strQueryDisplayName = queryDisplayName(data2);
            this.i1 = strQueryDisplayName;
            if (TextUtils.isEmpty(strQueryDisplayName)) {
                this.i1 = "wifi_ota_test.bin";
            }
            this.f = null;
            this.l1 = false;
            this.h1 = true;
            this.e = 2;
            updateTestModeUi(null);
            ToastUtils.showShort("已选择WiFi OTA测试文件");
        } catch (Exception e3) {
            r59.e(z1, "读取测试OTA文件失败: " + e3.getMessage());
            ToastUtils.showShort("选择测试文件失败");
        }
    }

    private void initBle() {
        BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
        if (curBluetoothDevice != null) {
            BleManager.getInstance().connectBleDevice(curBluetoothDevice);
        }
    }

    private void initOta() {
        this.m1 = new r2b(this);
        s71 s71VarCreateDefault = s71.createDefault();
        s21 s21Var = new s21();
        s21Var.setRetryLimit(3);
        s71VarCreateDefault.setBleConnectParam(s21Var);
        r59.e(z1, "ota参数：" + this.m1.getBluetoothOption().toString());
        r59.e(z1, "ota222参数：" + s21Var.toString());
        this.m1.configure(s71VarCreateDefault);
        this.m1.registerBluetoothCallback(this.w1);
    }

    private boolean isActivityAlive() {
        return (isFinishing() || isDestroyed() || getWindow() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (this.M) {
            finish();
            return;
        }
        if (iv6.h < 50 && !this.g1) {
            showOtaTipDialog(getString(R.string.string_system_update_dialog_title), getString(R.string.string_battery_low_tip));
            return;
        }
        if (this.e == 2) {
            WifiManager wifiManager = this.r1;
            if (wifiManager != null && !wifiManager.isWifiEnabled()) {
                showOpenWifiDialog();
                return;
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 33) {
                if (gx2.checkSelfPermission(this, y6c.p) != 0) {
                    com.blankj.utilcode.util.h.permission(y6c.p).callback(new c()).request();
                    return;
                }
            } else if (i2 >= 29 && (!PermissionUtil.isHasLocationPermission(this) || !PermissionUtil.checkGpsProviderEnable(this))) {
                showGPSLocationDialog();
                return;
            }
        }
        if (!this.h1) {
            showOtaDialog();
        } else {
            if (this.j1 == null) {
                ToastUtils.showShort("请先选择本地WiFi OTA测试文件");
                return;
            }
            this.Q = !TextUtils.isEmpty(this.a);
            this.e = 2;
            startLocalWifiTestUpgrade();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onWifiOtaSuccess$4() {
        showOtaProgressView(getString(R.string.string_updateing), getWifiOtaEndProgress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$8() {
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        dismissOpenWifiDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaFailView$7(String str) {
        this.M = false;
        this.H = false;
        this.N = false;
        this.F = false;
        this.u1 = false;
        if (TextUtils.isEmpty(str)) {
            showOtaTipDialog(getString(R.string.string_system_update_fail), getString(R.string.string_system_update_fail_tip));
        } else {
            showOtaTipDialog(getString(R.string.string_system_update_fail), str);
        }
        ((na) this.binding).C.setVisibility(8);
        ((na) this.binding).M.setVisibility(8);
        ((na) this.binding).b.setVisibility(0);
        ((na) this.binding).b.setText(getString(R.string.eyevue_click_update));
        ((na) this.binding).C.setProgress(0);
        ((na) this.binding).M.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaProgressView$5(int i2, String str) {
        ((na) this.binding).C.setVisibility(0);
        ((na) this.binding).M.setVisibility(0);
        ((na) this.binding).b.setVisibility(8);
        ((na) this.binding).C.setProgress(i2);
        ((na) this.binding).M.setText(str + i2 + bj7.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaSuccessView$6() {
        this.M = true;
        boolean zDelete = false;
        this.H = false;
        this.N = false;
        ((na) this.binding).C.setVisibility(8);
        ((na) this.binding).M.setVisibility(8);
        ((na) this.binding).b.setVisibility(0);
        ((na) this.binding).b.setText(getString(R.string.string_is_new));
        ((na) this.binding).f.setVisibility(0);
        ((na) this.binding).c.setVisibility(8);
        if (this.l1 && !TextUtils.isEmpty(this.f)) {
            zDelete = yi5.delete(this.f);
        }
        r59.e(z1, "删除OTA成功文件:" + zDelete + ":::" + yi5.delete(this.m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startSelectedWifiOta$3() {
        executeTcpWifiOta(this.j1, this.i1, this.k1);
    }

    private int mapWifiOtaProgress(int progress) {
        return getWifiOtaStartProgress() + ((progress * (this.Q ? 25 : 50)) / 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWifiOtaSuccess() {
        runOnUiThread(new Runnable() { // from class: zc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onWifiOtaSuccess$4();
            }
        });
        ModUtils.sendViaBle().sendIspVersion(this.c);
        if (this.Q) {
            this.e = 1;
            this.Z = true;
        }
        disconnectApWifi();
        if (!this.Q) {
            showOtaSuccessView();
        } else if (this.L) {
            startBleOta(this.m);
        }
    }

    private void openTestWifiFilePicker() {
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.addFlags(65);
        startActivityForResult(Intent.createChooser(intent, "选择WiFi OTA测试文件"), 3001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openWifiOTA() {
        if (f97.isApWifiEnabled(this)) {
            ToastUtils.showShort(BaseApplication.getInstance().getString(R.string.string_eyevue_import_media_hotspot_tip));
            showOtaFailView();
            return;
        }
        this.s1.init();
        ModUtils.modBleResponse().setOnWifiDataListener(new ModBleResponse.OnWifiDataListener() { // from class: wc5
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiDataListener
            public final void onWifiData(String str, String str2) {
                this.a.connectWifi(str, str2);
            }
        });
        ModUtils.sendViaBle().apWifiOta();
        this.v1.removeCallbacks(this.x1);
        this.v1.postDelayed(this.x1, 150000L);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [android.database.Cursor] */
    private String queryDisplayName(Uri uri) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        int columnIndex;
        try {
            try {
                cursorQuery = getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0) {
                            String string = cursorQuery.getString(columnIndex);
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r59.e(z1, "读取文件名失败: " + e.getMessage());
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
                if (uri != 0) {
                    uri.close();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            uri = 0;
            if (uri != 0) {
                uri.close();
            }
            throw th;
        }
        return null;
    }

    private long queryFileSize(Uri uri) {
        int columnIndex;
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_size")) >= 0 && !cursorQuery.isNull(columnIndex)) {
                    long j2 = cursorQuery.getLong(columnIndex);
                    cursorQuery.close();
                    return j2;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = getContentResolver().openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            if (assetFileDescriptorOpenAssetFileDescriptor.getLength() > 0) {
                                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                                return length;
                            }
                        } catch (Throwable th) {
                            try {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        return -1L;
                    }
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                    return -1L;
                } catch (Exception e2) {
                    r59.e(z1, "读取文件描述符大小失败: " + e2.getMessage());
                    return -1L;
                }
            } catch (Exception e3) {
                r59.e(z1, "读取文件大小失败: " + e3.getMessage());
                if (cursorQuery != null) {
                }
            }
        } catch (Throwable th3) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th3;
        }
    }

    private void requestLocationPermission() {
        com.blankj.utilcode.util.h.permission(y6c.H, y6c.I).callback(new b()).request();
    }

    private long resolveUriFileSize(Uri uri) throws IOException {
        long jQueryFileSize = queryFileSize(uri);
        long j2 = 0;
        if (jQueryFileSize > 0) {
            return jQueryFileSize;
        }
        byte[] bArr = new byte[8192];
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        try {
            if (inputStreamOpenInputStream == null) {
                throw new IOException("无法读取所选文件");
            }
            while (true) {
                int i2 = inputStreamOpenInputStream.read(bArr);
                if (i2 == -1) {
                    inputStreamOpenInputStream.close();
                    return j2;
                }
                j2 += (long) i2;
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void showGPSLocationDialog() {
        requestLocationPermission();
        m09 m09Var = new m09(this, new a());
        this.p1 = m09Var;
        m09Var.show();
    }

    private void showOpenWifiDialog() {
        if (this.q1 == null) {
            this.q1 = new sv6(this, new sv6.a() { // from class: ad5
                @Override // sv6.a
                public final void onOk() {
                    this.a.lambda$showOpenWifiDialog$8();
                }
            });
        }
        if (this.q1.isShowing()) {
            return;
        }
        this.q1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaDialog() {
        if (this.o1 == null) {
            this.o1 = new grb(this, new j());
        }
        grb grbVar = this.o1;
        if (grbVar == null || grbVar.isShowing()) {
            return;
        }
        this.o1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaFailView() {
        showOtaFailView("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaProgressView(final String tip, final int progress) {
        runOnUiThread(new Runnable() { // from class: rc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaProgressView$5(progress, tip);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaSuccessView() {
        runOnUiThread(new Runnable() { // from class: sc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaSuccessView$6();
            }
        });
        irb irbVar = new irb();
        irbVar.a = true;
        e0b.defaultCenter().publish(irbVar);
    }

    private void showOtaTipDialog(String tip, String tipContent) {
        if (isActivityAlive()) {
            if (this.n1 == null) {
                this.n1 = new jrb(this, new k());
            }
            jrb jrbVar = this.n1;
            if (jrbVar == null || jrbVar.isShowing()) {
                return;
            }
            this.n1.setText(tip, tipContent);
            this.n1.show();
        }
    }

    public static void startActivity(Activity context, int code, String bleDownloadUrl, String wifiDownloadUrl, String version, String updateContent) {
        Intent intent = new Intent(context, (Class<?>) EyevueTOtaActivity.class);
        intent.putExtra(EyevueOtaActivity.t1, wifiDownloadUrl);
        intent.putExtra(EyevueOtaActivity.u1, bleDownloadUrl);
        intent.putExtra("version", version);
        intent.putExtra(EyevueOtaActivity.w1, updateContent);
        context.startActivityForResult(intent, code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBleOta(String filePath) {
        this.m1.getBluetoothOption().setFirmwareFilePath(filePath);
        this.m1.startOTA(new e());
    }

    private void startLocalWifiTestUpgrade() {
        this.F = true;
        showOtaProgressView(getString(R.string.string_wifi_connecting), 0);
        if (this.C) {
            startSelectedWifiOta();
        } else {
            openWifiOTA();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSelectedWifiOta() {
        if (!this.h1 || this.j1 == null) {
            startWifiOta(this.f);
        } else if (this.k1 <= 0) {
            r59.e(z1, "测试OTA文件大小无效");
            showOtaFailView();
        } else {
            showOtaProgressView(getString(R.string.string_updateing), getWifiOtaStartProgress());
            new Thread(new Runnable() { // from class: vc5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startSelectedWifiOta$3();
                }
            }, "t-ota-tcp").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWifiOta(String filePath) {
        final File fileByPath = yi5.getFileByPath(filePath);
        if (fileByPath != null && fileByPath.exists()) {
            showOtaProgressView(getString(R.string.string_updateing), getWifiOtaStartProgress());
            new Thread(new Runnable() { // from class: tc5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startWifiOta$2(fileByPath);
                }
            }, "t-ota-tcp").start();
            return;
        }
        r59.e(z1, "wifi ota文件不存在:::" + filePath);
        showOtaFailView();
    }

    private void updateTestModeUi(@l1b String defaultUpdateContent) {
        if (!this.h1) {
            ((na) this.binding).X.setText(getString(R.string.string_system_update));
            ((na) this.binding).Z.setText(getString(R.string.string_system_update_content));
            if (TextUtils.isEmpty(defaultUpdateContent)) {
                ((na) this.binding).Y.setText("点击上方版本区域选择本地WiFi OTA测试文件");
            } else {
                ((na) this.binding).Y.setText(defaultUpdateContent);
            }
            ((na) this.binding).b.setText(getString(R.string.eyevue_click_update));
            ((na) this.binding).N.setText("点击这里选择本地WiFi OTA文件");
            return;
        }
        ((na) this.binding).X.setText(getString(R.string.string_system_update) + J1);
        ((na) this.binding).Z.setText("测试内容:");
        ((na) this.binding).Y.setText("已启用本地WiFi OTA测试\n测试文件: " + this.i1 + "\n点击底部按钮后将直接使用本地文件升级。");
        ((na) this.binding).b.setText("开始测试升级");
        ((na) this.binding).N.setText("测试文件: " + this.i1);
    }

    private void uploadOtaFile(File file, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        long length = file.length();
        r59.e(z1, "开始文件上传");
        FileInputStream fileInputStream = new FileInputStream(file);
        long j2 = 0;
        while (true) {
            try {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    outputStream.flush();
                    fileInputStream.close();
                    r59.e(z1, "结束文件上传，设置监听 wifi ota结果监听");
                    ModUtils.modBleResponse().setOnWifiOtaResultListener(this.y1);
                    return;
                }
                outputStream.write(bArr, 0, i2);
                j2 += (long) i2;
                showOtaProgressView(getString(R.string.string_updateing), mapWifiOtaProgress(getProgressPercentage(j2, length)));
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void waitHandshakeAck(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[32];
        int i2 = inputStream.read(bArr);
        r59.e(z1, "收到回复：" + HexConvert.byte2HexStr(bArr));
        if (i2 <= 0 || bArr[0] != -95) {
            throw new IOException("未收到设备握手响应");
        }
    }

    private String waitUpgradeResult(InputStream inputStream) throws IOException {
        String string;
        StringBuilder sb = new StringBuilder();
        byte[] bArr = new byte[128];
        do {
            int i2 = inputStream.read(bArr);
            if (i2 <= 0) {
                throw new IOException("未收到升级结果");
            }
            sb.append(new String(bArr, 0, i2, StandardCharsets.UTF_8));
            string = sb.toString();
            if (string.contains(G1)) {
                break;
            }
        } while (!string.contains(H1));
        return string;
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public na getViewBinding() {
        return na.inflate(getLayoutInflater());
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(EyevueOtaActivity.y1, this.M);
        setResult(-1, intent);
        super.finish();
    }

    public int getProgressPercentage(long currentOffset, long totalLength) {
        if (totalLength <= 0) {
            return 0;
        }
        if (currentOffset >= totalLength) {
            return 100;
        }
        if (currentOffset < 0) {
            return 0;
        }
        return (int) ((currentOffset * 100) / totalLength);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        if (!TextUtils.isEmpty(hv6.b) && ModUtils.bleCore.isConnected()) {
            ModUtils.sendViaBle().getDevicePower();
        }
        this.a = getIntent().getStringExtra(EyevueOtaActivity.u1);
        this.b = getIntent().getStringExtra(EyevueOtaActivity.t1);
        this.c = getIntent().getStringExtra("version");
        String stringExtra = getIntent().getStringExtra(EyevueOtaActivity.w1);
        if (!TextUtils.isEmpty(this.a)) {
            initOta();
            initBle();
        }
        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.a)) {
            this.Q = true;
            this.e = 2;
        } else if (!TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.a)) {
            this.e = 2;
        } else {
            this.e = 1;
        }
        this.r1 = (WifiManager) getSystemService("wifi");
        this.s1 = new WifiApConnector(this);
        ((na) this.binding).g1.setText(b15.X4 + this.c);
        ((na) this.binding).L.setText(b15.X4 + this.c);
        ((na) this.binding).Y.setText(stringExtra);
        ((na) this.binding).X.setText(getString(R.string.string_system_update));
        ((na) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: xc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((na) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: yc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @l1b Intent data) throws Throwable {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 3001 || resultCode != -1 || data == null || data.getData() == null) {
            return;
        }
        handleSelectedTestWifiFile(data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.H) {
            showOtaTipDialog(getString(R.string.string_updateing), getString(R.string.string_updateing_exit_tip));
        } else {
            finish();
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        disconnectApWifi();
        closeCurrentSocket();
        r2b r2bVar = this.m1;
        if (r2bVar != null) {
            r2bVar.unregisterBluetoothCallback(this.w1);
            BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
            if (curBluetoothDevice != null) {
                this.m1.disconnectBluetoothDevice(curBluetoothDevice);
            }
            this.m1.release();
        }
        ModUtils.modBleResponse().setOnWifiOtaResultListener(null);
        BleManager.getInstance().destroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaFailView(final String tip) {
        runOnUiThread(new Runnable() { // from class: uc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaFailView$7(tip);
            }
        });
        if (this.e == 2) {
            ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_NOT_CLEAR);
        }
        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.a)) {
            this.Q = true;
            this.e = 2;
        } else if (!TextUtils.isEmpty(this.b) || TextUtils.isEmpty(this.a)) {
            this.e = 2;
        } else {
            this.e = 1;
        }
        disconnectApWifi();
        closeCurrentSocket();
    }

    private void uploadOtaFile(Uri fileUri, long totalBytes, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        r59.e(z1, "开始文件上传");
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(fileUri);
        try {
            if (inputStreamOpenInputStream == null) {
                throw new IOException("无法读取所选文件");
            }
            long j2 = 0;
            while (true) {
                int i2 = inputStreamOpenInputStream.read(bArr);
                if (i2 != -1) {
                    outputStream.write(bArr, 0, i2);
                    j2 += (long) i2;
                    showOtaProgressView(getString(R.string.string_updateing), mapWifiOtaProgress(getProgressPercentage(j2, totalBytes)));
                } else {
                    outputStream.flush();
                    inputStreamOpenInputStream.close();
                    r59.e(z1, "结束文件上传");
                    return;
                }
            }
        } catch (Throwable th) {
            if (inputStreamOpenInputStream != null) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void executeTcpWifiOta(Uri fileUri, String fileName, long fileSize) {
        try {
            try {
                Socket socket = new Socket();
                try {
                    this.t1 = socket;
                    socket.connect(new InetSocketAddress(A1, B1), 10000);
                    socket.setSoTimeout(D1);
                    OutputStream outputStream = socket.getOutputStream();
                    InputStream inputStream = socket.getInputStream();
                    outputStream.write(-96);
                    outputStream.flush();
                    waitHandshakeAck(inputStream);
                    byte[] bArrBuildFileSizePacket = buildFileSizePacket(fileSize);
                    r59.e(z1, "文件上传大小：" + HexConvert.byte2HexStr(bArrBuildFileSizePacket) + "::" + fileName + "::" + fileUri + "::::" + this.k1);
                    outputStream.write(bArrBuildFileSizePacket);
                    outputStream.flush();
                    uploadOtaFile(fileUri, fileSize, outputStream);
                    String strWaitUpgradeResult = waitUpgradeResult(inputStream);
                    StringBuilder sb = new StringBuilder();
                    sb.append("T系列 OTA返回结果: ");
                    sb.append(strWaitUpgradeResult);
                    r59.e(z1, sb.toString());
                    if (strWaitUpgradeResult.contains(H1)) {
                        r59.e(z1, "T系列 OTA失败返回: " + strWaitUpgradeResult);
                        showOtaFailView();
                    } else if (strWaitUpgradeResult.contains(G1)) {
                        this.u1 = true;
                        r59.e(z1, "T系列 OTA上传完成，等待BLE回调确认最终结果");
                    }
                    socket.close();
                    closeCurrentSocket();
                } catch (Throwable th) {
                    try {
                        socket.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                r59.e(z1, "T系列 OTA异常: " + e2.getMessage());
                showOtaFailView();
            }
        } catch (Throwable th3) {
            closeCurrentSocket();
            throw th3;
        }
    }
}
