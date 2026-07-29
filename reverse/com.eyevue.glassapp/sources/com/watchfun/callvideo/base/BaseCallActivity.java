package com.watchfun.callvideo.base;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.j;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.watchfun.base.BaseActivity;
import com.watchfun.callvideo.bean.CallInviteBean;
import com.watchfun.callvideo.bean.CallMessageBean;
import com.watchfun.callvideo.bean.CallTransMessage;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.bean.WsMessageBean;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transcommon.utils.HeaderUtils;
import com.watchfun.translatewebsocket.BaseNewWebSocketManager;
import com.watchfun.translatewebsocket.VideoCallRealWebSocketManager;
import defpackage.b10;
import defpackage.ck;
import defpackage.d07;
import defpackage.gm1;
import defpackage.gx2;
import defpackage.hv6;
import defpackage.kxd;
import defpackage.kya;
import defpackage.mh8;
import defpackage.nrf;
import defpackage.p84;
import defpackage.qdh;
import defpackage.qfh;
import defpackage.r59;
import defpackage.sp0;
import defpackage.us0;
import defpackage.vdg;
import defpackage.y6c;
import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.constants.ZegoPlayerState;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseCallActivity<T extends qfh> extends BaseActivity<T> implements us0 {
    public static final String q1 = "video";
    public static final String r1 = "audio";
    public static final String s1 = "language";
    public static final String t1 = "targetLanguage";
    public static final String u1 = "streamID";
    public static final String v1 = "isInvited";
    public static final String w1 = "callType";
    public static final String x1 = "callPath";
    public String C;
    public String F;
    public ZegoExpressEngine M;
    public TransLanguageData N;
    public TransLanguageData Q;
    public CallTransMessage X;
    public CallTransMessage Y;
    public int Z;
    public sp0 a;
    public PowerManager.WakeLock b;
    public MediaPlayer c;
    public AudioManager d;
    public boolean e;
    public String f;
    public int g1;
    public gm1 h1;
    public LinearLayoutManager i1;
    public String[] j1;
    public PermissionExplanationDialog l1;
    public String m;
    public boolean n1;
    public int o1;
    public boolean H = false;
    public boolean L = false;
    public String k1 = "";
    public Handler m1 = new Handler();
    public BaseNewWebSocketManager.AsrDataListener p1 = new d();

    public class a implements qdh.f {
        public a() {
        }

        @Override // qdh.f
        public void onIMRecvCustomCommand(String str) {
            WsMessageBean wsMessageBean = (WsMessageBean) d07.fromJson(str, WsMessageBean.class);
            BaseCallActivity.this.r(wsMessageBean.getLanguage(), wsMessageBean.getText(), wsMessageBean.getTargetText(), wsMessageBean.isFinal());
        }

        @Override // qdh.f
        public void onLocalDeviceError() {
        }

        @Override // qdh.f
        public void onNetWorkStateChange(boolean z) {
            BaseCallActivity.this.l(z);
        }

        @Override // qdh.f
        public void onOtherUserLoginOut() {
            vdg.showToastShort(BaseCallActivity.this.getString(R.string.string_they_hungup));
            BaseCallActivity.this.finish();
        }

        @Override // qdh.f
        public void onPlayerStateUpdate(ZegoPlayerState zegoPlayerState) {
            BaseCallActivity.this.m(zegoPlayerState);
        }

        @Override // qdh.f
        public void onProcessCapturedAudioData(ByteBuffer byteBuffer) {
            if (BaseCallActivity.this.isFinishing() || BaseCallActivity.this.isDestroyed()) {
                return;
            }
            BaseCallActivity baseCallActivity = BaseCallActivity.this;
            baseCallActivity.sendMsgWs(baseCallActivity.convertByteBufferToBytes(byteBuffer));
        }

        @Override // qdh.f
        public void onRemoteCameraSwitch(boolean z) {
            BaseCallActivity.this.n(z);
        }

        @Override // qdh.f
        public void onStartPullStream() {
            BaseCallActivity.this.o();
        }
    }

    public class b implements qdh.h {
        public b() {
        }

        @Override // qdh.h
        public void onInviteMessage(String str) {
            CallInviteBean callInviteBean = (CallInviteBean) d07.fromJson(str, CallInviteBean.class);
            BaseCallActivity.this.F = callInviteBean.getType();
            BaseCallActivity.this.initLanguage(callInviteBean.getLanguage(), callInviteBean.getTargetLanguage());
            BaseCallActivity.this.p();
            BaseCallActivity.this.o();
        }
    }

    public class c implements PermissionExplanationDialog.OnClickListListener {
        public c() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            BaseCallActivity.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            vdg.showToastShort(BaseCallActivity.this.getString(R.string.permission_tip5));
        }
    }

    public class d extends BaseNewWebSocketManager.AsrDataListener {
        public d() {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onMessageOnce(String str, String str2, String str3, String str4, String str5, boolean z) {
            super.onMessageOnce(str, str2, str3, str4, str5, z);
            BaseCallActivity.this.showTextGPTResult(str, str2, str3, z);
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.AsrDataListener, com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onOpen() {
            super.onOpen();
            VideoCallRealWebSocketManager.getInstance().sendInitCommand(BaseCallActivity.this.N.getIatLanguage(), BaseCallActivity.this.Q.getIatLanguage(), "1.0", "", hv6.y, hv6.z, hv6.A, BaseCallActivity.this.o1);
            BaseCallActivity baseCallActivity = BaseCallActivity.this;
            if (baseCallActivity.n1) {
                baseCallActivity.startAsr();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.j1) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                ActivityCompat.requestPermissions(this, this.j1, 200);
                return;
            }
        }
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.l1;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.l1.dismiss();
            }
            this.l1 = null;
        }
    }

    public static String encodeBase64(String str) {
        return new String(Base64.encode(str.getBytes(), 2));
    }

    private String[] findUnaskedPermissions(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private void initEngine() {
        this.M = qdh.getInstance().getEngine();
        qdh.getInstance().setOnEngineCallBack(new a());
        qdh.getInstance().setOnInviteMessageCallBack(new b());
        p();
        if (this.e) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initLanguage(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.N = AiLangUtil.getLanguageDataByCode(this, str);
        }
        if (this.N == null) {
            this.N = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.k1));
        }
        if (!TextUtils.isEmpty(str2)) {
            this.Q = AiLangUtil.getLanguageDataByCode(this, str2);
        }
        if (this.Q == null) {
            this.Q = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.l1));
        }
        j();
    }

    @nrf({"InvalidWakeLockTag"})
    private void initWakeLock() {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(805306394, "target");
        this.b = wakeLockNewWakeLock;
        wakeLockNewWakeLock.acquire();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showOtherTextGPTResult$1(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || str.equals("null")) {
            return;
        }
        if (this.Y == null) {
            CallTransMessage callTransMessage = new CallTransMessage();
            this.Y = callTransMessage;
            callTransMessage.setMessageTime(System.currentTimeMillis());
            this.h1.addData(this.Y);
            this.g1 = this.h1.getData().size() - 1;
        }
        this.Y.setResult(str);
        this.Y.setTransResult(str2);
        this.Y.setType(1);
        this.Y.setIsLangCode(this.N.getIatLanguage());
        this.h1.notifyItemChanged(this.g1);
        q();
        if (z) {
            this.Y = null;
            this.g1 = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextGPTResult$0(String str, String str2, boolean z) {
        if (this.L || TextUtils.isEmpty(str) || str.equals("null")) {
            return;
        }
        if (this.X == null) {
            CallTransMessage callTransMessage = new CallTransMessage();
            this.X = callTransMessage;
            callTransMessage.setMessageTime(System.currentTimeMillis());
            this.h1.addData(this.X);
            this.Z = this.h1.getData().size() - 1;
        }
        this.X.setResult(str);
        this.X.setTransResult(str2);
        this.X.setType(0);
        this.X.setIsLangCode(this.Q.getIatLanguage());
        this.h1.notifyItemChanged(this.Z);
        q();
        if (z) {
            this.X = null;
            this.Z = -1;
        }
        String iatLanguage = this.N.getIatLanguage();
        String str3 = z ? ck.f : "recognizing";
        String iatLanguage2 = this.Q.getIatLanguage();
        qdh.getInstance();
        qdh.getInstance().sendMessageToOtherUser(d07.toJson(new CallMessageBean(str, iatLanguage, str3, str2, iatLanguage2, qdh.t)));
    }

    private void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.b;
        if (wakeLock != null) {
            wakeLock.release();
        }
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.l1 == null) {
            this.l1 = new PermissionExplanationDialog(this, new c());
        }
        if (!TextUtils.isEmpty(this.k1)) {
            this.l1.setTipContent(this.k1);
        }
        if (this.l1.isShowing()) {
            return;
        }
        this.l1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTextGPTResult(String str, final String str2, final String str3, final boolean z) {
        runOnUiThread(new Runnable() { // from class: to0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showTextGPTResult$0(str2, str3, z);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, defpackage.us0
    public void addNetDisposable(p84 p84Var) {
        this.a.addNetDisposable(p84Var);
    }

    public boolean checkAndRequestPermissions() {
        String str = this.F;
        if (str == null || !str.equals("video")) {
            this.j1 = new String[]{y6c.G};
            this.k1 = getString(R.string.permission_tip2);
        } else {
            this.j1 = new String[]{y6c.F, y6c.G};
            this.k1 = getString(R.string.string_video_call_permission);
        }
        if (findUnaskedPermissions(this.j1).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    public byte[] convertByteBufferToBytes(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    @Override // com.watchfun.base.BaseActivity, defpackage.us0
    public String getPageName() {
        return getClass().getName();
    }

    @Override // com.watchfun.base.BaseActivity
    public abstract T getViewBinding();

    @Override // com.watchfun.base.BaseActivity, defpackage.us0
    public j getViewLifecycle() {
        return getLifecycle();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        this.F = getIntent().getStringExtra(w1);
        initWakeLock();
        this.e = getIntent().getBooleanExtra(v1, false);
        this.f = qdh.getInstance().getRoomID();
        this.m = qdh.getInstance().getUserID();
        this.C = qdh.getInstance().getPublishStreamID();
        initLanguage(getIntent().getStringExtra(s1), getIntent().getStringExtra(t1));
        String stringExtra = getIntent().getStringExtra(x1);
        if (!this.e) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", stringExtra);
            intent.setType("text/plain");
            if (intent.resolveActivity(getPackageManager()) != null) {
                startActivity(Intent.createChooser(intent, ""));
            }
        }
        ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", stringExtra));
        if (checkAndRequestPermissions()) {
            initEngine();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
    }

    public void j() {
    }

    public void k() {
        r59.e("Websocket", "initWebScoket");
        VideoCallRealWebSocketManager.getInstance().startSocket(this, b10.l, b10.e, b10.f, b10.b, HeaderUtils.buildWebsocketHeader(2));
        VideoCallRealWebSocketManager.getInstance().setAsrDataListener(this.p1);
    }

    public void l(boolean z) {
    }

    public void m(ZegoPlayerState zegoPlayerState) {
    }

    public void n(boolean z) {
    }

    public void o() {
        this.n1 = true;
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        mh8.setLanguage(this);
        this.h1 = new gm1(this);
        this.i1 = new LinearLayoutManager(this, 1, false);
        super.onCreate(bundle);
        this.a = new sp0();
        getLifecycle().addObserver(this.a);
        k();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            this.m1.removeCallbacksAndMessages(null);
            releaseWakeLock();
            qdh.getInstance().sendMessageToOtherUser("{\"messageType\":\"callEnd\"}");
            qdh.getInstance().stopStream();
            VideoCallRealWebSocketManager.getInstance().release();
        }
    }

    public void onPermissionSuccess() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 200) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    vdg.showToastShort(getString(R.string.permission_system_set));
                    return;
                }
            }
            onPermissionSuccess();
            initEngine();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    public void p() {
    }

    public void q() {
    }

    public void r(String str, final String str2, final String str3, final boolean z) {
        runOnUiThread(new Runnable() { // from class: uo0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showOtherTextGPTResult$1(str2, str3, z);
            }
        });
    }

    public void sendMsgWs(byte[] bArr) {
        VideoCallRealWebSocketManager.getInstance().send(bArr);
    }

    public void setTransMode(int i) {
        this.o1 = i;
    }

    public void startAsr() {
        VideoCallRealWebSocketManager.getInstance().startAsr(this.N.getIatLanguage(), this.Q.getIatLanguage(), 86400000L);
    }

    public void stopAsr() {
        VideoCallRealWebSocketManager.getInstance().stopAsr();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView(Bundle bundle) {
    }
}
