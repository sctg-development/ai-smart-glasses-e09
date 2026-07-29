package com.zego.ve;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Process;
import defpackage.oxc;
import defpackage.pxf;
import defpackage.y6c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
@pxf(11)
public class AudioDevice implements AudioEventMonitor.IEventNotify {
    private static final int ApiAAudio = 4;
    private static final int ApiAudioRecord = 1;
    private static final int ApiAudioRecordLatency = 2;
    private static final int ApiAudioTrack = 1;
    private static final int ApiAudioTrackLatency = 2;
    private static final int ApiOpensles = 3;
    private static final int CAP_SR_16000 = 2;
    private static final int CAP_SR_32000 = 1;
    private static final int CAP_SR_48000 = 0;
    private static final int CAP_SR_8000 = 3;
    private static final String TAG = "device";
    public static AudioEventMonitor event_monitor_stc_ = new AudioEventMonitor();
    protected int _audio_source;
    protected ByteBuffer _capBuf;
    protected ByteBuffer _rndBuf;
    protected byte[] _rndBufArray;
    protected int _stream_type;
    protected Context _context = null;
    protected AudioTrack _rndDev = null;
    protected AudioTrack _devRoute = null;
    protected AudioRecord _capDev = null;
    protected AudioManager _audioManager = null;
    protected int _NativeOutputSampleRate = 44100;
    protected final int _frameSizeMs = 20;
    protected int _capSampleRate = oxc.h;
    protected int[] _capSampleRateTable = {48000, oxc.h, 16000, 8000};
    protected int _framesPerBuffer = 256;
    protected int _capProfile = 1;
    protected volatile long _pthis = 0;
    protected KaraokeHelper _Karaoke = null;
    protected AudioEventMonitor.AudioRoutChange _audioRouteChange = null;

    public AudioDevice() {
        this._rndBuf = null;
        this._capBuf = null;
        this._rndBufArray = null;
        this._stream_type = 3;
        this._audio_source = 1;
        this._rndBuf = ByteBuffer.allocateDirect(3840);
        this._rndBufArray = new byte[3840];
        this._capBuf = ByteBuffer.allocateDirect(1920);
        this._audio_source = 7;
        this._stream_type = 0;
    }

