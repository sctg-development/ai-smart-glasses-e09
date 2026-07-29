package com.zego.ve;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.media.AudioRouting;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.media3.exoplayer.offline.a;
import defpackage.if7;
import defpackage.pxf;
import defpackage.wja;
import defpackage.y6c;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@pxf(24)
public class AudioEventMonitor extends BroadcastReceiver {
    private static final String EXTRA_VOLUME_STREAM_TYPE = "android.media.EXTRA_VOLUME_STREAM_TYPE";
    private static final String TAG = "device";
    private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
    protected Context _context = null;
    protected AudioManager _audioManager = null;
    protected int _mode = 0;
    public boolean no_duck_by_other = false;
    public boolean duck_other_when_voip_ = false;
    public int duck_value_in_percent_ = 20;
    protected int volume_before_duck_ = -1;
    protected AudioRoutChange _audioRouteChange = null;
    protected boolean audio_route_change_valid_ = false;
    protected boolean on_receiver_first_arrive_ = true;
    protected boolean wait_check_sco_ = false;
    protected int audio_route_ = 0;
    protected int cap_original_route_ = 15;
    private int _bluetoothOpSeq = 0;
    protected HandlerThread thread_ = null;
    protected Handler handler_ = null;
    protected PhoneStateListener _phoneStateListener = null;
    protected AudioManager.OnAudioFocusChangeListener _audioFocusChangeListener = null;
    protected AudioManager.AudioPlaybackCallback _audioPlayListener = null;
    protected boolean play_active_in_voip_ = false;
    protected boolean _isCalling = false;
    protected boolean _once_call_come_in = false;
    private boolean has_entered_comm_mode = false;
    private int current_route_type = 0;
    protected boolean has_inited_ = false;
    protected IEventNotify event_notify_ = null;
    private final Object event_lock_ = new Object();
    private final Object duck_lock_ = new Object();
    private boolean read_only_ = false;

    @pxf(24)
    public class AudioRoutChange extends AudioDeviceCallback implements AudioRouting.OnRoutingChangedListener {
        int invoke_times = 0;
        private Method _getAddress = null;

        public AudioRoutChange() {
        }

