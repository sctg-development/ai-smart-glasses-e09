package com.watchfun.translatewebsocket;

import android.text.TextUtils;
import com.blankj.utilcode.util.k;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.translatewebsocket.bean.WebsocketNewConfigBean;
import defpackage.b15;
import defpackage.f07;
import defpackage.nrf;
import defpackage.r59;
import defpackage.rc4;
import defpackage.ti5;
import defpackage.yi5;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AiSubtitlesWebSocketManager extends BaseNewWebSocketManager {
    private static final long PLAYBACK_RECOVER_COOLDOWN_MS = 30000;

    @nrf({"StaticFieldLeak"})
    private static volatile AiSubtitlesWebSocketManager mTranslateSocketManager;
    private volatile boolean isRecoveringPlaybackCapture;
    private boolean isSendFileToPlay;
    private volatile long lastPlaybackRecoverTs;
    private OnMediaProjectionRecoverListener onMediaProjectionRecoverListener;
    private OnTtsMp3Listener onTtsMp3Listener;
    private long startTime;
    private final String TAG = "AiSubtitlesWebSocketManager";
    private final ByteArrayOutputStream pcmBuffer = new ByteArrayOutputStream();
    public String speakerId = b15.Y4;
    public String ttsProvider = "watchTts";
    public String asrProvider = "";
    public String translationProvider = "";
    public String language = "";
    public String targetLanguage = "";
    public String outputRate = "";
    private String outputFormat = ti5.c;

    public interface OnMediaProjectionRecoverListener {
        void onNeedRecreateMediaProjection(String str, int i, String str2);
    }

    public interface OnTtsMp3Listener {
        void onTTSMp3(byte[] bArr, boolean z, boolean z2, String str, int i, String str2);
    }

    public AiSubtitlesWebSocketManager() {
        this.VAD_START = 86400000L;
        this.VAD_END = 86400000L;
        AudioScreenRecorder.getInstance().setCaptureRecoveryListener(new AudioScreenRecorder.CaptureRecoveryListener() { // from class: com.watchfun.translatewebsocket.AiSubtitlesWebSocketManager.1
            @Override // com.watchfun.translatewebsocket.AudioScreenRecorder.CaptureRecoveryListener
            public void onNeedRecreateMediaProjection(String str, int i, String str2) {
                r59.w("AiSubtitlesWebSocketManager", "capture recovery: request mediaProjection recreate, reason=" + str + ", silentFrames=" + i + ", snapshot=" + str2);
                if (AiSubtitlesWebSocketManager.this.onMediaProjectionRecoverListener != null) {
                    AiSubtitlesWebSocketManager.this.onMediaProjectionRecoverListener.onNeedRecreateMediaProjection(str, i, str2);
                }
            }

            @Override // com.watchfun.translatewebsocket.AudioScreenRecorder.CaptureRecoveryListener
            public void onNeedRecreatePlaybackCapture(String str, int i, String str2) {
                AiSubtitlesWebSocketManager.this.tryRecoverPlaybackCapture(str, i, str2);
            }
        });
    }

    public static AiSubtitlesWebSocketManager getInstance() {
        if (mTranslateSocketManager == null) {
            synchronized (AiSubtitlesWebSocketManager.class) {
                try {
                    if (mTranslateSocketManager == null) {
                        mTranslateSocketManager = new AiSubtitlesWebSocketManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mTranslateSocketManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAudioEnd$0(String str, int i) {
        String str2 = getOutputPath() + rc4.b + yi5.getFileNameNoExtension(str) + ".mp3";
        r59.d("AiSubtitlesWebSocketManager", str + ":::mp3地址:::" + str2);
        try {
            convertPcmToMp3(str, str2, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startWssRecord$3(byte[] bArr, int i, int i2) {
        send(Arrays.copyOfRange(bArr, i, i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryRecoverPlaybackCapture$1() {
        try {
            if (this.isAsring) {
                startWssRecord();
            }
        } finally {
            this.isRecoveringPlaybackCapture = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryRecoverPlaybackCapture$2() {
        stopWssRecord();
        this.handler.postDelayed(new Runnable() { // from class: bl
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$tryRecoverPlaybackCapture$1();
            }
        }, 300L);
    }

    private void resetData() {
        this.handler.removeCallbacks(this.stopRun);
        this.sttContent = "";
        this.sttTransContent = "";
        this.asrString = "";
        this.asrTransString = "";
        this.ttsFilepath = "";
    }

    public static String saveByteBufferToPCMFile(ByteBuffer byteBuffer, String str) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(str);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, true);
                try {
                    fileOutputStream2.getChannel().write(byteBuffer);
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

    public static String saveByteToPCMFile(byte[] bArr, String str, boolean z) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(str);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, z);
                try {
                    fileOutputStream2.write(bArr);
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

    private void startWssRecord() {
        r59.i("AiSubtitlesWebSocketManager", "startWssRecord: stream-only mode, sampleRate=" + this.sampleRate);
        if (this.sampleRate > 0) {
            AudioScreenRecorder.getInstance().setSampleRate(this.sampleRate);
            r59.i("AiSubtitlesWebSocketManager", "startWssRecord: setSampleRate success, sampleRate=" + this.sampleRate);
        } else {
            r59.w("AiSubtitlesWebSocketManager", "startWssRecord: sampleRate invalid, keep recorder default sampleRate=" + this.sampleRate);
        }
        AudioScreenRecorder.getInstance().createAudioRecorder();
        r59.i("AiSubtitlesWebSocketManager", "startWssRecord: createAudioRecorder done");
        r59.i("AiSubtitlesWebSocketManager", "startWssRecord: no local audio dump, stream-only");
        AudioScreenRecorder.getInstance().startRecord(new AudioScreenRecorder.RecordStreamListener() { // from class: el
            @Override // com.watchfun.translatewebsocket.AudioScreenRecorder.RecordStreamListener
            public final void recordOfByte(byte[] bArr, int i, int i2) {
                this.a.lambda$startWssRecord$3(bArr, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryRecoverPlaybackCapture(String str, int i, String str2) {
        if (this.isAsring) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.isRecoveringPlaybackCapture) {
                r59.d("AiSubtitlesWebSocketManager", "capture recovery: skip, already recovering");
                return;
            }
            if (jCurrentTimeMillis - this.lastPlaybackRecoverTs < 30000) {
                r59.d("AiSubtitlesWebSocketManager", "capture recovery: skip by cooldown, remainMs=" + (30000 - (jCurrentTimeMillis - this.lastPlaybackRecoverTs)));
                return;
            }
            this.isRecoveringPlaybackCapture = true;
            this.lastPlaybackRecoverTs = jCurrentTimeMillis;
            r59.w("AiSubtitlesWebSocketManager", "capture recovery: restart playback capture, reason=" + str + ", silentFrames=" + i + ", snapshot=" + str2);
            this.handler.post(new Runnable() { // from class: cl
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$tryRecoverPlaybackCapture$2();
                }
            });
        }
    }

    public byte[] getMp3Bytes(byte[] bArr) {
        if (bArr != null) {
            return (byte[]) bArr.clone();
        }
        return null;
    }

    public String getOutputFormat() {
        return this.outputFormat;
    }

    public void init() {
        this.curStartTimeId = System.currentTimeMillis() + "";
        String json = f07.toJson(new WebsocketNewConfigBean("init", this.language, this.targetLanguage, 10, "", this.sampleRate, this.outputRate, this.speakerId, this.asrProvider, this.translationProvider, this.ttsProvider, System.currentTimeMillis()));
        r59.d("AiSubtitlesWebSocketManager", "init: send init command, curStartTimeId=" + this.curStartTimeId + ", sessionId=" + this.sessionId + ", sampleRate=" + this.sampleRate + ", outputRate=" + this.outputRate + ", ttsProvider=" + this.ttsProvider);
        send(json);
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onAudioEnd(String str, int i, String str2, final int i2) {
        super.onAudioEnd(str, i, str2, i2);
        this.outputSampleRate = i2;
        if (str2.contains(ti5.c) && !this.isAsring) {
            final String str3 = getOutputPath() + rc4.b + str + ".pcm";
            k.getSinglePool().execute(new Runnable() { // from class: dl
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAudioEnd$0(str3, i2);
                }
            });
            this.pcmBuffer.reset();
        } else if (yi5.isFileExists(this.ttsFilepath) && yi5.getFileByPath(this.ttsFilepath).length() > 0 && !this.isSendFileToPlay) {
            r59.e("AiSubtitlesWebSocketManager", "onAudioEnd最后回调音频数据:" + this.ttsFilepath);
            this.asrDataListener.onTts(yi5.getFileByPath(this.ttsFilepath));
            this.isSendFileToPlay = true;
        }
        BaseNewWebSocketManager.AsrDataListener asrDataListener = this.asrDataListener;
        if (asrDataListener != null) {
            asrDataListener.onTtsEnd();
        }
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onMessage(byte[] bArr, String str, String str2, String str3, String str4, int i) {
        super.onMessage(bArr, str, str2, str3, str4, i);
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onOpen() {
        super.onOpen();
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onReTryStartAsr() {
        super.onReTryStartAsr();
        r59.d("AiSubtitlesWebSocketManager", "isStartAsr>>:" + BaseNewWebSocketManager.isStartAsr);
        if (BaseNewWebSocketManager.isStartAsr) {
            startAsr(this.startAsrLanguage, this.startAsrTargetLanguage, true);
        }
    }

    public void release() {
        stopAsr();
        stopSocket();
        AudioScreenRecorder.getInstance().release();
        this.handler.removeCallbacksAndMessages(null);
        resetProvider();
        mTranslateSocketManager = null;
    }

    public void resetProvider() {
        this.speakerId = b15.Y4;
        this.ttsProvider = "watchTts";
        this.asrProvider = "";
        this.translationProvider = "";
    }

    public void sendInitCommand(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this.language = str;
        this.targetLanguage = str2;
        this.outputRate = str3;
        this.speakerId = str4;
        this.asrProvider = str5;
        this.translationProvider = str6;
        this.ttsProvider = str7;
        init();
    }

    public void setOnMediaProjectionRecoverListener(OnMediaProjectionRecoverListener onMediaProjectionRecoverListener) {
        this.onMediaProjectionRecoverListener = onMediaProjectionRecoverListener;
    }

    public void setOnTtsMp3Listener(OnTtsMp3Listener onTtsMp3Listener) {
        this.onTtsMp3Listener = onTtsMp3Listener;
    }

    public void setOutputFormat(String str) {
        this.outputFormat = str;
    }

    public void startAsr(String str, String str2, boolean z) {
        r59.i("AiSubtitlesWebSocketManager", "startAsr: enter, sourceLanguage=" + str + ", targetLanguage=" + str2 + ", isNeedSaveAudio=" + z + ", sessionId=" + this.sessionId + ", isAsring=" + this.isAsring + ", connectState=" + getConnectState() + ", sampleRate=" + this.sampleRate);
        if (z) {
            r59.i("AiSubtitlesWebSocketManager", "startAsr: ignore isNeedSaveAudio=true, pcm file saving disabled");
        }
        stop(false, this.curStartTimeId);
        if (TextUtils.isEmpty(this.sessionId)) {
            BaseNewWebSocketManager.isStartAsr = true;
        }
        this.startAsrLanguage = str;
        this.startAsrTargetLanguage = str2;
        this.curStartTimeId = String.valueOf(System.currentTimeMillis());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", "start");
            jSONObject.put("sessionId", this.sessionId);
            jSONObject.put("sourceLanguage", this.startAsrLanguage);
            jSONObject.put(BaseCallActivity.t1, this.startAsrTargetLanguage);
            jSONObject.put("timestamp", System.currentTimeMillis());
            send(jSONObject.toString());
            r59.i("AiSubtitlesWebSocketManager", "startAsr: start command sent, curStartTimeId=" + this.curStartTimeId + ", sessionId=" + this.sessionId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.isAsring = true;
        startWssRecord();
        r59.i("AiSubtitlesWebSocketManager", "startAsr: recording started, isAsring=" + this.isAsring + ", curStartTimeId=" + this.curStartTimeId);
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void stop(boolean z, String str) {
        super.stop(z, str);
        r59.d("AiSubtitlesWebSocketManager", "stop: enter, isHideViewCallback=" + z + ", startTimeId=" + str + ", isAsring=" + this.isAsring + ", sessionId=" + this.sessionId + ", curStartTimeId=" + this.curStartTimeId);
        stopWssRecord();
        if (this.isAsring) {
            this.isAsring = false;
            if (this.asrDataListener != null) {
                if (!TextUtils.isEmpty(this.sttContent) && !TextUtils.isEmpty(this.sttTransContent)) {
                    this.asrDataListener.onMessageContinuous(this.sttContent, this.sttTransContent, "", "", true);
                }
                if (!TextUtils.isEmpty(this.asrString) && !TextUtils.isEmpty(this.asrTransString)) {
                    this.asrDataListener.onMessageOnce(this.sourLanguage, this.asrString, this.asrTransString, "", "", true);
                }
                if (z) {
                    this.asrDataListener.onStopRecord();
                }
            }
            resetData();
        }
    }

    public void stopWssRecord() {
        r59.d("AiSubtitlesWebSocketManager", "stopWssRecord: sessionId=" + this.sessionId + ", curStartTimeId=" + this.curStartTimeId + ", isAsring=" + this.isAsring);
        AudioScreenRecorder.getInstance().stopRecord();
    }

    public void webSocketOpen() {
    }
}
