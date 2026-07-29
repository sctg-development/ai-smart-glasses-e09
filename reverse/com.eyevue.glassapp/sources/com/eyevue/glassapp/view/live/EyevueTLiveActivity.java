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
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.h;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.bluetooth.protocol.Command;
import com.eyevue.glassapp.helper.WifiApConnector;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.view.live.EyevueTLiveActivity;
import com.watchfun.base.BaseActivity;
import defpackage.gx2;
import defpackage.iv6;
import defpackage.ka;
import defpackage.p5f;
import defpackage.sv6;
import defpackage.y6c;
import defpackage.zn0;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueTLiveActivity extends BaseActivity<ka> {
    public static final String F = "EyevueTLiveActivity";
    public static final String H = "rtsp://192.168.169.1/h264";
    public boolean C;
    public WifiApConnector a;
    public WifiManager b;
    public sv6 c;
    public LibVLC d;
    public MediaPlayer e;
    public float f;
    public boolean m;

    public class a implements WifiApConnector.WifiApCallback {
        public a() {
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onApWifiConnected() {
            f.e(EyevueTLiveActivity.F, "T系列直播 AP-WiFi连接成功");
            EyevueTLiveActivity.this.playLive();
        }

        @Override // com.eyevue.glassapp.helper.WifiApConnector.WifiApCallback
        public void onError(String message) {
            f.e(EyevueTLiveActivity.F, "T系列直播 AP-WiFi连接失败: " + message);
            ((ka) ((BaseActivity) EyevueTLiveActivity.this).binding).b.setVisibility(0);
            ((ka) ((BaseActivity) EyevueTLiveActivity.this).binding).F.setVisibility(0);
            EyevueTLiveActivity.this.disconnectWifi();
        }
    }

    public class b implements h.f {
        public final /* synthetic */ Runnable a;

        public b(final Runnable val$onGranted) {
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

    public class c implements h.f {
        public final /* synthetic */ Runnable a;

        public c(final Runnable val$onGranted) {
            this.a = val$onGranted;
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            Runnable runnable;
            if (!PermissionUtil.checkGpsProviderEnable(EyevueTLiveActivity.this) || (runnable = this.a) == null) {
                ToastUtils.showShort(R.string.string_open_location_tip);
            } else {
                runnable.run();
            }
        }
    }

    private void applyVideoTransform(float targetRotation, boolean animate) {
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
    /* JADX INFO: renamed from: connectWifi, reason: merged with bridge method [inline-methods] */
    public void lambda$connectWifi$4(final String ssid, final String password) {
        if (ensureWifiPermission(new Runnable() { // from class: qc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$connectWifi$4(ssid, password);
            }
        })) {
            this.a.connectApwifi(ssid, password, new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectWifi() {
        WifiApConnector wifiApConnector = this.a;
        if (wifiApConnector != null) {
            wifiApConnector.disconnectAp();
        }
        ModUtils.sendViaBle().fileDownloadFinish(Command.Param.WIFI_FILE_DOWNLOAD_FINISH, Command.Param.WIFI_FILE_DOWNLOAD_NOT_CLEAR);
    }

    private void dismissOpenWifiDialog() {
        sv6 sv6Var = this.c;
        if (sv6Var != null) {
            sv6Var.setOnDismissListener(null);
            if (this.c.isShowing()) {
                this.c.dismiss();
            }
            this.c = null;
        }
    }

    private boolean ensureWifiPermission(Runnable onGranted) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (gx2.checkSelfPermission(this, y6c.p) == 0) {
                return true;
            }
            h.permission(y6c.p).callback(new b(onGranted)).request();
            return false;
        }
        if (i < 29) {
            return true;
        }
        if (!PermissionUtil.isHasLocationPermission(this)) {
            h.permission(y6c.H, y6c.I).callback(new c(onGranted)).request();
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
        WifiManager wifiManager = this.b;
        return wifiManager != null && wifiManager.isWifiEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0() {
        this.f = ((ka) this.binding).f.getWidth() / ((ka) this.binding).f.getHeight();
        applyVideoTransform(iv6.K ? 0.0f : 270.0f, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        ((ka) this.binding).C.setVisibility(0);
        requestLiveWithPermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        rotation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestLiveWithPermission$3() {
        ModUtils.sendViaBle().startLive(Command.Param.LIVE_TYPE_AP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$5() {
        this.C = true;
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOpenWifiDialog$6(DialogInterface dialogInterface) {
        this.c = null;
        if (this.C || !this.m) {
            return;
        }
        showReconnectState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playLive() {
        releasePlayer();
        this.d = new LibVLC(this);
        MediaPlayer mediaPlayer = new MediaPlayer(this.d);
        this.e = mediaPlayer;
        mediaPlayer.attachViews(((ka) this.binding).f, null, false, true);
        Media media = new Media(this.d, Uri.parse(H));
        media.setHWDecoderEnabled(true, false);
        media.addOption(":network-caching=1000");
        media.addOption(":rtsp-tcp");
        media.addOption(":file-caching=1000");
        media.addOption(":live-caching=100");
        media.addOption(":drop-late-frames=true");
        media.addOption(":skip-frames=true");
        this.e.setScale(this.f);
        this.e.setMedia(media);
        this.e.play();
        media.release();
        ((ka) this.binding).C.setVisibility(8);
        ((ka) this.binding).F.setVisibility(8);
        ((ka) this.binding).b.setVisibility(8);
    }

    private void releasePlayer() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.e.release();
            this.e = null;
        }
        LibVLC libVLC = this.d;
        if (libVLC != null) {
            libVLC.release();
            this.d = null;
        }
    }

    private void requestLiveWithPermission() {
        if (!isWifiEnabled()) {
            this.m = true;
            showOpenWifiDialog();
        } else if (ensureWifiPermission(new Runnable() { // from class: lc5
            @Override // java.lang.Runnable
            public final void run() {
                EyevueTLiveActivity.lambda$requestLiveWithPermission$3();
            }
        })) {
            this.m = false;
            ModUtils.sendViaBle().startLive(Command.Param.LIVE_TYPE_AP);
        }
    }

    private void rotation() {
        applyVideoTransform(((ka) this.binding).e.getRotation() + 90.0f, true);
    }

    private void showOpenWifiDialog() {
        if (this.c == null) {
            sv6 sv6Var = new sv6(this, new sv6.a() { // from class: jc5
                @Override // sv6.a
                public final void onOk() {
                    this.a.lambda$showOpenWifiDialog$5();
                }
            });
            this.c = sv6Var;
            sv6Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: kc5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.a.lambda$showOpenWifiDialog$6(dialogInterface);
                }
            });
        }
        if (this.c.isShowing()) {
            return;
        }
        this.c.show();
    }

    private void showReconnectState() {
        this.m = false;
        this.C = false;
        ((ka) this.binding).b.setVisibility(0);
        ((ka) this.binding).F.setVisibility(0);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        getWindow().addFlags(128);
        ((ka) this.binding).m.setTitle(getString(R.string.string_live_preview));
        this.b = (WifiManager) getApplicationContext().getSystemService("wifi");
        WifiApConnector wifiApConnector = new WifiApConnector(this);
        this.a = wifiApConnector;
        wifiApConnector.init();
        iv6.i = true;
        int iDp2px = getResources().getDisplayMetrics().widthPixels - p5f.dp2px(36.0f);
        ViewGroup.LayoutParams layoutParams = ((ka) this.binding).e.getLayoutParams();
        layoutParams.height = (int) ((iDp2px * 3) / 4.0f);
        ((ka) this.binding).e.setLayoutParams(layoutParams);
        ((ka) this.binding).e.post(new Runnable() { // from class: mc5
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initView$0();
            }
        });
        ModUtils.modBleResponse().setOnWifiDataListener(new ModBleResponse.OnWifiDataListener() { // from class: nc5
            @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnWifiDataListener
            public final void onWifiData(String str, String str2) {
                this.a.lambda$connectWifi$4(str, str2);
            }
        });
        requestLiveWithPermission();
        ((ka) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: oc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((ka) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: pc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
        dismissOpenWifiDialog();
        disconnectWifi();
        releasePlayer();
        iv6.i = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            disconnectWifi();
            iv6.i = false;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        if (this.m) {
            if (!isWifiEnabled()) {
                this.C = false;
                showOpenWifiDialog();
            } else {
                this.m = false;
                this.C = false;
                requestLiveWithPermission();
            }
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ka getViewBinding() {
        return ka.inflate(getLayoutInflater());
    }
}