        private String getDirection(AudioDeviceInfo audioDeviceInfo) {
            if (audioDeviceInfo.isSource()) {
                return "input";
            }
            return audioDeviceInfo.isSink() ? "output" : "";
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            int routeType;
            try {
                if (this._getAddress == null) {
                    this._getAddress = AudioDeviceInfo.class.getDeclaredMethod("getAddress", null);
                }
                if (this.invoke_times > 0) {
                    AudioEventMonitor.this.audio_route_change_valid_ = true;
                }
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    Log.i("device", "add device:" + audioDeviceInfo.getId() + ", " + ((Object) audioDeviceInfo.getProductName()) + if7.g + AudioDeviceHelper.getDeviceTypeStr(audioDeviceInfo.getType()) + if7.g + getDirection(audioDeviceInfo) + if7.g + ((String) this._getAddress.invoke(audioDeviceInfo, null)));
                    if (audioDeviceInfo.isSink() && this.invoke_times > 0 && -1 != (routeType = AudioDeviceHelper.getRouteType(audioDeviceInfo.getType()))) {
                        if (6 != routeType) {
                            AudioEventMonitor.this.ChangeAudioRoute(routeType);
                        } else {
                            if (AudioDeviceHelper.scoConnect(AudioEventMonitor.this._context)) {
                                routeType = 2;
                            } else if (3 == AudioEventMonitor.this._mode) {
                                Log.i("device", "onAudioDevicesAdded ignore A2DP in VOIP");
                            }
                            AudioEventMonitor.this.ChangeAudioRoute(routeType);
                        }
                    }
                }
                this.invoke_times++;
            } catch (Exception e) {
                Log.w("device", "onAudioDevicesAdded " + e.toString());
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            try {
                AudioEventMonitor.this.audio_route_change_valid_ = true;
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    Log.i("device", "remove device:" + audioDeviceInfo.getId() + ", " + ((Object) audioDeviceInfo.getProductName()) + if7.g + AudioDeviceHelper.getDeviceTypeStr(audioDeviceInfo.getType()) + if7.g + getDirection(audioDeviceInfo));
                    if (audioDeviceInfo.isSink() && -1 != AudioDeviceHelper.getRouteType(audioDeviceInfo.getType())) {
                        AudioEventMonitor.this.RemoveAudioRoute();
                    }
                }
            } catch (Exception e) {
                Log.w("device", "onAudioDevicesRemoved " + e.toString());
            }
        }

        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public void onRoutingChanged(AudioRouting audioRouting) {
            AudioDeviceInfo routedDevice;
            if (audioRouting == null || (routedDevice = audioRouting.getRoutedDevice()) == null) {
                return;
            }
            Log.i("device", audioRouting + " routing changed device:" + routedDevice.getId() + ", type:" + routedDevice.getType() + wja.c + AudioDeviceHelper.getDeviceTypeStr(routedDevice.getType()) + wja.d);
            if (!routedDevice.isSource()) {
                if (routedDevice.isSink()) {
                    AudioEventMonitor audioEventMonitor = AudioEventMonitor.this;
                    if (audioEventMonitor.no_duck_by_other && audioEventMonitor.has_entered_comm_mode && AudioEventMonitor.this.current_route_type != routedDevice.getType()) {
                        AudioEventMonitor.this.current_route_type = routedDevice.getType();
                        if (AudioEventMonitor.this.read_only_) {
                            return;
                        }
                        AudioEventMonitor.this.RestoreMediaVolume();
                        return;
                    }
                    return;
                }
                return;
            }
            AudioEventMonitor.this.cap_original_route_ = AudioDeviceHelper.getRouteType(routedDevice.getType());
            AudioEventMonitor audioEventMonitor2 = AudioEventMonitor.this;
            if (2 != audioEventMonitor2.audio_route_ || 2 == audioEventMonitor2.cap_original_route_ || audioEventMonitor2.wait_check_sco_) {
                return;
            }
            synchronized (audioEventMonitor2.event_lock_) {
                try {
                    IEventNotify iEventNotify = AudioEventMonitor.this.event_notify_;
                    if (iEventNotify != null) {
                        iEventNotify.OnRoutingChange();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface IEventNotify {
        void OnAudioFocusChange(int i);

        void OnAudioRouteChanged(int i);

        void OnAudioVolumeChanged(int i);

        void OnInterruptionBegin();

        void OnInterruptionEnd();

        void OnRoutingChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void DuckActivePlayWhenVoip() {
        int streamVolume = this._audioManager.getStreamVolume(0);
        int streamVolume2 = this._audioManager.getStreamVolume(3);
        float streamMaxVolume = this._audioManager.getStreamMaxVolume(0);
        int i = (int) (((double) (this.duck_value_in_percent_ * streamMaxVolume)) / 100.0d);
        if (i == 0) {
            i = 1;
        }
        Log.i("device", "Duck other app play starting(api>=29), voip curr:" + streamVolume + " set:" + i + " max:" + streamMaxVolume);
        try {
            this._audioManager.setStreamVolume(0, i, 0);
            this._audioManager.setStreamVolume(3, 0, 0);
            this._audioManager.setStreamVolume(3, streamVolume2, 0);
            this._audioManager.setStreamVolume(0, streamVolume, 0);
        } catch (SecurityException e) {
            Log.w("device", "Can not setting stream volume: " + e.getMessage());
        }
    }

    private void InitAudioFocusChangeListener() {
        String str;
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.zego.ve.AudioEventMonitor.8
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                synchronized (AudioEventMonitor.this.event_lock_) {
                    try {
                        IEventNotify iEventNotify = AudioEventMonitor.this.event_notify_;
                        if (iEventNotify != null) {
                            iEventNotify.OnAudioFocusChange(i);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this._audioFocusChangeListener = onAudioFocusChangeListener;
        try {
            int iRequestAudioFocus = this._audioManager.requestAudioFocus(onAudioFocusChangeListener, 0, 1);
            if (iRequestAudioFocus == 0) {
                str = "FAILED";
            } else if (iRequestAudioFocus != 1) {
                str = iRequestAudioFocus != 2 ? "UNKNOWN" : "DELAYED";
            } else {
                str = "GRANTED";
            }
            Log.i("device", "trace request audio focus status: " + iRequestAudioFocus + wja.c + str + wja.d);
        } catch (Throwable th) {
            Log.e("device", "trace request audio focus failed, " + th.getMessage());
            this._audioManager.abandonAudioFocus(this._audioFocusChangeListener);
            this._audioFocusChangeListener = null;
        }
    }

    @pxf(26)
    private void InitAudioPlaybackListener() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        AudioManager.AudioPlaybackCallback audioPlaybackCallback = new AudioManager.AudioPlaybackCallback() { // from class: com.zego.ve.AudioEventMonitor.7
            @Override // android.media.AudioManager.AudioPlaybackCallback
            public void onPlaybackConfigChanged(List<AudioPlaybackConfiguration> list) {
                AudioEventMonitor audioEventMonitor = AudioEventMonitor.this;
                if (3 == audioEventMonitor._mode && audioEventMonitor.duck_other_when_voip_) {
                    boolean currentActiveStatus = audioEventMonitor.getCurrentActiveStatus(true);
                    synchronized (AudioEventMonitor.this.duck_lock_) {
                        try {
                            AudioEventMonitor audioEventMonitor2 = AudioEventMonitor.this;
                            if (currentActiveStatus != audioEventMonitor2.play_active_in_voip_) {
                                audioEventMonitor2.play_active_in_voip_ = currentActiveStatus;
                                if (currentActiveStatus && !audioEventMonitor2.read_only_) {
                                    AudioEventMonitor.this.DuckActivePlayWhenVoip();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                AudioEventMonitor audioEventMonitor3 = AudioEventMonitor.this;
                if (audioEventMonitor3._mode == 0) {
                    int mode = audioEventMonitor3._audioManager.getMode();
                    if (3 == mode) {
                        if (AudioEventMonitor.this.has_entered_comm_mode) {
                            return;
                        }
                        AudioEventMonitor.this.has_entered_comm_mode = true;
                        AudioEventMonitor audioEventMonitor4 = AudioEventMonitor.this;
                        if (!audioEventMonitor4.no_duck_by_other || audioEventMonitor4.read_only_) {
                            return;
                        }
                        AudioEventMonitor.this.RestoreMediaVolume();
                        return;
                    }
                    if (mode == 0 && AudioEventMonitor.this.has_entered_comm_mode) {
                        AudioEventMonitor.this.has_entered_comm_mode = false;
                        if (AudioEventMonitor.this.read_only_) {
                            return;
                        }
                        Log.i("device", "exit communication mode and to restore media volume");
                        AudioEventMonitor.this.RestoreMediaVolume();
                    }
                }
            }
        };
        this._audioPlayListener = audioPlaybackCallback;
        this._audioManager.registerAudioPlaybackCallback(audioPlaybackCallback, this.handler_);
    }

    private void InitPhoneStateListener() {
        this.handler_.post(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                AudioEventMonitor audioEventMonitor = AudioEventMonitor.this;
                audioEventMonitor._isCalling = false;
                audioEventMonitor._phoneStateListener = new PhoneStateListener() { // from class: com.zego.ve.AudioEventMonitor.5.1
                    @Override // android.telephony.PhoneStateListener
                    public void onCallStateChanged(int i, String str) {
                        super.onCallStateChanged(i, str);
                        synchronized (AudioEventMonitor.this.event_lock_) {
                            try {
                                AudioEventMonitor audioEventMonitor2 = AudioEventMonitor.this;
                                IEventNotify iEventNotify = audioEventMonitor2.event_notify_;
                                if (iEventNotify != null) {
                                    if (i != 0) {
                                        if (i == 1 || i == 2) {
                                            audioEventMonitor2._isCalling = true;
                                            iEventNotify.OnInterruptionBegin();
                                        }
                                    } else if (audioEventMonitor2._isCalling) {
                                        audioEventMonitor2._once_call_come_in = true;
                                        audioEventMonitor2._isCalling = false;
                                        iEventNotify.OnInterruptionEnd();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                };
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) AudioEventMonitor.this._context.getSystemService("phone");
                    int callState = telephonyManager.getCallState();
                    telephonyManager.listen(AudioEventMonitor.this._phoneStateListener, 32);
                    Log.i("device", "trace init call state: " + callState);
                } catch (Throwable th) {
                    Log.e("device", "InitPhoneStateListener failed, " + th);
                    AudioEventMonitor.this._phoneStateListener = null;
                }
            }
        });
    }

    private int RegisterAudioRouteListen() {
        this.on_receiver_first_arrive_ = true;
        this.audio_route_change_valid_ = false;
        AudioRoutChange audioRoutChange = new AudioRoutChange();
        this._audioRouteChange = audioRoutChange;
        this._audioManager.registerAudioDeviceCallback(audioRoutChange, this.handler_);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        this._context.registerReceiver(this, intentFilter);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RemoveAudioRoute() {
        ChangeAudioRoute(AudioDeviceHelper.getCurrentRoute(this._context, this._mode));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void RestoreMediaVolume() {
        int streamVolume = this._audioManager.getStreamVolume(0);
        int streamMaxVolume = this._audioManager.getStreamMaxVolume(0);
        Log.i("device", "Restore media volume, voice curr:" + streamVolume + " media curr:" + this._audioManager.getStreamVolume(3) + " voice max:" + streamMaxVolume + " media max:" + this._audioManager.getStreamMaxVolume(3));
        try {
            this._audioManager.setStreamVolume(0, streamMaxVolume, 0);
            this._audioManager.adjustStreamVolume(3, -1, 0);
            this._audioManager.adjustStreamVolume(3, 1, 0);
            this._audioManager.setStreamVolume(0, streamVolume, 0);
        } catch (SecurityException e) {
            Log.w("device", "Can not setting stream volume: " + e.getMessage());
        }
    }

    private void SetModeWithDucking() {
        try {
            if (3 != this._mode) {
                int i = this.volume_before_duck_;
                if (i > 0) {
                    if (Build.VERSION.SDK_INT < 29) {
                        this._audioManager.setStreamVolume(3, i, 0);
                    } else {
                        this._audioManager.setStreamVolume(3, this._audioManager.getStreamVolume(3), 0);
                    }
                }
                this.volume_before_duck_ = -1;
                this._audioManager.setMode(this._mode);
                return;
            }
            int streamVolume = this._audioManager.getStreamVolume(3);
            if (this.volume_before_duck_ < 0) {
                this.volume_before_duck_ = streamVolume;
            }
            if (Build.VERSION.SDK_INT < 29) {
                float streamMaxVolume = this._audioManager.getStreamMaxVolume(3);
                int i2 = (int) (((double) (this.duck_value_in_percent_ * streamMaxVolume)) / 100.0d);
                Log.i("device", "Duck other app(api < 29), media curr:" + streamVolume + " set:" + i2 + " max:" + streamMaxVolume);
                if (i2 < streamVolume) {
                    this._audioManager.setStreamVolume(3, i2, 0);
                }
                this._audioManager.setMode(this._mode);
                return;
            }
            int streamVolume2 = this._audioManager.getStreamVolume(0);
            float streamMaxVolume2 = this._audioManager.getStreamMaxVolume(0);
            int i3 = (int) (((double) (this.duck_value_in_percent_ * streamMaxVolume2)) / 100.0d);
            if (i3 == 0) {
                i3 = 1;
            }
            Log.i("device", "Duck other app(api>= 29), voip curr:" + streamVolume2 + " set:" + i3 + " max:" + streamMaxVolume2);
            if (i3 < streamVolume2) {
                this._audioManager.setStreamVolume(0, i3, 0);
            }
            this._audioManager.setMode(this._mode);
            if (i3 < streamVolume2) {
                this._audioManager.setStreamVolume(0, streamVolume2, 0);
            }
            synchronized (this.duck_lock_) {
                this.play_active_in_voip_ = getCurrentActiveStatus(true);
            }
        } catch (SecurityException e) {
            Log.w("device", "Can not setting stream volume: " + e.getMessage());
        }
    }

    private void UninitAudioFocusChangeListener() {
        try {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this._audioFocusChangeListener;
            if (onAudioFocusChangeListener != null) {
                this._audioManager.abandonAudioFocus(onAudioFocusChangeListener);
                this._audioFocusChangeListener = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @pxf(26)
    private void UninitAudioPlaybackListener() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this._audioManager.unregisterAudioPlaybackCallback(this._audioPlayListener);
        this._audioPlayListener = null;
    }

    private void UninitPhoneStateListener() {
        this.handler_.post(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AudioEventMonitor.this._phoneStateListener != null) {
                        Log.i("device", "trace interruption stop call state listen");
                        ((TelephonyManager) AudioEventMonitor.this._context.getSystemService("phone")).listen(AudioEventMonitor.this._phoneStateListener, 0);
                        AudioEventMonitor.this._phoneStateListener = null;
                    }
                } catch (Throwable th) {
                    Log.e("device", "UninitPhoneStateListener failed, " + th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(26)
    public boolean getCurrentActiveStatus(boolean z) {
        Iterator<AudioPlaybackConfiguration> it = this._audioManager.getActivePlaybackConfigurations().iterator();
        while (it.hasNext()) {
            int usage = it.next().getAudioAttributes().getUsage();
            if (z) {
                if (usage == 1 || usage == 14) {
                    return true;
                }
            } else if (usage == 2) {
                return true;
            }
        }
        return false;
    }

    public void ChangeAudioRoute(int i) {
        if (i != this.audio_route_) {
            if (2 == i) {
                this.wait_check_sco_ = true;
            }
            if (this.no_duck_by_other && this.has_entered_comm_mode && !this.read_only_) {
                RestoreMediaVolume();
            }
            this.audio_route_ = i;
            synchronized (this.event_lock_) {
                try {
                    IEventNotify iEventNotify = this.event_notify_;
                    if (iEventNotify != null) {
                        iEventNotify.OnAudioRouteChanged(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void CheckAudioRoute(int i, boolean z) {
        if (6 == i || 2 == i) {
            boolean z2 = 2 == i && this._mode == 3;
            this._audioManager.setSpeakerphoneOn(false);
            if (!this._once_call_come_in) {
                SetBluetoothScoOn(z2);
                return;
            }
            this._once_call_come_in = false;
            SetBluetoothScoOn(false);
            if (z2) {
                SetBluetoothScoOn(true);
                return;
            }
            return;
        }
        if (this._audioManager.isBluetoothScoOn()) {
            SetBluetoothScoOn(false);
        }
        if (z) {
            boolean z3 = i == 0;
            this._audioManager.setSpeakerphoneOn(z3);
            Log.i("device", "setSpeakerphoneOn:" + z3);
            if (this.no_duck_by_other && this.has_entered_comm_mode && z3) {
                RestoreMediaVolume();
            }
        }
    }

    public boolean CheckBluetoothSCO() {
        this.wait_check_sco_ = false;
        return this.audio_route_ != 2 || this.cap_original_route_ == 2;
    }

    public int CheckPhoneState() {
        this.handler_.postDelayed(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.4
            /* JADX WARN: Bottom block not found for handler: all -> 0x003c */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
            
                return;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r4 = this;
                    com.zego.ve.AudioEventMonitor r0 = com.zego.ve.AudioEventMonitor.this     // Catch: java.lang.Throwable -> L3c
                    android.content.Context r0 = r0._context     // Catch: java.lang.Throwable -> L3c
                    java.lang.String r1 = "phone"
                    java.lang.Object r0 = r0.getSystemService(r1)     // Catch: java.lang.Throwable -> L3c
                    android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0     // Catch: java.lang.Throwable -> L3c
                    int r0 = r0.getCallState()     // Catch: java.lang.Throwable -> L3c
                    if (r0 != 0) goto L53
                    com.zego.ve.AudioEventMonitor r0 = com.zego.ve.AudioEventMonitor.this     // Catch: java.lang.Throwable -> L3c
                    boolean r0 = r0._isCalling     // Catch: java.lang.Throwable -> L3c
                    if (r0 == 0) goto L53
                    java.lang.String r0 = "device"
                    java.lang.String r1 = "interruption check call state idle, resume it"
                    com.zego.ve.Log.w(r0, r1)     // Catch: java.lang.Throwable -> L3c
                    com.zego.ve.AudioEventMonitor r0 = com.zego.ve.AudioEventMonitor.this     // Catch: java.lang.Throwable -> L3c
                    r1 = 1
                    r0._once_call_come_in = r1     // Catch: java.lang.Throwable -> L3c
                    r1 = 0
                    r0._isCalling = r1     // Catch: java.lang.Throwable -> L3c
                    java.lang.Object r0 = com.zego.ve.AudioEventMonitor.access$000(r0)     // Catch: java.lang.Throwable -> L3c
                    monitor-enter(r0)     // Catch: java.lang.Throwable -> L3c
                    com.zego.ve.AudioEventMonitor r1 = com.zego.ve.AudioEventMonitor.this     // Catch: java.lang.Throwable -> L36
                    com.zego.ve.AudioEventMonitor$IEventNotify r1 = r1.event_notify_     // Catch: java.lang.Throwable -> L36
                    if (r1 == 0) goto L38
                    r1.OnInterruptionEnd()     // Catch: java.lang.Throwable -> L36
                    goto L38
                L36:
                    r1 = move-exception
                    goto L3a
                L38:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
                    goto L53
                L3a:
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L36
                    throw r1     // Catch: java.lang.Throwable -> L3c
                L3c:
                    r0 = move-exception
                    java.lang.String r1 = "device"
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    java.lang.String r3 = "CheckPhoneState failed, "
                    r2.append(r3)
                    r2.append(r0)
                    java.lang.String r0 = r2.toString()
                    com.zego.ve.Log.e(r1, r0)
                L53:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zego.ve.AudioEventMonitor.AnonymousClass4.run():void");
            }
        }, 500L);
        return 0;
    }

    public void DuckUnpluginHeadsetWhenVoip() {
        if (3 != this._mode) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 29) {
                this._audioManager.setMode(0);
                int streamVolume = this._audioManager.getStreamVolume(3);
                float streamMaxVolume = this._audioManager.getStreamMaxVolume(3);
                int i = (int) (((double) (this.duck_value_in_percent_ * streamMaxVolume)) / 100.0d);
                Log.i("device", "Duck reset at headset unplugin(api<29), music curr:" + streamVolume + " set:" + i + " max:" + streamMaxVolume);
                if (i < streamVolume) {
                    this._audioManager.setStreamVolume(3, i, 0);
                }
                this._audioManager.setMode(3);
                return;
            }
            int streamVolume2 = this._audioManager.getStreamVolume(0);
            float streamMaxVolume2 = this._audioManager.getStreamMaxVolume(0);
            int i2 = (int) (((double) (this.duck_value_in_percent_ * streamMaxVolume2)) / 100.0d);
            if (i2 == 0) {
                i2 = 1;
            }
            Log.i("device", "Duck reset at headset unplugin(api >= 29), voip curr:" + streamVolume2 + " set:" + i2 + " max:" + streamMaxVolume2);
            this._audioManager.setStreamVolume(0, i2, 0);
            this._audioManager.setStreamVolume(0, streamVolume2, 0);
        } catch (SecurityException e) {
            Log.w("device", "Can not setting stream volume: " + e.getMessage());
        }
    }

    public AudioManager GetAudioManager() {
        return this._audioManager;
    }

    public int GetAudioRoute() {
        return this.audio_route_;
    }

    public int GetCaptrueRoute() {
        return this.cap_original_route_;
    }

    public int GetMode() {
        return this._mode;
    }

    public AudioRoutChange GetRouteChangeHandle() {
        return this._audioRouteChange;
    }

    public Handler GetThreadHandle() {
        Handler handler;
        synchronized (this.event_lock_) {
            handler = this.handler_;
        }
        return handler;
    }

    @pxf(26)
    public void Init(Context context, boolean z, boolean z2) {
        Handler handler;
        synchronized (this.event_lock_) {
            try {
                this.read_only_ = z2;
                if (!this.has_inited_) {
                    this._context = context;
                    try {
                        this._audioManager = (AudioManager) context.getSystemService("audio");
                        this.has_inited_ = true;
                        HandlerThread handlerThread = new HandlerThread("java-adevice");
                        this.thread_ = handlerThread;
                        handlerThread.start();
                        this.handler_ = new Handler(this.thread_.getLooper());
                        RegisterAudioRouteListen();
                        InitPhoneStateListener();
                        if (z) {
                            InitAudioFocusChangeListener();
                        }
                        InitAudioPlaybackListener();
                    } catch (Throwable th) {
                        Log.e("device", "getSystemService failed, " + th.getMessage());
                    }
                } else if (this.no_duck_by_other && this.has_entered_comm_mode && (handler = this.handler_) != null && !z2) {
                    handler.postDelayed(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.9
                        @Override // java.lang.Runnable
                        public void run() {
                            AudioEventMonitor.this.RestoreMediaVolume();
                        }
                    }, 1000L);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean IsInited() {
        return this.has_inited_;
    }

    public int SetBluetoothScoOn(boolean z) {
        AudioManager audioManager = this._audioManager;
        if (audioManager == null || this.read_only_) {
            return 0;
        }
        try {
            if (z) {
                audioManager.startBluetoothSco();
                this._audioManager.setBluetoothScoOn(z);
            } else {
                audioManager.setBluetoothScoOn(z);
                this._audioManager.stopBluetoothSco();
            }
            return 0;
        } catch (Exception e) {
            Log.e("device", "setBluetoothScoOn failed, " + e.getMessage());
            return -1;
        }
    }

    public void SetEventHandler(IEventNotify iEventNotify) {
        synchronized (this.event_lock_) {
            this.event_notify_ = iEventNotify;
        }
    }

    public int SetMode(int i) {
        this._mode = i;
        AudioManager audioManager = this._audioManager;
        if (audioManager == null || this.read_only_) {
            return 0;
        }
        if (this.duck_other_when_voip_) {
            SetModeWithDucking();
            return 0;
        }
        audioManager.setMode(i);
        return 0;
    }

    public void SetRoutInfo(int i) {
        if (2 == i) {
            this.wait_check_sco_ = true;
        }
        synchronized (this.event_lock_) {
            this.audio_route_ = i;
        }
    }

    public void SetWaitSocFlag() {
        if (2 == this.audio_route_) {
            this.wait_check_sco_ = true;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        String action = intent.getAction();
        Bundle extras = intent.getExtras();
        if ("android.media.VOLUME_CHANGED_ACTION".equals(action)) {
            final int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1);
            this.handler_.post(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (AudioEventMonitor.this.event_lock_) {
                        try {
                            IEventNotify iEventNotify = AudioEventMonitor.this.event_notify_;
                            if (iEventNotify != null) {
                                iEventNotify.OnAudioVolumeChanged(intExtra);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
            return;
        }
        if (this.audio_route_change_valid_ || this.on_receiver_first_arrive_) {
            this.on_receiver_first_arrive_ = false;
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("action: ");
        sb.append(action);
        if (extras == null || extras.size() <= 0) {
            str = "";
        } else {
            str = ", " + extras.toString();
        }
        sb.append(str);
        Log.i("device", "onReceive " + sb.toString());
        if ("android.intent.action.HEADSET_PLUG".equals(action)) {
            if (intent.hasExtra(a.n)) {
                if (intent.getIntExtra(a.n, 0) == 1) {
                    ChangeAudioRoute(1);
                    return;
                } else {
                    RemoveAudioRoute();
                    return;
                }
            }
            return;
        }
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
            if (intExtra2 == 10) {
                this._bluetoothOpSeq++;
                RemoveAudioRoute();
                return;
            } else {
                if (intExtra2 == 12) {
                    final int i = this._bluetoothOpSeq + 1;
                    this._bluetoothOpSeq = i;
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.2
                        @Override // java.lang.Runnable
                        public void run() {
                            BluetoothAdapter defaultAdapter;
                            if (AudioEventMonitor.this._bluetoothOpSeq != i || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
                                return;
                            }
                            try {
                                if (!PermissionChecker.checkSelfPermission(AudioEventMonitor.this._context, y6c.v)) {
                                    Log.w("device", "not BLUETOOTH_CONNECT permission");
                                }
                                if (2 == defaultAdapter.getProfileConnectionState(2)) {
                                    AudioEventMonitor.this.ChangeAudioRoute(6);
                                }
                            } catch (SecurityException e) {
                                Log.e("device", "failed to get bluetooth connection state");
                                e.printStackTrace();
                            } catch (Exception e2) {
                                Log.e("device", "failed to get bluetooth connection state");
                                e2.printStackTrace();
                            }
                        }
                    }, 1500L);
                    return;
                }
                return;
            }
        }
        if (!"android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
            if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
                if (AudioDeviceHelper.HasUsbAudioDevice(intent)) {
                    ChangeAudioRoute(4);
                    return;
                }
                return;
            } else {
                if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                    RemoveAudioRoute();
                    return;
                }
                return;
            }
        }
        int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", Integer.MIN_VALUE);
        if (intExtra3 == 2) {
            final int i2 = this._bluetoothOpSeq + 1;
            this._bluetoothOpSeq = i2;
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.zego.ve.AudioEventMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    if (AudioEventMonitor.this._bluetoothOpSeq == i2) {
                        AudioEventMonitor.this.ChangeAudioRoute(2);
                    }
                }
            }, 1500L);
        } else if (intExtra3 == 0) {
            this._bluetoothOpSeq++;
            RemoveAudioRoute();
        }
    }
}
