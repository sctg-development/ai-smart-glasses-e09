package com.eyevue.glassapp.base;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.j;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.f;
import com.eyevue.common.R;
import com.eyevue.common.presenter.trans.GptAiTextToAudioPresenter;
import com.eyevue.glassapp.helper.MusicPlayerManager;
import com.watchfun.base.BaseApplication;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.manager.WakeLockManager;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.HeaderUtils;
import com.watchfun.translatewebsocket.AsrNewActionMode;
import com.watchfun.translatewebsocket.BaseNewWebSocketManager;
import com.watchfun.translatewebsocket.strategy.WebSocketManagerStrategy;
import defpackage.dpg;
import defpackage.e07;
import defpackage.e5c;
import defpackage.f00;
import defpackage.gx2;
import defpackage.hv6;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lsd;
import defpackage.nh8;
import defpackage.p84;
import defpackage.qfh;
import defpackage.rk;
import defpackage.sp0;
import defpackage.us0;
import defpackage.wdg;
import defpackage.y6c;
import defpackage.zn0;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseAsrTransActivity<T extends qfh, DB extends lsd> extends AppCompatActivity implements us0, rk.b {
    public PermissionExplanationDialog C;
    public WakeLockManager F;
    public GptAiTextToAudioPresenter H;
    public int X;
    public long Y;
    public WebSocketManagerStrategy Z;
    public T b;
    public DB c;
    public String d;
    public String e;
    public sp0 f;
    public int g1;
    public boolean h1;
    public TransLanguageData j1;
    public TransLanguageData k1;
    public d l1;
    public final String a = "BaseAsrTransActivity";
    public String[] m = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public boolean L = false;
    public int M = -1;
    public int N = 1;
    public int Q = 2;
    public final BaseNewWebSocketManager.AsrDataListener i1 = new a();
    public final BroadcastReceiver m1 = new c();

    public class a extends BaseNewWebSocketManager.AsrDataListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMessageContinuous$1(String str, String str2, String str3, String str4, boolean z) {
            BaseAsrTransActivity.this.onAsrResultContinuous(str, str2, str3, str4, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMessageOnce$0(String str, String str2, String str3, String str4, String str5, boolean z) {
            BaseAsrTransActivity.this.onAsrResultOnce(str, str2, str3, str4, str5, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReconnectFail$2() {
            ToastUtils.showShort(BaseAsrTransActivity.this.getResources().getString(R.string.eyevue_loading_no_net_view_text_hint));
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onClose(int code) {
            BaseAsrTransActivity.this.onCloseWeb(code);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onError(Exception e) {
            super.onError(e);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onMessageContinuous(final String result, final String transContent, final String mp3Filepath, final String startTimeId, final boolean isFinal) {
            if (TextUtils.isEmpty(result)) {
                return;
            }
            BaseAsrTransActivity baseAsrTransActivity = BaseAsrTransActivity.this;
            if (baseAsrTransActivity.L) {
                return;
            }
            baseAsrTransActivity.runOnUiThread(new Runnable() { // from class: lo0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onMessageContinuous$1(result, transContent, mp3Filepath, startTimeId, isFinal);
                }
            });
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onMessageOnce(final String sourLanguage, final String result, final String transText, final String mp3Filepath, final String startTimeId, final boolean isFinal) {
            if (TextUtils.isEmpty(result) || BaseAsrTransActivity.this.L) {
                return;
            }
            f.d("aaaaaaaa", "mp3Filepath--------------------------" + mp3Filepath);
            BaseAsrTransActivity.this.runOnUiThread(new Runnable() { // from class: jo0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onMessageOnce$0(sourLanguage, result, transText, mp3Filepath, startTimeId, isFinal);
                }
            });
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onOpen() {
            f.d("aaaaaaaaaaaaaaaaaaaaaaaaa", "onOpen() =============");
            BaseAsrTransActivity.this.onWebSocketOpen();
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onReconnectFail() {
            super.onReconnectFail();
            BaseAsrTransActivity.this.runOnUiThread(new Runnable() { // from class: ko0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onReconnectFail$2();
                }
            });
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onStopRecord() {
            BaseAsrTransActivity.this.onStopAsrView();
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTts(File file) {
            BaseAsrTransActivity.this.onTtsFile(file);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTtsMp3(byte[] pcmBytes) {
            BaseAsrTransActivity.this.onTtsMp3Byte(pcmBytes);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTtsPcm(byte[] pcmBytes, int outputSampleRate) {
            BaseAsrTransActivity.this.onTtsPcmByte(pcmBytes);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onVadTimeOut() {
            BaseAsrTransActivity.this.onVadTimeOutTip();
        }
    }

    public class b implements PermissionExplanationDialog.OnClickListListener {
        public b() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            BaseAsrTransActivity.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(BaseAsrTransActivity.this, R.string.permission_tip5, 0).show();
        }
    }

    public class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            d dVar;
            String action = intent.getAction();
            StringBuilder sb = new StringBuilder();
            sb.append("配对成功: action名称 = ");
            sb.append(action);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                if (intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE) == 10 && (dVar = BaseAsrTransActivity.this.l1) != null) {
                    dVar.onGetDeviceFail();
                    return;
                }
                return;
            }
            if ("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                if (intExtra == 0) {
                    d dVar2 = BaseAsrTransActivity.this.l1;
                    if (dVar2 != null) {
                        dVar2.onGetDeviceFail();
                        return;
                    }
                    return;
                }
                if (intExtra != 2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("A2DP 设备连接状态变化: ");
                    sb2.append(intExtra);
                    return;
                }
                return;
            }
            if ("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED".equals(action)) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 11);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("A2DP playingState =");
                sb3.append(intExtra2);
                if (intExtra2 == 10) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("A2DP 音频正在播放 =");
                    sb4.append(bluetoothDevice.getName());
                } else if (intExtra2 != 11) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("A2DP 播放状态变化: ");
                    sb5.append(intExtra2);
                }
            }
        }
    }

    public interface d {
        void onGetDeviceFail();

        void onGetDeviceSuccess(BluetoothDevice device);

        void searBoundDeviceSuccess(BluetoothDevice device);

        void searBoundDeviceView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.m) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                ActivityCompat.requestPermissions(this, this.m, 200);
                return;
            }
        }
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.C;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.C.dismiss();
            }
            this.C = null;
        }
    }

    private String[] findUnaskedPermissions(String[] wanted) {
        ArrayList arrayList = new ArrayList();
        for (String str : wanted) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private void initAsrActionMode() {
        if (this.d.equals(kxd.b.P)) {
            if (kxd.getInstance().getInt("SP_KEY_PROJECT_TYPE", -1) == 2) {
                this.X = AsrNewActionMode.PHONE_GLASSES_TYPE.getCode();
                return;
            } else {
                this.X = AsrNewActionMode.PHONE_HEADSET_TYPE.getCode();
                return;
            }
        }
        if (this.d.equals(kxd.b.T)) {
            this.X = AsrNewActionMode.TRANSLATOR_TYPE.getCode();
            return;
        }
        if (this.d.equals("woke_language_from_two_ear_news")) {
            this.X = AsrNewActionMode.DUAL_EAR_TYPE.getCode();
        } else if (this.d.equals(kxd.b.X)) {
            this.X = AsrNewActionMode.DUAL_FREEDOM_TALK_TYPE.getCode();
        } else {
            this.X = AsrNewActionMode.TRANSLATOR_TYPE.getCode();
        }
    }

    private void initLanguage(String spKeyFrom, String spKeyTo) {
        TransLanguageData transLanguageData = e07.getTransLanguageData(kxd.getInstance().getString(spKeyFrom));
        this.j1 = transLanguageData;
        if (transLanguageData != null) {
            initFromLanguageView(transLanguageData);
        } else {
            TransLanguageData transLanguageData2 = new TransLanguageData();
            this.j1 = transLanguageData2;
            transLanguageData2.setTransId(1);
            this.j1.setDefaultName("中文");
            this.j1.setSelect(true);
            this.j1.setVoiceName("xiaoyan");
            this.j1.setIatLanguage("zh-CN");
            this.j1.setLangKey("cn");
            this.j1.setKeyName("zh_name");
            this.j1.setUseMicTTS(true);
            kxd.getInstance().putString(spKeyFrom, TransLanguageData.toJson(this.j1));
            initFromLanguageView(this.j1);
        }
        TransLanguageData transLanguageData3 = e07.getTransLanguageData(kxd.getInstance().getString(spKeyTo));
        this.k1 = transLanguageData3;
        if (transLanguageData3 != null) {
            initToLanguageView(transLanguageData3);
        } else {
            TransLanguageData transLanguageData4 = new TransLanguageData();
            this.k1 = transLanguageData4;
            transLanguageData4.setTransId(2);
            this.k1.setDefaultName("English");
            this.k1.setSelect(true);
            this.k1.setVoiceName("catherine");
            this.k1.setIatLanguage("en-US");
            this.k1.setLangKey(dpg.c);
            this.k1.setKeyName("en_name");
            this.k1.setUseMicTTS(true);
            kxd.getInstance().putString(spKeyTo, TransLanguageData.toJson(this.k1));
            initToLanguageView(this.k1);
        }
        setTransLanguageData(this.j1, this.k1);
    }

    private void initWssAsr() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.setAsrDataListener(this.i1);
        }
    }

    private void release() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.unRegisterAsrDataListener();
            this.Z.release();
        }
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.C == null) {
            this.C = new PermissionExplanationDialog(this, new b());
        }
        if (this.C.isShowing()) {
            return;
        }
        this.C.show();
    }

    @Override // defpackage.us0
    public void addNetDisposable(p84 disposable) {
        this.f.addNetDisposable(disposable);
    }

    public boolean checkAndRequestPermissions() {
        if (findUnaskedPermissions(this.m).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    public void clearAudio() {
        e5c.getInstance().clearMp3AudioQueue();
        e5c.getInstance().pauseMp3Playback();
        e5c.getInstance().clearAudioQueue();
        e5c.getInstance().pausePlayback();
    }

    public void exchangeLanguage() {
        this.j1 = e07.getTransLanguageData(kxd.getInstance().getString(this.d));
        this.k1 = e07.getTransLanguageData(kxd.getInstance().getString(this.e));
        kxd.getInstance().putString(this.e, TransLanguageData.toJson(this.j1));
        kxd.getInstance().putString(this.d, TransLanguageData.toJson(this.k1));
        this.j1 = e07.getTransLanguageData(kxd.getInstance().getString(this.d));
        this.k1 = e07.getTransLanguageData(kxd.getInstance().getString(this.e));
    }

    public abstract DB getDatabase();

    @Override // defpackage.us0
    public String getPageName() {
        return getClass().getName();
    }

    public abstract String getSpKeyFrom();

    public abstract String getSpKeyTo();

    public abstract T getViewBinding();

    @Override // defpackage.us0
    public j getViewLifecycle() {
        return getLifecycle();
    }

    public void init() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.setSampleRate(44100);
            this.Z.sendInitCommand(this.j1.getIatLanguage(), this.k1.getIatLanguage(), "1.0", "", hv6.y, hv6.z, hv6.A, this.g1);
        }
    }

    public void initData() {
    }

    public void initFromLanguageView(TransLanguageData fromLanguageData) {
    }

    public void initPcmAudio() {
        e5c e5cVar = e5c.getInstance();
        if (!e5cVar.isInitialized()) {
            e5cVar.initialize(this);
        }
        e5cVar.startMp3Playback();
        e5cVar.startPlayback();
    }

    public void initToLanguageView(TransLanguageData toLanguageData) {
    }

    public void initView(Bundle savedInstanceState) {
    }

    public boolean isAsring() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            return webSocketManagerStrategy.isAsring();
        }
        return false;
    }

    public void onAsrResultContinuous(String result, String transContent, String mp3Filepath, String startTimeId, boolean isFinal) {
    }

    public void onAsrResultOnce(String sourLangeuage, String result, String transText, String mp3Filepath, String startTimeId, boolean isFinal) {
    }

    public void onCloseWeb(int close) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        zn0.setStatusBarLightMode((Activity) this, false);
        supportRequestWindowFeature(1);
        nh8.setLanguage(this);
        super.onCreate(bundle);
        T t = (T) getViewBinding();
        this.b = t;
        if (t != null) {
            setContentView(t.getRoot());
        }
        this.c = (DB) getDatabase();
        this.d = getSpKeyFrom();
        this.e = getSpKeyTo();
        initAsrActionMode();
        this.f = new sp0();
        getLifecycle().addObserver(this.f);
        initView(bundle);
        initView();
        initData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        release();
        clearAudio();
        e5c.getInstance().stopPlayback();
        e5c.getInstance().stopMp3Playback();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.F.releaseWakeLock();
        if (isFinishing()) {
            release();
        }
    }

    public void onPermissionSuccess() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 200) {
            for (int i : grantResults) {
                if (i != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("allGranted =");
                    sb.append(requestCode);
                    wdg.showToastShort(getString(R.string.eyevue_permission_system_set));
                    return;
                }
            }
            kxd.getInstance().putBoolean("SP_KEY_PERMISSIONSGRANTED", true);
            onPermissionSuccess();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        if (MusicPlayerManager.getInstance(this).isPlaying()) {
            MusicPlayerManager.getInstance(this).pauseMusic(this);
        }
        this.H = new GptAiTextToAudioPresenter(this);
        initWssAsr();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.F.acquireWakeLock();
        this.L = false;
        initLanguage(this.d, this.e);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.L = true;
    }

    public void onStopAsrView() {
        f.d("aaaaaaaa", "onStopAsrView--111-");
    }

    public void onTtsFile(File file) {
    }

    public void onTtsMp3Byte(byte[] bytes) {
    }

    public void onTtsPcmByte(byte[] bytes) {
    }

    public void onVadTimeOutTip() {
    }

    public void onWebSocketOpen() {
        init();
    }

    public void setCurrentStrategy(WebSocketManagerStrategy strategy) {
        this.Z = strategy;
        initWssAsr();
    }

    public void setOnBluetoothSettingsListener(d listener) {
        this.l1 = listener;
    }

    public void setTransLanguageData(TransLanguageData fromLanguageData, TransLanguageData toLanguageData) {
        init();
    }

    public void setTransMode(int mode) {
        this.g1 = mode;
    }

    public void startAsr(long vadTime) {
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            if (this.M == this.N) {
                webSocketManagerStrategy.startAsr(this.j1.getIatLanguage(), this.k1.getIatLanguage(), vadTime);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("toLanguageData.getIatLanguage()=");
            sb.append(this.k1.getIatLanguage());
            sb.append("fromLanguageData.getIatLanguage() =");
            sb.append(this.j1.getIatLanguage());
            this.Z.startAsr(this.k1.getIatLanguage(), this.j1.getIatLanguage(), vadTime);
        }
    }

    public void startAsrSocket() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.startAsrSocket(BaseApplication.getInstance(), f00.Y, f00.W, f00.X, "ai.watchfun.cn", HeaderUtils.buildWebsocketHeader(this.X));
        }
    }

    public void startReceiver() {
        this.h1 = true;
        IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        registerReceiver(this.m1, intentFilter);
    }

    public void startSelectTransActivity(String strFrom, String strTo, int type, int actionType) {
        Intent intent = new Intent(this, (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, strFrom);
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, strTo);
        bundle.putInt(SelectTransActivity.KEY_TYPE, type);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, actionType);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void startTTS(String text, String language, String voicePath) {
        GptAiTextToAudioPresenter gptAiTextToAudioPresenter = this.H;
        if (gptAiTextToAudioPresenter != null) {
            gptAiTextToAudioPresenter.refreshData(this, text, language, voicePath);
        }
    }

    public void stopAsr() {
        WebSocketManagerStrategy webSocketManagerStrategy = this.Z;
        if (webSocketManagerStrategy != null) {
            webSocketManagerStrategy.stopAsr();
        }
    }

    public void unregisterReceiver() {
        if (this.h1) {
            unregisterReceiver(this.m1);
            this.h1 = false;
        }
    }

    public void initView() {
        if (MusicPlayerManager.getInstance(this).isPlaying()) {
            MusicPlayerManager.getInstance(this).pauseMusic(this);
        }
        checkAndRequestPermissions();
        this.F = new WakeLockManager(this);
        this.H = new GptAiTextToAudioPresenter(this);
        initWssAsr();
    }
}
