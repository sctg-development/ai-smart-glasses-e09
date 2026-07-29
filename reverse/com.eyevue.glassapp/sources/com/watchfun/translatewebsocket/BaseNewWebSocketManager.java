package com.watchfun.translatewebsocket;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.arthenica.ffmpegkit.ReturnCode;
import com.blankj.utilcode.util.k;
import com.watchfun.translatewebsocket.bean.WsNewTransMessageBean;
import com.watchfun.translatewebsocket.utils.AudioNewHeaderExtractor;
import com.watchfun.translatewebsocket.utils.MD5NewUtil;
import defpackage.ax4;
import defpackage.e5c;
import defpackage.f00;
import defpackage.f07;
import defpackage.hke;
import defpackage.j43;
import defpackage.lph;
import defpackage.mb7;
import defpackage.p02;
import defpackage.qqh;
import defpackage.r59;
import defpackage.rc4;
import defpackage.ti5;
import defpackage.v85;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.SSLException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class BaseNewWebSocketManager {
    protected static final int DEFAULT_INPUT_SAMPLE_RATE = 44100;
    private static final long HEARTBEAT_RECONNECT_DELAY_MS = 1000;
    private static final long PONG_RECONNECT_TIMEOUT_MS = 15000;
    public static final int STATE_CLOSE = 0;
    public static final int STATE_CONNCETING = 2;
    public static final int STATE_OPEN = 1;
    private static final long WEAK_NETWORK_PONG_TIMEOUT_MS = 10000;
    public static boolean isStartAsr = false;
    private String apiSecret;
    private String appId;
    protected AsrDataListener asrDataListener;
    protected String asrString;
    protected String asrTransString;
    protected String curStartTimeId;
    protected boolean isAsring;
    protected String lastNotSendStartMsg;
    protected Context mContext;
    private URI mUri;
    protected lph mWebSocketClient;
    private Map<String, String> mWebsocketHeaders;
    public int messageId;
    private OnNetworkStateListener networkStateListener;
    private OnWebsockeOpentListener onWebsockeOpentListener;
    protected String sourLanguage;
    public long startTimeId;
    protected String sttContent;
    protected String sttTransContent;
    private String targetHost;
    protected String ttsFilepath;
    private final String TAG = "BaseNewWebSocketManager";
    protected long VAD_START = 8000;
    protected long VAD_END = 8000;
    public String startAsrLanguage = "";
    public String startAsrTargetLanguage = "";
    protected final Handler handler = new Handler(Looper.getMainLooper());
    protected final long ALIVE_TIME = 3000;
    protected int model = 1;
    public final int FREETALK_MODE = 1;
    public final int TRANS_MODE = 2;
    public final int EAR_PHONE_MODE = 3;
    public final int GLASSES_PHONE_MODE = 4;
    public final int TWO_EAR_MODE = 5;
    public final int SIMULTANEOUS_TRANS_MODE = 6;
    public final int CARD_SIMULTANEOUS_TRANS_MODE = 7;
    public final int VIDEO_CALL_TRANS_MODEL = 8;
    public final int REAL_TIME_TRANS_MODEL = 9;
    public final int AI_SUBTITLES_TRANS_MODEL = 10;
    public final int CALL_TRANSLATION_MODEL = 11;
    public final int KEYSTROKE_TRANS_MODEL = 12;
    public final int TRANS_LONG_CLICK_MODE = 13;
    public int connectTimes = 0;
    public final int CONNECT_TIMES_TIP = 5;
    public Map<String, String> contentMap = new HashMap();
    public Map<String, String> transContentMap = new HashMap();
    protected boolean handleSpeechStopped = true;
    protected boolean isSendPcmData = true;
    protected volatile int connectState = 0;
    public String BACKUP_HOST = f00.T;
    public String BACKUP_URL = "wss://" + this.BACKUP_HOST + "/ws/v2/translation";
    public String sessionId = "";
    public String outputFormat = e5c.w;
    public int outputSampleRate = 44100;
    protected int sampleRate = 44100;
    protected float inputGain = 1.0f;
    public String code = "";
    private boolean saveSendStreamToFile = true;
    private String currentAudioSegmentId = "";
    private boolean isAudioSegmentStarted = false;
    private boolean isAudioSegmentEnded = false;
    private boolean isAudioSegmentCallbacked = false;
    private volatile int missedPongCount = 0;
    private volatile long lastPongTimestamp = 0;
    private volatile long lastPingTimestamp = 0;
    private volatile long waitingPongSinceTimestamp = 0;
    private volatile long lastSendUnavailableLogTs = 0;
    private volatile long lastSendUnavailableReconnectTs = 0;
    private volatile NetworkState networkState = NetworkState.CONNECTING;
    private volatile boolean heartbeatReconnectInProgress = false;
    public final Runnable stopRun = new Runnable() { // from class: com.watchfun.translatewebsocket.BaseNewWebSocketManager.2
        @Override // java.lang.Runnable
        public void run() {
            AsrDataListener asrDataListener = BaseNewWebSocketManager.this.asrDataListener;
            if (asrDataListener != null) {
                asrDataListener.onVadTimeOut();
            }
            BaseNewWebSocketManager.this.stopAsr();
            BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
            baseNewWebSocketManager.stop(true, baseNewWebSocketManager.curStartTimeId);
        }
    };
    public final Runnable reConnectRun = new Runnable() { // from class: jq0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.reConnect();
        }
    };
    private final Runnable weakNetworkCheckRun = new Runnable() { // from class: kq0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.handleWeakNetworkTimeout();
        }
    };
    private final Runnable pongReconnectCheckRun = new Runnable() { // from class: lq0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.handlePongReconnectTimeout();
        }
    };
    private final Runnable socketUnavailableReconnectRun = new Runnable() { // from class: mq0
        @Override // java.lang.Runnable
        public final void run() {
            this.a.triggerSocketUnavailableReconnect();
        }
    };
    public final Runnable aliveRun = new Runnable() { // from class: com.watchfun.translatewebsocket.BaseNewWebSocketManager.3
        @Override // java.lang.Runnable
        public void run() {
            lph lphVar = BaseNewWebSocketManager.this.mWebSocketClient;
            if (lphVar == null || !lphVar.isOpen()) {
                r59.w("BaseNewWebSocketManager", "heartbeat: websocket not open, connectState=" + BaseNewWebSocketManager.this.connectState + ", missedPongCount=" + BaseNewWebSocketManager.this.missedPongCount + ", waitingPongSince=" + BaseNewWebSocketManager.this.waitingPongSinceTimestamp);
                BaseNewWebSocketManager.this.triggerSocketUnavailableReconnect();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zIsDeviceNetworkAvailable = BaseNewWebSocketManager.this.isDeviceNetworkAvailable();
            if (!zIsDeviceNetworkAvailable) {
                BaseNewWebSocketManager.this.updateNetworkState(NetworkState.NO_NETWORK, "heartbeat local network unavailable");
            } else if (BaseNewWebSocketManager.this.networkState == NetworkState.NO_NETWORK) {
                BaseNewWebSocketManager.this.updateNetworkState(NetworkState.CONNECTING, "heartbeat local network available, wait pong");
            }
            BaseNewWebSocketManager.this.lastPingTimestamp = jCurrentTimeMillis;
            BaseNewWebSocketManager.this.send("{\"command\":\"ping\",\"timestamp\":" + jCurrentTimeMillis + qqh.e);
            BaseNewWebSocketManager.access$008(BaseNewWebSocketManager.this);
            if (BaseNewWebSocketManager.this.waitingPongSinceTimestamp <= 0) {
                BaseNewWebSocketManager.this.waitingPongSinceTimestamp = jCurrentTimeMillis;
                BaseNewWebSocketManager.this.schedulePongTimeoutChecks();
                r59.i("BaseNewWebSocketManager", "heartbeat: start waiting pong, pingTs=" + jCurrentTimeMillis);
            }
            long j = jCurrentTimeMillis - BaseNewWebSocketManager.this.waitingPongSinceTimestamp;
            r59.d("BaseNewWebSocketManager", "heartbeat: ping sent, pingTs=" + jCurrentTimeMillis + ", noPongDuration=" + j + "ms, missedPongCount=" + BaseNewWebSocketManager.this.missedPongCount + ", networkState=" + BaseNewWebSocketManager.this.networkState);
            if (!zIsDeviceNetworkAvailable) {
                BaseNewWebSocketManager.this.updateNetworkState(NetworkState.NO_NETWORK, "heartbeat ping sent but local network unavailable");
            } else if (j >= 10000) {
                BaseNewWebSocketManager.this.updateNetworkState(NetworkState.WEAK_NETWORK, "no pong for " + j + "ms");
            } else if (BaseNewWebSocketManager.this.networkState == NetworkState.NO_NETWORK) {
                BaseNewWebSocketManager.this.updateNetworkState(NetworkState.CONNECTING, "heartbeat ping sent but pong pending");
            }
            if (BaseNewWebSocketManager.this.waitingPongSinceTimestamp > 0 && j >= 15000) {
                BaseNewWebSocketManager.this.triggerHeartbeatTimeoutReconnect(jCurrentTimeMillis);
            } else {
                BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                baseNewWebSocketManager.handler.postDelayed(baseNewWebSocketManager.aliveRun, 3000L);
            }
        }
    };

    public static class AsrDataListener implements DataListener {
        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onClose(int i) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onError(Exception exc) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onMessageContinuous(String str, String str2, String str3, String str4, boolean z) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onMessageOnce(String str, String str2, String str3, String str4, String str5, boolean z) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onOpen() {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onReconnectFail() {
        }

        public void onSpeakInfo(WsNewTransMessageBean wsNewTransMessageBean) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onStopRecord() {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTts(File file) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTtsEnd() {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTtsMp3(byte[] bArr) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onTtsPcm(byte[] bArr, int i) {
        }

        @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager.DataListener
        public void onVadTimeOut() {
        }
    }

    public interface DataListener {
        void onClose(int i);

        void onError(Exception exc);

        void onMessageContinuous(String str, String str2, String str3, String str4, boolean z);

        void onMessageOnce(String str, String str2, String str3, String str4, String str5, boolean z);

        void onOpen();

        void onReconnectFail();

        void onStopRecord();

        void onTts(File file);

        void onTtsEnd();

        void onTtsMp3(byte[] bArr);

        void onTtsPcm(byte[] bArr, int i);

        void onVadTimeOut();
    }

    public enum NetworkState {
        NORMAL(1, "正常"),
        WEAK_NETWORK(2, "弱网"),
        NO_NETWORK(3, "没网"),
        CONNECTING(4, "连接中");

        private final int code;
        private final String description;

        NetworkState(int i, String str) {
            this.code = i;
            this.description = str;
        }

        public int getCode() {
            return this.code;
        }

        public String getDescription() {
            return this.description;
        }
    }

    public interface OnNetworkStateListener {
        void onChanged(NetworkState networkState, int i, long j, String str);
    }

    public interface OnWebsockeOpentListener {
        void onOpen();
    }

    public static /* synthetic */ int access$008(BaseNewWebSocketManager baseNewWebSocketManager) {
        int i = baseNewWebSocketManager.missedPongCount;
        baseNewWebSocketManager.missedPongCount = i + 1;
        return i;
    }

    private Map<String, String> buildHttpHeader() {
        HashMap map = new HashMap();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strStringToMD5 = MD5NewUtil.stringToMD5(this.appId + this.apiSecret + strValueOf);
        map.put("x-request-appid", this.appId);
        map.put("x-request-timestamp", strValueOf);
        map.put("x-request-sign", strStringToMD5);
        map.put(mb7.w, this.targetHost);
        Map<String, String> map2 = this.mWebsocketHeaders;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelPongTimeoutChecks() {
        this.handler.removeCallbacks(this.weakNetworkCheckRun);
        this.handler.removeCallbacks(this.pongReconnectCheckRun);
    }

    private void forceReconnect(String str) {
        if (this.heartbeatReconnectInProgress) {
            return;
        }
        this.heartbeatReconnectInProgress = true;
        r59.w("BaseNewWebSocketManager", str);
        this.waitingPongSinceTimestamp = 0L;
        cancelPongTimeoutChecks();
        this.handler.removeCallbacks(this.aliveRun);
        stopSocket();
        this.handler.removeCallbacks(this.reConnectRun);
        this.handler.postDelayed(this.reConnectRun, 1000L);
    }

    private String getTtsFilePath(String str, String str2) {
        int i = this.model;
        if (i != 1 && i != 7) {
            return getOutputPath() + rc4.b + str + ".mp3";
        }
        return getOutputPath() + rc4.b + str + j43.m + str2 + ".mp3";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAudioByteMessage(long j, int i, byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        onMessage(bArr, String.valueOf(j), String.valueOf(i), this.outputFormat, this.ttsFilepath, this.outputSampleRate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAudioEndMessage(long j, int i, String str, int i2) {
        if (j <= 0) {
            return;
        }
        onAudioEnd(String.valueOf(j), i, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOpen() {
        onOpen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePong() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r59.i("BaseNewWebSocketManager", "heartbeat: recv pong, noPongDuration=" + (this.waitingPongSinceTimestamp > 0 ? jCurrentTimeMillis - this.waitingPongSinceTimestamp : 0L) + "ms, missedPongCount=" + this.missedPongCount + ", lastPingTimestamp=" + this.lastPingTimestamp);
        this.missedPongCount = 0;
        this.lastPongTimestamp = jCurrentTimeMillis;
        this.waitingPongSinceTimestamp = 0L;
        cancelPongTimeoutChecks();
        updateNetworkState(NetworkState.NORMAL, "receive pong", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePongReconnectTimeout() {
        if (this.waitingPongSinceTimestamp <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.waitingPongSinceTimestamp;
        if (j < 15000) {
            this.handler.postDelayed(this.pongReconnectCheckRun, 15000 - j);
        } else {
            triggerHeartbeatTimeoutReconnect(jCurrentTimeMillis);
        }
    }

    private void handleReTryStartAsr() {
        onReTryStartAsr();
    }

    private void handleSpeechStoppedMessage(String str) {
        if (this.handleSpeechStopped) {
            r59.i("BaseNewWebSocketManager", "statusValue :" + str);
            stop(true, this.curStartTimeId);
            this.contentMap.remove(this.curStartTimeId);
            this.transContentMap.remove(this.curStartTimeId);
            r59.i("BaseNewWebSocketManager", "后台停止识别！当前会话:" + this.curStartTimeId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleStatusMessage(JSONObject jSONObject, long j) {
        try {
            r59.i("BaseNewWebSocketManager", "onMessage: " + jSONObject.toString());
            JSONObject jSONObject2 = jSONObject.getJSONObject("status");
            String string = jSONObject2.getString("status");
            r59.i("BaseNewWebSocketManager", "sessionId: " + this.sessionId + " | status: " + string + " | message: " + jSONObject2.getString(ax4.h) + " | jsonTimestamp: " + jSONObject.optLong("timestamp", 0L) + " | paramTimestamp: " + j);
            if (string.equals("initialized")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("ext");
                this.outputFormat = jSONObject3.getString("outputFormat");
                this.outputSampleRate = jSONObject3.getInt("outputSampleRate");
                r59.i("BaseNewWebSocketManager", "outputFormat: " + this.outputFormat + " | outputSampleRate: " + this.outputSampleRate);
                handleReTryStartAsr();
            }
            if (string.equals("stopped")) {
                handleSpeechStoppedMessage(string);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTranscribeMessage(JSONObject jSONObject, long j, int i, long j2) {
        try {
            WsNewTransMessageBean wsNewTransMessageBean = (WsNewTransMessageBean) f07.fromJson(jSONObject.getJSONObject("translation").toString(), WsNewTransMessageBean.class);
            this.sourLanguage = wsNewTransMessageBean.getSourceLanguage();
            this.asrString = wsNewTransMessageBean.getSourceText();
            this.asrTransString = wsNewTransMessageBean.getTargetText();
            String ttsFilePath = getTtsFilePath(String.valueOf(j2), String.valueOf(i));
            this.ttsFilepath = ttsFilePath;
            r59.i("BaseNewWebSocketManager", "ttsFilepath--------------=" + this.ttsFilepath);
            updateContentCache(j2, wsNewTransMessageBean);
            AsrDataListener asrDataListener = this.asrDataListener;
            if (asrDataListener != null) {
                asrDataListener.onMessageContinuous(this.sttContent, this.sttTransContent, ttsFilePath, String.valueOf(j2), wsNewTransMessageBean.isFinal());
                this.asrDataListener.onMessageOnce(this.sourLanguage, this.asrString, this.asrTransString, ttsFilePath, String.valueOf(j2), wsNewTransMessageBean.isFinal());
                this.asrDataListener.onSpeakInfo(wsNewTransMessageBean);
            }
            if (wsNewTransMessageBean.isFinal()) {
                this.asrString = "";
                this.asrTransString = "";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWeakNetworkTimeout() {
        if (this.waitingPongSinceTimestamp <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.waitingPongSinceTimestamp;
        if (jCurrentTimeMillis < 10000) {
            this.handler.postDelayed(this.weakNetworkCheckRun, 10000 - jCurrentTimeMillis);
            return;
        }
        if (!isDeviceNetworkAvailable()) {
            updateNetworkState(NetworkState.NO_NETWORK, "no pong and local network unavailable");
            return;
        }
        updateNetworkState(NetworkState.WEAK_NETWORK, "no pong for " + jCurrentTimeMillis + "ms");
    }

    private void initWebScoket(URI uri) {
        final String host = uri.getHost();
        final String path = uri.getPath();
        r59.e("BaseNewWebSocketManager", "initWebScoket 当前uri : " + path + " 当前 reqHost : " + host);
        final String scheme = uri.getScheme();
        k.getCachedPool().execute(new Runnable() { // from class: nq0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initWebScoket$0(host);
            }
        });
        if (this.mWebSocketClient == null || this.connectState == 0) {
            this.mWebSocketClient = new lph(uri, buildHttpHeader()) { // from class: com.watchfun.translatewebsocket.BaseNewWebSocketManager.1
                @Override // defpackage.lph
                public void onClose(int i, String str, boolean z) {
                    BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                    if (this != baseNewWebSocketManager.mWebSocketClient) {
                        r59.d("BaseNewWebSocketManager", "ignore stale onClose callback, code=" + i + ", reason=" + str);
                        return;
                    }
                    baseNewWebSocketManager.connectState = 0;
                    BaseNewWebSocketManager.this.waitingPongSinceTimestamp = 0L;
                    BaseNewWebSocketManager.this.heartbeatReconnectInProgress = false;
                    BaseNewWebSocketManager.this.cancelPongTimeoutChecks();
                    BaseNewWebSocketManager.this.updateDisconnectedStateByNetwork("websocket closed code=" + i + ", reason=" + str);
                    r59.d("BaseNewWebSocketManager", "stop--111-");
                    AsrDataListener asrDataListener = BaseNewWebSocketManager.this.asrDataListener;
                    if (asrDataListener != null) {
                        asrDataListener.onClose(i);
                        BaseNewWebSocketManager baseNewWebSocketManager2 = BaseNewWebSocketManager.this;
                        int i2 = baseNewWebSocketManager2.connectTimes;
                        if (i2 != 0 && i2 % 5 == 0) {
                            baseNewWebSocketManager2.asrDataListener.onReconnectFail();
                        }
                    }
                    BaseNewWebSocketManager baseNewWebSocketManager3 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager3.handler.removeCallbacks(baseNewWebSocketManager3.aliveRun);
                    BaseNewWebSocketManager baseNewWebSocketManager4 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager4.handler.removeCallbacks(baseNewWebSocketManager4.reConnectRun);
                    if (1000 != i) {
                        BaseNewWebSocketManager baseNewWebSocketManager5 = BaseNewWebSocketManager.this;
                        baseNewWebSocketManager5.handler.postDelayed(baseNewWebSocketManager5.reConnectRun, 2000L);
                    }
                    BaseNewWebSocketManager baseNewWebSocketManager6 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager6.stop(true, baseNewWebSocketManager6.curStartTimeId);
                }

                @Override // defpackage.lph
                public void onError(Exception exc) {
                    BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                    if (this != baseNewWebSocketManager.mWebSocketClient) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("ignore stale onError callback, error=");
                        sb.append(exc == null ? "null" : exc.getClass().getSimpleName());
                        r59.d("BaseNewWebSocketManager", sb.toString());
                        return;
                    }
                    baseNewWebSocketManager.connectState = 0;
                    BaseNewWebSocketManager baseNewWebSocketManager2 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager2.sessionId = "";
                    baseNewWebSocketManager2.waitingPongSinceTimestamp = 0L;
                    BaseNewWebSocketManager.this.heartbeatReconnectInProgress = false;
                    BaseNewWebSocketManager.this.cancelPongTimeoutChecks();
                    BaseNewWebSocketManager.this.updateDisconnectedStateByNetwork("websocket error " + exc.getClass().getSimpleName());
                    if ((exc instanceof UnknownHostException) || (exc instanceof SSLException) || (exc instanceof SocketTimeoutException) || ((exc instanceof IOException) && exc.getMessage() != null && (exc.getMessage().contains(p02.g.b) || exc.getMessage().contains("TIMED_OUT") || exc.getMessage().contains("Unable to resolve host") || exc.getMessage().contains("No address associated with hostname")))) {
                        BaseNewWebSocketManager baseNewWebSocketManager3 = BaseNewWebSocketManager.this;
                        baseNewWebSocketManager3.mUri = URI.create(baseNewWebSocketManager3.BACKUP_URL);
                        BaseNewWebSocketManager baseNewWebSocketManager4 = BaseNewWebSocketManager.this;
                        baseNewWebSocketManager4.targetHost = baseNewWebSocketManager4.BACKUP_HOST;
                    }
                    AsrDataListener asrDataListener = BaseNewWebSocketManager.this.asrDataListener;
                    if (asrDataListener != null) {
                        asrDataListener.onError(exc);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:37:0x0088  */
                @Override // defpackage.lph
                public void onMessage(String str) {
                    if (this != BaseNewWebSocketManager.this.mWebSocketClient) {
                        r59.d("BaseNewWebSocketManager", "ignore stale onMessage callback");
                    }
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    r59.d("BaseNewWebSocketManager", "msg=" + str);
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        String string = jSONObject.getString("type");
                        switch (string) {
                            case "status":
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("status");
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("status", "");
                                    r59.d("BaseNewWebSocketManager", "status消息：状态=" + strOptString + ", 描述=" + jSONObjectOptJSONObject.optString(ax4.h, ""));
                                    if ("stopped".equals(strOptString)) {
                                        r59.d("BaseNewWebSocketManager", "收到停止指令，执行停止逻辑");
                                        BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                                        baseNewWebSocketManager.stop(true, baseNewWebSocketManager.curStartTimeId);
                                    }
                                }
                                BaseNewWebSocketManager baseNewWebSocketManager2 = BaseNewWebSocketManager.this;
                                baseNewWebSocketManager2.sessionId = jSONObject.optString("sessionId", baseNewWebSocketManager2.sessionId);
                                long j = jSONObject.getLong("timestamp");
                                r59.d("BaseNewWebSocketManager", "messageType=" + string + " timestamp=" + j);
                                BaseNewWebSocketManager.this.handleStatusMessage(jSONObject, j);
                                break;
                            case "pong":
                                BaseNewWebSocketManager.this.handlePong();
                                break;
                            case "audio":
                            case "audioEnd":
                            case "stopped":
                                break;
                            case "translation":
                                long j2 = jSONObject.getLong("timestamp");
                                int i = jSONObject.getInt("messageId");
                                BaseNewWebSocketManager.this.startTimeId = jSONObject.getLong("startTime");
                                BaseNewWebSocketManager baseNewWebSocketManager3 = BaseNewWebSocketManager.this;
                                baseNewWebSocketManager3.handleTranscribeMessage(jSONObject, j2, i, baseNewWebSocketManager3.startTimeId);
                                BaseNewWebSocketManager baseNewWebSocketManager4 = BaseNewWebSocketManager.this;
                                baseNewWebSocketManager4.handler.removeCallbacks(baseNewWebSocketManager4.stopRun);
                                BaseNewWebSocketManager baseNewWebSocketManager5 = BaseNewWebSocketManager.this;
                                baseNewWebSocketManager5.handler.postDelayed(baseNewWebSocketManager5.stopRun, baseNewWebSocketManager5.VAD_END);
                                break;
                            case "error":
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("error");
                                if (jSONObjectOptJSONObject2 != null) {
                                    BaseNewWebSocketManager.this.code = jSONObjectOptJSONObject2.getString(ax4.e);
                                    BaseNewWebSocketManager baseNewWebSocketManager6 = BaseNewWebSocketManager.this;
                                    baseNewWebSocketManager6.stop(true, baseNewWebSocketManager6.curStartTimeId);
                                    break;
                                }
                                break;
                            default:
                                r59.i("BaseNewWebSocketManager", "未知消息类型: " + string);
                                break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // defpackage.lph
                public void onOpen(hke hkeVar) {
                    BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                    if (this != baseNewWebSocketManager.mWebSocketClient) {
                        r59.d("BaseNewWebSocketManager", "ignore stale onOpen callback");
                        return;
                    }
                    baseNewWebSocketManager.connectState = 1;
                    BaseNewWebSocketManager.this.missedPongCount = 0;
                    BaseNewWebSocketManager.this.waitingPongSinceTimestamp = 0L;
                    BaseNewWebSocketManager.this.heartbeatReconnectInProgress = false;
                    BaseNewWebSocketManager.this.cancelPongTimeoutChecks();
                    BaseNewWebSocketManager.this.updateNetworkState(NetworkState.NORMAL, "websocket opened", true);
                    r59.e("BaseNewWebSocketManager", "onOpen:");
                    BaseNewWebSocketManager baseNewWebSocketManager2 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager2.handler.removeCallbacks(baseNewWebSocketManager2.socketUnavailableReconnectRun);
                    BaseNewWebSocketManager baseNewWebSocketManager3 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager3.handler.removeCallbacks(baseNewWebSocketManager3.aliveRun);
                    BaseNewWebSocketManager baseNewWebSocketManager4 = BaseNewWebSocketManager.this;
                    baseNewWebSocketManager4.handler.postDelayed(baseNewWebSocketManager4.aliveRun, 3000L);
                    BaseNewWebSocketManager.this.handleOpen();
                    if (!TextUtils.isEmpty(BaseNewWebSocketManager.this.lastNotSendStartMsg)) {
                        BaseNewWebSocketManager baseNewWebSocketManager5 = BaseNewWebSocketManager.this;
                        if (baseNewWebSocketManager5.lastNotSendStartMsg.contains(baseNewWebSocketManager5.curStartTimeId)) {
                            r59.e("BaseNewWebSocketManager", "当前的会话start发送失败，websocket连接成功后再发送一次:" + BaseNewWebSocketManager.this.lastNotSendStartMsg);
                            BaseNewWebSocketManager baseNewWebSocketManager6 = BaseNewWebSocketManager.this;
                            baseNewWebSocketManager6.send(baseNewWebSocketManager6.lastNotSendStartMsg);
                        }
                    }
                    BaseNewWebSocketManager.this.notifyOpenCallbacks();
                    r59.e("BaseNewWebSocketManager", "reqHost=" + host + " reqUrl=" + path + " reqProtol=" + scheme + "resCode=1000 action=onOpen resMsg=(null)");
                }

                @Override // defpackage.lph
                public void onMessage(ByteBuffer byteBuffer) {
                    if (this != BaseNewWebSocketManager.this.mWebSocketClient) {
                        r59.d("BaseNewWebSocketManager", "ignore stale onMessage(bytes) callback");
                        return;
                    }
                    super.onMessage(byteBuffer);
                    try {
                        byte[] bArrByteBufferToByteArraySafe = AudioNewHeaderExtractor.byteBufferToByteArraySafe(byteBuffer);
                        if (!AudioNewHeaderExtractor.hasHeaders(bArrByteBufferToByteArraySafe)) {
                            r59.i("BaseNewWebSocketManager", "文件数据长度不足，无法包含消息头部");
                            return;
                        }
                        byte[] bArrExtractPcmData = AudioNewHeaderExtractor.extractPcmData(bArrByteBufferToByteArraySafe);
                        long jExtractStartTimeId = AudioNewHeaderExtractor.extractStartTimeId(bArrByteBufferToByteArraySafe);
                        int iExtractSessionId = AudioNewHeaderExtractor.extractSessionId(bArrByteBufferToByteArraySafe);
                        r59.i("BaseNewWebSocketManager", "快速提取 - StartTimeId: " + jExtractStartTimeId);
                        r59.i("BaseNewWebSocketManager", "快速提取 - MessageId: " + iExtractSessionId);
                        if (bArrExtractPcmData != null && bArrExtractPcmData.length != 0) {
                            BaseNewWebSocketManager baseNewWebSocketManager = BaseNewWebSocketManager.this;
                            if (baseNewWebSocketManager.asrDataListener != null) {
                                if (baseNewWebSocketManager.outputFormat.equals(ti5.c)) {
                                    BaseNewWebSocketManager baseNewWebSocketManager2 = BaseNewWebSocketManager.this;
                                    baseNewWebSocketManager2.asrDataListener.onTtsPcm(bArrExtractPcmData, baseNewWebSocketManager2.outputSampleRate);
                                } else {
                                    BaseNewWebSocketManager.this.asrDataListener.onTtsMp3(bArrExtractPcmData);
                                }
                            }
                            BaseNewWebSocketManager.this.handleAudioByteMessage(jExtractStartTimeId, iExtractSessionId, bArrExtractPcmData);
                            r59.i("BaseNewWebSocketManager", "音频数据: " + bArrExtractPcmData.length);
                            r59.i("BaseNewWebSocketManager", "PCM数据长度: " + bArrExtractPcmData.length + " 字节");
                            for (byte b : bArrExtractPcmData) {
                                String.format("%02X ", Byte.valueOf(b));
                            }
                            return;
                        }
                        r59.i("BaseNewWebSocketManager", "PCM数据长度为0，视为音频流结束");
                        BaseNewWebSocketManager baseNewWebSocketManager3 = BaseNewWebSocketManager.this;
                        baseNewWebSocketManager3.handleAudioEndMessage(jExtractStartTimeId, iExtractSessionId, baseNewWebSocketManager3.outputFormat, baseNewWebSocketManager3.outputSampleRate);
                    } catch (Exception e) {
                        System.err.println("测试出错: " + e.getMessage());
                        e.printStackTrace();
                        BaseNewWebSocketManager.this.resetAudioSegmentMarkers();
                    }
                }
            };
            k.getCachedPool().execute(new Runnable() { // from class: oq0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initWebScoket$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDeviceNetworkAvailable() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Context context = this.mContext;
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception e) {
            r59.w("BaseNewWebSocketManager", "isDeviceNetworkAvailable check failed", e);
            return false;
        }
    }

    private boolean isSocketConnecting() {
        return (this.mWebSocketClient == null || this.connectState != 2 || this.mWebSocketClient.isOpen()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initWebScoket$0(String str) {
        try {
            r59.e("BaseNewWebSocketManager", "解析成功: " + Arrays.toString(InetAddress.getAllByName(str)));
        } catch (UnknownHostException unused) {
            r59.e("BaseNewWebSocketManager", "解析失败，无详细 DNS 数据");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initWebScoket$1() {
        try {
            if (this.mWebSocketClient != null) {
                this.connectState = 2;
                this.mWebSocketClient.connectBlocking();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reConnect$3() {
        try {
            initWebScoket(this.mUri);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3 A[Catch: IOException -> 0x00a2, TRY_ENTER, TRY_LEAVE, TryCatch #3 {IOException -> 0x00a2, blocks: (B:25:0x009e, B:35:0x00b3), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public /* synthetic */ void lambda$saveSendStreamBytes$2(String str, byte[] bArr) throws Throwable {
        String str2;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    File file = new File(getOutputPath(), "send_stream");
                    if (file.exists() || file.mkdirs()) {
                        String str3 = TextUtils.isEmpty(this.curStartTimeId) ? "unknown" : this.curStartTimeId;
                        if (this.sampleRate > 0) {
                            str2 = j43.m + this.sampleRate;
                        } else {
                            str2 = "";
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = ti5.c;
                        }
                        File file2 = new File(file, "send_stream_" + str3 + str2 + "." + str);
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2, true);
                        try {
                            fileOutputStream2.write(bArr);
                            fileOutputStream2.flush();
                            r59.d("BaseNewWebSocketManager", "保存发送音频流: " + file2.getAbsolutePath() + ", bytes=" + bArr.length);
                            fileOutputStream2.close();
                        } catch (Exception e) {
                            fileOutputStream = fileOutputStream2;
                            e = e;
                            e.printStackTrace();
                            if (fileOutputStream == null) {
                                return;
                            } else {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            fileOutputStream = fileOutputStream2;
                            th = th;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                }
                if (fileOutputStream == null) {
                    fileOutputStream.close();
                    return;
                }
                return;
            } catch (Throwable th2) {
                th = th2;
            }
            e.printStackTrace();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOpenCallbacks() {
        AsrDataListener asrDataListener = this.asrDataListener;
        if (asrDataListener != null) {
            asrDataListener.onOpen();
        }
        OnWebsockeOpentListener onWebsockeOpentListener = this.onWebsockeOpentListener;
        if (onWebsockeOpentListener != null) {
            onWebsockeOpentListener.onOpen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAudioSegmentMarkers() {
        this.currentAudioSegmentId = "";
        this.isAudioSegmentStarted = false;
        this.isAudioSegmentEnded = false;
        this.isAudioSegmentCallbacked = false;
    }

    private void saveSendStreamBytes(final byte[] bArr, final String str) {
        if (!this.saveSendStreamToFile || bArr == null || bArr.length == 0 || this.mContext == null) {
            return;
        }
        k.getCachedPool().execute(new Runnable() { // from class: pq0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.a.lambda$saveSendStreamBytes$2(str, bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void schedulePongTimeoutChecks() {
        this.handler.removeCallbacks(this.weakNetworkCheckRun);
        this.handler.removeCallbacks(this.pongReconnectCheckRun);
        this.handler.postDelayed(this.weakNetworkCheckRun, 10000L);
        this.handler.postDelayed(this.pongReconnectCheckRun, 15000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerHeartbeatTimeoutReconnect(long j) {
        this.connectState = 0;
        updateDisconnectedStateByNetwork("heartbeat timeout: no pong for 15000ms");
        forceReconnect("heartbeat timeout, force reconnect. waitingPongSince=" + this.waitingPongSinceTimestamp + ", now=" + j + ", missedPongCount=" + this.missedPongCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerSocketUnavailableReconnect() {
        lph lphVar = this.mWebSocketClient;
        if (lphVar != null && lphVar.isOpen()) {
            NetworkState networkState = this.networkState;
            NetworkState networkState2 = NetworkState.NORMAL;
            if (networkState != networkState2) {
                updateNetworkState(networkState2, "websocket already opened, skip reconnect");
            }
            r59.d("BaseNewWebSocketManager", "heartbeat: websocket already open, skip reconnect");
            return;
        }
        if (isSocketConnecting()) {
            updateNetworkState(NetworkState.CONNECTING, "websocket connecting, skip force reconnect");
            r59.d("BaseNewWebSocketManager", "heartbeat: websocket connecting, skip reconnect");
        } else {
            if (!isDeviceNetworkAvailable()) {
                updateNetworkState(NetworkState.NO_NETWORK, "heartbeat websocket unavailable, local network unavailable");
                this.handler.postDelayed(this.aliveRun, 3000L);
                return;
            }
            updateNetworkState(NetworkState.CONNECTING, "heartbeat websocket unavailable, start reconnect");
            if (this.heartbeatReconnectInProgress) {
                r59.d("BaseNewWebSocketManager", "heartbeat: reconnect already in progress, skip duplicate reconnect");
            } else {
                forceReconnect("heartbeat: websocket unavailable, force reconnect now");
            }
        }
    }

    private void triggerSocketUnavailableReconnectFromSend(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (isSocketConnecting()) {
            if (jCurrentTimeMillis - this.lastSendUnavailableLogTs >= 1000) {
                this.lastSendUnavailableLogTs = jCurrentTimeMillis;
                r59.d("BaseNewWebSocketManager", str + ": websocket connecting, pending only, skip reconnect");
                return;
            }
            return;
        }
        if (jCurrentTimeMillis - this.lastSendUnavailableLogTs >= 1000) {
            this.lastSendUnavailableLogTs = jCurrentTimeMillis;
            r59.w("BaseNewWebSocketManager", str + ": websocket unavailable, trigger reconnect, dataLen=" + i + ", connectState=" + this.connectState + ", isAsring=" + this.isAsring + ", reconnecting=" + this.heartbeatReconnectInProgress);
        }
        if (!this.heartbeatReconnectInProgress && jCurrentTimeMillis - this.lastSendUnavailableReconnectTs >= 1000) {
            this.lastSendUnavailableReconnectTs = jCurrentTimeMillis;
            this.handler.removeCallbacks(this.socketUnavailableReconnectRun);
            this.handler.post(this.socketUnavailableReconnectRun);
        }
    }

    private void updateContentCache(long j, WsNewTransMessageBean wsNewTransMessageBean) {
        String strValueOf = String.valueOf(j);
        r59.i("BaseNewWebSocketManager", "wsMessageBean.isFinal() =" + wsNewTransMessageBean.isFinal());
        if (!wsNewTransMessageBean.isFinal()) {
            if (TextUtils.isEmpty(this.contentMap.get(strValueOf))) {
                this.sttContent = wsNewTransMessageBean.getSourceText();
            } else {
                this.sttContent = this.contentMap.get(strValueOf) + wsNewTransMessageBean.getSourceText();
            }
            if (TextUtils.isEmpty(this.transContentMap.get(strValueOf))) {
                this.sttTransContent = wsNewTransMessageBean.getTargetText();
                return;
            }
            this.sttTransContent = this.transContentMap.get(strValueOf) + wsNewTransMessageBean.getTargetText();
            return;
        }
        if (TextUtils.isEmpty(this.contentMap.get(strValueOf))) {
            this.contentMap.put(strValueOf, wsNewTransMessageBean.getSourceText());
        } else {
            this.contentMap.put(strValueOf, this.contentMap.get(strValueOf) + wsNewTransMessageBean.getSourceText());
        }
        if (TextUtils.isEmpty(this.transContentMap.get(strValueOf))) {
            this.transContentMap.put(strValueOf, wsNewTransMessageBean.getTargetText());
        } else {
            this.transContentMap.put(strValueOf, this.transContentMap.get(strValueOf) + wsNewTransMessageBean.getTargetText());
        }
        this.sttContent = this.contentMap.get(strValueOf);
        this.sttTransContent = this.transContentMap.get(strValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDisconnectedStateByNetwork(String str) {
        if (isDeviceNetworkAvailable()) {
            updateNetworkState(NetworkState.CONNECTING, str + ", local network available");
            return;
        }
        updateNetworkState(NetworkState.NO_NETWORK, str + ", local network unavailable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkState(NetworkState networkState, String str) {
        updateNetworkState(networkState, str, false);
    }

    public void convertPcmToMp3(String str, String str2, int i) throws Exception {
        File file = new File(str);
        new File(str2);
        if (file.exists()) {
            if (!ReturnCode.isSuccess(FFmpegKit.execute(String.format(Locale.US, "-y -f s16le -ar %d -ac 1 -i \"%s\" -codec:a libmp3lame -b:a 64k -q:a 2 \"%s\"", Integer.valueOf(i), str.replace("\" ", "\\\" "), str2.replace("\" ", "\\\" "))).getReturnCode())) {
                r59.e("BaseNewWebSocketManager", "PCM 转换为 MP3 失败");
                return;
            }
            r59.i("BaseNewWebSocketManager", "PCM 转换为 MP3 成功:" + str2);
        }
    }

    public AsrDataListener getAsrDataListener() {
        return this.asrDataListener;
    }

    public int getConnectState() {
        return this.connectState;
    }

    public float getInputGain() {
        return this.inputGain;
    }

    public long getLastPingTimestamp() {
        return this.lastPingTimestamp;
    }

    public long getLastPongTimestamp() {
        return this.lastPongTimestamp;
    }

    public int getMissedPongCount() {
        return this.missedPongCount;
    }

    public NetworkState getNetworkState() {
        return this.networkState;
    }

    public String getOutputPath() {
        if (this.mContext == null) {
            return "";
        }
        File file = new File(this.mContext.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/tts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public lph getWebSocketClient() {
        return this.mWebSocketClient;
    }

    public boolean isAsring() {
        r59.d("BaseNewWebSocketManager", "--isAsring()-" + this.isAsring);
        return this.isAsring;
    }

    public boolean isClose() {
        lph lphVar = this.mWebSocketClient;
        return lphVar == null || lphVar.isClosed();
    }

    public boolean isOpen() {
        lph lphVar = this.mWebSocketClient;
        return lphVar != null && lphVar.isOpen();
    }

    public void onAudioEnd(String str, int i, String str2, int i2) {
    }

    public void onMessage(ByteBuffer byteBuffer) {
    }

    public void onNetworkStateChanged(NetworkState networkState, int i, long j, String str) {
    }

    public void onOpen() {
    }

    public void onReTryStartAsr() {
    }

    public void reConnect() {
        if (this.mUri == null) {
            r59.w("BaseNewWebSocketManager", "reConnect ignored: uri is null");
            return;
        }
        this.connectState = 2;
        this.connectTimes++;
        k.getCachedPool().execute(new Runnable() { // from class: iq0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$reConnect$3();
            }
        });
    }

    public void resetTime() {
        this.VAD_START = 8000L;
        this.VAD_END = 8000L;
    }

    public void send(String str) {
        try {
            lph lphVar = this.mWebSocketClient;
            if (lphVar != null && lphVar.isOpen()) {
                if (!str.contains("ping")) {
                    r59.i("BaseNewWebSocketManager", "发数据 : " + str);
                }
                this.mWebSocketClient.send(str);
                if (str.contains("start")) {
                    r59.i("BaseNewWebSocketManager", "发数据 : start" + str);
                    this.lastNotSendStartMsg = "";
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(str) || !str.contains("\"command\":\"start\"")) {
                if (TextUtils.isEmpty(str) || str.contains("ping") || str.contains("\"command\":\"stop\"")) {
                    return;
                }
                triggerSocketUnavailableReconnectFromSend("send text ignored", 0);
                return;
            }
            this.lastNotSendStartMsg = str;
            if (isSocketConnecting()) {
                r59.i("BaseNewWebSocketManager", "send start command pending: websocket connecting, wait onOpen");
            } else {
                triggerSocketUnavailableReconnectFromSend("send start command pending", 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendOpus(byte[] bArr) {
        try {
            lph lphVar = this.mWebSocketClient;
            if (lphVar != null && lphVar.isOpen() && this.isAsring) {
                this.mWebSocketClient.send(bArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAsrDataListener(AsrDataListener asrDataListener) {
        this.asrDataListener = asrDataListener;
    }

    public void setInputGain(float f) {
        this.inputGain = f;
        AudioNewRecorder.getInstance().setInputGain(f);
    }

    public void setLogSwitch(boolean z) {
    }

    public void setOnNetworkStateListener(OnNetworkStateListener onNetworkStateListener) {
        this.networkStateListener = onNetworkStateListener;
    }

    public void setOnWebsockeOpentListener(OnWebsockeOpentListener onWebsockeOpentListener) {
        this.onWebsockeOpentListener = onWebsockeOpentListener;
    }

    public void setSampleRate(int i) {
        if (i > 0) {
            this.sampleRate = i;
            AudioNewRecorder.getInstance().setSampleRate(i);
        } else {
            r59.w("BaseNewWebSocketManager", "setSampleRate ignored invalid sampleRate: " + i);
        }
    }

    public void setSaveSendStreamToFile(boolean z) {
        this.saveSendStreamToFile = z;
    }

    public void setSendPcmData(boolean z) {
        this.isSendPcmData = z;
    }

    public void setVadTime(long j, long j2) {
        this.VAD_START = j;
        this.VAD_END = j2;
    }

    public void startSocket(Context context, String str, String str2, String str3, String str4, Map<String, String> map) {
        this.mContext = context;
        this.appId = str2;
        this.apiSecret = str3;
        this.targetHost = str4;
        this.mWebsocketHeaders = map;
        try {
            URI uri = new URI(str);
            this.mUri = uri;
            initWebScoket(uri);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }

    public void stop(boolean z, String str) {
        r59.d("BaseNewWebSocketManager", "stop--111-");
    }

    public void stopAsr() {
        AudioNewRecorder.getInstance().stopRecord();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", v85.j);
            jSONObject.put("sessionId", this.sessionId);
            jSONObject.put("timestamp", System.currentTimeMillis());
            send(jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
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
            this.mWebSocketClient = null;
            this.handler.removeCallbacks(this.aliveRun);
            this.handler.removeCallbacks(this.stopRun);
            this.handler.removeCallbacks(this.reConnectRun);
            this.handler.removeCallbacks(this.socketUnavailableReconnectRun);
            cancelPongTimeoutChecks();
            this.lastNotSendStartMsg = "";
            this.waitingPongSinceTimestamp = 0L;
            updateDisconnectedStateByNetwork("stopSocket");
        } catch (Throwable th) {
            this.mWebSocketClient = null;
            throw th;
        }
    }

    public void unRegisterAsrDataListener() {
        this.asrDataListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkState(NetworkState networkState, String str, boolean z) {
        if (networkState == null) {
            return;
        }
        if (this.networkState != networkState || z) {
            this.networkState = networkState;
            r59.i("BaseNewWebSocketManager", "network state -> " + networkState.name() + ", reason=" + str + ", missedPongCount=" + this.missedPongCount + ", lastPongTimestamp=" + this.lastPongTimestamp);
            onNetworkStateChanged(networkState, this.missedPongCount, this.lastPongTimestamp, str);
            OnNetworkStateListener onNetworkStateListener = this.networkStateListener;
            if (onNetworkStateListener != null) {
                onNetworkStateListener.onChanged(networkState, this.missedPongCount, this.lastPongTimestamp, str);
            }
        }
    }

    public void onMessage(byte[] bArr, String str, String str2, String str3, String str4, int i) {
    }

    public void send(byte[] bArr) {
        try {
            if (this.isAsring && this.isSendPcmData) {
                lph lphVar = this.mWebSocketClient;
                int length = 0;
                if (lphVar == null) {
                    if (bArr != null) {
                        length = bArr.length;
                    }
                    triggerSocketUnavailableReconnectFromSend("send pcm ignored: websocketClient=null", length);
                } else if (!lphVar.isOpen()) {
                    if (bArr != null) {
                        length = bArr.length;
                    }
                    triggerSocketUnavailableReconnectFromSend("send pcm ignored: websocket not open", length);
                } else {
                    if (bArr == null || bArr.length <= 0) {
                        return;
                    }
                    r59.d("BaseNewWebSocketManager", "send pcm dataLen=" + bArr.length);
                    this.mWebSocketClient.send(bArr);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
