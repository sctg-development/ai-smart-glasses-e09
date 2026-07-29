package com.eyevue.glassapp.helper;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.FFmpegSession;
import com.arthenica.ffmpegkit.ReturnCode;
import com.blankj.utilcode.util.k;
import com.eyevue.common.R;
import com.eyevue.common.bean.ai.AiCommandBean;
import com.eyevue.common.bean.ai.AiMessageBean;
import com.eyevue.common.bean.ai.AiPhotoBean;
import com.eyevue.common.bean.ai.ImageCommandBean;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.helper.stream.AiAudioManager;
import com.eyevue.glassapp.helper.stream.AiMp3NewPlayerThread;
import com.eyevue.glassapp.helper.stream.AudioHeaderExtractor;
import com.watchfun.base.BaseApplication;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.translatemodule.bean.WsMessageBean;
import com.watchfun.translatemodule.utils.MD5Util;
import defpackage.e0b;
import defpackage.e5c;
import defpackage.ela;
import defpackage.f00;
import defpackage.f07;
import defpackage.hke;
import defpackage.iv6;
import defpackage.j43;
import defpackage.kxd;
import defpackage.lph;
import defpackage.mb7;
import defpackage.p02;
import defpackage.qqh;
import defpackage.r59;
import defpackage.rc4;
import defpackage.rc7;
import defpackage.tbg;
import defpackage.uk;
import defpackage.v85;
import defpackage.w9d;
import defpackage.yi5;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.SSLException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AiWebSocketManager {
    public static final String IS_SUPPORT_DUPLEX = "is_support_duplex";
    private static volatile AiWebSocketManager aiSocketManager;
    protected String aiContentString;
    private String aiVoicePath;
    private String apiSecret;
    private String appId;
    protected AsrDataListener asrDataListener;
    protected String asrString;
    private AudioManager audioManager;
    private String baseUrl;
    private String curOutputFileName;
    private int curOutputSampleRate;
    protected String curPcmOutputPath;
    protected String curStartTimeId;
    private AudioFocusRequest focusRequest;
    protected boolean isAsring;
    private boolean isMutePcmByte;
    private boolean isStopAi;
    private boolean isStopAiNoStopSdk;
    protected Context mContext;
    private URI mUri;
    private lph mWebSocketClient;
    private String testPcmName;
    protected String ttsFilepath;
    private final String TAG = "AiWebSocketManager";
    protected final Handler handler = new Handler(Looper.getMainLooper());
    protected final long ALIVE_TIME = 10000;
    public int connectTimes = 0;
    public final int CONNECT_TIMES_TIP = 5;
    private boolean isDialogueEnd = true;
    private boolean isCanUseAi = true;
    protected long NO_SPEAK_TIME = 5000;
    private final long AI_ANSWER_TIME_OUT = 30000;
    private String aiCommand = "";
    private String targetHost = "ai.watchfun.cn";
    public boolean isSaveTestPcm = false;
    public boolean isPlayEndToStopAi = false;
    public final Runnable reConnectRun = new Runnable() { // from class: pl
        @Override // java.lang.Runnable
        public final void run() {
            this.a.reConnect();
        }
    };
    public final Runnable aliveRun = new Runnable() { // from class: com.eyevue.glassapp.helper.AiWebSocketManager.2
        @Override // java.lang.Runnable
        public void run() {
            AiWebSocketManager.this.send("{\"command\":\"ping\",\"timestamp\":" + (System.currentTimeMillis() / 1000) + qqh.e);
            AiWebSocketManager aiWebSocketManager = AiWebSocketManager.this;
            aiWebSocketManager.handler.postDelayed(aiWebSocketManager.aliveRun, 10000L);
        }
    };
    public final Runnable noSpeakRun = new AnonymousClass3();
    public final Runnable aiAnswerTimeOutRun = new AnonymousClass4();

    /* JADX INFO: renamed from: com.eyevue.glassapp.helper.AiWebSocketManager$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$0() {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.e("AiWebSocketManager", "未说话超时结束");
            AiWebSocketManager.this.stopAi();
            k.runOnUiThreadDelayed(new Runnable() { // from class: com.eyevue.glassapp.helper.b
                @Override // java.lang.Runnable
                public final void run() {
                    AiWebSocketManager.AnonymousClass3.lambda$run$0();
                }
            }, 1000L);
        }
    }

    /* JADX INFO: renamed from: com.eyevue.glassapp.helper.AiWebSocketManager$4, reason: invalid class name */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$0() {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_timeout);
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.e("AiWebSocketManager", "Ai回复超时超时结束");
            AiWebSocketManager.this.stopAi();
            k.runOnUiThreadDelayed(new Runnable() { // from class: com.eyevue.glassapp.helper.c
                @Override // java.lang.Runnable
                public final void run() {
                    AiWebSocketManager.AnonymousClass4.lambda$run$0();
                }
            }, 1000L);
        }
    }

    public static class AsrDataListener implements DataListener {
        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onAiMessage(String msg, String voicePath, String startTimeId, boolean isFinal) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onClose(int code) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onCommand(String cmd, List<AiCommandBean.QueryDescDTO> queryDesc) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onError(Exception e) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onOpen() {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onPhotoIdentify(String query) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onReconnectFail() {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onStopRecord() {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onTts(File file) {
        }

        @Override // com.eyevue.glassapp.helper.AiWebSocketManager.DataListener
        public void onUserMessage(String msg, String startTimeId, boolean isFinal) {
        }
    }

    public interface DataListener {
        void onAiMessage(String msg, String voicePath, String startTimeId, boolean isFinal);

        void onClose(int code);

        void onCommand(String cmd, List<AiCommandBean.QueryDescDTO> queryDesc);

        void onError(Exception e);

        void onOpen();

        void onPhotoIdentify(String query);

        void onReconnectFail();

        void onStopRecord();

        void onTts(File file);

        void onUserMessage(String msg, String startTimeId, boolean isFinal);
    }

    private void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest;
        AudioManager audioManager = this.audioManager;
        if (audioManager == null || (audioFocusRequest = this.focusRequest) == null) {
            return;
        }
        audioManager.abandonAudioFocusRequest(audioFocusRequest);
    }

    private Map<String, String> buildHttpHeader() {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strStringToMD5 = MD5Util.stringToMD5(this.appId + this.apiSecret + strValueOf);
        map.put("x-request-appid", this.appId);
        map.put("x-request-timestamp", strValueOf);
        map.put("x-request-sign", strStringToMD5);
        map.put(mb7.w, this.targetHost);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitAiMsg() {
        k.runOnUiThreadDelayed(new Runnable() { // from class: sl
            @Override // java.lang.Runnable
            public final void run() {
                AiWebSocketManager.lambda$exitAiMsg$1();
            }
        }, 500L);
    }

    public static AiWebSocketManager getInstance() {
        if (aiSocketManager == null) {
            synchronized (AiWebSocketManager.class) {
                try {
                    if (aiSocketManager == null) {
                        aiSocketManager = new AiWebSocketManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return aiSocketManager;
    }

    private void initWebScoket(URI mUri) {
        lph lphVar = this.mWebSocketClient;
        if (lphVar == null || !lphVar.isOpen()) {
            this.mWebSocketClient = new AnonymousClass1(mUri, buildHttpHeader(), mUri);
            k.getCachedPool().execute(new Runnable() { // from class: rl
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initWebScoket$0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$exitAiMsg$1() {
        uk ukVar = new uk();
        ukVar.b = ela.d;
        e0b.defaultCenter().publish(ukVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initWebScoket$0() {
        try {
            lph lphVar = this.mWebSocketClient;
            if (lphVar != null) {
                lphVar.connectBlocking();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reConnect$2() {
        try {
            URI uri = this.mUri;
            if (uri != null) {
                this.mWebSocketClient = null;
                initWebScoket(uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestAudioFocus$3(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestAudioFocus() {
        if (this.audioManager == null) {
            this.audioManager = (AudioManager) BaseApplication.getInstance().getSystemService("audio");
        }
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        if (this.focusRequest == null) {
            this.focusRequest = new AudioFocusRequest.Builder(3).setAudioAttributes(audioAttributesBuild).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: tl
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    AiWebSocketManager.lambda$requestAudioFocus$3(i);
                }
            }).build();
        }
        if (this.audioManager.requestAudioFocus(this.focusRequest) == 1) {
            Log.i("AiWebSocketManager", "音频焦点获取成功");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String saveByteToPCMFile(byte[] bytes, String mp3Filepath, boolean isAppend) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(mp3Filepath);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, isAppend);
                try {
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    String absolutePath = fileByPath.getAbsolutePath();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return absolutePath;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return "";
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPcmAudioEarpieceMode() {
        try {
            AiAudioManager aiAudioManager = AiAudioManager.getInstance();
            if (aiAudioManager.isInitialized()) {
                AiAudioManager.AudioModule audioModule = AiAudioManager.AudioModule.TRANSLATE;
                aiAudioManager.setCurrentActiveModule(audioModule);
                aiAudioManager.setModuleChannelSwitchEnable(audioModule, true);
                aiAudioManager.switchAudioChannel(AiMp3NewPlayerThread.AudioOutputMode.EARPIECE);
                r59.e("AiWebSocketManager", "设置听筒播放");
            }
        } catch (Exception e) {
            com.blankj.utilcode.util.f.e("AiWebSocketManager", "切换听筒播放失败：" + e.getMessage());
        }
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.audioManager.setSpeakerphoneOn(false);
        }
    }

    private void stopReset() {
        if (this.isAsring || !this.isDialogueEnd) {
            stopAiAsr();
            send("{\"command\": \"stopRealtimeSpeechChat\"}");
        }
        this.isStopAi = true;
        this.isMutePcmByte = false;
        this.isDialogueEnd = true;
        this.isAsring = false;
        this.isPlayEndToStopAi = false;
        this.aiCommand = "";
        this.handler.removeCallbacks(this.aiAnswerTimeOutRun);
        this.handler.removeCallbacks(this.noSpeakRun);
        abandonAudioFocus();
        exitAiMsg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchBackupDomainIfNeeded(Exception ex) {
        if (ex == null) {
            return;
        }
        String message = ex.getMessage();
        if (!(ex instanceof UnknownHostException) && !(ex instanceof SSLException) && !(ex instanceof SocketTimeoutException)) {
            if (!(ex instanceof IOException) || message == null) {
                return;
            }
            if (!message.contains(p02.g.b) && !message.contains("TIMED_OUT") && !message.contains("timed out") && !message.contains("Unable to resolve host") && !message.contains("No address associated with hostname")) {
                return;
            }
        }
        if (f00.c0.equals(this.baseUrl)) {
            this.baseUrl = f00.b0;
            this.targetHost = "ai.watchfun.cn";
        } else {
            this.baseUrl = f00.b0;
            this.targetHost = "ai.watchfun.cn";
        }
        this.mUri = URI.create(this.baseUrl);
        r59.e("AiWebSocketManager", "websocket连接失败，切换域名:" + this.baseUrl + ", host:" + this.targetHost);
    }

    public byte[] convertByteBufferToBytes(ByteBuffer buffer) {
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        return bArr;
    }

    public void convertPcmToMp3(String pcmPath, String mp3Path, int outputSampleRate) {
        File file = new File(pcmPath);
        new File(mp3Path);
        if (file.exists()) {
            FFmpegSession fFmpegSessionExecute = FFmpegKit.execute(String.format(Locale.US, "-y -f s16le -ar %d -ac 1 -i \"%s\" -codec:a libmp3lame -b:a 64k -q:a 2 \"%s\"", Integer.valueOf(outputSampleRate), pcmPath.replace("\" ", "\\\" "), mp3Path.replace("\" ", "\\\" ")));
            boolean zDelete = yi5.delete(file);
            if (!ReturnCode.isSuccess(fFmpegSessionExecute.getReturnCode())) {
                r59.e("AiWebSocketManager", "PCM 转换为 MP3 失败 delete:" + zDelete);
                return;
            }
            r59.i("AiWebSocketManager", "PCM 转换为 MP3 成功:" + mp3Path + " delete:" + zDelete);
        }
    }

    public AsrDataListener getAsrDataListener() {
        return this.asrDataListener;
    }

    public String getLanguage() {
        String string = kxd.getInstance().getString("CURRENT_LANGUAGE");
        return (TextUtils.isEmpty(string) || kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true)) ? Locale.getDefault().toString() : string;
    }

    public String getOutputPath() {
        File file = new File(BaseApplication.getInstance().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/tts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public String getTestOutputPath() {
        File file = new File(BaseApplication.getInstance().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/test");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public lph getWebSocketClient() {
        return this.mWebSocketClient;
    }

    public void initPcmAudio() {
        AiAudioManager aiAudioManager = AiAudioManager.getInstance();
        if (!aiAudioManager.isInitialized()) {
            aiAudioManager.initialize(this.mContext);
        }
        aiAudioManager.startMp3Playback();
        aiAudioManager.setAudioPlayerTime(new rc7() { // from class: com.eyevue.glassapp.helper.AiWebSocketManager.5
            @Override // defpackage.rc7
            public void audioPlayEnd() {
                com.blankj.utilcode.util.f.e("AiWebSocketManager", "播放结束");
                e0b.defaultCenter().publish(new w9d());
                AiWebSocketManager aiWebSocketManager = AiWebSocketManager.this;
                if (aiWebSocketManager.isPlayEndToStopAi) {
                    aiWebSocketManager.stopAi();
                    return;
                }
                if (aiWebSocketManager.isStopAi) {
                    return;
                }
                AiWebSocketManager.this.requestAudioFocus();
                com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_answered_music);
                AiWebSocketManager.this.isMutePcmByte = false;
                AiWebSocketManager aiWebSocketManager2 = AiWebSocketManager.this;
                aiWebSocketManager2.handler.removeCallbacks(aiWebSocketManager2.noSpeakRun);
                AiWebSocketManager aiWebSocketManager3 = AiWebSocketManager.this;
                aiWebSocketManager3.handler.postDelayed(aiWebSocketManager3.noSpeakRun, aiWebSocketManager3.NO_SPEAK_TIME);
            }

            @Override // defpackage.rc7
            public void onPlaybackAudioFocusLoss() {
            }

            @Override // defpackage.rc7
            public void onPlaybackIsSuppressed() {
            }

            @Override // defpackage.rc7
            public void onPlayingChanged(boolean b) {
            }
        });
        setPcmAudioEarpieceMode();
    }

    public boolean isAsring() {
        return this.isAsring;
    }

    public boolean isCanUseAi() {
        return this.isCanUseAi;
    }

    public boolean isClose() {
        lph lphVar = this.mWebSocketClient;
        return lphVar == null || lphVar.isClosed();
    }

    public boolean isDialogueEnd() {
        return this.isDialogueEnd;
    }

    public boolean isOpen() {
        lph lphVar = this.mWebSocketClient;
        return lphVar != null && lphVar.isOpen();
    }

    public void reConnect() {
        this.connectTimes++;
        k.getCachedPool().execute(new Runnable() { // from class: ul
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$reConnect$2();
            }
        });
    }

    public void release() {
        stopAi();
        stopSocket();
    }

    public void send(String msg) {
        try {
            lph lphVar = this.mWebSocketClient;
            if (lphVar == null || !lphVar.isOpen()) {
                return;
            }
            if (!msg.contains("ping")) {
                r59.i("AiWebSocketManager", "::发数据::::" + msg);
            }
            this.mWebSocketClient.send(msg);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendPhotoMsg(String query, String imageToBase64, boolean isPhotoRecognition) {
        String language = getLanguage();
        if (!TextUtils.isEmpty(language) && (language.contains("zh_TW") || language.contains("zh_HK") || language.contains("zh_MO"))) {
            language = "zh-TW";
        }
        send(f07.toJson(new ImageCommandBean("identifyImage", query, Collections.singletonList("data:image/jpeg;base64," + imageToBase64), !isPhotoRecognition, language)));
        if (isPhotoRecognition) {
            this.isPlayEndToStopAi = true;
            this.isStopAi = false;
        }
    }

    public void setAsrDataListener(AsrDataListener asrDataListener) {
        this.asrDataListener = asrDataListener;
    }

    public void setCanUseAi(boolean canUseAi) {
        this.isCanUseAi = canUseAi;
    }

    public void setMutePcmByte(boolean mutePcmByte) {
        this.isMutePcmByte = mutePcmByte;
    }

    public void startAiAsr(boolean isPhotoRecognition) {
        r59.e("AiWebSocketManager", "startAiAsr:::" + this.isDialogueEnd);
        if (!this.isDialogueEnd) {
            this.handler.removeCallbacks(this.noSpeakRun);
            this.handler.postDelayed(this.noSpeakRun, this.NO_SPEAK_TIME);
            return;
        }
        this.isAsring = true;
        this.isMutePcmByte = false;
        this.aiCommand = "";
        this.curPcmOutputPath = getOutputPath();
        this.testPcmName = tbg.ShowDateStr(System.currentTimeMillis());
        String string = kxd.getInstance().getString("SP_KEY_LOCATION_LATITUDE");
        String string2 = kxd.getInstance().getString("SP_KEY_LOCATION_LONGITUDE");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("command", "startRealtimeSpeechChat");
            jSONObject.put("isSupportPhoto", true);
            jSONObject.put("latitude", string);
            jSONObject.put("longitude", string2);
            jSONObject.put("mode", "duplex");
            jSONObject.put("audioIsNeedHead", true);
            jSONObject.put("audioType", "1");
            jSONObject.put("audioFormat", e5c.w);
            jSONObject.put("outputSampleRate", "16000");
            jSONObject.put("role", iv6.o);
            jSONObject.put("roleName", iv6.p);
            jSONObject.put("realtimeProvider", iv6.l);
            if (iv6.n) {
                jSONObject.put("realtimeProvider", iv6.m);
            }
            String language = getLanguage();
            if (!TextUtils.isEmpty(language)) {
                if (language.contains("zh_TW") || language.contains("zh_HK") || language.contains("zh_MO")) {
                    jSONObject.put(BaseCallActivity.s1, "zh-TW");
                } else {
                    jSONObject.put(BaseCallActivity.s1, language);
                }
            }
            if (TextUtils.isEmpty(iv6.d)) {
                send(jSONObject.toString());
            } else {
                jSONObject.put("name", iv6.d);
                send(jSONObject.toString());
            }
            if (!isPhotoRecognition) {
                this.handler.removeCallbacks(this.noSpeakRun);
                this.handler.postDelayed(this.noSpeakRun, this.NO_SPEAK_TIME);
            }
            requestAudioFocus();
            k.runOnUiThread(new Runnable() { // from class: ql
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setPcmAudioEarpieceMode();
                }
            });
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public void startSocket(Context context, String appId, String apiSecret) {
        this.mContext = context;
        this.appId = appId;
        this.apiSecret = apiSecret;
        initPcmAudio();
        this.baseUrl = f00.b0;
        this.targetHost = "ai.watchfun.cn";
        com.blankj.utilcode.util.f.e("AiWebSocketManager", "baseUrl:" + this.baseUrl);
        try {
            URI uri = new URI(this.baseUrl);
            this.mUri = uri;
            initWebScoket(uri);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    public void stopAi() {
        if (this.isAsring || !getInstance().isCanUseAi()) {
            ModUtils.sendViaBle().stopVoiceRecognition();
        }
        stopReset();
        AiAudioManager.getInstance().pauseMp3Playback();
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        AiAudioManager.getInstance().clearMp3AudioQueue();
    }

    public void stopAiAsr() {
        this.isAsring = false;
    }

    public void stopAiNoStopAudio() {
        ModUtils.sendViaBle().stopVoiceRecognition();
        stopReset();
    }

    public void stopAiNoStopSdk() {
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        AiAudioManager.getInstance().pauseMp3Playback();
        AiAudioManager.getInstance().clearMp3AudioQueue();
        this.isStopAiNoStopSdk = true;
        if (this.isAsring || !this.isDialogueEnd) {
            stopAiAsr();
            send("{\"command\": \"stopRealtimeSpeechChat\"}");
        }
        this.isStopAi = true;
        this.isMutePcmByte = false;
        this.isDialogueEnd = true;
        this.isAsring = false;
        this.isPlayEndToStopAi = false;
        this.aiCommand = "";
        this.handler.removeCallbacks(this.aiAnswerTimeOutRun);
        this.handler.removeCallbacks(this.noSpeakRun);
        requestAudioFocus();
    }

    public void stopSocket() {
        try {
            try {
                lph lphVar = this.mWebSocketClient;
                if (lphVar != null && lphVar.isOpen()) {
                    this.mWebSocketClient.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.mWebSocketClient = null;
        }
    }

    public void unRegisterAsrDataListener() {
        this.asrDataListener = null;
    }

    public void send(byte[] data) {
        try {
            String str = getTestOutputPath() + rc4.b + this.testPcmName + ".pcm";
            lph lphVar = this.mWebSocketClient;
            if (lphVar != null && lphVar.isOpen()) {
                if (this.isMutePcmByte) {
                    byte[] bArr = new byte[640];
                    this.mWebSocketClient.send(bArr);
                    if (this.isSaveTestPcm) {
                        saveByteToPCMFile(bArr, str, true);
                    }
                } else {
                    this.mWebSocketClient.send(data);
                    if (this.isSaveTestPcm) {
                        saveByteToPCMFile(data, str, true);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.eyevue.glassapp.helper.AiWebSocketManager$1, reason: invalid class name */
    public class AnonymousClass1 extends lph {
        final /* synthetic */ URI val$mUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(URI serverUri, Map httpHeaders, final URI val$mUri) {
            super(serverUri, (Map<String, String>) httpHeaders);
            this.val$mUri = val$mUri;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMessage$0() {
            AiWebSocketManager.this.requestAudioFocus();
        }

        @Override // defpackage.lph
        public void onClose(int code, String reason, boolean remote) {
            AsrDataListener asrDataListener = AiWebSocketManager.this.asrDataListener;
            if (asrDataListener != null) {
                asrDataListener.onClose(code);
                AiWebSocketManager aiWebSocketManager = AiWebSocketManager.this;
                int i = aiWebSocketManager.connectTimes;
                if (i != 0 && i % 5 == 0) {
                    aiWebSocketManager.asrDataListener.onReconnectFail();
                }
                if (!TextUtils.isEmpty(AiWebSocketManager.this.asrString)) {
                    AiWebSocketManager aiWebSocketManager2 = AiWebSocketManager.this;
                    AsrDataListener asrDataListener2 = aiWebSocketManager2.asrDataListener;
                    if (asrDataListener2 != null) {
                        asrDataListener2.onUserMessage(aiWebSocketManager2.asrString, aiWebSocketManager2.curStartTimeId, true);
                    }
                    AiWebSocketManager.this.asrString = "";
                }
                if (!TextUtils.isEmpty(AiWebSocketManager.this.aiContentString)) {
                    AiWebSocketManager aiWebSocketManager3 = AiWebSocketManager.this;
                    AsrDataListener asrDataListener3 = aiWebSocketManager3.asrDataListener;
                    if (asrDataListener3 != null) {
                        asrDataListener3.onAiMessage(aiWebSocketManager3.aiContentString, aiWebSocketManager3.aiVoicePath, AiWebSocketManager.this.curStartTimeId, true);
                    }
                    AiWebSocketManager.this.aiContentString = "";
                }
            }
            AiWebSocketManager.this.stopAi();
            AiWebSocketManager.this.isDialogueEnd = true;
            AiWebSocketManager aiWebSocketManager4 = AiWebSocketManager.this;
            aiWebSocketManager4.handler.removeCallbacks(aiWebSocketManager4.aliveRun);
            AiWebSocketManager aiWebSocketManager5 = AiWebSocketManager.this;
            aiWebSocketManager5.handler.removeCallbacks(aiWebSocketManager5.reConnectRun);
            AiWebSocketManager aiWebSocketManager6 = AiWebSocketManager.this;
            aiWebSocketManager6.handler.postDelayed(aiWebSocketManager6.reConnectRun, 2000L);
            if (iv6.i) {
                return;
            }
            r59.e("AiWebSocketManager", "onClose " + code + ",reason:" + reason + ",remote:" + remote);
        }

        @Override // defpackage.lph
        public void onError(Exception e) {
            AiWebSocketManager.this.switchBackupDomainIfNeeded(e);
            AsrDataListener asrDataListener = AiWebSocketManager.this.asrDataListener;
            if (asrDataListener != null) {
                asrDataListener.onError(e);
            }
            if (iv6.i) {
                return;
            }
            r59.e("AiWebSocketManager", "Error " + e.getMessage());
        }

        @Override // defpackage.lph
        public void onMessage(ByteBuffer buffer) throws Throwable {
            super.onMessage(buffer);
            byte[] bArrConvertByteBufferToBytes = AiWebSocketManager.this.convertByteBufferToBytes(buffer);
            int iExtractMessageId = AudioHeaderExtractor.extractMessageId(bArrConvertByteBufferToBytes);
            byte[] bArrExtractPcmData = AudioHeaderExtractor.extractPcmData(bArrConvertByteBufferToBytes);
            AiWebSocketManager.this.curOutputFileName = AiWebSocketManager.this.curStartTimeId + j43.m + iExtractMessageId;
            AiWebSocketManager.this.ttsFilepath = AiWebSocketManager.this.curPcmOutputPath + rc4.b + AiWebSocketManager.this.curOutputFileName + ".mp3";
            AiWebSocketManager.saveByteToPCMFile(bArrExtractPcmData, AiWebSocketManager.this.ttsFilepath, true);
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
            if (AiWebSocketManager.this.isStopAi) {
                return;
            }
            AiAudioManager.getInstance().resumeMp3Playback();
            AiAudioManager.getInstance().addMp3AudioData(bArrExtractPcmData);
        }

        @Override // defpackage.lph
        public void onOpen(hke serverHandshake) {
            AsrDataListener asrDataListener = AiWebSocketManager.this.asrDataListener;
            if (asrDataListener != null) {
                asrDataListener.onOpen();
            }
            AiWebSocketManager aiWebSocketManager = AiWebSocketManager.this;
            aiWebSocketManager.connectTimes = 0;
            aiWebSocketManager.handler.removeCallbacks(aiWebSocketManager.aliveRun);
            AiWebSocketManager aiWebSocketManager2 = AiWebSocketManager.this;
            aiWebSocketManager2.handler.postDelayed(aiWebSocketManager2.aliveRun, 10000L);
            r59.i("AiWebSocketManager", "Opened  " + this.val$mUri);
        }

        @Override // defpackage.lph
        public void onMessage(String msg) {
            if (TextUtils.isEmpty(msg)) {
                return;
            }
            try {
                String string = new JSONObject(msg).getString("type");
                if (string.equals("pong")) {
                    return;
                }
                if (string.equals("startSpeechRecognition")) {
                    AiWebSocketManager aiWebSocketManager = AiWebSocketManager.this;
                    aiWebSocketManager.handler.removeCallbacks(aiWebSocketManager.noSpeakRun);
                    return;
                }
                if (string.equals("empty_asr")) {
                    r59.i("AiWebSocketManager", "empty_asr重新开始计时超时");
                    AiWebSocketManager aiWebSocketManager2 = AiWebSocketManager.this;
                    aiWebSocketManager2.handler.removeCallbacks(aiWebSocketManager2.noSpeakRun);
                    AiWebSocketManager aiWebSocketManager3 = AiWebSocketManager.this;
                    aiWebSocketManager3.handler.postDelayed(aiWebSocketManager3.noSpeakRun, aiWebSocketManager3.NO_SPEAK_TIME);
                    return;
                }
                if (string.equals("clearPlayingAudio")) {
                    AiAudioManager.getInstance().pauseMp3Playback();
                    AiAudioManager.getInstance().clearMp3AudioQueue();
                    return;
                }
                if (string.equals("realtimeError")) {
                    com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
                    AiWebSocketManager.this.stopAiNoStopAudio();
                    return;
                }
                com.blankj.utilcode.util.f.i("AiWebSocketManager", "onMessage:::" + msg);
                if (string.equals("audioEnd")) {
                    r59.e("AiWebSocketManager", "音频结束:::" + msg);
                    AiAudioManager.getInstance().setIsMp3AudioEnd(true);
                    return;
                }
                if (string.equals("realtimeStarted")) {
                    AiWebSocketManager.this.isDialogueEnd = false;
                    AiWebSocketManager.this.curStartTimeId = String.valueOf(System.currentTimeMillis());
                    com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
                    AiAudioManager.getInstance().pauseMp3Playback();
                    return;
                }
                if (string.equals("realtimeStopped")) {
                    AiWebSocketManager.this.isDialogueEnd = true;
                    if (!TextUtils.isEmpty(AiWebSocketManager.this.asrString) && !AiWebSocketManager.this.isStopAiNoStopSdk) {
                        AiWebSocketManager aiWebSocketManager4 = AiWebSocketManager.this;
                        AsrDataListener asrDataListener = aiWebSocketManager4.asrDataListener;
                        if (asrDataListener != null) {
                            asrDataListener.onUserMessage(aiWebSocketManager4.asrString, aiWebSocketManager4.curStartTimeId, true);
                        }
                        AiWebSocketManager.this.asrString = "";
                    }
                    if (!TextUtils.isEmpty(AiWebSocketManager.this.aiContentString)) {
                        AiWebSocketManager aiWebSocketManager5 = AiWebSocketManager.this;
                        AsrDataListener asrDataListener2 = aiWebSocketManager5.asrDataListener;
                        if (asrDataListener2 != null) {
                            asrDataListener2.onAiMessage(aiWebSocketManager5.aiContentString, aiWebSocketManager5.aiVoicePath, AiWebSocketManager.this.curStartTimeId, true);
                        }
                        AiWebSocketManager.this.aiContentString = "";
                    }
                    if (!AiWebSocketManager.this.isStopAiNoStopSdk) {
                        AiWebSocketManager.this.exitAiMsg();
                    }
                    AiWebSocketManager.this.isStopAiNoStopSdk = false;
                    return;
                }
                if (string.equals("realtimeChat")) {
                    AiMessageBean aiMessageBean = (AiMessageBean) f07.fromJson(msg, AiMessageBean.class);
                    if (TextUtils.isEmpty(aiMessageBean.getText())) {
                        return;
                    }
                    AiWebSocketManager aiWebSocketManager6 = AiWebSocketManager.this;
                    aiWebSocketManager6.handler.removeCallbacks(aiWebSocketManager6.aiAnswerTimeOutRun);
                    AiWebSocketManager.this.aiVoicePath = AiWebSocketManager.this.curPcmOutputPath + rc4.b + AiWebSocketManager.this.curStartTimeId + j43.m + aiMessageBean.getMessageId() + ".mp3";
                    AiWebSocketManager.this.aiContentString = aiMessageBean.getText();
                    AsrDataListener asrDataListener3 = AiWebSocketManager.this.asrDataListener;
                    if (asrDataListener3 != null) {
                        asrDataListener3.onAiMessage(aiMessageBean.getText(), AiWebSocketManager.this.aiVoicePath, AiWebSocketManager.this.curStartTimeId, aiMessageBean.isFinal());
                    }
                    if (aiMessageBean.isFinal()) {
                        AiWebSocketManager aiWebSocketManager7 = AiWebSocketManager.this;
                        aiWebSocketManager7.aiContentString = "";
                        if (v85.isPlayCommand(aiWebSocketManager7.aiCommand)) {
                            k.runOnUiThreadDelayed(new Runnable() { // from class: com.eyevue.glassapp.helper.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.lambda$onMessage$0();
                                }
                            }, 1500L);
                        }
                        AiWebSocketManager.this.aiCommand = "";
                        return;
                    }
                    return;
                }
                if (string.equals("visual_qa")) {
                    AiPhotoBean aiPhotoBean = (AiPhotoBean) f07.fromJson(msg, AiPhotoBean.class);
                    AsrDataListener asrDataListener4 = AiWebSocketManager.this.asrDataListener;
                    if (asrDataListener4 != null) {
                        asrDataListener4.onPhotoIdentify(aiPhotoBean.getQuery());
                        return;
                    }
                    return;
                }
                if (string.equals("general_command") || string.equals("telephone")) {
                    try {
                        AiCommandBean aiCommandBean = (AiCommandBean) f07.fromJson(msg, AiCommandBean.class);
                        AiWebSocketManager.this.aiCommand = aiCommandBean.getContent();
                        AsrDataListener asrDataListener5 = AiWebSocketManager.this.asrDataListener;
                        if (asrDataListener5 != null) {
                            asrDataListener5.onCommand(aiCommandBean.getContent(), aiCommandBean.getQueryDesc());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (string.equals("transcribe")) {
                    WsMessageBean wsMessageBean = (WsMessageBean) f07.fromJson(msg, WsMessageBean.class);
                    if (TextUtils.isEmpty(wsMessageBean.getText())) {
                        return;
                    }
                    AiWebSocketManager.this.asrString = wsMessageBean.getText();
                    AiWebSocketManager.this.isStopAi = false;
                    AiWebSocketManager aiWebSocketManager8 = AiWebSocketManager.this;
                    AsrDataListener asrDataListener6 = aiWebSocketManager8.asrDataListener;
                    if (asrDataListener6 != null) {
                        asrDataListener6.onUserMessage(aiWebSocketManager8.asrString, wsMessageBean.getStartTimeId(), wsMessageBean.isFinal());
                    }
                    if (wsMessageBean.isFinal()) {
                        if (!kxd.getInstance().getBoolean(AiWebSocketManager.IS_SUPPORT_DUPLEX, false)) {
                            AiWebSocketManager.this.isMutePcmByte = true;
                        }
                        AiWebSocketManager.this.asrString = "";
                        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playRaw(R.raw.ai_thinking_music);
                        AiWebSocketManager aiWebSocketManager9 = AiWebSocketManager.this;
                        aiWebSocketManager9.handler.removeCallbacks(aiWebSocketManager9.aiAnswerTimeOutRun);
                        AiWebSocketManager aiWebSocketManager10 = AiWebSocketManager.this;
                        aiWebSocketManager10.handler.postDelayed(aiWebSocketManager10.aiAnswerTimeOutRun, 30000L);
                    }
                    AiWebSocketManager aiWebSocketManager11 = AiWebSocketManager.this;
                    aiWebSocketManager11.handler.removeCallbacks(aiWebSocketManager11.noSpeakRun);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
