package com.watchfun.translatewebsocket;

import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.k;
import defpackage.lf0;
import defpackage.mf0;
import defpackage.r59;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AudioScreenRecorder {
    private static final int AUDIO_CHANNEL = 16;
    private static final int AUDIO_ENCODING = 2;
    private static final int MEDIA_PROJECTION_RECOVER_TRIGGER_FRAMES = 360;
    private static final int NO_AUDIO_FRAME_WARN_THRESHOLD = 120;
    private static final int PCM_SIGNAL_PEAK_THRESHOLD = 32;
    private static final int PLAYBACK_CAPTURE_RECOVER_TRIGGER_FRAMES = 180;
    private static final long RECOVER_NOTIFY_COOLDOWN_MS = 30000;
    private static final int SILENT_FRAME_WARN_THRESHOLD = 500;
    private static final long SUMMARY_LOG_INTERVAL_MS = 2000;
    private final String TAG;
    private volatile AudioRecord audioRecord;
    private int audioSampleRate;
    private int bufferSizeInBytes;
    private volatile CaptureRecoveryListener captureRecoveryListener;
    private volatile int consecutiveNoAudioFrames;
    private volatile int consecutiveSilentFrames;
    private final List<String> filesName;
    private volatile long firstAudioTs;
    private volatile long lastAudioTs;
    private volatile String lastDiagnostic;
    private volatile int lastPeak;
    private volatile long lastPlaybackRecoverNotifyTs;
    private volatile long lastProjectionRecoverNotifyTs;
    private volatile int lastReadCode;
    private volatile int lastRms;
    private volatile long lastSummaryLogTs;
    private MediaProjection mediaProjection;
    private volatile long sessionStartTs;
    private Status status;
    private volatile long totalAudioBytes;
    private volatile long totalFrames;
    private volatile long totalSignalFrames;

    public static class AudioLevel {
        final boolean hasSignal;
        final int peak;
        final int rms;

        public AudioLevel(int i, int i2, boolean z) {
            this.peak = i;
            this.rms = i2;
            this.hasSignal = z;
        }
    }

    public static class AudioRecorderHolder {
        private static final AudioScreenRecorder instance = new AudioScreenRecorder();

        private AudioRecorderHolder() {
        }
    }

    public interface CaptureRecoveryListener {
        void onNeedRecreateMediaProjection(String str, int i, String str2);

        void onNeedRecreatePlaybackCapture(String str, int i, String str2);
    }

    public interface RecordStreamListener {
        void recordOfByte(byte[] bArr, int i, int i2);
    }

    public enum Status {
        STATUS_NO_READY,
        STATUS_READY,
        STATUS_START,
        STATUS_STOP
    }

    private AudioRecord buildPlaybackAudioRecord(AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfiguration) {
        return new AudioRecord.Builder().setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfiguration).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.audioSampleRate).setChannelMask(16).build()).setBufferSizeInBytes(this.bufferSizeInBytes).build();
    }

    private AudioPlaybackCaptureConfiguration buildPlaybackCaptureConfig() {
        if (Build.VERSION.SDK_INT < 29 || this.mediaProjection == null) {
            return null;
        }
        mf0.a();
        return lf0.a(this.mediaProjection).addMatchingUsage(1).addMatchingUsage(14).addMatchingUsage(0).build();
    }

    private AudioLevel calculateAudioLevel(byte[] bArr, int i) {
        if (bArr == null || i < 2) {
            return new AudioLevel(0, 0, false);
        }
        int i2 = i & (-2);
        int i3 = i2 / 2;
        long j = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5 += 2) {
            short s = (short) ((bArr[i5] & 255) | (bArr[i5 + 1] << 8));
            int iAbs = Math.abs((int) s);
            if (iAbs > i4) {
                i4 = iAbs;
            }
            long j2 = s;
            j += j2 * j2;
        }
        return new AudioLevel(i4, i3 > 0 ? (int) Math.sqrt(j / ((double) i3)) : 0, i4 >= 32);
    }

    private String getAudioRecordReadDesc(int i) {
        if (i > 0) {
            return "OK";
        }
        if (i == -3) {
            return "ERROR_INVALID_OPERATION";
        }
        if (i == -2) {
            return "ERROR_BAD_VALUE";
        }
        if (i == -6) {
            return "ERROR_DEAD_OBJECT";
        }
        if (i == 0) {
            return "ZERO_BYTES";
        }
        if (i == Integer.MIN_VALUE) {
            return "NO_READ_YET";
        }
        return "UNKNOWN_" + i;
    }

    public static AudioScreenRecorder getInstance() {
        return AudioRecorderHolder.instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$0(AudioRecord audioRecord, RecordStreamListener recordStreamListener) {
        byte[] bArr = new byte[this.bufferSizeInBytes];
        int i = 0;
        while (this.status == Status.STATUS_START && audioRecord == this.audioRecord) {
            try {
                int i2 = audioRecord.read(bArr, 0, this.bufferSizeInBytes, 0);
                i++;
                onReadResult("startRecord(noFile)", bArr, i2, i);
                if (i2 > 0 && recordStreamListener != null) {
                    recordStreamListener.recordOfByte(bArr, 0, i2);
                }
            } catch (Exception e) {
                r59.d("AudioScreenRecorder", "startRecord(noFile): 录音读取异常", e);
                markDiagnostic("READ_LOOP_FAILED_" + e.getClass().getSimpleName());
            }
        }
        r59.d("AudioScreenRecorder", "startRecord(noFile): loop exit, finalStatus=" + this.status + ", totalFrames=" + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRecord$1(String str, AudioRecord audioRecord, RecordStreamListener recordStreamListener) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    if (!TextUtils.isEmpty(str)) {
                        File file = new File(str);
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            r59.d("AudioScreenRecorder", "startRecord(withFile): file output stream created, path=" + file.getAbsolutePath());
                            fileOutputStream = fileOutputStream2;
                        } catch (Exception e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            r59.e("AudioScreenRecorder", "录音过程中出错", e);
                            if (fileOutputStream == null) {
                                return;
                            } else {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e2) {
                                    r59.e("AudioScreenRecorder", "关闭文件流出错", e2);
                                }
                            }
                            throw th;
                        }
                    }
                    byte[] bArr = new byte[this.bufferSizeInBytes];
                    int i = 0;
                    while (this.status == Status.STATUS_START && audioRecord == this.audioRecord) {
                        int i2 = audioRecord.read(bArr, 0, this.bufferSizeInBytes, 0);
                        i++;
                        onReadResult("startRecord(withFile)", bArr, i2, i);
                        if (i2 > 0) {
                            if (fileOutputStream != null) {
                                fileOutputStream.write(bArr, 0, i2);
                            }
                            if (recordStreamListener != null) {
                                recordStreamListener.recordOfByte(bArr, 0, i2);
                            }
                        }
                    }
                    r59.i("AudioScreenRecorder", "startRecord(withFile): loop exit, finalStatus=" + this.status + ", totalFrames=" + i);
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (IOException e3) {
                    r59.e("AudioScreenRecorder", "关闭文件流出错", e3);
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void markDiagnostic(String str) {
        this.lastDiagnostic = str;
    }

    private void maybeNotifyRecover(String str, long j) {
        CaptureRecoveryListener captureRecoveryListener = this.captureRecoveryListener;
        if (captureRecoveryListener == null) {
            return;
        }
        if (this.consecutiveSilentFrames >= MEDIA_PROJECTION_RECOVER_TRIGGER_FRAMES && j - this.lastProjectionRecoverNotifyTs >= 30000) {
            this.lastProjectionRecoverNotifyTs = j;
            String str2 = str + ": persistent silence, request mediaProjection recreate";
            String captureDebugSnapshot = getCaptureDebugSnapshot();
            r59.w("AudioScreenRecorder", str2 + ", silentFrames=" + this.consecutiveSilentFrames);
            captureRecoveryListener.onNeedRecreateMediaProjection(str2, this.consecutiveSilentFrames, captureDebugSnapshot);
            return;
        }
        if (this.consecutiveSilentFrames < 180 || j - this.lastPlaybackRecoverNotifyTs < 30000) {
            return;
        }
        this.lastPlaybackRecoverNotifyTs = j;
        String str3 = str + ": persistent silence, request playback capture recreate";
        String captureDebugSnapshot2 = getCaptureDebugSnapshot();
        r59.w("AudioScreenRecorder", str3 + ", silentFrames=" + this.consecutiveSilentFrames);
        captureRecoveryListener.onNeedRecreatePlaybackCapture(str3, this.consecutiveSilentFrames, captureDebugSnapshot2);
    }

    private void onReadResult(String str, byte[] bArr, int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.totalFrames++;
        this.lastReadCode = i;
        if (i > 0) {
            this.totalAudioBytes += (long) i;
            this.consecutiveNoAudioFrames = 0;
            AudioLevel audioLevelCalculateAudioLevel = calculateAudioLevel(bArr, i);
            this.lastPeak = audioLevelCalculateAudioLevel.peak;
            this.lastRms = audioLevelCalculateAudioLevel.rms;
            if (audioLevelCalculateAudioLevel.hasSignal) {
                this.totalSignalFrames++;
                this.consecutiveSilentFrames = 0;
                if (this.firstAudioTs == 0) {
                    this.firstAudioTs = jCurrentTimeMillis;
                }
                this.lastAudioTs = jCurrentTimeMillis;
                markDiagnostic("AUDIO_SIGNAL_FLOWING");
            } else {
                this.consecutiveSilentFrames++;
                if (this.consecutiveSilentFrames >= 500) {
                    markDiagnostic("PCM_SILENCE_STREAK_" + this.consecutiveSilentFrames);
                } else {
                    markDiagnostic("PCM_SILENCE");
                }
            }
        } else {
            this.consecutiveNoAudioFrames++;
            this.consecutiveSilentFrames = 0;
            this.lastPeak = 0;
            this.lastRms = 0;
            if (i < 0) {
                markDiagnostic("READ_ERROR_" + getAudioRecordReadDesc(i));
            } else if (this.consecutiveNoAudioFrames >= 120) {
                markDiagnostic("NO_AUDIO_STREAK_" + this.consecutiveNoAudioFrames);
            } else {
                markDiagnostic("NO_AUDIO_FRAME");
            }
        }
        if (jCurrentTimeMillis - this.lastSummaryLogTs >= 2000 || i2 == 1) {
            this.lastSummaryLogTs = jCurrentTimeMillis;
            r59.i("AudioScreenRecorder", str + ": " + getCaptureDebugSnapshot());
            if (this.consecutiveSilentFrames >= 500) {
                r59.i("AudioScreenRecorder", str + ": 静音流, silentFrames=" + this.consecutiveSilentFrames + ", totalFrames=" + this.totalFrames + ", totalAudioBytes=" + this.totalAudioBytes + ", lastRead=" + getAudioRecordReadDesc(this.lastReadCode));
            }
        }
        if (this.consecutiveNoAudioFrames == 120) {
            r59.w("AudioScreenRecorder", str + ": 连续" + this.consecutiveNoAudioFrames + "帧没有有效音频，可能是源App未输出音频、源App禁止捕获或当前路由静音。");
        }
        if (this.consecutiveSilentFrames == 500) {
            r59.w("AudioScreenRecorder", str + ": 连续" + this.consecutiveSilentFrames + "帧读到PCM但几乎全是静音，可能是源App禁止捕获、源App切换到受保护音频轨或当前内容静音。");
        }
        maybeNotifyRecover(str, jCurrentTimeMillis);
    }

    private void resetCaptureStats() {
        this.sessionStartTs = System.currentTimeMillis();
        this.firstAudioTs = 0L;
        this.lastAudioTs = 0L;
        this.totalFrames = 0L;
        this.totalAudioBytes = 0L;
        this.totalSignalFrames = 0L;
        this.consecutiveNoAudioFrames = 0;
        this.consecutiveSilentFrames = 0;
        this.lastPeak = 0;
        this.lastRms = 0;
        this.lastReadCode = Integer.MIN_VALUE;
        this.lastSummaryLogTs = 0L;
        this.lastPlaybackRecoverNotifyTs = 0L;
        this.lastProjectionRecoverNotifyTs = 0L;
    }

    public void cancel() {
        this.filesName.clear();
        release();
    }

    public void createAudioRecorder() {
        r59.d("AudioScreenRecorder", "createAudioRecorder: status=" + this.status + ", sampleRate=" + this.audioSampleRate);
        markDiagnostic("CREATING");
        if (this.mediaProjection == null) {
            r59.e("AudioScreenRecorder", "MediaProjection未初始化");
            this.status = Status.STATUS_NO_READY;
            markDiagnostic("NO_MEDIA_PROJECTION");
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            r59.e("AudioScreenRecorder", "当前系统版本不支持PlaybackCapture, sdk=" + i);
            this.status = Status.STATUS_NO_READY;
            markDiagnostic("UNSUPPORTED_API_" + i);
            return;
        }
        r59.d("AudioScreenRecorder", "MediaProjection初始化");
        if (this.audioRecord != null) {
            if (this.status == Status.STATUS_START) {
                stopRecord();
            }
            try {
                this.audioRecord.release();
            } catch (Exception e) {
                r59.w("AudioScreenRecorder", "释放旧AudioRecord失败", e);
            }
            this.audioRecord = null;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.audioSampleRate, 16, 2);
        this.bufferSizeInBytes = minBufferSize;
        if (minBufferSize <= 0) {
            r59.e("AudioScreenRecorder", "createAudioRecorder: invalid bufferSizeInBytes=" + this.bufferSizeInBytes + ", sampleRate=" + this.audioSampleRate);
            this.status = Status.STATUS_NO_READY;
            StringBuilder sb = new StringBuilder();
            sb.append("INVALID_BUFFER_SIZE_");
            sb.append(this.bufferSizeInBytes);
            markDiagnostic(sb.toString());
            return;
        }
        r59.d("AudioScreenRecorder", "createAudioRecorder sampleRate=" + this.audioSampleRate + " bufferSizeInBytes=" + this.bufferSizeInBytes);
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuildPlaybackCaptureConfig = buildPlaybackCaptureConfig();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("createAudioRecorder: playback config ready, isNull=");
            sb2.append(audioPlaybackCaptureConfigurationBuildPlaybackCaptureConfig == null);
            sb2.append(", sdk=");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append(", projectionReady=");
            sb2.append(this.mediaProjection != null);
            sb2.append(", usageProfile=basic");
            r59.d("AudioScreenRecorder", sb2.toString());
            if (audioPlaybackCaptureConfigurationBuildPlaybackCaptureConfig == null) {
                r59.e("AudioScreenRecorder", "createAudioRecorder: playback capture config is null");
                this.status = Status.STATUS_NO_READY;
                markDiagnostic("CAPTURE_CONFIG_NULL");
                return;
            }
            this.audioRecord = buildPlaybackAudioRecord(audioPlaybackCaptureConfigurationBuildPlaybackCaptureConfig);
            if (this.audioRecord.getState() != 1) {
                throw new IllegalStateException("音频录制器初始化失败");
            }
            this.status = Status.STATUS_READY;
            markDiagnostic("READY");
            r59.e("AudioScreenRecorder", "status=" + this.status);
        } catch (Exception e2) {
            r59.e("AudioScreenRecorder", "创建AudioRecord失败", e2);
            this.status = Status.STATUS_NO_READY;
            markDiagnostic("CREATE_FAILED_" + e2.getClass().getSimpleName());
        }
    }

    public String getCaptureDebugSnapshot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return "diag=" + this.lastDiagnostic + ", status=" + this.status + ", sampleRate=" + this.audioSampleRate + ", bufferSize=" + this.bufferSizeInBytes + ", totalFrames=" + this.totalFrames + ", totalAudioBytes=" + this.totalAudioBytes + ", totalSignalFrames=" + this.totalSignalFrames + ", consecutiveNoAudioFrames=" + this.consecutiveNoAudioFrames + ", consecutiveSilentFrames=" + this.consecutiveSilentFrames + ", lastPeak=" + this.lastPeak + ", lastRms=" + this.lastRms + ", lastRead=" + getAudioRecordReadDesc(this.lastReadCode) + ", runningMs=" + (this.sessionStartTs > 0 ? jCurrentTimeMillis - this.sessionStartTs : 0L) + ", sinceLastAudioMs=" + (this.lastAudioTs > 0 ? jCurrentTimeMillis - this.lastAudioTs : -1L);
    }

    public int getSampleRate() {
        return this.audioSampleRate;
    }

    public Status getStatus() {
        return this.status;
    }

    public void release() {
        StringBuilder sb = new StringBuilder();
        sb.append("release: enter, currentStatus=");
        sb.append(this.status);
        sb.append(", audioRecord=");
        sb.append(this.audioRecord == null ? "null" : "exists");
        r59.d("AudioScreenRecorder", sb.toString());
        stopRecord();
        AudioRecord audioRecord = this.audioRecord;
        this.audioRecord = null;
        if (audioRecord != null) {
            audioRecord.release();
        }
        this.status = Status.STATUS_NO_READY;
        markDiagnostic("RELEASED");
        r59.d("AudioScreenRecorder", "release: done, status=" + this.status);
    }

    public void setCaptureRecoveryListener(CaptureRecoveryListener captureRecoveryListener) {
        this.captureRecoveryListener = captureRecoveryListener;
    }

    public void setDiagnosticCaptureUsageEnabled(boolean z) {
        r59.w("AudioScreenRecorder", "setDiagnosticCaptureUsageEnabled ignored: " + z + ", using basic capture usages only");
    }

    public void setMediaProjection(MediaProjection mediaProjection) {
        this.mediaProjection = mediaProjection;
        StringBuilder sb = new StringBuilder();
        sb.append("setMediaProjection: projection=");
        sb.append(mediaProjection == null ? "null" : "ready");
        r59.d("AudioScreenRecorder", sb.toString());
    }

    public void setSampleRate(int i) {
        if (i <= 0 || this.audioSampleRate == i) {
            return;
        }
        this.audioSampleRate = i;
        r59.d("AudioScreenRecorder", "setSampleRate: " + i);
        if (this.audioRecord == null || this.status == Status.STATUS_START) {
            return;
        }
        release();
    }

    public void startRecord(final RecordStreamListener recordStreamListener) {
        r59.d("AudioScreenRecorder", "startRecord(noFile): enter, status=" + this.status + ", bufferSizeInBytes=" + this.bufferSizeInBytes + ", sampleRate=" + this.audioSampleRate);
        Status status = this.status;
        if (status == Status.STATUS_NO_READY) {
            r59.e("AudioScreenRecorder", "录音尚未初始化");
            markDiagnostic("START_REJECT_NO_READY");
            return;
        }
        Status status2 = Status.STATUS_START;
        if (status == status2) {
            r59.e("AudioScreenRecorder", "正在录音中");
            markDiagnostic("START_REJECT_ALREADY_STARTED");
            return;
        }
        try {
            if (status == Status.STATUS_STOP) {
                r59.i("AudioScreenRecorder", "startRecord status =" + this.status);
                createAudioRecorder();
            }
            final AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null && audioRecord.getState() == 1) {
                resetCaptureStats();
                audioRecord.startRecording();
                this.status = status2;
                markDiagnostic("STARTED");
                r59.d("AudioScreenRecorder", "startRecord(noFile): startRecording success, status=" + this.status);
                k.getCachedPool().execute(new Runnable() { // from class: of0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$startRecord$0(audioRecord, recordStreamListener);
                    }
                });
                return;
            }
            r59.e("AudioScreenRecorder", "startRecord(noFile): audioRecord未初始化");
            markDiagnostic("START_REJECT_AUDIO_RECORD_INVALID");
        } catch (Exception e) {
            r59.e("AudioScreenRecorder", "启动录音失败", e);
            markDiagnostic("START_FAILED_" + e.getClass().getSimpleName());
        }
    }

    public void stopRecord() {
        r59.d("AudioScreenRecorder", "stopRecord: enter, currentStatus=" + this.status);
        if (this.status != Status.STATUS_START) {
            r59.i("AudioScreenRecorder", "没有正在进行的录音");
            return;
        }
        this.status = Status.STATUS_STOP;
        markDiagnostic("STOPPING");
        try {
            AudioRecord audioRecord = this.audioRecord;
            if (audioRecord == null) {
                r59.w("AudioScreenRecorder", "stopRecord: audioRecord已为空，跳过stop");
                markDiagnostic("STOPPED_RECORDER_NULL");
                return;
            }
            audioRecord.stop();
            markDiagnostic("STOPPED");
            r59.d("AudioScreenRecorder", "stopRecord: stop success, status=" + this.status);
        } catch (Exception e) {
            r59.e("AudioScreenRecorder", "停止录音失败", e);
            markDiagnostic("STOP_FAILED_" + e.getClass().getSimpleName());
        }
    }

    private AudioScreenRecorder() {
        this.TAG = "AudioScreenRecorder";
        this.audioSampleRate = 44100;
        this.status = Status.STATUS_NO_READY;
        this.filesName = new ArrayList();
        this.lastDiagnostic = "NOT_STARTED";
        this.lastReadCode = Integer.MIN_VALUE;
        this.sessionStartTs = 0L;
        this.firstAudioTs = 0L;
        this.lastAudioTs = 0L;
        this.totalFrames = 0L;
        this.totalAudioBytes = 0L;
        this.totalSignalFrames = 0L;
        this.consecutiveNoAudioFrames = 0;
        this.consecutiveSilentFrames = 0;
        this.lastPeak = 0;
        this.lastRms = 0;
        this.lastSummaryLogTs = 0L;
        this.lastPlaybackRecoverNotifyTs = 0L;
        this.lastProjectionRecoverNotifyTs = 0L;
    }

    public void startRecord(final String str, final RecordStreamListener recordStreamListener) {
        r59.d("AudioScreenRecorder", "startRecord(withFile): enter, status=" + this.status + ", filePath=" + str + ", bufferSizeInBytes=" + this.bufferSizeInBytes + ", sampleRate=" + this.audioSampleRate);
        Status status = this.status;
        if (status == Status.STATUS_NO_READY) {
            r59.e("AudioScreenRecorder", "录音尚未初始化");
            markDiagnostic("START_REJECT_NO_READY");
            return;
        }
        Status status2 = Status.STATUS_START;
        if (status == status2) {
            r59.e("AudioScreenRecorder", "正在录音中");
            markDiagnostic("START_REJECT_ALREADY_STARTED");
            return;
        }
        try {
            if (status == Status.STATUS_STOP) {
                r59.i("AudioScreenRecorder", "startRecord(withFile) status =" + this.status);
                createAudioRecorder();
            }
            final AudioRecord audioRecord = this.audioRecord;
            if (audioRecord != null && audioRecord.getState() == 1) {
                resetCaptureStats();
                audioRecord.startRecording();
                this.status = status2;
                markDiagnostic("STARTED");
                r59.d("AudioScreenRecorder", "startRecord(withFile): startRecording success, status=" + this.status);
                k.getCachedPool().execute(new Runnable() { // from class: nf0
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.lambda$startRecord$1(str, audioRecord, recordStreamListener);
                    }
                });
                return;
            }
            r59.e("AudioScreenRecorder", "startRecord(withFile): audioRecord未初始化");
            markDiagnostic("START_REJECT_AUDIO_RECORD_INVALID");
        } catch (Exception e) {
            r59.e("AudioScreenRecorder", "启动录音失败", e);
            markDiagnostic("START_FAILED_" + e.getClass().getSimpleName());
        }
    }
}
