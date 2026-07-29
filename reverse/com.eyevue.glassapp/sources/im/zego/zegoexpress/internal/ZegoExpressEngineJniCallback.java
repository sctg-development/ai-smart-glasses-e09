package im.zego.zegoexpress.internal;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import defpackage.eca;
import im.zego.zegoexpress.callback.IZegoApiCalledEventHandler;
import im.zego.zegoexpress.callback.IZegoAudioDataHandler;
import im.zego.zegoexpress.callback.IZegoAudioMixingHandler;
import im.zego.zegoexpress.callback.IZegoCustomAudioProcessHandler;
import im.zego.zegoexpress.callback.IZegoDataRecordEventHandler;
import im.zego.zegoexpress.callback.IZegoDestroyCompletionCallback;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.callback.IZegoIMSendBarrageMessageCallback;
import im.zego.zegoexpress.callback.IZegoIMSendBroadcastMessageCallback;
import im.zego.zegoexpress.callback.IZegoIMSendCustomCommandCallback;
import im.zego.zegoexpress.callback.IZegoMixerStartCallback;
import im.zego.zegoexpress.callback.IZegoMixerStopCallback;
import im.zego.zegoexpress.callback.IZegoNetworkProbeResultCallback;
import im.zego.zegoexpress.callback.IZegoPlayerTakeSnapshotCallback;
import im.zego.zegoexpress.callback.IZegoPublisherSetStreamExtraInfoCallback;
import im.zego.zegoexpress.callback.IZegoPublisherTakeSnapshotCallback;
import im.zego.zegoexpress.callback.IZegoPublisherUpdateCdnUrlCallback;
import im.zego.zegoexpress.callback.IZegoRoomLoginCallback;
import im.zego.zegoexpress.callback.IZegoRoomLogoutCallback;
import im.zego.zegoexpress.callback.IZegoRoomSendTransparentMessageCallback;
import im.zego.zegoexpress.callback.IZegoRoomSetRoomExtraInfoCallback;
import im.zego.zegoexpress.callback.IZegoTestNetworkConnectivityCallback;
import im.zego.zegoexpress.callback.IZegoUploadLogResultCallback;
import im.zego.zegoexpress.constants.ZegoAudioChannel;
import im.zego.zegoexpress.constants.ZegoAudioRoute;
import im.zego.zegoexpress.constants.ZegoAudioSampleRate;
import im.zego.zegoexpress.constants.ZegoAudioVADStableStateMonitorType;
import im.zego.zegoexpress.constants.ZegoAudioVADType;
import im.zego.zegoexpress.constants.ZegoDataRecordState;
import im.zego.zegoexpress.constants.ZegoDataRecordType;
import im.zego.zegoexpress.constants.ZegoDeviceExceptionType;
import im.zego.zegoexpress.constants.ZegoDeviceType;
import im.zego.zegoexpress.constants.ZegoEngineState;
import im.zego.zegoexpress.constants.ZegoNetworkMode;
import im.zego.zegoexpress.constants.ZegoNetworkSpeedTestType;
import im.zego.zegoexpress.constants.ZegoObjectSegmentationState;
import im.zego.zegoexpress.constants.ZegoPlayerMediaEvent;
import im.zego.zegoexpress.constants.ZegoPlayerState;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.constants.ZegoPublisherState;
import im.zego.zegoexpress.constants.ZegoRemoteDeviceState;
import im.zego.zegoexpress.constants.ZegoRoomState;
import im.zego.zegoexpress.constants.ZegoRoomStateChangedReason;
import im.zego.zegoexpress.constants.ZegoStreamEvent;
import im.zego.zegoexpress.constants.ZegoStreamQualityLevel;
import im.zego.zegoexpress.constants.ZegoSuperResolutionState;
import im.zego.zegoexpress.constants.ZegoUpdateType;
import im.zego.zegoexpress.constants.ZegoVideoBackendType;
import im.zego.zegoexpress.constants.ZegoVideoCodecID;
import im.zego.zegoexpress.constants.ZegoVideoEncodedFrameFormat;
import im.zego.zegoexpress.constants.ZegoVideoFlipMode;
import im.zego.zegoexpress.constants.ZegoVideoFrameFormat;
import im.zego.zegoexpress.entity.ZegoAudioFrameParam;
import im.zego.zegoexpress.entity.ZegoAudioMixingData;
import im.zego.zegoexpress.entity.ZegoBarrageMessageInfo;
import im.zego.zegoexpress.entity.ZegoBroadcastMessageInfo;
import im.zego.zegoexpress.entity.ZegoDataRecordConfig;
import im.zego.zegoexpress.entity.ZegoDataRecordProgress;
import im.zego.zegoexpress.entity.ZegoMediaSideInfo;
import im.zego.zegoexpress.entity.ZegoNetworkProbeResult;
import im.zego.zegoexpress.entity.ZegoNetworkSpeedTestQuality;
import im.zego.zegoexpress.entity.ZegoPerformanceStatus;
import im.zego.zegoexpress.entity.ZegoPlayStreamQuality;
import im.zego.zegoexpress.entity.ZegoPublishStreamQuality;
import im.zego.zegoexpress.entity.ZegoRoomExtraInfo;
import im.zego.zegoexpress.entity.ZegoRoomRecvTransparentMessage;
import im.zego.zegoexpress.entity.ZegoSoundLevelInfo;
import im.zego.zegoexpress.entity.ZegoStream;
import im.zego.zegoexpress.entity.ZegoStreamRelayCDNInfo;
import im.zego.zegoexpress.entity.ZegoTestNetworkConnectivityResult;
import im.zego.zegoexpress.entity.ZegoUser;
import im.zego.zegoexpress.entity.ZegoVideoEncodedFrameParam;
import im.zego.zegoexpress.entity.ZegoVideoFrameParam;
import im.zego.zegoexpress.utils.ZegoCallbackHelpers;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ZegoExpressEngineJniCallback {
    public static SurfaceTexture getCustomVideoProcessInputSurfaceTexture(int width, int height, int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoProcessHandler;
        if (obj != null) {
            return ZegoCallbackHelpers.getCustomVideoProcessInputSurfaceTexture(obj, width, height, ZegoPublishChannel.values()[channel]);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject getJsonObject(String extendedData) {
        try {
            return new JSONObject(extendedData);
        } catch (JSONException e) {
            e.printStackTrace();
            return new JSONObject();
        }
    }

    public static void onAlignedAudioAuxData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            iZegoCustomAudioProcessHandler.onAlignedAudioAuxData(data, dataLength, param);
        }
    }

    public static void onApiCalledResult(final int errorCode, final String funcName, final String msg) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.1
            @Override // java.lang.Runnable
            public void run() {
                IZegoApiCalledEventHandler iZegoApiCalledEventHandler = ZegoExpressEngineInternalImpl.apiCalledEventHandler;
                if (iZegoApiCalledEventHandler != null) {
                    iZegoApiCalledEventHandler.onApiCalledResult(errorCode, funcName, msg);
                }
            }
        });
    }

    public static ZegoAudioMixingData onAudioMixingCopyData(int dataLength) {
        IZegoAudioMixingHandler iZegoAudioMixingHandler = ZegoExpressEngineInternalImpl.iZegoAudioMixingHandler;
        if (iZegoAudioMixingHandler != null) {
            return iZegoAudioMixingHandler.onAudioMixingCopyData(dataLength);
        }
        return null;
    }

    public static void onAudioRouteChange(final int audioRoute) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.59
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onAudioRouteChange(ZegoAudioRoute.values()[audioRoute]);
                }
            }
        });
    }

    public static void onAudioVADStateUpdate(final int type, final int state) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.68
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onAudioVADStateUpdate(ZegoAudioVADStableStateMonitorType.getZegoAudioVADStableStateMonitorType(type), ZegoAudioVADType.getZegoAudioVADType(state));
                }
            }
        });
    }

    public static void onAutoMixerSoundLevelUpdate(final HashMap<String, Float> soundLevelHashMap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.61
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onAutoMixerSoundLevelUpdate(soundLevelHashMap);
                }
            }
        });
    }

    public static void onBeforeAudioPrepAudioData(ByteBuffer data, int dataLength, int sampleRate, int channel) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
            zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(sampleRate);
            zegoAudioFrameParam.channel = ZegoAudioChannel.getZegoAudioChannel(channel);
            iZegoCustomAudioProcessHandler.onBeforeAudioPrepAudioData(data, dataLength, zegoAudioFrameParam);
        }
    }

    public static void onCapturedAudioData(ByteBuffer data, int dataLength, int sampleRate, int channel) {
        IZegoAudioDataHandler iZegoAudioDataHandler = ZegoExpressEngineInternalImpl.iZegoAudioDataHandler;
        if (iZegoAudioDataHandler != null) {
            ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
            zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(sampleRate);
            zegoAudioFrameParam.channel = ZegoAudioChannel.getZegoAudioChannel(channel);
            iZegoAudioDataHandler.onCapturedAudioData(data, dataLength, zegoAudioFrameParam);
        }
    }

    public static void onCapturedDataRecordProgressUpdate(final long duration, final long currentFileSize, final ZegoPublishStreamQuality quality, final String filePath, final int recordType, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.74
            @Override // java.lang.Runnable
            public void run() {
                IZegoDataRecordEventHandler iZegoDataRecordEventHandler = ZegoExpressEngineInternalImpl.iZegoDataRecordEventHandler;
                if (iZegoDataRecordEventHandler != null) {
                    ZegoDataRecordProgress zegoDataRecordProgress = new ZegoDataRecordProgress();
                    zegoDataRecordProgress.currentFileSize = currentFileSize;
                    zegoDataRecordProgress.duration = duration;
                    zegoDataRecordProgress.quality = quality;
                    ZegoDataRecordConfig zegoDataRecordConfig = new ZegoDataRecordConfig();
                    zegoDataRecordConfig.filePath = filePath;
                    zegoDataRecordConfig.recordType = ZegoDataRecordType.getZegoDataRecordType(recordType);
                    iZegoDataRecordEventHandler.onCapturedDataRecordProgressUpdate(zegoDataRecordProgress, zegoDataRecordConfig, ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onCapturedDataRecordStateUpdate(final int state, final int errorCode, final String filePath, final int recordType, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.73
            @Override // java.lang.Runnable
            public void run() {
                IZegoDataRecordEventHandler iZegoDataRecordEventHandler = ZegoExpressEngineInternalImpl.iZegoDataRecordEventHandler;
                if (iZegoDataRecordEventHandler != null) {
                    ZegoDataRecordConfig zegoDataRecordConfig = new ZegoDataRecordConfig();
                    zegoDataRecordConfig.filePath = filePath;
                    zegoDataRecordConfig.recordType = ZegoDataRecordType.getZegoDataRecordType(recordType);
                    iZegoDataRecordEventHandler.onCapturedDataRecordStateUpdate(ZegoDataRecordState.getZegoDataRecordState(state), errorCode, zegoDataRecordConfig, ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onCapturedFrequencySpectrumUpdate(final float[] frequencySpectrum) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.66
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onCapturedAudioSpectrumUpdate(frequencySpectrum);
                }
            }
        });
    }

    public static void onCapturedSoundLevelInfoUpdate(final ZegoSoundLevelInfo soundLevelInfo) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.65
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onCapturedSoundLevelInfoUpdate(soundLevelInfo);
                }
            }
        });
    }

    public static void onCapturedSoundLevelUpdate(final float soundLevel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.64
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onCapturedSoundLevelUpdate(soundLevel);
                }
            }
        });
    }

    public static void onCapturedUnprocessedRawData(ByteBuffer data, int[] dataLength, ZegoVideoFrameParam param, long referenceTimeMillisecond, int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoProcessHandler;
        if (obj != null) {
            ZegoCallbackHelpers.onCapturedUnprocessedRawData(obj, data, dataLength, param, referenceTimeMillisecond, ZegoPublishChannel.values()[channel]);
        }
    }

    public static void onCapturedUnprocessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoProcessHandler;
        if (obj != null) {
            ZegoCallbackHelpers.onCapturedUnprocessedTextureData(obj, textureID, width, height, referenceTimeMillisecond, ZegoPublishChannel.values()[channel]);
        }
    }

    public static void onCustomVideoCaptureWillStart(final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.3
            @Override // java.lang.Runnable
            public void run() {
                Object obj = ZegoExpressEngineInternalImpl.mCustomVideoCaptureHandler;
                if (obj != null) {
                    ZegoCallbackHelpers.callCustomVideoCaptureOnStartMethod(obj, ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onCustomVideoCaptureWillStop(final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.4
            @Override // java.lang.Runnable
            public void run() {
                Object obj = ZegoExpressEngineInternalImpl.mCustomVideoCaptureHandler;
                if (obj != null) {
                    ZegoCallbackHelpers.callCustomVideoCaptureOnStopMethod(obj, ZegoPublishChannel.values()[channel]);
                }
            }
        });
    }

    public static void onCustomVideoProcessStart(int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoProcessHandler;
        if (obj != null) {
            ZegoCallbackHelpers.callCustomVideoProcessOnStartMethod(obj, ZegoPublishChannel.getZegoPublishChannel(channel));
        }
    }

    public static void onCustomVideoProcessStop(final int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoProcessHandler;
        if (obj != null) {
            ZegoCallbackHelpers.callCustomVideoProcessOnStopMethod(obj, ZegoPublishChannel.getZegoPublishChannel(channel));
        }
    }

    public static void onCustomVideoRenderCapturedFrameData(ByteBuffer[] buffers, int[] dataLen, int[] strides, int width, int height, int videoPixelFormat, int videoFlipMode, int channel) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoRenderHandler;
        if (obj != null) {
            ZegoVideoFrameParam zegoVideoFrameParam = new ZegoVideoFrameParam();
            for (int i = 0; i < strides.length; i++) {
                zegoVideoFrameParam.strides[i] = strides[i];
            }
            zegoVideoFrameParam.format = ZegoVideoFrameFormat.values()[videoPixelFormat];
            zegoVideoFrameParam.width = width;
            zegoVideoFrameParam.height = height;
            ZegoCallbackHelpers.callCustomVideoRenderOnCapturedVideoFrameRawDataMethod(obj, buffers, dataLen, zegoVideoFrameParam, ZegoVideoFlipMode.values()[videoFlipMode], ZegoPublishChannel.values()[channel]);
        }
    }

    public static void onCustomVideoRenderRemoteFrameData(ByteBuffer[] buffers, int[] dataLen, int[] strides, int width, int height, int videoPixelFormat, String streamID) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoRenderHandler;
        if (obj != null) {
            ZegoVideoFrameParam zegoVideoFrameParam = new ZegoVideoFrameParam();
            for (int i = 0; i < strides.length; i++) {
                zegoVideoFrameParam.strides[i] = strides[i];
            }
            zegoVideoFrameParam.format = ZegoVideoFrameFormat.values()[videoPixelFormat];
            zegoVideoFrameParam.width = width;
            zegoVideoFrameParam.height = height;
            ZegoCallbackHelpers.callCustomVideoRenderOnCustomVideoRenderRemoteFrameDataMethod(obj, buffers, dataLen, zegoVideoFrameParam, streamID);
        }
    }

    public static void onDebugError(final int errorCode, final String funcName, final String info) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.2
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onDebugError(errorCode, funcName, info);
                }
            }
        });
    }

    public static void onEncodedDataTrafficControl(final int width, final int height, final int fps, final int bitrate, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.75
            @Override // java.lang.Runnable
            public void run() {
                Object obj = ZegoExpressEngineInternalImpl.mCustomVideoCaptureHandler;
                if (obj != null) {
                    ZegoCallbackHelpers.callCustomVideoCaptureOnEncodedDataTrafficControlMethod(obj, width, height, fps, bitrate, ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onEngineStateUpdate(final int zegoEngineState) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.56
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onEngineStateUpdate(ZegoEngineState.getZegoEngineState(zegoEngineState));
                }
            }
        });
    }

    public static void onEngineUninitUpdate() {
        IZegoDestroyCompletionCallback iZegoDestroyCompletionCallback = ZegoExpressEngineInternalImpl.iZegoDestroyCompletionCallback;
        if (iZegoDestroyCompletionCallback != null) {
            iZegoDestroyCompletionCallback.onDestroyCompletion();
            ZegoExpressEngineInternalImpl.iZegoDestroyCompletionCallback = null;
        }
    }

    public static void onFatalError(final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.57
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onFatalError(errorCode);
                }
            }
        });
    }

    public static void onIMRecvBarrageMessage(final String roomID, ZegoBarrageMessageInfo[] messageList) {
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(messageList));
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.49
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onIMRecvBarrageMessage(roomID, arrayList);
                }
            }
        });
    }

    public static void onIMRecvBroadcastMessage(final String roomID, ZegoBroadcastMessageInfo[] messageList) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoBroadcastMessageInfo zegoBroadcastMessageInfo : messageList) {
            arrayList.add(zegoBroadcastMessageInfo);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.45
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onIMRecvBroadcastMessage(roomID, arrayList);
                }
            }
        });
    }

    public static void onIMRecvCustomCommand(final String roomID, final ZegoUser fromUser, final String command) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.46
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onIMRecvCustomCommand(roomID, fromUser, command);
                }
            }
        });
    }

    public static void onIMSendBarrageMessageResult(final int seq, final int errorCode, final String messageID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.50
            @Override // java.lang.Runnable
            public void run() {
                IZegoIMSendBarrageMessageCallback iZegoIMSendBarrageMessageCallback = ZegoExpressEngineInternalImpl.sIMSendBarrageMessageHandler.get(Integer.valueOf(seq));
                if (iZegoIMSendBarrageMessageCallback != null) {
                    iZegoIMSendBarrageMessageCallback.onIMSendBarrageMessageResult(errorCode, messageID);
                }
                ZegoExpressEngineInternalImpl.sIMSendBarrageMessageHandler.remove(Integer.valueOf(seq));
            }
        });
    }

    public static void onIMSendBroadcastMessageResult(final String roomID, final int errorCode, final int seq, final long messageID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.48
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZegoExpressEngineInternalImpl.class) {
                    try {
                        IZegoIMSendBroadcastMessageCallback iZegoIMSendBroadcastMessageCallback = ZegoExpressEngineInternalImpl.sIMSendBroadcastMessageHandler.get(Integer.valueOf(seq));
                        if (iZegoIMSendBroadcastMessageCallback != null) {
                            iZegoIMSendBroadcastMessageCallback.onIMSendBroadcastMessageResult(errorCode, messageID);
                        }
                        ZegoExpressEngineInternalImpl.sIMSendBroadcastMessageHandler.remove(Integer.valueOf(seq));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static void onIMSendCustomCommandResult(final String roomID, final int errorCode, final int seq) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.51
            @Override // java.lang.Runnable
            public void run() {
                IZegoIMSendCustomCommandCallback iZegoIMSendCustomCommandCallback = ZegoExpressEngineInternalImpl.sIMSendCustomCommandHandler.get(Integer.valueOf(seq));
                if (iZegoIMSendCustomCommandCallback != null) {
                    iZegoIMSendCustomCommandCallback.onIMSendCustomCommandResult(errorCode);
                }
                ZegoExpressEngineInternalImpl.sIMSendCustomCommandHandler.remove(Integer.valueOf(seq));
            }
        });
    }

    public static void onLocalDeviceExceptionOccurred(final int exceptionType, final int deviceType, final String deviceId) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.58
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onLocalDeviceExceptionOccurred(ZegoDeviceExceptionType.values()[exceptionType], ZegoDeviceType.values()[deviceType], deviceId);
                }
            }
        });
    }

    public static void onMixedAudioData(ByteBuffer data, int dataLength, int sampleRate, int channel) {
        IZegoAudioDataHandler iZegoAudioDataHandler = ZegoExpressEngineInternalImpl.iZegoAudioDataHandler;
        if (iZegoAudioDataHandler != null) {
            ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
            zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(sampleRate);
            zegoAudioFrameParam.channel = ZegoAudioChannel.getZegoAudioChannel(channel);
            iZegoAudioDataHandler.onMixedAudioData(data, dataLength, zegoAudioFrameParam);
        }
    }

    public static void onMixerRelayCDNStateUpdate(final ZegoStreamRelayCDNInfo[] infoList, final String taskID) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoStreamRelayCDNInfo zegoStreamRelayCDNInfo : infoList) {
            arrayList.add(zegoStreamRelayCDNInfo);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.72
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onMixerRelayCDNStateUpdate(taskID, arrayList);
                }
            }
        });
    }

    public static void onMixerSoundLevelUpdate(final HashMap<Integer, Float> soundLevelHashMap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.60
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onMixerSoundLevelUpdate(soundLevelHashMap);
                }
            }
        });
    }

    public static void onMixerStartResult(final int seq, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.69
            @Override // java.lang.Runnable
            public void run() {
                IZegoMixerStartCallback iZegoMixerStartCallback = ZegoExpressEngineInternalImpl.sMixerStartResultHandler.get(Integer.valueOf(seq));
                if (iZegoMixerStartCallback != null) {
                    iZegoMixerStartCallback.onMixerStartResult(errorCode, ZegoExpressEngineJniCallback.getJsonObject(extendedData));
                }
                ZegoExpressEngineInternalImpl.sMixerStartResultHandler.remove(Integer.valueOf(seq));
            }
        });
    }

    public static void onMixerStopResult(final int seq, final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.70
            @Override // java.lang.Runnable
            public void run() {
                IZegoMixerStopCallback iZegoMixerStopCallback = ZegoExpressEngineInternalImpl.sMixerStopResultHandler.get(Integer.valueOf(seq));
                if (iZegoMixerStopCallback != null) {
                    iZegoMixerStopCallback.onMixerStopResult(errorCode);
                }
                ZegoExpressEngineInternalImpl.sMixerStartResultHandler.remove(Integer.valueOf(seq));
            }
        });
    }

    public static void onNetworkModeChanged(final int mode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.79
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onNetworkModeChanged(ZegoNetworkMode.values()[mode]);
                }
            }
        });
    }

    public static void onNetworkProbeResultCallback(final int seq, final int errorCode, final ZegoNetworkProbeResult result) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.83
            @Override // java.lang.Runnable
            public void run() {
                IZegoNetworkProbeResultCallback iZegoNetworkProbeResultCallback = ZegoExpressEngineInternalImpl.sNetworkProbeResultHandler.get(Integer.valueOf(seq));
                if (iZegoNetworkProbeResultCallback != null) {
                    iZegoNetworkProbeResultCallback.onNetworkProbeResult(errorCode, result);
                    ZegoExpressEngineInternalImpl.sNetworkProbeResultHandler.remove(Integer.valueOf(seq));
                }
            }
        });
    }

    public static void onNetworkQuality(final String userID, final int upstreamQuality, final int downstreamQuality) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.86
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onNetworkQuality(userID, ZegoStreamQualityLevel.getZegoStreamQualityLevel(upstreamQuality), ZegoStreamQualityLevel.getZegoStreamQualityLevel(downstreamQuality));
                }
            }
        });
    }

    public static void onNetworkSpeedTestError(final int error_code, final int type) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.81
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onNetworkSpeedTestError(error_code, ZegoNetworkSpeedTestType.values()[type]);
                }
            }
        });
    }

    public static void onNetworkSpeedTestQualityUpdate(final ZegoNetworkSpeedTestQuality quality, final int type) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.82
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onNetworkSpeedTestQualityUpdate(quality, ZegoNetworkSpeedTestType.values()[type]);
                }
            }
        });
    }

    public static void onNetworkTimeSynchronized() {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.87
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onNetworkTimeSynchronized();
                }
            }
        });
    }

    public static void onPerformanceStatusUpdate(final ZegoPerformanceStatus status) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.78
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPerformanceStatusUpdate(status);
                }
            }
        });
    }

    public static void onPlaybackAudioData(ByteBuffer data, int dataLength, int sampleRate, int channel) {
        IZegoAudioDataHandler iZegoAudioDataHandler = ZegoExpressEngineInternalImpl.iZegoAudioDataHandler;
        if (iZegoAudioDataHandler != null) {
            ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
            zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(sampleRate);
            zegoAudioFrameParam.channel = ZegoAudioChannel.getZegoAudioChannel(channel);
            iZegoAudioDataHandler.onPlaybackAudioData(data, dataLength, zegoAudioFrameParam);
        }
    }

    public static void onPlayerAudioData(ByteBuffer data, int dataLength, String streamID, int sampleRate, int channel) {
        IZegoAudioDataHandler iZegoAudioDataHandler = ZegoExpressEngineInternalImpl.iZegoAudioDataHandler;
        if (iZegoAudioDataHandler != null) {
            ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
            zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(sampleRate);
            zegoAudioFrameParam.channel = ZegoAudioChannel.getZegoAudioChannel(channel);
            iZegoAudioDataHandler.onPlayerAudioData(data, dataLength, zegoAudioFrameParam, streamID);
        }
    }

    public static void onPlayerFrequencySpectrumUpdate(final HashMap<String, float[]> frequencySpectrums) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.67
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRemoteAudioSpectrumUpdate(frequencySpectrums);
                }
            }
        });
    }

    public static void onPlayerLowFpsWarning(final int codecID, final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.37
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPlayerLowFpsWarningMethod(iZegoEventHandler, ZegoVideoCodecID.values()[codecID], streamID);
                }
            }
        });
    }

    public static void onPlayerMediaEvent(final String streamID, final int mediaEvent) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.34
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerMediaEvent(streamID, ZegoPlayerMediaEvent.values()[mediaEvent]);
                }
            }
        });
    }

    public static void onPlayerQualityUpdate(final String streamID, final ZegoPlayStreamQuality quality) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.33
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerQualityUpdate(streamID, quality);
                }
            }
        });
    }

    public static void onPlayerRecvAudioFirstFrame(final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.35
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerRecvAudioFirstFrame(streamID);
                }
            }
        });
    }

    public static void onPlayerRecvAudioSideInfo(final String streamID, final byte[] data, final int dataLength) {
        IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
        if (iZegoEventHandler != null) {
            iZegoEventHandler.onPlayerRecvAudioSideInfo(streamID, data);
        }
    }

    public static void onPlayerRecvMediaSideInfo(ZegoMediaSideInfo info) {
        final String str = info.streamID;
        int iRemaining = info.SEIData.remaining();
        final byte[] bArr = new byte[iRemaining];
        info.SEIData.get(bArr, 0, iRemaining);
        info.SEIData.rewind();
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.17
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerRecvSEI(str, bArr);
                }
            }
        });
        IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
        if (iZegoEventHandler != null) {
            iZegoEventHandler.onPlayerSyncRecvSEI(str, bArr);
            iZegoEventHandler.onPlayerRecvMediaSideInfo(info);
        }
    }

    public static void onPlayerRecvVideoFirstFrame(final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
        if (iZegoEventHandler != null) {
            ZegoCallbackHelpers.callOnPlayerSyncRecvVideoFirstFrameMethod(iZegoEventHandler, streamID);
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.36
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler2 = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler2 != null) {
                    ZegoCallbackHelpers.callOnPlayerRecvVideoFirstFrameMethod(iZegoEventHandler2, streamID);
                }
            }
        });
    }

    public static void onPlayerRenderCameraVideoFirstFrame(final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.39
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPlayerRenderCameraVideoFirstFrameMethod(iZegoEventHandler, streamID);
                }
            }
        });
    }

    public static void onPlayerRenderVideoFirstFrame(final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.38
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPlayerRenderVideoFirstFrameMethod(iZegoEventHandler, streamID);
                }
            }
        });
    }

    public static void onPlayerSoundLevelInfoUpdate(final HashMap<String, ZegoSoundLevelInfo> soundLevelInfoHashMap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.63
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRemoteSoundLevelInfoUpdate(soundLevelInfoHashMap);
                }
            }
        });
    }

    public static void onPlayerSoundLevelUpdate(final HashMap<String, Float> soundLevelHashMap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.62
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRemoteSoundLevelUpdate(soundLevelHashMap);
                }
            }
        });
    }

    public static void onPlayerStateUpdate(final String streamID, final int state, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.31
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerStateUpdate(streamID, ZegoPlayerState.values()[state], errorCode, ZegoExpressEngineJniCallback.getJsonObject(extendedData));
                }
            }
        });
    }

    public static void onPlayerStreamEvent(final int eventID, final String streamID, final String extraInfo) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.42
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerStreamEvent(ZegoStreamEvent.getZegoStreamEvent(eventID), streamID, extraInfo);
                }
            }
        });
    }

    public static void onPlayerSwitched(final String streamID, final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.32
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerSwitched(streamID, errorCode);
                }
            }
        });
    }

    public static void onPlayerTakeSnapshotResult(final String streamId, final int errorCode, final Bitmap bitmap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.77
            @Override // java.lang.Runnable
            public void run() {
                IZegoPlayerTakeSnapshotCallback iZegoPlayerTakeSnapshotCallback = ZegoExpressEngineInternalImpl.sPlayerTakeSnapshotResultHandler.get(streamId);
                if (iZegoPlayerTakeSnapshotCallback != null) {
                    iZegoPlayerTakeSnapshotCallback.onPlayerTakeSnapshotResult(errorCode, bitmap);
                    ZegoExpressEngineInternalImpl.sPlayerTakeSnapshotResultHandler.remove(streamId);
                }
            }
        });
    }

    public static void onPlayerVideoSizeChanged(final String streamID, final int width, final int height) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.40
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPlayerVideoSizeChangedMethod(iZegoEventHandler, streamID, width, height);
                }
            }
        });
    }

    public static void onPlayerVideoSuperResolutionUpdate(final String streamID, final int state, final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.43
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPlayerVideoSuperResolutionUpdate(streamID, ZegoSuperResolutionState.getZegoSuperResolutionState(state), errorCode);
                }
            }
        });
    }

    public static void onProcessCapturedAudioData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, double timestamp) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            iZegoCustomAudioProcessHandler.onProcessCapturedAudioData(data, dataLength, param, timestamp);
        }
    }

    public static void onProcessCapturedAudioDataAfterUsedHeadphoneMonitor(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, double timestamp) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            iZegoCustomAudioProcessHandler.onProcessCapturedAudioDataAfterUsedHeadphoneMonitor(data, dataLength, param, timestamp);
        }
    }

    public static void onProcessPlaybackAudioData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, double timestamp) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            iZegoCustomAudioProcessHandler.onProcessPlaybackAudioData(data, dataLength, param, timestamp);
        }
    }

    public static void onProcessRemoteAudioData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, String streamID, double timestamp) {
        IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler = ZegoExpressEngineInternalImpl.iZegoCustomAudioProcessHandler;
        if (iZegoCustomAudioProcessHandler != null) {
            iZegoCustomAudioProcessHandler.onProcessRemoteAudioData(data, dataLength, param, streamID, timestamp);
        }
    }

    public static void onPublisherDummyCaptureImagePathError(final int errorCode, final String path, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.30
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherDummyCaptureImagePathError(errorCode, path, ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onPublisherLowFpsWarning(final int codecID, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.29
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherLowFpsWarning(ZegoVideoCodecID.getZegoVideoCodecID(codecID), ZegoPublishChannel.getZegoPublishChannel(channel));
                }
            }
        });
    }

    public static void onPublisherMediaEvent(final int media_event, final int reason, final String streamID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.20
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
            }
        });
    }

    public static void onPublisherQualityUpdate(final String streamID, final ZegoPublishStreamQuality quality) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.19
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherQualityUpdate(streamID, quality);
                }
            }
        });
    }

    public static void onPublisherRecvAudioFirstFrame() {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.21
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherCapturedAudioFirstFrame();
                }
            }
        });
    }

    public static void onPublisherRecvVideoFirstFrame(final int zegoPublishChannel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.22
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPublisherCapturedVideoFirstFrameMethod(iZegoEventHandler, ZegoPublishChannel.values()[zegoPublishChannel]);
                }
            }
        });
    }

    public static void onPublisherRelayCDNStateUpdate(final String streamID, ZegoStreamRelayCDNInfo[] infoList) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoStreamRelayCDNInfo zegoStreamRelayCDNInfo : infoList) {
            arrayList.add(zegoStreamRelayCDNInfo);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.28
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherRelayCDNStateUpdate(streamID, arrayList);
                }
            }
        });
    }

    public static void onPublisherRenderVideoFirstFrame(final int zegoPublishChannel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.25
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPublisherRenderVideoFirstFrameMethod(iZegoEventHandler, ZegoPublishChannel.values()[zegoPublishChannel]);
                }
            }
        });
    }

    public static void onPublisherSendAudioFirstFrame(final int zegoPublishChannel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.23
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherSendAudioFirstFrame(ZegoPublishChannel.values()[zegoPublishChannel]);
                }
            }
        });
    }

    public static void onPublisherSendVideoFirstFrame(final int zegoPublishChannel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.24
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPublisherSendVideoFirstFrameMethod(iZegoEventHandler, ZegoPublishChannel.values()[zegoPublishChannel]);
                }
            }
        });
    }

    public static void onPublisherStateUpdate(final String streamID, final int state, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.15
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherStateUpdate(streamID, ZegoPublisherState.values()[state], errorCode, ZegoExpressEngineJniCallback.getJsonObject(extendedData));
                }
            }
        });
    }

    public static void onPublisherStreamEvent(final int eventID, final String streamID, final String extraInfo) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.41
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onPublisherStreamEvent(ZegoStreamEvent.getZegoStreamEvent(eventID), streamID, extraInfo);
                }
            }
        });
    }

    public static void onPublisherTakeSnapshotResult(final int channel, final int errorCode, final Bitmap bitmap) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.76
            @Override // java.lang.Runnable
            public void run() {
                IZegoPublisherTakeSnapshotCallback iZegoPublisherTakeSnapshotCallback = ZegoExpressEngineInternalImpl.sPublisherTakeSnapshotResultHandler.get(Integer.valueOf(channel));
                if (iZegoPublisherTakeSnapshotCallback != null) {
                    iZegoPublisherTakeSnapshotCallback.onPublisherTakeSnapshotResult(errorCode, bitmap);
                    ZegoExpressEngineInternalImpl.sPublisherTakeSnapshotResultHandler.remove(Integer.valueOf(channel));
                }
            }
        });
    }

    public static void onPublisherUpdateCdnUrlResult(final String streamID, final int errorCode, final int seq) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.16
            @Override // java.lang.Runnable
            public void run() {
                IZegoPublisherUpdateCdnUrlCallback iZegoPublisherUpdateCdnUrlCallback = ZegoExpressEngineInternalImpl.sPublisherUpdateCDNURLHandler.get(Integer.valueOf(seq));
                if (iZegoPublisherUpdateCdnUrlCallback != null) {
                    iZegoPublisherUpdateCdnUrlCallback.onPublisherUpdateCdnUrlResult(errorCode);
                    ZegoExpressEngineInternalImpl.sPublisherUpdateCDNURLHandler.remove(Integer.valueOf(seq));
                }
            }
        });
    }

    public static void onPublisherUpdateStreamExtraInfoResult(final int errorCode, final int seq) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.18
            @Override // java.lang.Runnable
            public void run() {
                IZegoPublisherSetStreamExtraInfoCallback iZegoPublisherSetStreamExtraInfoCallback = ZegoExpressEngineInternalImpl.sPublisherUpdateStreamExtraInfoHandler.get(Integer.valueOf(seq));
                if (iZegoPublisherSetStreamExtraInfoCallback != null) {
                    iZegoPublisherSetStreamExtraInfoCallback.onPublisherSetStreamExtraInfoResult(errorCode);
                    ZegoExpressEngineInternalImpl.sPublisherUpdateStreamExtraInfoHandler.remove(Integer.valueOf(seq));
                }
            }
        });
    }

    public static void onPublisherVideoEncoderChanged(final int fromCodecID, final int toCodecID, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.27
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPublisherVideoEncoderChangedMethod(iZegoEventHandler, ZegoVideoCodecID.values()[fromCodecID], ZegoVideoCodecID.values()[toCodecID], ZegoPublishChannel.values()[channel]);
                }
            }
        });
    }

    public static void onPublisherVideoSizeChanged(final int width, final int height, final int channel) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.26
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnPublisherVideoSizeChangedMethod(iZegoEventHandler, width, height, ZegoPublishChannel.values()[channel]);
                }
            }
        });
    }

    public static void onRecvExperimentalAPI(final String json) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.85
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRecvExperimentalAPI(json);
                }
            }
        });
    }

    public static void onRecvRoomTransparentMessage(final String roomID, final ZegoUser fromUser, final byte[] content) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        final ZegoRoomRecvTransparentMessage zegoRoomRecvTransparentMessage = new ZegoRoomRecvTransparentMessage();
        zegoRoomRecvTransparentMessage.content = content;
        zegoRoomRecvTransparentMessage.sendUser = fromUser;
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.47
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRecvRoomTransparentMessage(roomID, zegoRoomRecvTransparentMessage);
                }
            }
        });
    }

    public static void onRemoteCameraStateUpdate(final String streamID, final int state) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.53
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    ZegoCallbackHelpers.callOnRemoteCameraStateUpdateMethod(iZegoEventHandler, streamID, ZegoRemoteDeviceState.values()[state]);
                }
            }
        });
    }

    public static void onRemoteMICStateUpdate(final String streamID, final int state) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.54
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRemoteMicStateUpdate(streamID, ZegoRemoteDeviceState.values()[state]);
                }
            }
        });
    }

    public static void onRemoteSpeakerStateUpdate(final String streamID, final int state) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.55
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRemoteSpeakerStateUpdate(streamID, ZegoRemoteDeviceState.values()[state]);
                }
            }
        });
    }

    public static void onRemoteVideoFrameEncodedData(ByteBuffer buffers, int dataLen, int format, boolean isKeyFrame, int width, int height, ByteBuffer SEIData, int SEIDataLength, long referenceTimeMillisecond, String streamID) {
        Object obj = ZegoExpressEngineInternalImpl.mCustomVideoRenderHandler;
        if (obj != null) {
            ZegoVideoEncodedFrameParam zegoVideoEncodedFrameParam = new ZegoVideoEncodedFrameParam();
            zegoVideoEncodedFrameParam.isKeyFrame = isKeyFrame;
            zegoVideoEncodedFrameParam.format = ZegoVideoEncodedFrameFormat.getZegoVideoEncodedFrameFormat(format);
            zegoVideoEncodedFrameParam.width = width;
            zegoVideoEncodedFrameParam.height = height;
            zegoVideoEncodedFrameParam.SEIData = SEIData;
            zegoVideoEncodedFrameParam.SEIDataLength = SEIDataLength;
            ZegoCallbackHelpers.callCustomVideoRenderOnRemoteVideoFrameEncodedDataMethod(obj, buffers, dataLen, zegoVideoEncodedFrameParam, referenceTimeMillisecond, streamID);
        }
    }

    public static void onRequestDumpData() {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.89
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRequestDumpData();
                }
            }
        });
    }

    public static void onRequestUploadDumpData(final String dumpDir, final boolean takePhoto) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.90
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRequestUploadDumpData(dumpDir, takePhoto);
                }
            }
        });
    }

    public static void onRoomExtraInfoUpdate(final String roomID, final ZegoRoomExtraInfo[] roomExtraInfoList) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoRoomExtraInfo zegoRoomExtraInfo : roomExtraInfoList) {
            arrayList.add(zegoRoomExtraInfo);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.10
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomExtraInfoUpdate(roomID, arrayList);
                }
            }
        });
    }

    public static void onRoomLoginResult(final int seq, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.8
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZegoExpressEngineInternalImpl.class) {
                    try {
                        IZegoRoomLoginCallback iZegoRoomLoginCallback = ZegoExpressEngineInternalImpl.sRoomLoginResultHandler.get(Integer.valueOf(seq));
                        if (iZegoRoomLoginCallback != null) {
                            String str = extendedData;
                            if (str.isEmpty()) {
                                str = eca.c;
                            }
                            iZegoRoomLoginCallback.onRoomLoginResult(errorCode, ZegoExpressEngineJniCallback.getJsonObject(str));
                        }
                        ZegoExpressEngineInternalImpl.sRoomLoginResultHandler.remove(Integer.valueOf(seq));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static void onRoomLogoutResult(final int seq, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.9
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZegoExpressEngineInternalImpl.class) {
                    try {
                        IZegoRoomLogoutCallback iZegoRoomLogoutCallback = ZegoExpressEngineInternalImpl.sRoomLogoutResultHandler.get(Integer.valueOf(seq));
                        if (iZegoRoomLogoutCallback != null) {
                            String str = extendedData;
                            if (str.isEmpty()) {
                                str = eca.c;
                            }
                            iZegoRoomLogoutCallback.onRoomLogoutResult(errorCode, ZegoExpressEngineJniCallback.getJsonObject(str));
                        }
                        ZegoExpressEngineInternalImpl.sRoomLogoutResultHandler.remove(Integer.valueOf(seq));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static void onRoomOnlineUserCountUpdate(final String roomID, final int count) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.71
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomOnlineUserCountUpdate(roomID, count);
                }
            }
        });
    }

    public static void onRoomSendTransparentMessageResult(final String roomID, final int errorCode, final int seq) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.52
            @Override // java.lang.Runnable
            public void run() {
                IZegoRoomSendTransparentMessageCallback iZegoRoomSendTransparentMessageCallback = ZegoExpressEngineInternalImpl.sIMSendTransparentMessageHandler.get(Integer.valueOf(seq));
                if (iZegoRoomSendTransparentMessageCallback != null) {
                    iZegoRoomSendTransparentMessageCallback.onRoomSendTransparentMessageResult(errorCode);
                }
                ZegoExpressEngineInternalImpl.sIMSendTransparentMessageHandler.remove(Integer.valueOf(seq));
            }
        });
    }

    public static void onRoomSetRoomExtraInfoResult(final String roomID, final String key, final int errorCode, final int seq) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.11
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZegoExpressEngineInternalImpl.class) {
                    try {
                        IZegoRoomSetRoomExtraInfoCallback iZegoRoomSetRoomExtraInfoCallback = ZegoExpressEngineInternalImpl.sRoomSetExtraInfoHandler.get(Integer.valueOf(seq));
                        if (iZegoRoomSetRoomExtraInfoCallback != null) {
                            iZegoRoomSetRoomExtraInfoCallback.onRoomSetRoomExtraInfoResult(errorCode);
                        }
                        ZegoExpressEngineInternalImpl.sRoomSetExtraInfoHandler.remove(Integer.valueOf(seq));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public static void onRoomStateChanged(final String roomID, final int reason, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.7
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    String str = extendedData;
                    if (str.isEmpty()) {
                        str = eca.c;
                    }
                    iZegoEventHandler.onRoomStateChanged(roomID, ZegoRoomStateChangedReason.values()[reason], errorCode, ZegoExpressEngineJniCallback.getJsonObject(str));
                }
            }
        });
    }

    public static void onRoomStateUpdate(final String roomID, final int state, final int errorCode, final String extendedData) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.6
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomStateUpdate(roomID, ZegoRoomState.values()[state], errorCode, ZegoExpressEngineJniCallback.getJsonObject(extendedData));
                }
            }
        });
    }

    public static void onRoomStreamExtraInfoUpdate(final String roomID, ZegoStream[] streamList) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoStream zegoStream : streamList) {
            arrayList.add(zegoStream);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.44
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomStreamExtraInfoUpdate(roomID, arrayList);
                }
            }
        });
    }

    public static void onRoomStreamUpdate(final String roomID, final int updateType, final ZegoStream[] streamList, final String extendedData) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoStream zegoStream : streamList) {
            arrayList.add(zegoStream);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.5
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomStreamUpdate(roomID, ZegoUpdateType.values()[updateType], arrayList, ZegoExpressEngineJniCallback.getJsonObject(extendedData));
                }
            }
        });
    }

    public static void onRoomTokenWillExpire(final String roomID, final int remainTimeInSecond) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.14
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomTokenWillExpire(roomID, remainTimeInSecond);
                }
            }
        });
    }

    public static void onRoomUserUpdate(final String roomID, final int updateType, final ZegoUser[] userList) {
        final ArrayList arrayList = new ArrayList();
        for (ZegoUser zegoUser : userList) {
            arrayList.add(zegoUser);
        }
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.13
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onRoomUserUpdate(roomID, ZegoUpdateType.values()[updateType], arrayList);
                }
            }
        });
    }

    public static void onStartDumpData(final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.91
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onStartDumpData(errorCode);
                }
            }
        });
    }

    public static void onStopDumpData(final int errorCode, final String dumpDir) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.92
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onStopDumpData(errorCode, dumpDir);
                }
            }
        });
    }

    public static void onStreamExtraInfoUpdate(final ZegoStream[] streamList, final int streamInfoCount, final String roomID) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.12
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ZegoExpressEngineInternalImpl.class) {
                }
            }
        });
    }

    public static void onTestNetworkConnectivityCallback(final int seq, final int errorCode, final ZegoTestNetworkConnectivityResult result) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.80
            @Override // java.lang.Runnable
            public void run() {
                IZegoTestNetworkConnectivityCallback iZegoTestNetworkConnectivityCallback = ZegoExpressEngineInternalImpl.sTestNetworkConnectivityHandler.get(Integer.valueOf(seq));
                if (iZegoTestNetworkConnectivityCallback != null) {
                    iZegoTestNetworkConnectivityCallback.onTestNetworkConnectivityCallback(errorCode, result);
                    ZegoExpressEngineInternalImpl.sTestNetworkConnectivityHandler.remove(Integer.valueOf(seq));
                }
            }
        });
    }

    public static void onUploadDumpData(final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.93
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onUploadDumpData(errorCode);
                }
            }
        });
    }

    public static void onUploadLogResultCallback(final int seq, final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.84
            @Override // java.lang.Runnable
            public void run() {
                IZegoUploadLogResultCallback iZegoUploadLogResultCallback = ZegoExpressEngineInternalImpl.sUploadLogResultHandler.get(Integer.valueOf(seq));
                if (iZegoUploadLogResultCallback != null) {
                    iZegoUploadLogResultCallback.onUploadLogResult(errorCode);
                    ZegoExpressEngineInternalImpl.sUploadLogResultHandler.remove(Integer.valueOf(seq));
                }
            }
        });
    }

    public static void onVideoBackendTypeChanged(final int type) {
        IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
        if (iZegoEventHandler != null) {
            iZegoEventHandler.onVideoBackendTypeChanged(ZegoVideoBackendType.getZegoVideoBackendType(type));
        }
    }

    public static void onVideoObjectSegmentationStateChanged(final int state, final int channel, final int errorCode) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineJniCallback.88
            @Override // java.lang.Runnable
            public void run() {
                IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                if (iZegoEventHandler != null) {
                    iZegoEventHandler.onVideoObjectSegmentationStateChanged(ZegoObjectSegmentationState.values()[state], ZegoPublishChannel.getZegoPublishChannel(channel), errorCode);
                }
            }
        });
    }
}
