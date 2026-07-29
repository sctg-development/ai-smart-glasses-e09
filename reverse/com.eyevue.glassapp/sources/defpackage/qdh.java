package defpackage;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.watchfun.callvideo.activity.InviteCallActivity;
import com.watchfun.callvideo.activity.TransVideoActivity;
import com.watchfun.callvideo.activity.VideoChatActivity;
import com.watchfun.callvideo.bean.CallAnswerBean;
import com.watchfun.transcommon.utils.MD5Util;
import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.callback.IZegoApiCalledEventHandler;
import im.zego.zegoexpress.callback.IZegoCustomAudioProcessHandler;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.callback.IZegoIMSendCustomCommandCallback;
import im.zego.zegoexpress.callback.IZegoRoomLoginCallback;
import im.zego.zegoexpress.constants.ZegoAudioChannel;
import im.zego.zegoexpress.constants.ZegoAudioDeviceMode;
import im.zego.zegoexpress.constants.ZegoAudioSampleRate;
import im.zego.zegoexpress.constants.ZegoDeviceExceptionType;
import im.zego.zegoexpress.constants.ZegoDeviceType;
import im.zego.zegoexpress.constants.ZegoPlayerState;
import im.zego.zegoexpress.constants.ZegoPublisherState;
import im.zego.zegoexpress.constants.ZegoRemoteDeviceState;
import im.zego.zegoexpress.constants.ZegoRoomStateChangedReason;
import im.zego.zegoexpress.constants.ZegoScenario;
import im.zego.zegoexpress.constants.ZegoStreamQualityLevel;
import im.zego.zegoexpress.constants.ZegoUpdateType;
import im.zego.zegoexpress.constants.ZegoViewMode;
import im.zego.zegoexpress.entity.ZegoAudioFrameParam;
import im.zego.zegoexpress.entity.ZegoCanvas;
import im.zego.zegoexpress.entity.ZegoCustomAudioProcessConfig;
import im.zego.zegoexpress.entity.ZegoEngineConfig;
import im.zego.zegoexpress.entity.ZegoEngineProfile;
import im.zego.zegoexpress.entity.ZegoRoomConfig;
import im.zego.zegoexpress.entity.ZegoStream;
import im.zego.zegoexpress.entity.ZegoUser;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qdh {
    public static volatile qdh o = null;
    public static final int p = 1801829883;
    public static final String q = "5f809909687ba6018eafd905820f77b99cb74f47d92f0c3aa452d8aad6f5b42d";
    public static final String r = "invite";
    public static final String s = "inviteResult";
    public static final String t = "translate";
    public final String a;
    public final String b;
    public final String c;
    public ZegoPlayerState d;
    public ZegoPublisherState e;
    public ZegoRoomStateChangedReason f;
    public String g;
    public ZegoExpressEngine h;
    public ZegoCanvas i;
    public ZegoUpdateType j;
    public long k;
    public f l;
    public g m;
    public h n;

    public class a extends IZegoEventHandler {
        public a() {
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onIMRecvCustomCommand(String str, ZegoUser zegoUser, String str2) {
            super.onIMRecvCustomCommand(str, zegoUser, str2);
            try {
                if (!new JSONObject(str2).getString("messageType").equals(qdh.r)) {
                    f fVar = qdh.this.l;
                    if (fVar != null) {
                        fVar.onIMRecvCustomCommand(str2);
                        return;
                    }
                    return;
                }
                if (com.blankj.utilcode.util.a.getTopActivity() instanceof InviteCallActivity) {
                    return;
                }
                if (com.blankj.utilcode.util.a.getTopActivity() instanceof VideoChatActivity) {
                    qdh.this.sendMessageToOtherUser(d07.toJson(new CallAnswerBean("1", qdh.s)));
                    if (qdh.this.n != null) {
                        qdh.this.n.onInviteMessage(str2);
                        return;
                    }
                    return;
                }
                if ((com.blankj.utilcode.util.a.getTopActivity() instanceof TransVideoActivity) && System.currentTimeMillis() - qdh.this.k > 1000) {
                    Intent intent = new Intent(com.blankj.utilcode.util.a.getTopActivity(), (Class<?>) InviteCallActivity.class);
                    intent.putExtra(InviteCallActivity.e, str2);
                    com.blankj.utilcode.util.a.startActivity(intent);
                    qdh.this.k = System.currentTimeMillis();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onLocalDeviceExceptionOccurred(ZegoDeviceExceptionType zegoDeviceExceptionType, ZegoDeviceType zegoDeviceType, String str) {
            f fVar;
            super.onLocalDeviceExceptionOccurred(zegoDeviceExceptionType, zegoDeviceType, str);
            if (zegoDeviceExceptionType != ZegoDeviceExceptionType.UNKNOWN || (fVar = qdh.this.l) == null) {
                return;
            }
            fVar.onLocalDeviceError();
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onNetworkQuality(String str, ZegoStreamQualityLevel zegoStreamQualityLevel, ZegoStreamQualityLevel zegoStreamQualityLevel2) {
            super.onNetworkQuality(str, zegoStreamQualityLevel, zegoStreamQualityLevel2);
            if (zegoStreamQualityLevel.value() == 3 || zegoStreamQualityLevel.value() == 4 || zegoStreamQualityLevel2.value() == 3 || zegoStreamQualityLevel2.value() == 4) {
                f fVar = qdh.this.l;
                if (fVar != null) {
                    fVar.onNetWorkStateChange(false);
                    return;
                }
                return;
            }
            f fVar2 = qdh.this.l;
            if (fVar2 != null) {
                fVar2.onNetWorkStateChange(true);
            }
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onPlayerStateUpdate(String str, ZegoPlayerState zegoPlayerState, int i, JSONObject jSONObject) {
            super.onPlayerStateUpdate(str, zegoPlayerState, i, jSONObject);
            com.blankj.utilcode.util.f.e("Player State Update State: %d", Integer.valueOf(zegoPlayerState.value()));
            qdh.this.d = zegoPlayerState;
            f fVar = qdh.this.l;
            if (fVar != null) {
                fVar.onPlayerStateUpdate(zegoPlayerState);
            }
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onPublisherStateUpdate(String str, ZegoPublisherState zegoPublisherState, int i, JSONObject jSONObject) {
            super.onPublisherStateUpdate(str, zegoPublisherState, i, jSONObject);
            com.blankj.utilcode.util.f.e("Publisher State Update State: %d", Integer.valueOf(zegoPublisherState.value()));
            qdh.this.e = zegoPublisherState;
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onRemoteCameraStateUpdate(String str, ZegoRemoteDeviceState zegoRemoteDeviceState) {
            super.onRemoteCameraStateUpdate(str, zegoRemoteDeviceState);
            f fVar = qdh.this.l;
            if (fVar != null) {
                if (zegoRemoteDeviceState == ZegoRemoteDeviceState.DISABLE) {
                    fVar.onRemoteCameraSwitch(false);
                } else if (zegoRemoteDeviceState == ZegoRemoteDeviceState.OPEN) {
                    fVar.onRemoteCameraSwitch(true);
                }
            }
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onRoomStateChanged(String str, ZegoRoomStateChangedReason zegoRoomStateChangedReason, int i, JSONObject jSONObject) {
            com.blankj.utilcode.util.f.e("onRoomStateChanged, roomID:%s, reason:%s, errorCode:%d", str, zegoRoomStateChangedReason.toString(), Integer.valueOf(i));
            qdh.this.f = zegoRoomStateChangedReason;
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onRoomStreamUpdate(String str, ZegoUpdateType zegoUpdateType, ArrayList<ZegoStream> arrayList, JSONObject jSONObject) {
            super.onRoomStreamUpdate(str, zegoUpdateType, arrayList, jSONObject);
            com.blankj.utilcode.util.f.e("lttt", "onRoomStreamUpdate状态变化::" + zegoUpdateType);
            qdh.this.j = zegoUpdateType;
            if (zegoUpdateType != ZegoUpdateType.ADD) {
                if (qdh.this.d == ZegoPlayerState.NO_PLAY) {
                    return;
                }
                Iterator<ZegoStream> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (qdh.this.g.equals(it.next().streamID)) {
                        qdh.this.h.stopPlayingStream(qdh.this.g);
                        qdh.this.g = null;
                    }
                }
                if (zegoUpdateType != ZegoUpdateType.DELETE || qdh.this.m == null) {
                    return;
                }
                qdh.this.m.onCancelCall();
                return;
            }
            if (qdh.this.d != ZegoPlayerState.NO_PLAY) {
                qdh.this.h.stopPlayingStream(qdh.this.g);
                qdh.this.g = null;
            }
            qdh.this.g = arrayList.get(0).streamID;
            com.blankj.utilcode.util.f.e("ltttt", "h5流id:::" + qdh.this.g);
            f fVar = qdh.this.l;
            if (fVar != null) {
                fVar.onStartPullStream();
            }
        }

        @Override // im.zego.zegoexpress.callback.IZegoEventHandler
        public void onRoomUserUpdate(String str, ZegoUpdateType zegoUpdateType, ArrayList<ZegoUser> arrayList) {
            super.onRoomUserUpdate(str, zegoUpdateType, arrayList);
            com.blankj.utilcode.util.f.e("lttt", "状态变化::" + zegoUpdateType);
            if (zegoUpdateType == ZegoUpdateType.DELETE) {
                for (ZegoUser zegoUser : arrayList) {
                }
                f fVar = qdh.this.l;
                if (fVar != null) {
                    fVar.onOtherUserLoginOut();
                }
                if (qdh.this.m != null) {
                    qdh.this.m.onCancelCall();
                }
            }
        }
    }

    public class b extends IZegoCustomAudioProcessHandler {
        public b() {
        }

        @Override // im.zego.zegoexpress.callback.IZegoCustomAudioProcessHandler
        public void onProcessCapturedAudioData(ByteBuffer byteBuffer, int i, ZegoAudioFrameParam zegoAudioFrameParam, double d) {
            super.onProcessCapturedAudioData(byteBuffer, i, zegoAudioFrameParam, d);
            f fVar = qdh.this.l;
            if (fVar != null) {
                fVar.onProcessCapturedAudioData(byteBuffer);
            }
        }
    }

    public class c implements IZegoRoomLoginCallback {
        public c() {
        }

        @Override // im.zego.zegoexpress.callback.IZegoRoomLoginCallback
        public void onRoomLoginResult(int i, JSONObject jSONObject) {
            if (i == 0) {
                com.blankj.utilcode.util.f.e("登录成功");
                return;
            }
            com.blankj.utilcode.util.f.e("登录失败，请参考 errorCode 说明 https://doc-zh.zego.im/article/4378::::" + i);
        }
    }

    public class d implements IZegoIMSendCustomCommandCallback {
        public d() {
        }

        @Override // im.zego.zegoexpress.callback.IZegoIMSendCustomCommandCallback
        public void onIMSendCustomCommandResult(int i) {
        }
    }

    public class e extends IZegoApiCalledEventHandler {
        public e() {
        }

        @Override // im.zego.zegoexpress.callback.IZegoApiCalledEventHandler
        public void onApiCalledResult(int i, String str, String str2) {
            super.onApiCalledResult(i, str, str2);
        }
    }

    public interface f {
        void onIMRecvCustomCommand(String str);

        void onLocalDeviceError();

        void onNetWorkStateChange(boolean z);

        void onOtherUserLoginOut();

        void onPlayerStateUpdate(ZegoPlayerState zegoPlayerState);

        void onProcessCapturedAudioData(ByteBuffer byteBuffer);

        void onRemoteCameraSwitch(boolean z);

        void onStartPullStream();
    }

    public interface g {
        void onCancelCall();
    }

    public interface h {
        void onInviteMessage(String str);
    }

    public qdh() {
        String sha256String = MD5Util.getSha256String(l14.getDeviceId(dy2.getAppContext()));
        if (sha256String.length() > 12) {
            this.a = sha256String.substring(0, 12);
        } else {
            this.a = sha256String;
        }
        this.b = "Push" + this.a;
        this.c = "Room" + this.a;
    }

    public static qdh getInstance() {
        if (o == null) {
            synchronized (qdh.class) {
                try {
                    if (o == null) {
                        o = new qdh();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    public void createEngine() {
        ZegoEngineProfile zegoEngineProfile = new ZegoEngineProfile();
        zegoEngineProfile.appID = 1801829883L;
        zegoEngineProfile.appSign = q;
        zegoEngineProfile.scenario = ZegoScenario.STANDARD_VIDEO_CALL;
        zegoEngineProfile.application = (Application) dy2.getAppContext().getApplicationContext();
        this.h = ZegoExpressEngine.createEngine(zegoEngineProfile, null);
        ZegoEngineConfig zegoEngineConfig = new ZegoEngineConfig();
        zegoEngineConfig.advancedConfig.put("bluetooth_capture_only_voip", "true");
        ZegoExpressEngine.setEngineConfig(zegoEngineConfig);
        this.h.setAudioDeviceMode(ZegoAudioDeviceMode.GENERAL);
        ZegoCustomAudioProcessConfig zegoCustomAudioProcessConfig = new ZegoCustomAudioProcessConfig();
        zegoCustomAudioProcessConfig.channel = ZegoAudioChannel.MONO;
        zegoCustomAudioProcessConfig.sampleRate = ZegoAudioSampleRate.ZEGO_AUDIO_SAMPLE_RATE_44K;
        zegoCustomAudioProcessConfig.samples = 0;
        this.h.enableCustomAudioCaptureProcessing(true, zegoCustomAudioProcessConfig);
    }

    public void destroyEngine() {
        stopStream();
        ZegoExpressEngine zegoExpressEngine = this.h;
        if (zegoExpressEngine != null) {
            zegoExpressEngine.logoutRoom();
        }
        ZegoExpressEngine.destroyEngine(null);
    }

    public void enableAudioCaptureDevice(boolean z) {
        ZegoExpressEngine zegoExpressEngine = this.h;
        if (zegoExpressEngine != null) {
            zegoExpressEngine.enableAudioCaptureDevice(z);
        }
    }

    public void enableCamera(boolean z) {
        ZegoExpressEngine zegoExpressEngine = this.h;
        if (zegoExpressEngine != null) {
            zegoExpressEngine.enableCamera(z);
        }
    }

    public ZegoExpressEngine getEngine() {
        return this.h;
    }

    public String getPublishStreamID() {
        return this.b;
    }

    public String getRoomID() {
        return this.c;
    }

    public String getUserID() {
        return this.a;
    }

    public void initEngine() {
        createEngine();
        setEventHandler();
        loginRoom();
        setApiCalledResult();
    }

    public void loginRoom() {
        com.blankj.utilcode.util.f.e("Login Room, roomID:%s", this.c + "::::" + this.a);
        ZegoRoomConfig zegoRoomConfig = new ZegoRoomConfig();
        zegoRoomConfig.isUserStatusNotify = true;
        zegoRoomConfig.maxMemberCount = 2;
        this.h.loginRoom(this.c, new ZegoUser(this.a), zegoRoomConfig, new c());
    }

    public void sendMessageToOtherUser(String str) {
        this.h.sendCustomCommand(this.c, str, null, new d());
    }

    public void setApiCalledResult() {
        ZegoExpressEngine.setApiCalledCallback(new e());
    }

    public void setEventHandler() {
        this.h.setEventHandler(new a());
        this.h.setCustomAudioProcessHandler(new b());
    }

    public void setOnEngineCallBack(f fVar) {
        this.l = fVar;
    }

    public void setOnInviteCallCallBack(g gVar) {
        this.m = gVar;
    }

    public void setOnInviteMessageCallBack(h hVar) {
        this.n = hVar;
    }

    public void startLive(boolean z, View view, View view2) {
        com.blankj.utilcode.util.f.e("Start preview");
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        if (view != null && view2 != null) {
            if (this.i == null) {
                this.i = new ZegoCanvas(view);
            }
            if (z) {
                this.i.view = view2;
            } else {
                this.i.view = view;
            }
            ZegoCanvas zegoCanvas = this.i;
            zegoCanvas.viewMode = ZegoViewMode.ASPECT_FILL;
            this.h.startPreview(zegoCanvas);
        }
        com.blankj.utilcode.util.f.e("Start publishing stream. streamID:%s", this.b);
        this.h.startPublishingStream(this.b);
    }

    public void startOtherLive(View view) {
        if (this.j == ZegoUpdateType.ADD && !TextUtils.isEmpty(this.g)) {
            if (view == null) {
                this.h.startPlayingStream(this.g);
                return;
            }
            ZegoCanvas zegoCanvas = new ZegoCanvas(view);
            zegoCanvas.viewMode = ZegoViewMode.ASPECT_FILL;
            this.h.startPlayingStream(this.g, zegoCanvas);
        }
    }

    public void stopStream() {
        ZegoExpressEngine zegoExpressEngine = this.h;
        if (zegoExpressEngine != null) {
            zegoExpressEngine.stopPublishingStream();
            this.h.stopPreview();
            if (!TextUtils.isEmpty(this.g)) {
                this.h.stopPlayingStream(this.g);
            }
            enableAudioCaptureDevice(false);
            enableCamera(false);
        }
        this.l = null;
        this.m = null;
        this.n = null;
    }
}
