package com.watchfun.translatewebsocket;

import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.k;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.translatewebsocket.TranAiWebSocketManager;
import com.watchfun.translatewebsocket.bean.WebsocketNewConfigBean;
import com.watchfun.translatewebsocket.utils.DynamicNewMP3Merger;
import defpackage.b15;
import defpackage.f07;
import defpackage.j43;
import defpackage.nrf;
import defpackage.r59;
import defpackage.rc4;
import defpackage.ti5;
import defpackage.yi5;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TranAiWebSocketManager extends BaseNewWebSocketManager {

    @nrf({"StaticFieldLeak"})
    private static volatile TranAiWebSocketManager mTranslateSocketManager;
    private OnTtsMp3Listener onTtsMp3Listener;
    private long startTime;
    public int transMode;
    private final String TAG = "TranAiWebSocketManager";
    private final ByteArrayOutputStream pcmBuffer = new ByteArrayOutputStream();
    private ExecutorService saveMp3FileExecutor = Executors.newFixedThreadPool(1);
    private int outputSampleRate = 16000;
    private final Map<String, Boolean> mSegmentCallbackFlag = new HashMap();
    public String speakerId = b15.Y4;
    public String ttsProvider = "watchTts";
    public String asrProvider = "";
    public String translationProvider = "";
    public String language = "";
    public String targetLanguage = "";
    public String outputRate = "";
    private final Map<String, ByteArrayOutputStream> mMp3DataCache = new HashMap();
    private final DynamicNewMP3Merger dynamicMP3Merger = new DynamicNewMP3Merger();

    public interface OnTtsMp3Listener {
        void onTtsMp3(byte[] bArr, boolean z, boolean z2, String str, int i, String str2);
    }

    public TranAiWebSocketManager() {
        AudioNewRecorder.getInstance().createDefaultAudio();
    }

    public static TranAiWebSocketManager getInstance() {
        if (mTranslateSocketManager == null) {
            synchronized (TranAiWebSocketManager.class) {
                try {
                    if (mTranslateSocketManager == null) {
                        mTranslateSocketManager = new TranAiWebSocketManager();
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
        r59.i("TranAiWebSocketManager", "PCM转MP3: " + str2);
        try {
            convertPcmToMp3(str, str2, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$release$1(File file) {
        return file.getName().toLowerCase().endsWith(".pcm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$2() {
        yi5.deleteFilesInDirWithFilter(new File(getOutputPath()), new FileFilter() { // from class: mhg
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return TranAiWebSocketManager.lambda$release$1(file);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startWssRecord$3(byte[] bArr, int i, int i2) {
        send(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startWssRecord$4(byte[] bArr, int i, int i2) {
        send(bArr);
    }

    private void resetData() {
        this.handler.removeCallbacks(this.stopRun);
        this.sttContent = "";
        this.sttTransContent = "";
        this.asrString = "";
        this.asrTransString = "";
        this.ttsFilepath = "";
        BaseNewWebSocketManager.isStartAsr = false;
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

    private synchronized void saveMp3ToFile(String str) {
        try {
            if (!yi5.isFileExists(str)) {
                yi5.createOrExistsFile(str);
            }
            saveByteToPCMFile(this.dynamicMP3Merger.merge(), str, true);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void start(String str) {
        if (!TextUtils.isEmpty(str)) {
            yi5.createOrExistsFile(str);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("startAsrPcmTest>>:");
        sb.append(str);
        startWssRecord(str);
        this.mSegmentCallbackFlag.put(this.curStartTimeId, Boolean.FALSE);
        this.ttsFilepath = "";
        this.isAsring = true;
        this.handler.removeCallbacks(this.stopRun);
        this.handler.postDelayed(this.stopRun, this.VAD_START);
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
        send(f07.toJson(new WebsocketNewConfigBean("init", this.language, this.targetLanguage, this.transMode, "", this.sampleRate, this.outputRate, this.speakerId, this.asrProvider, this.translationProvider, this.ttsProvider, System.currentTimeMillis())));
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onAudioEnd(String str, int i, String str2, final int i2) {
        super.onAudioEnd(str, i, str2, i2);
        this.outputSampleRate = i2;
        if (TextUtils.isEmpty(str)) {
            r59.e("TranAiWebSocketManager", "onAudioEnd: startTimeId为空，跳过");
            return;
        }
        if (!str2.contains(ti5.c) || this.isAsring) {
            String str3 = getOutputPath() + rc4.b + str + ".mp3";
            if (yi5.isFileExists(str3) && !this.mSegmentCallbackFlag.getOrDefault(str, Boolean.FALSE).booleanValue() && !this.isAsring) {
                r59.i("TranAiWebSocketManager", "兜底回调：" + str3);
                this.asrDataListener.onTts(yi5.getFileByPath(str3));
                this.mSegmentCallbackFlag.put(str, Boolean.TRUE);
            }
        } else {
            final String str4 = getOutputPath() + rc4.b + str + ".pcm";
            k.getSinglePool().execute(new Runnable() { // from class: qhg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAudioEnd$0(str4, i2);
                }
            });
            this.pcmBuffer.reset();
        }
        BaseNewWebSocketManager.AsrDataListener asrDataListener = this.asrDataListener;
        if (asrDataListener != null) {
            asrDataListener.onTtsEnd();
        }
        this.mMp3DataCache.remove(str);
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onMessage(byte[] bArr, String str, String str2, String str3, String str4, int i) throws Throwable {
        super.onMessage(bArr, str, str2, str3, str4, i);
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str)) {
            r59.i("TranAiWebSocketManager", "空数据/无效ID，跳过处理");
            return;
        }
        if (str3.contains(ti5.c)) {
            saveByteToPCMFile(bArr, getOutputPath() + rc4.b + str + j43.m + str2 + ".pcm", true);
            if (this.asrDataListener != null && this.curStartTimeId.equals(str)) {
                try {
                    this.pcmBuffer.write(bArr);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                byte[] byteArray = this.pcmBuffer.toByteArray();
                if (byteArray.length > 0 && !this.isAsring) {
                    Log.e("TranAiWebSocketManager", "发送PCM数据:" + byteArray.length);
                    this.asrDataListener.onTtsPcm(byteArray, i);
                    this.pcmBuffer.reset();
                }
            }
        } else {
            String str5 = getOutputPath() + rc4.b + str + j43.m + str2 + ".mp3";
            if (!this.mMp3DataCache.containsKey(str)) {
                this.mMp3DataCache.put(str, new ByteArrayOutputStream());
                this.mSegmentCallbackFlag.put(str, Boolean.FALSE);
            }
            ByteArrayOutputStream byteArrayOutputStream = this.mMp3DataCache.get(str);
            try {
                byteArrayOutputStream.write(bArr);
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                saveByteToPCMFile(byteArray2, str5, false);
                if (this.asrDataListener != null && this.curStartTimeId.equals(str) && yi5.isFileExists(str5) && !this.mSegmentCallbackFlag.getOrDefault(str, Boolean.FALSE).booleanValue() && !this.isAsring && byteArray2.length > 5000) {
                    r59.i("TranAiWebSocketManager", "实时回调MP3文件给上层:" + str5);
                    this.asrDataListener.onTts(yi5.getFileByPath(str5));
                    this.mSegmentCallbackFlag.put(str, Boolean.TRUE);
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                return;
            }
        }
        this.ttsFilepath = getOutputPath() + rc4.b + str + ".mp3";
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void onReTryStartAsr() {
        super.onReTryStartAsr();
        StringBuilder sb = new StringBuilder();
        sb.append("isStartAsr>>:");
        sb.append(BaseNewWebSocketManager.isStartAsr);
        if (BaseNewWebSocketManager.isStartAsr) {
            startAsr(this.startAsrLanguage, this.startAsrTargetLanguage, this.VAD_START);
        }
    }

    public void release() {
        resetTime();
        stopAsr();
        stopSocket();
        AudioNewRecorder.getInstance().release();
        this.handler.removeCallbacksAndMessages(null);
        this.dynamicMP3Merger.release();
        this.mSegmentCallbackFlag.clear();
        this.mMp3DataCache.clear();
        if (!TextUtils.isEmpty(getOutputPath())) {
            k.getCachedPool().execute(new Runnable() { // from class: nhg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$release$2();
                }
            });
        }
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
        this.transMode = i;
        init();
    }

    public void setOnTtsMp3Listener(OnTtsMp3Listener onTtsMp3Listener) {
        this.onTtsMp3Listener = onTtsMp3Listener;
    }

    public void setOutputFormat(String str) {
        this.outputFormat = str;
    }

    public void setSpeakerId(String str) {
        this.speakerId = str;
    }

    public void setSpeakerIdAndTTSProvider() {
        setSpeakerId(b15.Y4);
        setOutputFormat(ti5.c);
        setTtsProvider(r59.a);
    }

    public void setSpeechProvider(String str) {
        this.asrProvider = str;
    }

    public void setTranslationProvider(String str) {
        this.translationProvider = str;
    }

    public void setTtsProvider(String str) {
        this.ttsProvider = str;
    }

    public void startAsr(String str, String str2, long j) {
        stop(false, this.curStartTimeId);
        if (TextUtils.isEmpty(this.sessionId)) {
            BaseNewWebSocketManager.isStartAsr = true;
        }
        this.VAD_START = j;
        this.VAD_END = j;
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
        } catch (JSONException e) {
            e.printStackTrace();
        }
        start("");
    }

    public void startWssRecord(String str) {
        if (TextUtils.isEmpty(str)) {
            AudioNewRecorder.getInstance().startRecord(new AudioNewRecorder.RecordStreamListener() { // from class: phg
                @Override // com.watchfun.translatewebsocket.AudioNewRecorder.RecordStreamListener
                public final void recordOfByte(byte[] bArr, int i, int i2) {
                    this.a.lambda$startWssRecord$4(bArr, i, i2);
                }
            });
        } else {
            AudioNewRecorder.getInstance().startRecord(str, new AudioNewRecorder.RecordStreamListener() { // from class: ohg
                @Override // com.watchfun.translatewebsocket.AudioNewRecorder.RecordStreamListener
                public final void recordOfByte(byte[] bArr, int i, int i2) {
                    this.a.lambda$startWssRecord$3(bArr, i, i2);
                }
            });
        }
    }

    @Override // com.watchfun.translatewebsocket.BaseNewWebSocketManager
    public void stop(boolean z, String str) {
        super.stop(z, str);
        AudioNewRecorder.getInstance().stopRecord();
        if (this.isAsring) {
            this.isAsring = false;
            if (!TextUtils.isEmpty(str)) {
                this.mSegmentCallbackFlag.remove(str);
            }
            if (this.asrDataListener != null) {
                if (!TextUtils.isEmpty(this.contentMap.get(str)) && !TextUtils.isEmpty(this.transContentMap.get(str))) {
                    this.asrDataListener.onMessageContinuous(this.contentMap.get(str), this.transContentMap.get(str), this.ttsFilepath, str, true);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("isHideViewCallback-");
                sb.append(z);
                if (z) {
                    this.asrDataListener.onStopRecord();
                }
            }
            resetData();
        }
    }
}
