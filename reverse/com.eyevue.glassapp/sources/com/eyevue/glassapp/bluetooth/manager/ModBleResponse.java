package com.eyevue.glassapp.bluetooth.manager;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import com.blankj.utilcode.util.f;
import com.eyevue.glassapp.bluetooth.beans.BatteryBean;
import com.eyevue.glassapp.bluetooth.beans.CommonBean;
import com.eyevue.glassapp.bluetooth.beans.CommonValue2Bean;
import com.eyevue.glassapp.bluetooth.beans.CustomerCmdBean;
import com.eyevue.glassapp.bluetooth.beans.DeviceValueBean;
import com.eyevue.glassapp.bluetooth.beans.DirectionValueBean;
import com.eyevue.glassapp.bluetooth.beans.IspStateBean;
import com.eyevue.glassapp.bluetooth.beans.OpusCmdBean;
import com.eyevue.glassapp.bluetooth.beans.PhotoValueBean;
import com.eyevue.glassapp.bluetooth.beans.ReciveBatteryBean;
import com.eyevue.glassapp.bluetooth.beans.SupportFunctionBean;
import com.eyevue.glassapp.bluetooth.beans.SyncValueBean;
import com.eyevue.glassapp.bluetooth.beans.VoiceAssistantBean;
import com.eyevue.glassapp.bluetooth.beans.VolumeValueBean;
import com.eyevue.glassapp.bluetooth.beans.WearBean;
import com.eyevue.glassapp.bluetooth.beans.WifiCmdBean;
import com.eyevue.glassapp.bluetooth.beans.WifiOtaResultBean;
import com.eyevue.glassapp.bluetooth.protocol.Datagram;
import com.eyevue.glassapp.bluetooth.protocol.FileDatagram;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.watchfun.base.BaseApplication;
import defpackage.a81;
import defpackage.iv6;
import defpackage.rc4;
import defpackage.tbg;
import defpackage.yi5;
import defpackage.z49;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class ModBleResponse extends ModResponse {
    private static final String TAG = ModBleResponse.class.toString();
    private OnAiPhotoListener mOnAiPhotoListener;
    private OnAiStartListener mOnAiStartListener;
    private OnBatterDataListener mOnBatterDataListener;
    private onGestureListener mOnGestureListener;
    private OnPcmDataListener mOnPcmDataListener;
    private OnRecoverFactoryListener mOnRecoverFactoryListener;
    private OnThumbnailCountListener mOnThumbnailCountListener;
    private OnVideoTimeListener mOnVideoTimeListener;
    private OnWifiDataListener mOnWifiDataListener;
    private OnCustomerListener onCustomerListener;
    private OnDeviceInfoListener onDeviceInfoListener;
    private OnDevicePhotoRecognitionListener onDevicePhotoRecognitionListener;
    private OnDirectionListener onDirectionListener;
    private OnIspWorkStateListenr onIspWorkStateListenr;
    private OnPlayOrStopStatusListener onPlayOrStopStatusListener;
    private OnSupportFunctionListener onSupportFunctionListener;
    private OnTakeAudioStatusListener onTakeAudioStatusListener;
    private OnTakePhotoStatusListener onTakePhotoStatusListener;
    private OnTakeVideoStatusListener onTakeVideoStatusListener;
    private OnVoiceAssistantStatusListener onVoiceAssistantStatusListener;
    private OnVolumeListener onVolumeListener;
    private OnVolumeStatusListener onVolumeStatusListener;
    private OnWearListener onWearListener;
    private OnWearStatusListener onWearStatusListener;
    private OnWifiOtaResultListener onWifiOtaResultListener;
    private String testbyteName;
    private final ByteArrayOutputStream photoBuffer = new ByteArrayOutputStream();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final int PHOTO_TIME_OUT = 6000;
    private final Runnable photoTimeoutRun = new Runnable() { // from class: com.eyevue.glassapp.bluetooth.manager.ModBleResponse.1
        @Override // java.lang.Runnable
        public void run() {
            if (ModBleResponse.this.photoBuffer.toByteArray().length > 0) {
                if (ModBleResponse.this.mOnAiPhotoListener != null) {
                    ModBleResponse.this.mOnAiPhotoListener.onAiPhoto(ModBleResponse.this.photoBuffer.toByteArray());
                }
                ModBleResponse.this.photoBuffer.reset();
            }
        }
    };

    public interface OnAiPhotoListener {
        void onAiPhoto(byte[] data);
    }

    public interface OnAiStartListener {
        void onAiStart();
    }

    public interface OnBatterDataListener {
        void onBatterData(int value, boolean isCharging);
    }

    public interface OnCustomerListener {
        void onCustomer(String customer, String project);
    }

    public interface OnDeviceInfoListener {
        void onDeviceInfo(String btVersion, String ispVersion, String deviceVersion);
    }

    public interface OnDevicePhotoRecognitionListener {
        void onDevicePhotoRecognition();
    }

    public interface OnDirectionListener {
        void onDirection(byte direction);
    }

    public interface OnIspWorkStateListenr {
        void onIspWorkState(int state);
    }

    public interface OnPcmDataListener {
        void onAiCancel();

        void onPcmCancel();

        void onPcmData(byte[] data);

        void onPcmEnd();

        void onPcmStart();
    }

    public interface OnPlayOrStopStatusListener {
        void onPlayOrStopState(boolean isPlayOrStop);
    }

    public interface OnRecoverFactoryListener {
        void onRecoverFactory();
    }

    public interface OnSupportFunctionListener {
        void onSupport(boolean supportLive, boolean supportQuickVolume);
    }

    public interface OnTakeAudioStatusListener {
        void onTakeAudioState(boolean isTakeAudio);
    }

    public interface OnTakePhotoStatusListener {
        void onTakePhotoState(boolean isTakePhoto);
    }

    public interface OnTakeVideoStatusListener {
        void onTakeVideoState(boolean isTakeVideo);
    }

    public interface OnThumbnailCountListener {
        void onThumbnailCount(int count);
    }

    public interface OnVideoTimeListener {
        void onVideoTime(int time);
    }

    public interface OnVoiceAssistantStatusListener {
        void onVoiceAssistantDisable(boolean isLocalOfflineSpeech, boolean isAiWakeUp);
    }

    public interface OnVolumeListener {
        void onVolume(int systemVolume, int mediaVolume, int callVolume);
    }

    public interface OnVolumeStatusListener {
        void onVolumeDown();

        void onVolumeUp();
    }

    public interface OnWearListener {
        void onWear(boolean isWear);
    }

    public interface OnWearStatusListener {
        void onWearState(boolean isWear);
    }

    public interface OnWifiDataListener {
        void onWifiData(String ssid, String password);
    }

    public interface OnWifiOtaResultListener {
        void onResult(boolean isSuccess);
    }

    public interface onGestureListener {
        void onGesture(int commandId, int gesture);
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X ", Byte.valueOf(b)));
        }
        return sb.toString().trim();
    }

    private static String saveStringToFile(String content, String filePath, boolean isAppend) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File fileByPath = yi5.getFileByPath(filePath);
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileByPath, isAppend);
                try {
                    fileOutputStream2.write((content + "\n").getBytes());
                    fileOutputStream2.flush();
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

    public String getTestByteOutputPath() {
        File file = new File(BaseApplication.getInstance().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "/test_byte");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.ModResponse
    public void onRequestSyncDataResponse(Datagram datagram, byte[] data) {
        OnCustomerListener onCustomerListener;
        OnVolumeListener onVolumeListener;
        OnSupportFunctionListener onSupportFunctionListener;
        switch (datagram.leHeader.commandId) {
            case 2:
                CommonValue2Bean commonValue2BeanRecoverByBytes = new CommonValue2Bean().recoverByBytes(datagram.leHeader.payload);
                OnVideoTimeListener onVideoTimeListener = this.mOnVideoTimeListener;
                if (onVideoTimeListener != null && commonValue2BeanRecoverByBytes != null) {
                    onVideoTimeListener.onVideoTime(commonValue2BeanRecoverByBytes.value);
                    break;
                }
                break;
            case 4:
                WearBean wearBeanRecoverByBytes = new WearBean().recoverByBytes(datagram.leHeader.payload);
                if (this.onWearListener != null && wearBeanRecoverByBytes != null) {
                    f.e(TAG, "收到佩戴:" + datagram.leHeader.commandId + "::" + wearBeanRecoverByBytes.isWear);
                    this.onWearListener.onWear(wearBeanRecoverByBytes.isWear);
                    break;
                }
                break;
            case 7:
            case 8:
            case 9:
            case 16:
            case 17:
                CommonBean commonBeanRecoverByBytes = new CommonBean().recoverByBytes(datagram.leHeader.payload);
                if (this.mOnGestureListener != null && commonBeanRecoverByBytes != null) {
                    f.e(TAG, "收到手势数据:" + datagram.leHeader.commandId + "::" + commonBeanRecoverByBytes.value);
                    this.mOnGestureListener.onGesture(datagram.leHeader.commandId, commonBeanRecoverByBytes.value);
                    break;
                }
                break;
            case 10:
                OnDevicePhotoRecognitionListener onDevicePhotoRecognitionListener = this.onDevicePhotoRecognitionListener;
                if (onDevicePhotoRecognitionListener != null) {
                    onDevicePhotoRecognitionListener.onDevicePhotoRecognition();
                }
                break;
            case 20:
                OnRecoverFactoryListener onRecoverFactoryListener = this.mOnRecoverFactoryListener;
                if (onRecoverFactoryListener != null) {
                    onRecoverFactoryListener.onRecoverFactory();
                }
                break;
            case 23:
                BatteryBean batteryBeanRecoverByBytes = new BatteryBean().recoverByBytes(datagram.leHeader.payload);
                if (this.mOnBatterDataListener != null && batteryBeanRecoverByBytes != null) {
                    f.e(TAG, "获取电量:" + batteryBeanRecoverByBytes.value + ":::" + batteryBeanRecoverByBytes.isCharging);
                    this.mOnBatterDataListener.onBatterData(batteryBeanRecoverByBytes.value, batteryBeanRecoverByBytes.isCharging);
                    break;
                }
                break;
            case 37:
                WifiCmdBean wifiCmdBeanRecoverByBytes = new WifiCmdBean().recoverByBytes(datagram.leHeader.payload);
                if (this.mOnWifiDataListener != null && wifiCmdBeanRecoverByBytes != null && wifiCmdBeanRecoverByBytes.ssid.length() >= 5) {
                    f.e(TAG, "解析WiFi信息: " + wifiCmdBeanRecoverByBytes.ssid);
                    this.mOnWifiDataListener.onWifiData(wifiCmdBeanRecoverByBytes.ssid, "12345678");
                    break;
                }
                break;
            case 64:
            case 66:
                CommonValue2Bean commonValue2BeanRecoverByBytes2 = new CommonValue2Bean().recoverByBytes(datagram.leHeader.payload);
                if (this.mOnThumbnailCountListener != null && commonValue2BeanRecoverByBytes2 != null) {
                    f.e(TAG, "收到缩略图数量: " + commonValue2BeanRecoverByBytes2.value);
                    this.mOnThumbnailCountListener.onThumbnailCount(commonValue2BeanRecoverByBytes2.value);
                    break;
                }
                break;
            case 69:
                SyncValueBean syncValueBeanRecoverByBytes = new SyncValueBean().recoverByBytes(datagram.leHeader.payload);
                f.e(TAG, "收到同步数据: ::::" + syncValueBeanRecoverByBytes.toString());
                OnTakePhotoStatusListener onTakePhotoStatusListener = this.onTakePhotoStatusListener;
                if (onTakePhotoStatusListener != null) {
                    onTakePhotoStatusListener.onTakePhotoState(syncValueBeanRecoverByBytes.isTakePhoto);
                }
                OnTakeVideoStatusListener onTakeVideoStatusListener = this.onTakeVideoStatusListener;
                if (onTakeVideoStatusListener != null) {
                    onTakeVideoStatusListener.onTakeVideoState(syncValueBeanRecoverByBytes.isTakeVideo);
                }
                OnTakeAudioStatusListener onTakeAudioStatusListener = this.onTakeAudioStatusListener;
                if (onTakeAudioStatusListener != null) {
                    onTakeAudioStatusListener.onTakeAudioState(syncValueBeanRecoverByBytes.isTakeAudio);
                }
                OnWearStatusListener onWearStatusListener = this.onWearStatusListener;
                if (onWearStatusListener != null) {
                    onWearStatusListener.onWearState(syncValueBeanRecoverByBytes.isWear);
                }
                OnPlayOrStopStatusListener onPlayOrStopStatusListener = this.onPlayOrStopStatusListener;
                if (onPlayOrStopStatusListener != null) {
                    onPlayOrStopStatusListener.onPlayOrStopState(syncValueBeanRecoverByBytes.isPlayMusic);
                }
                OnVolumeStatusListener onVolumeStatusListener = this.onVolumeStatusListener;
                if (onVolumeStatusListener != null) {
                    if (syncValueBeanRecoverByBytes.isVolumeDown) {
                        onVolumeStatusListener.onVolumeDown();
                    }
                    if (syncValueBeanRecoverByBytes.isVolumeUp) {
                        this.onVolumeStatusListener.onVolumeUp();
                    }
                }
                iv6.I = syncValueBeanRecoverByBytes.isImport;
                break;
            case 70:
                OpusCmdBean opusCmdBeanRecoverByBytes = new OpusCmdBean().recoverByBytes(datagram.leHeader.payload);
                OnPcmDataListener onPcmDataListener = this.mOnPcmDataListener;
                if (onPcmDataListener != null && opusCmdBeanRecoverByBytes != null) {
                    onPcmDataListener.onPcmData(opusCmdBeanRecoverByBytes.opusBytes);
                    break;
                }
                break;
            case 73:
                OnPcmDataListener onPcmDataListener2 = this.mOnPcmDataListener;
                if (onPcmDataListener2 != null) {
                    onPcmDataListener2.onPcmCancel();
                }
                break;
            case 81:
                OnPcmDataListener onPcmDataListener3 = this.mOnPcmDataListener;
                if (onPcmDataListener3 != null) {
                    onPcmDataListener3.onAiCancel();
                }
                break;
            case 83:
                ReciveBatteryBean reciveBatteryBeanRecoverByBytes = new ReciveBatteryBean().recoverByBytes(datagram.leHeader.payload);
                OnBatterDataListener onBatterDataListener = this.mOnBatterDataListener;
                if (onBatterDataListener != null && reciveBatteryBeanRecoverByBytes != null) {
                    onBatterDataListener.onBatterData(reciveBatteryBeanRecoverByBytes.value, reciveBatteryBeanRecoverByBytes.isCharging);
                    break;
                }
                break;
            case 84:
                IspStateBean ispStateBeanRecoverByBytes = new IspStateBean().recoverByBytes(datagram.leHeader.payload);
                if (this.onIspWorkStateListenr != null && ispStateBeanRecoverByBytes != null) {
                    f.e(TAG, "收到ISP工作状态:" + ((int) ispStateBeanRecoverByBytes.state));
                    this.onIspWorkStateListenr.onIspWorkState(ispStateBeanRecoverByBytes.state);
                    break;
                }
                break;
            case 85:
                DeviceValueBean deviceValueBeanRecoverByBytes = new DeviceValueBean().recoverByBytes(datagram.leHeader.payload);
                OnDeviceInfoListener onDeviceInfoListener = this.onDeviceInfoListener;
                if (onDeviceInfoListener != null && deviceValueBeanRecoverByBytes != null) {
                    onDeviceInfoListener.onDeviceInfo(deviceValueBeanRecoverByBytes.btVersion, deviceValueBeanRecoverByBytes.ispVersion, deviceValueBeanRecoverByBytes.deviceVersion);
                    f.e(TAG, "版本号::" + deviceValueBeanRecoverByBytes.deviceVersion + "::" + deviceValueBeanRecoverByBytes.btVersion + "::" + deviceValueBeanRecoverByBytes.ispVersion);
                    break;
                }
                break;
            case 97:
                DirectionValueBean directionValueBeanRecoverByBytes = new DirectionValueBean().recoverByBytes(datagram.leHeader.payload);
                OnDirectionListener onDirectionListener = this.onDirectionListener;
                if (onDirectionListener != null && directionValueBeanRecoverByBytes != null) {
                    onDirectionListener.onDirection(directionValueBeanRecoverByBytes.direction);
                    break;
                }
                break;
            case 100:
                CustomerCmdBean customerCmdBeanRecoverByBytes = new CustomerCmdBean().recoverByBytes(datagram.leHeader.payload);
                if (customerCmdBeanRecoverByBytes != null && (onCustomerListener = this.onCustomerListener) != null) {
                    onCustomerListener.onCustomer(customerCmdBeanRecoverByBytes.customer, customerCmdBeanRecoverByBytes.project);
                    f.e(TAG, "收到客户PID和VID:" + customerCmdBeanRecoverByBytes.customer + "-" + customerCmdBeanRecoverByBytes.project);
                }
                if (customerCmdBeanRecoverByBytes != null) {
                    if (!customerCmdBeanRecoverByBytes.project.contains("T")) {
                        iv6.r = false;
                    } else {
                        iv6.r = true;
                    }
                }
                break;
            case 105:
                VolumeValueBean volumeValueBeanRecoverByBytes = new VolumeValueBean().recoverByBytes(datagram.leHeader.payload);
                if (volumeValueBeanRecoverByBytes != null && (onVolumeListener = this.onVolumeListener) != null) {
                    onVolumeListener.onVolume(volumeValueBeanRecoverByBytes.systemVolume, volumeValueBeanRecoverByBytes.mediaVolume, volumeValueBeanRecoverByBytes.callVolume);
                    break;
                }
                break;
            case 113:
                VoiceAssistantBean voiceAssistantBeanRecoverByBytes = new VoiceAssistantBean().recoverByBytes(datagram.leHeader.payload);
                if (voiceAssistantBeanRecoverByBytes != null && this.onVoiceAssistantStatusListener != null) {
                    f.e(TAG, "收到语音禁用状态:" + voiceAssistantBeanRecoverByBytes.isLocalOfflineSpeech + "::" + voiceAssistantBeanRecoverByBytes.isAiWakeUp);
                    this.onVoiceAssistantStatusListener.onVoiceAssistantDisable(voiceAssistantBeanRecoverByBytes.isLocalOfflineSpeech, voiceAssistantBeanRecoverByBytes.isAiWakeUp);
                    break;
                }
                break;
            case 149:
                SupportFunctionBean supportFunctionBeanRecoverByBytes = new SupportFunctionBean().recoverByBytes(datagram.leHeader.payload);
                if (supportFunctionBeanRecoverByBytes != null && (onSupportFunctionListener = this.onSupportFunctionListener) != null) {
                    onSupportFunctionListener.onSupport(supportFunctionBeanRecoverByBytes.supportLive, supportFunctionBeanRecoverByBytes.supportQuickVolume);
                    iv6.t = supportFunctionBeanRecoverByBytes.supportPhotoWatermark;
                    iv6.u = supportFunctionBeanRecoverByBytes.supportWearDetectionDynamic;
                    iv6.v = supportFunctionBeanRecoverByBytes.supportWearDetection;
                    iv6.w = supportFunctionBeanRecoverByBytes.supportStabilizationDynamic;
                    iv6.x = supportFunctionBeanRecoverByBytes.supportStabilization;
                    iv6.B = supportFunctionBeanRecoverByBytes.supportDynamicLanguageSwitch;
                    iv6.C = supportFunctionBeanRecoverByBytes.supportAiWakeWord;
                    iv6.D = supportFunctionBeanRecoverByBytes.supportLocalOfflineVoice;
                    iv6.y = supportFunctionBeanRecoverByBytes.supportScreenOrientationDynamic;
                    iv6.z = supportFunctionBeanRecoverByBytes.supportScreenOrientation;
                    iv6.A = supportFunctionBeanRecoverByBytes.supportIndependentFactoryResetButton;
                    break;
                }
                break;
            case 150:
                WifiOtaResultBean wifiOtaResultBeanRecoverByBytes = new WifiOtaResultBean().recoverByBytes(datagram.leHeader.payload);
                OnWifiOtaResultListener onWifiOtaResultListener = this.onWifiOtaResultListener;
                if (onWifiOtaResultListener != null && wifiOtaResultBeanRecoverByBytes != null) {
                    onWifiOtaResultListener.onResult(wifiOtaResultBeanRecoverByBytes.isSuccess);
                    break;
                }
                break;
            case 151:
                OnPcmDataListener onPcmDataListener4 = this.mOnPcmDataListener;
                if (onPcmDataListener4 != null) {
                    onPcmDataListener4.onPcmStart();
                }
                OnAiStartListener onAiStartListener = this.mOnAiStartListener;
                if (onAiStartListener != null) {
                    onAiStartListener.onAiStart();
                }
                break;
            case 153:
                OnPcmDataListener onPcmDataListener5 = this.mOnPcmDataListener;
                if (onPcmDataListener5 != null) {
                    onPcmDataListener5.onPcmEnd();
                }
                break;
        }
    }

    @Override // com.eyevue.glassapp.bluetooth.manager.ModResponse
    public void onRequestSyncFileResponse(FileDatagram fileDatagram, byte[] data) {
        PhotoValueBean photoValueBeanRecoverByBytes = new PhotoValueBean().recoverByBytes(fileDatagram.fileHeader.payload);
        switch (fileDatagram.fileHeader.commandId) {
            case 151:
                if (AiWebSocketManager.getInstance().isSaveTestPcm) {
                    this.testbyteName = tbg.ShowDateStr(System.currentTimeMillis());
                    saveStringToFile(bytesToHex(data), getTestByteOutputPath() + rc4.b + this.testbyteName + z49.c, true);
                }
                this.photoBuffer.reset();
                this.handler.removeCallbacks(this.photoTimeoutRun);
                this.handler.postDelayed(this.photoTimeoutRun, a81.z);
                break;
            case 152:
                try {
                    byte[] bArr = photoValueBeanRecoverByBytes.value;
                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 4, bArr.length - 4).order(ByteOrder.LITTLE_ENDIAN);
                    byte[] bArr2 = new byte[byteBufferOrder.remaining()];
                    byteBufferOrder.get(bArr2);
                    this.photoBuffer.write(bArr2);
                    if (AiWebSocketManager.getInstance().isSaveTestPcm) {
                        saveStringToFile(bytesToHex(data), getTestByteOutputPath() + rc4.b + this.testbyteName + z49.c, true);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 153:
                this.handler.removeCallbacks(this.photoTimeoutRun);
                if (this.photoBuffer.toByteArray().length > 0) {
                    OnAiPhotoListener onAiPhotoListener = this.mOnAiPhotoListener;
                    if (onAiPhotoListener != null) {
                        onAiPhotoListener.onAiPhoto(this.photoBuffer.toByteArray());
                    }
                    this.photoBuffer.reset();
                }
                if (AiWebSocketManager.getInstance().isSaveTestPcm) {
                    saveStringToFile(bytesToHex(data), getTestByteOutputPath() + rc4.b + this.testbyteName + z49.c, true);
                }
                break;
        }
    }

    public void setOnAiPhotoListener(OnAiPhotoListener onAiPhotoListener) {
        this.mOnAiPhotoListener = onAiPhotoListener;
    }

    public void setOnAiStartListener(OnAiStartListener onAiStartListener) {
        this.mOnAiStartListener = onAiStartListener;
    }

    public void setOnBatterDataListener(OnBatterDataListener listener) {
        this.mOnBatterDataListener = listener;
    }

    public void setOnCustomerListener(OnCustomerListener onCustomerListener) {
        this.onCustomerListener = onCustomerListener;
    }

    public void setOnDeviceInfoListener(OnDeviceInfoListener onDeviceInfoListener) {
        this.onDeviceInfoListener = onDeviceInfoListener;
    }

    public void setOnDevicePhotoRecognitionListener(OnDevicePhotoRecognitionListener onDevicePhotoRecognitionListener) {
        this.onDevicePhotoRecognitionListener = onDevicePhotoRecognitionListener;
    }

    public void setOnDirectionListener(OnDirectionListener onDirectionListener) {
        this.onDirectionListener = onDirectionListener;
    }

    public void setOnGestureListener(onGestureListener onGestureListener2) {
        this.mOnGestureListener = onGestureListener2;
    }

    public void setOnIspWorkStateListenr(OnIspWorkStateListenr onIspWorkStateListenr) {
        this.onIspWorkStateListenr = onIspWorkStateListenr;
    }

    public void setOnPcmDataListener(OnPcmDataListener onPcmDataListener) {
        this.mOnPcmDataListener = onPcmDataListener;
    }

    public void setOnPlayOrStopStatusListener(OnPlayOrStopStatusListener onPlayOrStopStatusListener) {
        this.onPlayOrStopStatusListener = onPlayOrStopStatusListener;
    }

    public void setOnRecoverFactoryListener(OnRecoverFactoryListener onRecoverFactoryListener) {
        this.mOnRecoverFactoryListener = onRecoverFactoryListener;
    }

    public void setOnSupportFunctionListener(OnSupportFunctionListener onSupportFunctionListener) {
        this.onSupportFunctionListener = onSupportFunctionListener;
    }

    public void setOnTakeAudioStatusListener(OnTakeAudioStatusListener onTakeAudioStatusListener) {
        this.onTakeAudioStatusListener = onTakeAudioStatusListener;
    }

    public void setOnTakePhotoStatusListener(OnTakePhotoStatusListener onTakePhotoStatusListener) {
        this.onTakePhotoStatusListener = onTakePhotoStatusListener;
    }

    public void setOnTakeVideoStatusListener(OnTakeVideoStatusListener onTakeVideoStatusListener) {
        this.onTakeVideoStatusListener = onTakeVideoStatusListener;
    }

    public void setOnThumbnailCountListener(OnThumbnailCountListener onThumbnailCountListener) {
        this.mOnThumbnailCountListener = onThumbnailCountListener;
    }

    public void setOnVideoTimeListener(OnVideoTimeListener onVideoTimeListener) {
        this.mOnVideoTimeListener = onVideoTimeListener;
    }

    public void setOnVoiceAssistantStatusListener(OnVoiceAssistantStatusListener onVoiceAssistantStatusListener) {
        this.onVoiceAssistantStatusListener = onVoiceAssistantStatusListener;
    }

    public void setOnVolumeListener(OnVolumeListener onVolumeListener) {
        this.onVolumeListener = onVolumeListener;
    }

    public void setOnVolumeStatusListener(OnVolumeStatusListener onVolumeStatusListener) {
        this.onVolumeStatusListener = onVolumeStatusListener;
    }

    public void setOnWearListener(OnWearListener onWearListener) {
        this.onWearListener = onWearListener;
    }

    public void setOnWearStatusListener(OnWearStatusListener onWearStatusListener) {
        this.onWearStatusListener = onWearStatusListener;
    }

    public void setOnWifiDataListener(OnWifiDataListener onWifiDataListener) {
        this.mOnWifiDataListener = onWifiDataListener;
    }

    public void setOnWifiOtaResultListener(OnWifiOtaResultListener onWifiOtaResultListener) {
        this.onWifiOtaResultListener = onWifiOtaResultListener;
    }
}
