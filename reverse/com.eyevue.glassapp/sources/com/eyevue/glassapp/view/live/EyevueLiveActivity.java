package com.eyevue.glassapp.view.live;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.h;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.helper.WifiP2pConnector;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.view.live.EyevueLiveActivity;
import com.watchfun.base.BaseActivity;
import com.watchfun.base.BaseApplication;
import defpackage.gx2;
import defpackage.iv6;
import defpackage.ka;
import defpackage.otb;
import defpackage.p5f;
import defpackage.sv6;
import defpackage.vy8;
import defpackage.y6c;
import defpackage.zn0;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueLiveActivity extends BaseActivity<ka> implements otb.j {
    public vy8 C;
    public boolean F;
    public boolean H;
    public final String a = "EyevueLiveActivity";
    public WifiP2pConnector b;
    public WifiManager c;
    public sv6 d;
    public LibVLC e;
    public MediaPlayer f;
    public float m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EyevueLiveActivity.this.m = ((ka) ((BaseActivity) EyevueLiveActivity.this).binding).f.getWidth() / ((ka) ((BaseActivity) EyevueLiveActivity.this).binding).f.getHeight();
            EyevueLiveActivity.this.applyVideoTransform(iv6.K ? 0.0f : 270.0f, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((ka) ((BaseActivity) EyevueLiveActivity.this).binding).C.setVisibility(0);
            EyevueLiveActivity.this.requestLiveWithPermission();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueLiveActivity.this.rotation();
        }
    }

    public class d implements WifiP2pConnector.WifiDirectCallback {
        public d() {
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onDirectWifiConnected() {
            com.blankj.utilcode.util.f.e("EyevueLiveActivity", "WiFi连接成功");
            if (EyevueLiveActivity.this.C != null) {
                EyevueLiveActivity.this.C.requestData();
            }
        }

        @Override // com.eyevue.glassapp.helper.WifiP2pConnector.WifiDirectCallback
        public void onError(String message) {
            if (message.equals(WifiP2pConnector.HOTSPOT_OPEN)) {
                ToastUtils.showShort(BaseApplication.getInstance().getString(R.string.string_eyevue_import_media_hotspot_tip));
            }
            ((ka) ((BaseActivity) EyevueLiveActivity.this).binding).b.setVisibility(0);
            ((ka) ((BaseActivity) EyevueLiveActivity.this).binding).F.setVisibility(0);
            EyevueLiveActivity.this.disConnectWifi();
        }
    }

    public class e implements h.f {
        public final /* synthetic */ Runnable a;

        public e(final Runnable val$onGranted) {
            this.a = val$onGranted;
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class f implements h.f {
        public final /* synthetic */ Runnable a;

        public f(final Runnable val$onGranted) {
            this.a = val$onGranted;
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            Runnable runnable;
            if (!PermissionUtil.checkGpsProviderEnable(EyevueLiveActivity.this) || (runnable = this.a) == null) {
                ToastUtils.showShort(R.string.string_open_location_tip);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyVideoTransform(float targetRotation, boolean animate) {
        float fillScaleForRotation = getFillScaleForRotation(targetRotation);
        ((ka) this.binding).e.animate().cancel();
        if (animate) {
            ((ka) this.binding).e.animate().rotation(targetRotation).scaleX(fillScaleForRotation).scaleY(fillScaleForRotation).setDuration(400L).start();
            return;
        }
        ((ka) this.binding).e.setRotation(targetRotation);
        ((ka) this.binding).e.setScaleX(fillScaleForRotation);
        ((ka) this.binding).e.setScaleY(fillScaleForRotation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disConnectWifi() {
        WifiP2pConnector wifiP2pConnector = this.b;
        if (wifiP2pConnector != null) {
            wifiP2pConnector.disconnectP2p();
        }
        ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_NOT_CLEAR);
    }

    private void dismissOpenWifiDialog() {
        sv6 sv6Var = this.d;
        if (sv6Var != null) {
            sv6Var.setOnDismissListener(null);
            if (this.d.isShowing()) {
                this.d.dismiss();
            }
            this.d = null;
        }
    }

    private boolean ensureWifiPermission(Runnable onGranted) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (gx2.checkSelfPermission(this, y6c.p) == 0) {
                return true;
            }
            h.permission(y6c.p).callback(new e(onGranted)).request();
            return false;
        }
        if (i < 29) {
            return true;
        }
        if (!PermissionUtil.isHasLocationPermission(this)) {
            h.permission(y6c.H, y6c.I).callback(new f(onGranted)).request();
            return false;
        }
        if (PermissionUtil.checkGpsProviderEnable(this)) {
            return true;
        }
        ToastUtils.showShort(R.string.string_open_location_tip);
        return false;
    }

    private float getFillScaleForRotation(float rotation) {
        if ((((Math.round(rotation) % 360) + 360) % 360) % 180 == 0) {
            return 1.0f;
        }
        float width = ((ka) this.binding).e.getWidth();
        float height = ((ka) this.binding).e.getHeight();
        if (width == 0.0f || height == 0.0f) {
            return 1.0f;
        }
        return Math.max(width / height, height / width);
    }

    private boolean isWifiEnabled() {
        WifiManager wifiManager = this.c;
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestLiveWithPermission$1() {
        ModUtils.sendViaBle().startLive(Command.Param.LIVE_TYPE_P2P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$2() {
        this.H = true;
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$3(DialogInterface dialogInterface) {
        this.d = null;
        if (this.H || !this.F) {
            return;
        }
        showReconnectState();
    }

    private void playLive() {
        this.e = new LibVLC(this);
        MediaPlayer mediaPlayer = new MediaPlayer(this.e);
        this.f = mediaPlayer;
        mediaPlayer.attachViews(((ka) this.binding).f, null, false, true);
        Media media = new Media(this.e, Uri.parse("rtsp://192.168.49.207/xxx.mov"));
        media.setHWDecoderEnabled(true, false);
        media.addOption(":network-caching=1000");
        media.addOption(":rtsp-tcp");
        media.addOption(":file-caching=1000");
        media.addOption(":live-caching=100");
        media.addOption(":drop-late-frames=true");
        media.addOption(":skip-frames=true");
        this.f.setScale(this.m);
        this.f.setMedia(media);
        this.f.play();
        media.release();
        ((ka) this.binding).C.setVisibility(8);
        ((ka) this.binding).F.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestLiveWithPermission() {
        if (!isWifiEnabled()) {
            this.F = true;
            showOpenWifiDialog();
        } else if (ensureWifiPermission(new Runnable() { // from class: pb5
            @Override // java.lang.Runnable
            public final void run() {
                EyevueLiveActivity.lambda$requestLiveWithPermission$1();
            }
        })) {
            this.F = false;
            ModUtils.sendViaBle().startLive(Command.Param.LIVE_TYPE_P2P);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotation() {
        applyVideoTransform(((ka) this.binding).e.getRotation() + 90.0f, true);
    }

    private void showOpenWifiDialog() {
        if (this.d == null) {
            sv6 sv6Var = new sv6(this, new sv6.a() { // from class: rb5
                @Override // sv6.a
                public final void onOk() {
                    this.a.lambda$showOpenWifiDialog$2();
                }
            });
            this.d = sv6Var;
            sv6Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sb5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.a.lambda$showOpenWifiDialog$3(dialogInterface);
                }
            });
        }
        if (this.d.isShowing()) {
            return;
        }
        this.d.show();
    }

    private void showReconnectState() {
        this.F = false;
        this.H = false;
        ((ka) this.binding).b.setVisibility(0);
        ((ka) this.binding).F.setVisibility(0);
    }

    /* JADX INFO: renamed from: connectWifi, reason: merged with bridge method [inline-methods] */
    public void lambda$connectWifi$0(final String ssid, final String password) {
        if (ensureWifiPermission(new Runnable() { // from class: qb5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$connectWifi$0(ssid, password);
            }
        })) {
            this.b.connectToDirectWifi(ssid, password, new d());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        getWindow().addFlags(128);
        ((ka) this.binding).m.setTitle(getString(R.string.string_live_preview));
        this.C = new vy8(this);
        this.c = (WifiManager) getApplicationContext().getSystemService("wifi");
        this.b = new WifiP2pConnector(this);
        requestLiveWithPermission();
        this.b.init();
        iv6.i = true;
        int iDp2px = getResources().getDisplayMetrics().widthPixels - p5f.dp2px(36.0f);
        ViewGroup.LayoutParams layoutParams = ((ka) this.binding).e.getLayoutParams();
        layoutParams.height = (int) ((iDp2px * 3) / 4.0f);
        ((ka) this.binding).e.setLayoutParams(layoutParams);
        ((ka) this.binding).e.post(new a());
        ModUtils.modBleResponse().setOnWifiDataListener(new ModBleResponse.OnWifiDataListener() { // from class: ob5
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiDataListener
            public final void onWifiData(String str, String str2) {
                this.a.lambda$connectWifi$0(str, str2);
            }
        });
        ((ka) this.binding).b.setOnClickListener(new b());
        ((ka) this.binding).c.setOnClickListener(new c());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
        dismissOpenWifiDialog();
        disConnectWifi();
        MediaPlayer mediaPlayer = this.f;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f.release();
        }
        iv6.i = false;
    }

    @Override // otb.j
    public void onLiveFail(String msg) {
        ((ka) this.binding).b.setVisibility(0);
        ((ka) this.binding).F.setVisibility(0);
        disConnectWifi();
        com.blankj.utilcode.util.f.e("EyevueLiveActivity", "请求直播失败:" + msg);
    }

    @Override // otb.j
    public void onLiveSuccess() {
        com.blankj.utilcode.util.f.e("EyevueLiveActivity", "请求直播成功");
        playLive();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            disConnectWifi();
            iv6.i = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        if (this.F) {
            if (!isWifiEnabled()) {
                this.H = false;
                showOpenWifiDialog();
            } else {
                this.F = false;
                this.H = false;
                requestLiveWithPermission();
            }
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public ka getViewBinding() {
        return ka.inflate(getLayoutInflater());
    }
}
