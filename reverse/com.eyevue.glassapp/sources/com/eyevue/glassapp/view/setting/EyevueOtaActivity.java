package com.eyevue.glassapp.view.setting;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.ota.ble.BleManager;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.helper.WifiP2pConnector;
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
import defpackage.q59;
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
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueOtaActivity extends BaseActivity<na> {
    public static final int A1 = 1;
    public static final String r1 = "EyevueOtaActivigy";
    public static final int s1 = 100;
    public static final String t1 = "wifi_download_url";
    public static final String u1 = "ble_download_url";
    public static final String v1 = "version";
    public static final String w1 = "update_content";
    public static final String x1 = "update_type";
    public static final String y1 = "isSuccess";
    public static final int z1 = 2;
    public boolean C;
    public boolean F;
    public boolean H;
    public boolean L;
    public boolean M;
    public r2b N;
    public jrb Q;
    public grb X;
    public ValueAnimator Y;
    public m09 Z;
    public String a;
    public rf4 b;
    public int c;
    public WifiP2pConnector d;
    public String e;
    public String f;
    public sv6 g1;
    public WifiManager h1;
    public String i1;
    public String j1;
    public boolean k1;
    public int l1;
    public boolean m;
    public int m1;
    public boolean n1;
    public boolean o1;
    public final yd1 p1 = new h();
    public ModBleResponse.OnWifiOtaResultListener q1 = new n();

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: com.eyevue.glassapp.view.setting.EyevueOtaActivity$a$a, reason: collision with other inner class name */
        public class C0238a implements com.blankj.utilcode.util.h.f {
            public C0238a() {
            }

            @Override // com.blankj.utilcode.util.h.f
            public void onDenied() {
            }

            @Override // com.blankj.utilcode.util.h.f
            public void onGranted() {
                EyevueOtaActivity.this.showOtaDialog();
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (EyevueOtaActivity.this.L) {
                EyevueOtaActivity.this.finish();
                return;
            }
            if (iv6.h < 50 && !EyevueOtaActivity.this.o1) {
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.showOtaTipDialog(eyevueOtaActivity.getString(R.string.string_system_update_dialog_title), EyevueOtaActivity.this.getString(R.string.string_battery_low_tip));
                return;
            }
            if (EyevueOtaActivity.this.c == 2) {
                if (EyevueOtaActivity.this.h1 != null && !EyevueOtaActivity.this.h1.isWifiEnabled()) {
                    EyevueOtaActivity.this.showOpenWifiDialog();
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    if (gx2.checkSelfPermission(EyevueOtaActivity.this, y6c.p) != 0) {
                        com.blankj.utilcode.util.h.permission(y6c.p).callback(new C0238a()).request();
                        return;
                    }
                } else if (i >= 29 && (!PermissionUtil.isHasLocationPermission(EyevueOtaActivity.this) || !PermissionUtil.checkGpsProviderEnable(EyevueOtaActivity.this))) {
                    EyevueOtaActivity.this.showGPSLocationDialog();
                    return;
                }
            }
            EyevueOtaActivity.this.showOtaDialog();
        }
    }

    public class b extends te4 {
        public final /* synthetic */ String b;

        public b(final String val$finalDeletePath) {
            this.b = val$finalDeletePath;
        }

        @Override // ox8.a
        public void connected(@kya rf4 task, int blockCount, long currentOffset, long totalLength) {
        }

        @Override // ox8.a
        public void progress(@kya rf4 task, long currentOffset, long totalLength) {
            r59.e(EyevueOtaActivity.r1, "下载进度：" + task.getId() + com.blankj.utilcode.util.f.z + task.getUrl() + com.blankj.utilcode.util.f.z + currentOffset + rc4.b + totalLength);
            int progressPercentage = EyevueOtaActivity.this.getProgressPercentage(currentOffset, totalLength);
            if (EyevueOtaActivity.this.k1) {
                progressPercentage /= 2;
            }
            EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
            eyevueOtaActivity.l1 = eyevueOtaActivity.m1 + progressPercentage;
            EyevueOtaActivity eyevueOtaActivity2 = EyevueOtaActivity.this;
            eyevueOtaActivity2.showOtaProgressView(eyevueOtaActivity2.getString(R.string.string_downloading), EyevueOtaActivity.this.l1);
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
            r59.e(EyevueOtaActivity.r1, sb.toString());
            if (!cause.name().equals("COMPLETED")) {
                EyevueOtaActivity.this.C = false;
                boolean zDelete = TextUtils.isEmpty(this.b) ? yi5.delete(this.b) : false;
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
                r59.e(EyevueOtaActivity.r1, sb2.toString());
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.showOtaFailView(eyevueOtaActivity.getString(R.string.string_download_fail));
                return;
            }
            if (EyevueOtaActivity.this.k1 && !task.getUrl().equals(EyevueOtaActivity.this.a)) {
                EyevueOtaActivity eyevueOtaActivity2 = EyevueOtaActivity.this;
                eyevueOtaActivity2.downloadOtaFile(eyevueOtaActivity2.a);
                EyevueOtaActivity.this.m1 = 50;
                return;
            }
            EyevueOtaActivity.this.C = true;
            r59.e(EyevueOtaActivity.r1, "ota下载成功:" + task.getUrl() + "::::" + EyevueOtaActivity.this.c);
            if (EyevueOtaActivity.this.c != 2) {
                if (EyevueOtaActivity.this.c == 1 && EyevueOtaActivity.this.H) {
                    EyevueOtaActivity eyevueOtaActivity3 = EyevueOtaActivity.this;
                    eyevueOtaActivity3.startBleOta(eyevueOtaActivity3.f);
                    return;
                }
                return;
            }
            if (EyevueOtaActivity.this.m) {
                EyevueOtaActivity eyevueOtaActivity4 = EyevueOtaActivity.this;
                eyevueOtaActivity4.startWifiOta(eyevueOtaActivity4.e);
            } else {
                ((na) ((BaseActivity) EyevueOtaActivity.this).binding).M.setText(EyevueOtaActivity.this.getString(R.string.string_wifi_connecting));
                EyevueOtaActivity.this.openWifiOTA();
            }
        }

        @Override // ox8.a
        public void taskStart(@kya rf4 task, @kya ox8.b model) {
        }
    }

    public class c implements grb.c {
        public c() {
        }

        @Override // grb.c
        public void onAgree() {
            if (!TextUtils.isEmpty(EyevueOtaActivity.this.j1)) {
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.showOtaProgressView(eyevueOtaActivity.getString(R.string.string_downloading), 0);
                EyevueOtaActivity eyevueOtaActivity2 = EyevueOtaActivity.this;
                eyevueOtaActivity2.downloadOtaFile(eyevueOtaActivity2.j1);
                return;
            }
            if (TextUtils.isEmpty(EyevueOtaActivity.this.a)) {
                return;
            }
            EyevueOtaActivity eyevueOtaActivity3 = EyevueOtaActivity.this;
            eyevueOtaActivity3.showOtaProgressView(eyevueOtaActivity3.getString(R.string.string_downloading), 0);
            EyevueOtaActivity eyevueOtaActivity4 = EyevueOtaActivity.this;
            eyevueOtaActivity4.downloadOtaFile(eyevueOtaActivity4.a);
        }

        @Override // grb.c
        public void onDisagree() {
        }
    }

    public class d implements jrb.b {
        public d() {
        }

        @Override // jrb.b
        public void onAgree() {
        }
    }

    public class e implements m09.a {
        public e() {
        }

        @Override // m09.a
        public void onOk() {
        }
    }

    public class f implements com.blankj.utilcode.util.h.f {
        public f() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
            r59.e(EyevueOtaActivity.r1, "有权限去:::onDeniedonDeniedonDenied");
            EyevueOtaActivity.this.dismissLocationDialog();
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            r59.e(EyevueOtaActivity.r1, "有权限去:::onGranted");
            EyevueOtaActivity.this.dismissLocationDialog();
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueOtaActivity.this.onBackPressed();
        }
    }

    public class h extends yd1 {

        public class a implements qc7<dyf> {
            public a() {
            }

            @Override // defpackage.qc7
            public void onError(ep0 baseError) {
                if (baseError.getCode() == 0 && baseError.getSubCode() == 0) {
                    dyf deviceInfo = EyevueOtaActivity.this.N.getDeviceInfo();
                    q59.e(EyevueOtaActivity.r1, "正常升级：" + deviceInfo.getVersionCode() + com.blankj.utilcode.util.f.z + deviceInfo.getVersionName() + com.blankj.utilcode.util.f.z + deviceInfo.getProjectCode());
                    EyevueOtaActivity.this.H = true;
                    if (EyevueOtaActivity.this.C) {
                        EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                        eyevueOtaActivity.startBleOta(eyevueOtaActivity.f);
                    }
                }
            }

            @Override // defpackage.qc7
            public void onSuccess(dyf deviceInfo) {
                q59.e(EyevueOtaActivity.r1, "强制升级：" + deviceInfo.getVersionCode() + com.blankj.utilcode.util.f.z + deviceInfo.getVersionName() + com.blankj.utilcode.util.f.z + deviceInfo.getProjectCode());
                EyevueOtaActivity.this.H = true;
                EyevueOtaActivity.this.o1 = true;
                if (EyevueOtaActivity.this.C) {
                    EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                    eyevueOtaActivity.startBleOta(eyevueOtaActivity.f);
                }
            }
        }

        public h() {
        }

        @Override // defpackage.yd1, defpackage.sc7
        public void onConnection(BluetoothDevice device, int status) {
            r59.e(EyevueOtaActivity.r1, "OTA连接状态：" + status + " ，设备mac：" + hv6.b + ":::目标mac" + device.getAddress());
            if (status == 1) {
                if (EyevueOtaActivity.this.N.isOTA()) {
                    return;
                }
                EyevueOtaActivity.this.N.queryMandatoryUpdate(new a());
            } else {
                q59.e(EyevueOtaActivity.r1, "OTA连接状态记录：" + status + "，目标：" + device.getAddress());
            }
        }
    }

    public class i implements td7 {
        public i() {
        }

        @Override // defpackage.td7
        public void onCancelOTA() {
            r59.e(EyevueOtaActivity.r1, "OTA取消");
            EyevueOtaActivity.this.F = false;
            EyevueOtaActivity.this.L = false;
        }

        @Override // defpackage.td7
        public void onError(ep0 error) {
            r59.e(EyevueOtaActivity.r1, "OTA错误：" + error.getMessage() + "::::" + error.getCode() + "::" + error.getSubCode() + ":::" + error.getOpCode());
            if (error.getSubCode() != 16392) {
                EyevueOtaActivity.this.showOtaFailView();
            }
        }

        @Override // defpackage.td7
        public void onNeedReconnect(String addr, boolean isNewReconnectWay) {
            r59.e(EyevueOtaActivity.r1, "需要回连设备：" + addr);
            if (EyevueOtaActivity.this.N.getBluetoothOption().isUseReconnect()) {
                BleManager.getInstance().reconnectDevice(addr, isNewReconnectWay);
            }
        }

        @Override // defpackage.td7
        public void onProgress(int type, float progress) {
            EyevueOtaActivity.this.n1 = true;
            int i = (int) progress;
            if (type == 0) {
                int i2 = EyevueOtaActivity.this.k1 ? EyevueOtaActivity.this.m1 + (i / 4) : i / 2;
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.showOtaProgressView(eyevueOtaActivity.getString(R.string.string_updateing), i2);
            } else {
                if (type != 1 || progress <= 0.0f) {
                    return;
                }
                int i3 = EyevueOtaActivity.this.k1 ? EyevueOtaActivity.this.m1 + 25 + (i / 4) : (i / 2) + 50;
                EyevueOtaActivity eyevueOtaActivity2 = EyevueOtaActivity.this;
                eyevueOtaActivity2.showOtaProgressView(eyevueOtaActivity2.getString(R.string.string_updateing), i3);
            }
        }

        @Override // defpackage.td7
        public void onStartOTA() {
            r59.e(EyevueOtaActivity.r1, "开始BLE OTA");
            EyevueOtaActivity.this.n1 = true;
        }

        @Override // defpackage.td7
        public void onStopOTA() {
            EyevueOtaActivity.this.showOtaSuccessView();
        }
    }

    public class j implements WifiP2pConnector.WifiDirectCallback {
        public j() {
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onDirectWifiConnected() {
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onError(String message) {
            r59.e(EyevueOtaActivity.r1, "wifi连接失败 ota失败::" + message);
            EyevueOtaActivity.this.showOtaFailView();
        }
    }

    public class k implements WifiP2pConnector.WifiDirectCallback {
        public k() {
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onDirectWifiConnected() {
            r59.e(EyevueOtaActivity.r1, "WiFi连接成功");
            EyevueOtaActivity.this.m = true;
            if (EyevueOtaActivity.this.C) {
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.startWifiOta(eyevueOtaActivity.e);
            }
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onError(String message) {
            if (message.equals(WifiP2pConnector.HOTSPOT_OPEN)) {
                ToastUtils.showShort(BaseApplication.getInstance().getString(R.string.string_eyevue_import_media_hotspot_tip));
            }
            r59.e(EyevueOtaActivity.r1, "WiFi连接失败: " + message);
            if (EyevueOtaActivity.this.L || EyevueOtaActivity.this.M) {
                return;
            }
            EyevueOtaActivity.this.m = false;
            r59.e(EyevueOtaActivity.r1, "WiFi连接失败,ota失败::::::___::" + message);
            if (EyevueOtaActivity.this.n1) {
                return;
            }
            EyevueOtaActivity.this.showOtaFailView();
        }
    }

    public class l implements com.eyevue.glassapp.view.setting.b.a {
        public l() {
        }

        @Override // com.eyevue.glassapp.view.setting.b.a
        public void onProgress(long currentBytes, long totalBytes, boolean done) {
            int progressPercentage = EyevueOtaActivity.this.getProgressPercentage(currentBytes, totalBytes);
            Log.i(EyevueOtaActivity.r1, "上传进度：" + currentBytes + rc4.b + totalBytes + ":::::" + progressPercentage);
            if (progressPercentage == 100) {
                EyevueOtaActivity.this.M = true;
                EyevueOtaActivity.this.setWifiOtaResult();
            }
        }
    }

    public class m implements Callback {
        public m() {
        }

        @Override // okhttp3.Callback
        public void onFailure(@kya Call call, @kya IOException e) {
            if (EyevueOtaActivity.this.M) {
                return;
            }
            r59.e(EyevueOtaActivity.r1, "上传失败,ota失败：" + e.getMessage());
            EyevueOtaActivity.this.showOtaFailView();
        }

        @Override // okhttp3.Callback
        public void onResponse(@kya Call call, @kya Response response) throws IOException {
            r59.e(EyevueOtaActivity.r1, "上传成功：");
            EyevueOtaActivity.this.M = true;
            EyevueOtaActivity.this.setWifiOtaResult();
        }
    }

    public class n implements ModBleResponse.OnWifiOtaResultListener {
        public n() {
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiOtaResultListener
        public void onResult(boolean isSuccess) {
            r59.e(EyevueOtaActivity.r1, "wifi回调 ota结果 isSuccess = " + isSuccess);
            if (!isSuccess) {
                r59.e(EyevueOtaActivity.r1, "wifi回调 ota失败");
                EyevueOtaActivity.this.showOtaFailView();
                return;
            }
            ModUtils.sendViaBle().sendIspVersion(EyevueOtaActivity.this.i1);
            if (EyevueOtaActivity.this.d != null) {
                EyevueOtaActivity.this.d.disconnectP2p();
            }
            if (!EyevueOtaActivity.this.k1) {
                EyevueOtaActivity.this.showOtaSuccessView();
                return;
            }
            EyevueOtaActivity.this.c = 1;
            if (EyevueOtaActivity.this.H) {
                EyevueOtaActivity eyevueOtaActivity = EyevueOtaActivity.this;
                eyevueOtaActivity.startBleOta(eyevueOtaActivity.f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLocationDialog() {
        m09 m09Var = this.Z;
        if (m09Var != null) {
            if (m09Var.isShowing()) {
                this.Z.dismiss();
            }
            this.Z = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadOtaFile(String url) {
        String str;
        this.F = true;
        String lastPathSegment = Uri.parse(url).getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            str = "";
        } else if (lastPathSegment.endsWith(".bin")) {
            str = FileUtils.getOtaOutputPath() + rc4.b + lastPathSegment;
            this.e = str;
        } else {
            str = FileUtils.getOtaOutputPath() + rc4.b + lastPathSegment;
            this.f = str;
        }
        rf4 rf4VarBuild = new rf4.a(url, FileUtils.getOtaOutputPath(), lastPathSegment).setMinIntervalMillisCallbackProcess(500).setPriority(10).setReadBufferSize(32768).setFlushBufferSize(131072).setSyncBufferSize(131072).setSyncBufferIntervalMillis(200).setConnectionCount(1).setPassIfAlreadyCompleted(true).build();
        this.b = rf4VarBuild;
        rf4VarBuild.enqueue(new b(str));
    }

    private void initBle() {
        r59.e(r1, "initBle");
        BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
        if (curBluetoothDevice != null) {
            BleManager.getInstance().connectBleDevice(curBluetoothDevice);
        }
    }

    private void initOta() {
        r59.e(r1, "initOta");
        this.N = new r2b(this);
        s71 s71VarCreateDefault = s71.createDefault();
        s21 s21Var = new s21();
        s21Var.setRetryLimit(3);
        s71VarCreateDefault.setBleConnectParam(s21Var);
        r59.e(r1, "ota参数：" + this.N.getBluetoothOption().toString());
        r59.e(r1, "ota222参数：" + s21Var.toString());
        this.N.configure(s71VarCreateDefault);
        this.N.registerBluetoothCallback(this.p1);
    }

    private boolean isActivityAlive() {
        return (isFinishing() || isDestroyed() || getWindow() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$4() {
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        dismissOpenWifiDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaFailView$3(String str) {
        this.L = false;
        this.F = false;
        this.n1 = false;
        this.M = false;
        this.C = false;
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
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
        if (this.c == 2) {
            WifiP2pConnector wifiP2pConnector = this.d;
            if (wifiP2pConnector != null) {
                wifiP2pConnector.disconnectP2p();
            }
            ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_NOT_CLEAR);
        }
        if (!TextUtils.isEmpty(this.j1) && !TextUtils.isEmpty(this.a)) {
            this.k1 = true;
            this.c = 2;
        } else if (!TextUtils.isEmpty(this.j1) || TextUtils.isEmpty(this.a)) {
            this.c = 2;
        } else {
            this.c = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaProgressView$1(int i2, String str) {
        ((na) this.binding).C.setVisibility(0);
        ((na) this.binding).M.setVisibility(0);
        ((na) this.binding).b.setVisibility(8);
        ((na) this.binding).C.setProgress(i2);
        ((na) this.binding).M.setText(str + i2 + bj7.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtaSuccessView$2() {
        this.L = true;
        this.F = false;
        this.n1 = false;
        ((na) this.binding).C.setVisibility(8);
        ((na) this.binding).M.setVisibility(8);
        ((na) this.binding).b.setVisibility(0);
        ((na) this.binding).b.setText(getString(R.string.string_is_new));
        ((na) this.binding).f.setVisibility(0);
        ((na) this.binding).c.setVisibility(8);
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        r59.e(r1, "删除OTA成功文件:" + yi5.delete(this.e) + ":::" + yi5.delete(this.f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start2MinProgressAnimation$0(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        if (iIntValue <= (this.k1 ? 49 : 99)) {
            showOtaProgressView(getString(R.string.string_updateing), iIntValue);
        } else if (this.L) {
            this.Y.cancel();
            showOtaProgressView(getString(R.string.string_updateing), 100);
        }
    }

    private void requestLocationPermission() {
        com.blankj.utilcode.util.h.permission(y6c.H, y6c.I).callback(new f()).request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWifiOtaResult() {
        r59.e(r1, "上传成功 设置监听wifi ota回调结果");
        ModUtils.modBleResponse().setOnWifiOtaResultListener(this.q1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGPSLocationDialog() {
        requestLocationPermission();
        m09 m09Var = new m09(this, new e());
        this.Z = m09Var;
        m09Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOpenWifiDialog() {
        if (this.g1 == null) {
            this.g1 = new sv6(this, new sv6.a() { // from class: wb5
                @Override // sv6.a
                public final void onOk() {
                    this.a.lambda$showOpenWifiDialog$4();
                }
            });
        }
        if (this.g1.isShowing()) {
            return;
        }
        this.g1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaDialog() {
        if (this.X == null) {
            this.X = new grb(this, new c());
        }
        grb grbVar = this.X;
        if (grbVar == null || grbVar.isShowing()) {
            return;
        }
        this.X.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaFailView() {
        showOtaFailView("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaProgressView(final String tip, final int progress) {
        runOnUiThread(new Runnable() { // from class: xb5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaProgressView$1(progress, tip);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaSuccessView() {
        runOnUiThread(new Runnable() { // from class: zb5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaSuccessView$2();
            }
        });
        irb irbVar = new irb();
        irbVar.a = true;
        e0b.defaultCenter().publish(irbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaTipDialog(String tip, String tipContent) {
        if (isActivityAlive()) {
            if (this.Q == null) {
                this.Q = new jrb(this, new d());
            }
            jrb jrbVar = this.Q;
            if (jrbVar == null || jrbVar.isShowing()) {
                return;
            }
            this.Q.setText(tip, tipContent);
            this.Q.show();
        }
    }

    private void start2MinProgressAnimation() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.k1 ? 50 : 100);
        this.Y = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(40000L);
        this.Y.setInterpolator(null);
        this.Y.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ac5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$start2MinProgressAnimation$0(valueAnimator);
            }
        });
        this.Y.start();
    }

    public static void startActivity(Activity context, int code, String bleDownloadUrl, String wifiDownloadUrl, String version, String updateContent) {
        Intent intent = new Intent(context, (Class<?>) EyevueOtaActivity.class);
        intent.putExtra(t1, wifiDownloadUrl);
        intent.putExtra(u1, bleDownloadUrl);
        intent.putExtra("version", version);
        intent.putExtra(w1, updateContent);
        context.startActivityForResult(intent, code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBleOta(String filePath) {
        this.N.getBluetoothOption().setFirmwareFilePath(filePath);
        this.N.startOTA(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startWifiOta(String filePath) {
        File fileByPath = yi5.getFileByPath(filePath);
        if (fileByPath != null && fileByPath.exists()) {
            start2MinProgressAnimation();
            com.eyevue.glassapp.view.setting.a.uploadFile("http://192.168.49.207/?custom=1&cmd=5001&par=1", fileByPath, new l(), new m());
        } else {
            r59.e(r1, "wifi ota文件不存在:::" + filePath);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public na getViewBinding() {
        return na.inflate(getLayoutInflater());
    }

    public void connectWifi(String ssid, String password) {
        this.d.connectToDirectWifi(ssid, password, new k());
    }

    public void dismissOpenWifiDialog() {
        sv6 sv6Var = this.g1;
        if (sv6Var != null) {
            if (sv6Var.isShowing()) {
                this.g1.dismiss();
            }
            this.g1 = null;
        }
    }

    @Override // android.app.Activity
    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(y1, this.L);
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
        this.a = getIntent().getStringExtra(u1);
        this.j1 = getIntent().getStringExtra(t1);
        this.i1 = getIntent().getStringExtra("version");
        String stringExtra = getIntent().getStringExtra(w1);
        r59.e(r1, "bleDownloadUrl = " + this.a);
        if (!TextUtils.isEmpty(this.a)) {
            initOta();
            initBle();
        }
        if (!TextUtils.isEmpty(this.j1) && !TextUtils.isEmpty(this.a)) {
            this.k1 = true;
            this.c = 2;
        } else if (!TextUtils.isEmpty(this.j1) || TextUtils.isEmpty(this.a)) {
            this.c = 2;
        } else {
            this.c = 1;
        }
        this.h1 = (WifiManager) getSystemService("wifi");
        ((na) this.binding).g1.setText(b15.X4 + this.i1);
        ((na) this.binding).L.setText(b15.X4 + this.i1);
        ((na) this.binding).Y.setText(stringExtra);
        ((na) this.binding).X.setText(getString(R.string.string_system_update));
        this.d = new WifiP2pConnector(this);
        ((na) this.binding).b.setOnClickListener(new a());
        ((na) this.binding).e.setOnClickListener(new g());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.F) {
            showOtaTipDialog(getString(R.string.string_updateing), getString(R.string.string_updateing_exit_tip));
        } else {
            finish();
        }
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WifiP2pConnector wifiP2pConnector = this.d;
        if (wifiP2pConnector != null) {
            wifiP2pConnector.disconnectP2p();
            this.d = null;
        }
        r2b r2bVar = this.N;
        if (r2bVar != null) {
            r2bVar.unregisterBluetoothCallback(this.p1);
            BluetoothDevice curBluetoothDevice = ModUtils.bleCore.getCurBluetoothDevice();
            if (curBluetoothDevice != null) {
                r59.e(r1, "断开蓝牙连接");
                this.N.disconnectBluetoothDevice(curBluetoothDevice);
            }
            this.N.release();
        }
        ValueAnimator valueAnimator = this.Y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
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

    public void openWifiOTA() {
        if (f97.isApWifiEnabled(this)) {
            ToastUtils.showShort(BaseApplication.getInstance().getString(R.string.string_eyevue_import_media_hotspot_tip));
            r59.e(r1, "热点打开 ota失败");
            showOtaFailView();
        } else {
            ModUtils.sendViaBle().p2pWifiOta();
            this.d.init();
            this.d.setmCallback(new j());
            ModUtils.modBleResponse().setOnWifiDataListener(new ModBleResponse.OnWifiDataListener() { // from class: bc5
                @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiDataListener
                public final void onWifiData(String str, String str2) {
                    this.a.connectWifi(str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showOtaFailView(final String tip) {
        runOnUiThread(new Runnable() { // from class: yb5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtaFailView$3(tip);
            }
        });
    }
}
