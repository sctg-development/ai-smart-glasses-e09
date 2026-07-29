package com.watchfun.translatewebsocket;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.text.TextUtils;
import com.blankj.utilcode.util.k;
import defpackage.nrf;
import defpackage.pxf;
import defpackage.r59;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AudioNewRecorder {
    private static final int AUDIO_CHANNEL = 16;
    private static final int AUDIO_ENCODING = 2;
    private static final int AUDIO_INPUT = 1;
    private static final int AUDIO_INPUT_VOICE_COMMUNICATION = 7;
    private static final float MAX_INPUT_GAIN = 8.0f;
    private static final float MIN_INPUT_GAIN = 0.1f;
    private static Context context;
    private final String TAG;
    private AcousticEchoCanceler aec;
    private AudioManager audioManager;
    private AudioRecord audioRecord;
    private int audioSampleRate;
    private int bufferSizeInBytes;
    private final List<String> filesName;
    private volatile float inputGain;
    private boolean isEarsMic;
    private Status status;
    private boolean useExternalControl;

    public static class AudioRecorderHolder {
        private static final AudioNewRecorder instance = new AudioNewRecorder();

        private AudioRecorderHolder() {
        }
    }

    public interface RecordStreamListener {
        void recordOfByte(byte[] bArr, int i, int i2);
    }

    public enum Status {
        STATUS_NO_READY,
        STATUS_READY,
        STATUS_START,
        STATUS_PAUSE,
        STATUS_STOP
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027 A[PHI: r3
      0x0027: PHI (r3v6 int) = (r3v2 int), (r3v3 int) binds: [B:11:0x0025, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    private void applyInputGainInPlace(byte[] bArr, int i, float f) {
        if (bArr == null || i < 2 || f == 1.0f) {
            return;
        }
        int i2 = i & (-2);
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i3 + 1;
            int iRound = Math.round(((short) ((bArr[i3] & 255) | (bArr[i4] << 8))) * f);
            int i5 = 32767;
            if (iRound > 32767) {
                iRound = i5;
            } else {
                i5 = -32768;
                if (iRound < -32768) {
                    iRound = i5;
                }
            }
            short s = (short) iRound;
            bArr[i3] = (byte) (s & 255);
            bArr[i4] = (byte) ((s >> 8) & 255);
        }
    }

    public static AudioNewRecorder getInstance() {
        return AudioRecorderHolder.instance;
    }

    public static void init(Context context2) {
        context = context2.getApplicationContext();
    }

    @pxf(16)
    private void initAcousticEchoCanceler() {
        AudioRecord audioRecord;
        try {
            releaseAcousticEchoCanceler();
            boolean zIsAvailable = AcousticEchoCanceler.isAvailable();
            r59.d("AudioNewRecorder", "AEC available: " + zIsAvailable);
            if (zIsAvailable && (audioRecord = this.audioRecord) != null && audioRecord.getState() == 1) {
                int audioSessionId = this.audioRecord.getAudioSessionId();
                r59.d("AudioNewRecorder", "AudioSessionId: " + audioSessionId);
                if (audioSessionId <= 0 || audioSessionId == -1) {
                    r59.e("AudioNewRecorder", "Invalid audioSessionId: " + audioSessionId);
                } else {
                    this.aec = AcousticEchoCanceler.create(audioSessionId);
                    StringBuilder sb = new StringBuilder();
                    sb.append("AEC created: ");
                    sb.append(this.aec != null);
                    r59.d("AudioNewRecorder", sb.toString());
                    AcousticEchoCanceler acousticEchoCanceler = this.aec;
                    if (acousticEchoCanceler != null) {
                        r59.d("AudioNewRecorder", "AEC enabled result: " + acousticEchoCanceler.setEnabled(true));
                        r59.d("AudioNewRecorder", "AEC isEnabled: " + this.aec.getEnabled());
                        r59.d("AudioNewRecorder", "AEC ID: " + this.aec.getId());
                    }
                }
            } else {
                AudioRecord audioRecord2 = this.audioRecord;
                if (audioRecord2 == null) {
                    r59.e("AudioNewRecorder", "AudioRecord is null");
                } else if (audioRecord2.getState() != 1) {
                    r59.e("AudioNewRecorder", "AudioRecord not initialized, state: " + this.audioRecord.getState());
                }
            }
        } catch (Exception e) {
            r59.e("AudioNewRecorder", "Failed to initialize AEC", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$0(RecordStreamListener recordStreamListener) {
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            r59.e("AudioNewRecorder", "线程中断", e);
        }
        readAudioData(recordStreamListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$1(String str, RecordStreamListener recordStreamListener) {
        try {
            Thread.sleep(50L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            r59.e("AudioNewRecorder", "线程中断", e);
        }
        readAudioData(str, recordStreamListener);
    }

    private byte[] normalizeAndConvertBuffer(float[] fArr) {
        if (fArr == null || fArr.length == 0) {
            return new byte[0];
        }
        int length = fArr.length;
        float[] fArr2 = new float[length];
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            float fAbs = Math.abs(fArr2[i]);
            if (fAbs > f) {
                f = fAbs;
            }
        }
        if (f > 1.0f) {
            float f2 = 1.0f / f;
            for (int i2 = 0; i2 < length; i2++) {
                fArr2[i2] = fArr2[i2] * f2;
            }
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length * 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.asFloatBuffer().put(fArr2);
        return byteBufferAllocate.array();
    }

    private void readAudioData(RecordStreamListener recordStreamListener) {
        byte[] bArr = new byte[this.bufferSizeInBytes];
        this.status = Status.STATUS_START;
        while (this.status == Status.STATUS_START) {
            try {
                int i = this.audioRecord.read(bArr, 0, this.bufferSizeInBytes);
                if (i != -3 && i != -2) {
                    applyInputGainInPlace(bArr, i, this.inputGain);
                    if (recordStreamListener != null) {
                        recordStreamListener.recordOfByte(bArr, 0, i);
                    } else {
                        continue;
                    }
                }
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "audioRecord.read error", e);
                return;
            }
        }
    }

    private void releaseAcousticEchoCanceler() {
        try {
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.setEnabled(false);
                this.aec.release();
                this.aec = null;
                r59.d("AudioNewRecorder", "AEC released");
            }
        } catch (Exception e) {
            r59.e("AudioNewRecorder", "Failed to release AEC", e);
        }
    }

    public void cancel() {
        this.filesName.clear();
        stopRecord();
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            try {
                audioManager.setBluetoothScoOn(false);
                this.audioManager.stopBluetoothSco();
                this.audioManager.setMode(0);
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "清理音频设置失败", e);
            }
        }
        releaseAcousticEchoCanceler();
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            try {
                audioRecord.release();
            } catch (Exception e2) {
                r59.e("AudioNewRecorder", "释放AudioRecord失败", e2);
            }
            this.audioRecord = null;
        }
        this.status = Status.STATUS_NO_READY;
    }

    @nrf({"MissingPermission"})
    public void createAudio(int i, int i2, int i3, int i4) {
        this.bufferSizeInBytes = AudioRecord.getMinBufferSize(i2, i3, i4);
        this.audioRecord = new AudioRecord(i, i2, i3, i4, this.bufferSizeInBytes);
        this.status = Status.STATUS_READY;
        initAcousticEchoCanceler();
    }

    @nrf({"MissingPermission"})
    public void createDefaultAudio() {
        if (context == null) {
            throw new IllegalStateException("AudioRecorder must be initialized with context first");
        }
        releaseAcousticEchoCanceler();
        this.bufferSizeInBytes = AudioRecord.getMinBufferSize(this.audioSampleRate, 16, 2);
        r59.d("AudioNewRecorder", "createDefaultAudio sampleRate=" + this.audioSampleRate + " bufferSizeInBytes=" + this.bufferSizeInBytes);
        this.audioManager = (AudioManager) context.getSystemService("audio");
        if (!this.useExternalControl) {
            r59.d("AudioNewRecorder", "自动检测: 使用设备麦克风");
            this.audioRecord = new AudioRecord(1, this.audioSampleRate, 16, 2, this.bufferSizeInBytes);
        } else if (this.isEarsMic) {
            r59.d("AudioNewRecorder", "外部控制模式: 使用耳机麦克风录音");
            this.audioManager.setMode(3);
            this.audioManager.startBluetoothSco();
            this.audioManager.setBluetoothScoOn(true);
            this.audioRecord = new AudioRecord(7, this.audioSampleRate, 16, 2, this.bufferSizeInBytes);
        } else {
            r59.d("AudioNewRecorder", "外部控制模式: 使用设备麦克风录音");
            this.audioManager.setBluetoothScoOn(false);
            this.audioManager.stopBluetoothSco();
            this.audioManager.setMode(0);
            this.audioRecord = new AudioRecord(1, this.audioSampleRate, 16, 2, this.bufferSizeInBytes);
        }
        this.status = Status.STATUS_READY;
        initAcousticEchoCanceler();
    }

    public int getAudioSessionId() {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            return audioRecord.getAudioSessionId();
        }
        return -1;
    }

    public float getInputGain() {
        return this.inputGain;
    }

    public int getPcmFilesCount() {
        return this.filesName.size();
    }

    public int getSampleRate() {
        return this.audioSampleRate;
    }

    public Status getStatus() {
        return this.status;
    }

    @pxf(16)
    public boolean isAECEnabled() {
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        return acousticEchoCanceler != null && acousticEchoCanceler.getEnabled();
    }

    public void onAudioRouteChanged() {
        r59.d("AudioNewRecorder", "Audio route changed, reinitializing AEC if needed");
        if (this.audioRecord == null || this.status != Status.STATUS_START) {
            return;
        }
        reinitializeAEC();
    }

    public void pauseRecord() {
        r59.d("AudioNewRecorder", "===pauseRecord===");
        if (this.status != Status.STATUS_START) {
            throw new IllegalStateException("没有在录音");
        }
        this.audioRecord.stop();
        this.status = Status.STATUS_PAUSE;
    }

    public void reinitializeAEC() {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord == null || audioRecord.getState() != 1) {
            r59.w("AudioNewRecorder", "Cannot reinitialize AEC, AudioRecord not ready");
        } else {
            initAcousticEchoCanceler();
        }
    }

    public void release() {
        r59.d("AudioNewRecorder", "===release===");
        stopRecord();
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            try {
                audioManager.setBluetoothScoOn(false);
                this.audioManager.stopBluetoothSco();
                this.audioManager.setMode(0);
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "清理音频设置失败", e);
            }
        }
        releaseAcousticEchoCanceler();
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            try {
                audioRecord.release();
            } catch (Exception e2) {
                r59.e("AudioNewRecorder", "释放AudioRecord失败", e2);
            }
            this.audioRecord = null;
        }
        this.status = Status.STATUS_NO_READY;
    }

    @pxf(16)
    public boolean setAECEnabled(boolean z) {
        AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            try {
                boolean z2 = acousticEchoCanceler.setEnabled(z) == 0;
                r59.d("AudioNewRecorder", "Set AEC enabled to " + z + ", result: " + z2);
                return z2;
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "Failed to set AEC enabled state", e);
            }
        } else {
            r59.w("AudioNewRecorder", "AEC is null, cannot set enabled state");
        }
        return false;
    }

    public void setInputGain(float f) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            r59.w("AudioNewRecorder", "setInputGain ignored invalid value: " + f);
            return;
        }
        float fMax = Math.max(0.1f, Math.min(8.0f, f));
        if (fMax != f) {
            r59.w("AudioNewRecorder", "setInputGain clamped from " + f + " to " + fMax);
        }
        this.inputGain = fMax;
        r59.d("AudioNewRecorder", "setInputGain: " + this.inputGain);
    }

    public void setIsHeadset(boolean z) {
        this.isEarsMic = z;
        this.useExternalControl = true;
        StringBuilder sb = new StringBuilder();
        sb.append("设置录音模式: ");
        sb.append(z ? "耳机麦克风" : "设备麦克风");
        r59.d("AudioNewRecorder", sb.toString());
        if (this.status == Status.STATUS_START && this.audioRecord != null) {
            r59.d("AudioNewRecorder", "正在录音，重新初始化录音对象");
            stopRecord();
            createDefaultAudio();
        } else if (this.audioRecord != null) {
            release();
            createDefaultAudio();
        }
    }

    public void setSampleRate(int i) {
        if (i <= 0 || this.audioSampleRate == i) {
            return;
        }
        this.audioSampleRate = i;
        r59.d("AudioNewRecorder", "setSampleRate: " + i);
        if (this.audioRecord != null) {
            if (this.status == Status.STATUS_START) {
                stopRecord();
                createDefaultAudio();
                return;
            }
            releaseAcousticEchoCanceler();
            try {
                this.audioRecord.release();
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "释放AudioRecord失败", e);
            }
            this.audioRecord = null;
            this.status = Status.STATUS_NO_READY;
            createDefaultAudio();
        }
    }

    public void startRecord(final RecordStreamListener recordStreamListener) {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null || audioRecord.getState() == 0) {
                r59.e("AudioNewRecorder", "录音器未初始化");
                createDefaultAudio();
            }
            Status status = this.status;
            if (status == Status.STATUS_NO_READY) {
                r59.e("AudioNewRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
                return;
            }
            if (status == Status.STATUS_START) {
                r59.e("AudioNewRecorder", "正在录音");
                return;
            }
            r59.d("AudioNewRecorder", "===startRecord===" + this.audioRecord.getState());
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler == null || !acousticEchoCanceler.getEnabled()) {
                initAcousticEchoCanceler();
            }
            try {
                this.audioRecord.startRecording();
                k.getCachedPool().execute(new Runnable() { // from class: rd0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$startRecord$0(recordStreamListener);
                    }
                });
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "开始录音失败", e);
            }
        } catch (Exception e2) {
            r59.e("AudioNewRecorder", "创建录音对象失败", e2);
        }
    }

    public void stopRecord() {
        r59.d("AudioNewRecorder", "===stopRecord===");
        Status status = this.status;
        if (status == Status.STATUS_NO_READY || status == Status.STATUS_READY) {
            r59.i("AudioNewRecorder", "录音尚未开始");
            return;
        }
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "停止录音失败", e);
            }
        }
        this.status = Status.STATUS_STOP;
        AudioManager audioManager = this.audioManager;
        if (audioManager != null) {
            try {
                audioManager.setBluetoothScoOn(false);
                this.audioManager.stopBluetoothSco();
                this.audioManager.setMode(0);
            } catch (Exception e2) {
                r59.e("AudioNewRecorder", "清理音频设置失败", e2);
            }
        }
    }

    private AudioNewRecorder() {
        this.TAG = "AudioNewRecorder";
        this.audioSampleRate = 44100;
        this.inputGain = 1.0f;
        this.bufferSizeInBytes = 1024;
        this.status = Status.STATUS_NO_READY;
        this.filesName = new ArrayList();
        this.isEarsMic = false;
        this.useExternalControl = false;
    }

    private void readAudioData(String str, RecordStreamListener recordStreamListener) {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[this.bufferSizeInBytes];
        if (TextUtils.isEmpty(str)) {
            fileOutputStream = null;
        } else {
            try {
                fileOutputStream = new FileOutputStream(new File(str), true);
            } catch (FileNotFoundException e) {
                r59.e("AudioNewRecorder", e.getMessage());
                fileOutputStream = null;
            } catch (IllegalStateException e2) {
                r59.e("AudioNewRecorder", e2.getMessage());
                throw new IllegalStateException(e2.getMessage());
            }
        }
        this.status = Status.STATUS_START;
        while (this.status == Status.STATUS_START) {
            try {
                int i = this.audioRecord.read(bArr, 0, this.bufferSizeInBytes, 0);
                if (i != -3 && i != -2) {
                    applyInputGainInPlace(bArr, i, this.inputGain);
                    if (fileOutputStream != null) {
                        fileOutputStream.write(bArr, 0, i);
                    }
                    if (recordStreamListener != null) {
                        recordStreamListener.recordOfByte(bArr, 0, i);
                    }
                }
            } catch (Exception e3) {
                r59.e("AudioNewRecorder", "audioRecord.read error", e3);
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                r59.e("AudioNewRecorder", "关闭文件输出流失败", e4);
            }
        }
    }

    public void startRecord(final String str, final RecordStreamListener recordStreamListener) {
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null || audioRecord.getState() == 0) {
                r59.e("AudioNewRecorder", "录音器未初始化");
                createDefaultAudio();
            }
            Status status = this.status;
            if (status == Status.STATUS_NO_READY) {
                r59.e("AudioNewRecorder", "录音尚未初始化,请检查是否禁止了录音权限~");
                return;
            }
            if (status == Status.STATUS_START) {
                r59.e("ltttt", "正在录音");
                return;
            }
            r59.d("AudioNewRecorder", "===startRecord===" + this.audioRecord.getState());
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler == null || !acousticEchoCanceler.getEnabled()) {
                initAcousticEchoCanceler();
            }
            try {
                this.audioRecord.startRecording();
                k.getCachedPool().execute(new Runnable() { // from class: qd0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$startRecord$1(str, recordStreamListener);
                    }
                });
            } catch (Exception e) {
                r59.e("AudioNewRecorder", "开始录音失败", e);
            }
        } catch (Exception e2) {
            r59.e("AudioNewRecorder", "创建录音对象失败", e2);
        }
    }
}