    public static void LogDeviceInfo() {
        Log.i("device", "Android SDK: " + Build.VERSION.SDK_INT + ", Release: " + Build.VERSION.RELEASE + ", Brand: " + Build.BRAND + ", Device: " + Build.DEVICE + ", Id: " + Build.ID + ", Hardware: " + Build.HARDWARE + ", Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", Product: " + Build.PRODUCT);
        StringBuilder sb = new StringBuilder();
        sb.append("Android AudioEffect AEC: ");
        sb.append(AcousticEchoCanceler.isAvailable());
        sb.append(", AGC: ");
        sb.append(AutomaticGainControl.isAvailable());
        sb.append(", NS: ");
        sb.append(NoiseSuppressor.isAvailable());
        Log.i("device", sb.toString());
    }

    private static native void OnAudioDeviceInited(long j, int i, boolean z);

    private static native void OnAudioFocusChange(long j, int i);

    private static native void OnAudioRouteChanged(long j, int i);

    private static native void OnAudioVolumeChanged(long j, int i);

    private static native void OnInterruptionBegin(long j);

    private static native void OnInterruptionEnd(long j);

    @pxf(31)
    public void AttemptToBluetoothSco() {
        int i = Build.VERSION.SDK_INT;
        AudioManager audioManager = (AudioManager) this._context.getSystemService("audio");
        if (i < 31) {
            audioManager.stopBluetoothSco();
            audioManager.startBluetoothSco();
            return;
        }
        for (AudioDeviceInfo audioDeviceInfo : audioManager.getAvailableCommunicationDevices()) {
            if (audioDeviceInfo.getType() == 7) {
                audioManager.clearCommunicationDevice();
                audioManager.setCommunicationDevice(audioDeviceInfo);
                return;
            }
        }
    }

    public int CheckAudioRoute(int i, boolean z) {
        event_monitor_stc_.CheckAudioRoute(i, z);
        return 0;
    }

    public int CheckBluetoothSCO() {
        if (event_monitor_stc_.CheckBluetoothSCO()) {
            return 0;
        }
        AttemptToBluetoothSco();
        return 0;
    }

    public int CheckPermission() {
        return PermissionChecker.checkSelfPermission(this._context, y6c.G) ? 1 : 0;
    }

    public int CheckPhoneState() {
        return event_monitor_stc_.CheckPhoneState();
    }

    public int DoCap(int i) {
        try {
            return this._capDev.read(this._capBuf, i);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int DoRnd(int i) {
        try {
            this._rndBuf.rewind();
            ByteBuffer byteBuffer = this._rndBuf;
            byteBuffer.get(this._rndBufArray, 0, byteBuffer.capacity());
            AudioTrack audioTrack = this._rndDev;
            if (audioTrack != null) {
                return audioTrack.write(this._rndBufArray, 0, i);
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int DuckUnpluginHeadsetWhenVoip() {
        event_monitor_stc_.DuckUnpluginHeadsetWhenVoip();
        return 0;
    }

    public int EnableHWKaraoke(int i) {
        return this._Karaoke.EnableHWKaraoke(i);
    }

    public int EnableMediaVolumeAntiRestrain(boolean z) {
        event_monitor_stc_.no_duck_by_other = z;
        Log.i("device", "EnableAntiRestrain:" + z);
        return 0;
    }

    public int EnableVivoKaraoke(int i) {
        return this._Karaoke.EnableVivoKaraoke(i);
    }

    public int EnableXiaomiKaraoke(int i) {
        return this._Karaoke.EnableXiaomiKaraoke(i);
    }

    public int GetApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    public int GetDeviceHardware() {
        return this._Karaoke.GetDeviceHardware();
    }

    public int GetDeviceManufacturer() {
        return this._Karaoke.GetDeviceManufacturer();
    }

    public int GetOutputFramePerBuffer() {
        return this._framesPerBuffer;
    }

    public int GetPlayoutSampleRate() {
        int i = this._NativeOutputSampleRate;
        AudioEventMonitor audioEventMonitor = event_monitor_stc_;
        if (3 != audioEventMonitor._mode) {
            return i;
        }
        int i2 = audioEventMonitor.audio_route_;
        if (2 == i2 || 6 == i2) {
            return 16000;
        }
        return i;
    }

    public int GetRecordingSampleRate() {
        return this._capSampleRate;
    }

    public int Init(long j, boolean z, boolean z2, boolean z3) {
        if (this._context == null) {
            return -1;
        }
        this._pthis = j;
        int currentRoute = AudioDeviceHelper.getCurrentRoute(this._context, z2 ? 3 : 0);
        event_monitor_stc_.SetRoutInfo(currentRoute);
        OnAudioDeviceInited(this._pthis, currentRoute, false);
        event_monitor_stc_.SetEventHandler(this);
        event_monitor_stc_.Init(this._context, z, z3);
        if (!event_monitor_stc_.IsInited()) {
            return -1;
        }
        this._audioManager = event_monitor_stc_.GetAudioManager();
        this._audioRouteChange = event_monitor_stc_.GetRouteChangeHandle();
        String property = this._audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        Log.i("device", "sample rate string " + property);
        if (property != null) {
            this._NativeOutputSampleRate = Integer.parseInt(property);
        }
        String property2 = this._audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property2 != null) {
            this._framesPerBuffer = Integer.parseInt(property2);
        }
        this._capSampleRate = oxc.h;
        this._Karaoke = new KaraokeHelper(this._context, this._audioManager);
        boolean zHasSystemFeature = this._context.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
        boolean zHasSystemFeature2 = this._context.getPackageManager().hasSystemFeature("android.hardware.audio.pro");
        LogDeviceInfo();
        Log.i("device", "hasLowLatencyFeature:" + zHasSystemFeature + ", hasProFeature:" + zHasSystemFeature2 + ", OUTPUT_SAMPLE_RATE:" + this._NativeOutputSampleRate + ", OUTPUT_FRAMES_PER_BUFFER:" + this._framesPerBuffer);
        return 0;
    }

    @pxf(24)
    public int InitCapDev(int i) {
        if (this._capDev != null) {
            return 0;
        }
        int i2 = this._capProfile;
        if (!PermissionChecker.checkSelfPermission(this._context, y6c.G)) {
            Log.w("device", "init cap no permission");
        }
        if (this._capProfile <= 1 && this._audio_source == 7) {
            i2 = 2;
        }
        int i3 = i == 2 ? 12 : 16;
        while (true) {
            int[] iArr = this._capSampleRateTable;
            if (i2 >= iArr.length) {
                return -1;
            }
            int i4 = iArr[i2];
            this._capSampleRate = i4;
            int minBufferSize = AudioRecord.getMinBufferSize(i4, i3, 2);
            if (minBufferSize <= 0) {
                Log.w("device", "init cap, mini buffer size(" + minBufferSize + ") <= 0 ");
            }
            int i5 = this._capSampleRate;
            if (minBufferSize < i5 * i) {
                minBufferSize = i5 * i;
            }
            try {
                AudioRecord audioRecordBuild = new AudioRecord.Builder().setAudioSource(this._audio_source).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this._capSampleRate).setChannelMask(i3).build()).setBufferSizeInBytes(minBufferSize).build();
                this._capDev = audioRecordBuild;
                if (audioRecordBuild != null) {
                    if (audioRecordBuild.getState() != 1) {
                        Log.w("device", "AudioRecord state is not AudioRecord.STATE_INITIALIZED\n");
                        this._capDev.release();
                        this._capDev = null;
                        return 1;
                    }
                    if (this._audioRouteChange == null) {
                        return 0;
                    }
                    event_monitor_stc_.SetWaitSocFlag();
                    this._capDev.addOnRoutingChangedListener(this._audioRouteChange, event_monitor_stc_.GetThreadHandle());
                    return 0;
                }
                i2++;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @pxf(24)
    public int InitRndDev(int i, int i2, boolean z) {
        if (this._rndDev != null) {
            return 0;
        }
        int i3 = i2 == 2 ? 12 : 4;
        int minBufferSize = AudioTrack.getMinBufferSize(i, i3, 2) * 2;
        AudioTrack audioTrackCreateAudioTrack = createAudioTrack(minBufferSize, i, i3, z);
        this._rndDev = audioTrackCreateAudioTrack;
        if (audioTrackCreateAudioTrack == null) {
            this._rndDev = createAudioTrack(minBufferSize, i, i3, z);
        }
        AudioTrack audioTrack = this._rndDev;
        if (audioTrack == null) {
            return -1;
        }
        AudioEventMonitor.AudioRoutChange audioRoutChange = this._audioRouteChange;
        if (audioRoutChange != null) {
            audioTrack.addOnRoutingChangedListener(audioRoutChange, event_monitor_stc_.GetThreadHandle());
        }
        return 0;
    }

    public int InitVivoKtvEnv() {
        return this._Karaoke.InitVivoKtvEnv(this._NativeOutputSampleRate);
    }

    public int InitXiaomiKtvEnv() {
        return this._Karaoke.InitXiaomiKtvEnv();
    }

    public boolean IsHarmonyOS() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "harmony".equals(cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int LogRecordAudioEffect(int i) {
        return 0;
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnAudioFocusChange(int i) {
        if (this._pthis != 0) {
            OnAudioFocusChange(this._pthis, i);
        }
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnAudioRouteChanged(int i) {
        if (this._pthis != 0) {
            OnAudioVolumeChanged(this._stream_type);
            OnAudioRouteChanged(this._pthis, i);
        }
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnAudioVolumeChanged(int i) {
        Context context;
        AudioManager audioManager;
        if (i != this._stream_type || this._pthis == 0 || (context = this._context) == null || (audioManager = (AudioManager) context.getSystemService("audio")) == null) {
            return;
        }
        OnAudioVolumeChanged(this._pthis, (int) (((audioManager.getStreamVolume(i) / audioManager.getStreamMaxVolume(i)) + 0.005f) * 100.0f));
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnInterruptionBegin() {
        if (this._pthis != 0) {
            OnInterruptionBegin(this._pthis);
        }
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnInterruptionEnd() {
        if (this._pthis != 0) {
            OnInterruptionEnd(this._pthis);
        }
    }

    @Override // com.zego.ve.AudioEventMonitor.IEventNotify
    public void OnRoutingChange() {
        if (this._pthis != 0) {
            OnAudioRouteChanged(this._pthis, -100);
        }
    }

    public int SetAudioSource(int i) {
        this._audio_source = i;
        return 0;
    }

    public int SetCapProfile(int i) {
        this._capProfile = i;
        return 0;
    }

    @pxf(23)
    public int SetCaptureDevId(int i) {
        int i2 = 1;
        AudioDeviceInfo[] devices = this._audioManager.getDevices(1);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= devices.length) {
                i4 = -1;
                break;
            }
            if (i == devices[i4].getId()) {
                break;
            }
            i4++;
        }
        if (-1 != i4) {
            int type = devices[i4].getType();
            if (type != 7 || this._audioManager.isBluetoothScoOn()) {
                this._capDev.stop();
                this._capDev.setPreferredDevice(devices[i4]);
                this._capDev.startRecording();
                i2 = 0;
            } else {
                i2 = 2;
            }
            i3 = type;
        } else {
            this._capDev.stop();
            this._capDev.setPreferredDevice(null);
            this._capDev.startRecording();
        }
        return (i3 << 16) | i2;
    }

    public int SetCustomMode(int i) {
        return this._Karaoke.SetCustomMode(i);
    }

    public int SetDuckConfig(boolean z, int i) {
        AudioEventMonitor audioEventMonitor = event_monitor_stc_;
        audioEventMonitor.duck_value_in_percent_ = i;
        audioEventMonitor.duck_other_when_voip_ = z;
        Log.i("device", "SetDuckConfig duck_others:" + z + " duck_percent:" + i);
        return 0;
    }

    public int SetHWKaraokeReverbMode(int i) {
        return this._Karaoke.SetHWKaraokeReverbMode(i);
    }

    public int SetHWKaraokeVolume(int i) {
        return this._Karaoke.SetHWKaraokeVolume(i);
    }

    public int SetMode(int i) {
        return event_monitor_stc_.SetMode(i);
    }

    @pxf(23)
    public int SetRenderDevId(int i) {
        int i2 = 2;
        AudioDeviceInfo[] devices = this._audioManager.getDevices(2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= devices.length) {
                i4 = -1;
                break;
            }
            if (i == devices[i4].getId()) {
                break;
            }
            i4++;
        }
        if (-1 != i4) {
            int type = devices[i4].getType();
            if (type == 7) {
                if (this._audioManager.isBluetoothScoOn()) {
                    this._rndDev.stop();
                    this._rndDev.setPreferredDevice(devices[i4]);
                    this._rndDev.play();
                    i2 = 0;
                }
            } else if (type == 8 && this._audioManager.isBluetoothScoOn()) {
                i2 = 3;
            } else {
                this._rndDev.stop();
                this._rndDev.setPreferredDevice(devices[i4]);
                this._rndDev.play();
                i2 = 0;
            }
            i3 = type;
        } else {
            this._rndDev.stop();
            this._rndDev.setPreferredDevice(null);
            this._rndDev.play();
            i2 = 1;
        }
        return (i3 << 16) | i2;
    }

    public int SetStreamType(int i) {
        this._stream_type = i;
        OnAudioVolumeChanged(i);
        return 0;
    }

    public int SetThreadUrgentPriority() {
        try {
            Process.setThreadPriority(-19);
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int SetVivoKaraokeVolume(int i) {
        return this._Karaoke.SetVivoKaraokeVolume(i);
    }

    public int SetXiaomiKaraokeVolume(int i) {
        return this._Karaoke.SetXiaomiKaraokeVolume(i);
    }

    public int StartCapDev() {
        AudioRecord audioRecord = this._capDev;
        if (audioRecord == null) {
            return -1;
        }
        try {
            audioRecord.startRecording();
            if (this._capDev.getRecordingState() != 3) {
                return -3;
            }
            LogRecordAudioEffect(this._capDev.getAudioSessionId());
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return -2;
        }
    }

    public int StartRndDev() {
        AudioTrack audioTrack = this._rndDev;
        if (audioTrack == null) {
            return -1;
        }
        try {
            audioTrack.play();
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int StopCapDev() {
        try {
            this._capDev.stop();
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @pxf(23)
    public int StopModule() {
        event_monitor_stc_.SetEventHandler(null);
        this._pthis = 0L;
        try {
            event_monitor_stc_.SetMode(0);
            event_monitor_stc_.SetBluetoothScoOn(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this._audioRouteChange = null;
        this._Karaoke = null;
        this._audioManager = null;
        return 0;
    }

    public int StopRndDev() {
        try {
            this._rndDev.stop();
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int SupportHWKaraokeLowlatency() {
        return this._Karaoke.SupportHWKaraokeLowlatency();
    }

    public int SupportVivoKaraokeLowlatency() {
        return this._Karaoke.SupportVivoKaraokeLowlatency();
    }

    public int SupportXiaomiKaraokeLowlatency() {
        return this._Karaoke.SupportXiaomiKaraokeLowlatency();
    }

    @pxf(24)
    public int UninitCapDev() {
        AudioRecord audioRecord = this._capDev;
        if (audioRecord == null) {
            return 0;
        }
        try {
            AudioEventMonitor.AudioRoutChange audioRoutChange = this._audioRouteChange;
            if (audioRoutChange != null) {
                audioRecord.removeOnRoutingChangedListener(audioRoutChange);
            }
            this._capDev.release();
            this._capDev = null;
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int UninitHWKtvEnv() {
        return this._Karaoke.UninitHWKtvEnv();
    }

    @pxf(24)
    public int UninitRndDev() {
        AudioTrack audioTrack = this._rndDev;
        if (audioTrack == null) {
            return 0;
        }
        try {
            AudioEventMonitor.AudioRoutChange audioRoutChange = this._audioRouteChange;
            if (audioRoutChange != null) {
                audioTrack.removeOnRoutingChangedListener(audioRoutChange);
            }
            this._rndDev.release();
            this._rndDev = null;
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int UninitVivoKtvEnv() {
        return this._Karaoke.UninitVivoKtvEnv();
    }

    public int UninitXiaomiKtvEnv() {
        return this._Karaoke.UninitXiaomiKtvEnv();
    }

    @pxf(26)
    public AudioTrack createAudioTrack(int i, int i2, int i3, boolean z) {
        AudioTrack audioTrackBuild;
        int i4;
        int i5;
        try {
            if (3 == this._stream_type) {
                i5 = 1;
                i4 = 2;
            } else {
                i4 = 1;
                i5 = 2;
            }
            audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(i5).setContentType(i4).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i2).setChannelMask(i3).build()).setTransferMode(1).setBufferSizeInBytes(i).setSessionId(0).setPerformanceMode(z ? 1 : 0).build();
            if (z) {
                try {
                    audioTrackBuild.setBufferSizeInFrames((((i2 * 10) * (12 == i3 ? 2 : 1)) * 2) / 1000);
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (audioTrackBuild != null) {
                        audioTrackBuild.release();
                        return null;
                    }
                }
            }
            if (audioTrackBuild.getState() != 1) {
                audioTrackBuild.release();
                return null;
            }
        } catch (Exception e2) {
            e = e2;
            audioTrackBuild = null;
        }
        return audioTrackBuild;
    }

    public void setEQParams(int i) {
        this._Karaoke.setEQParams(i);
    }

    public void setReverbParams(int i) {
        this._Karaoke.setReverbParams(i);
    }
}
