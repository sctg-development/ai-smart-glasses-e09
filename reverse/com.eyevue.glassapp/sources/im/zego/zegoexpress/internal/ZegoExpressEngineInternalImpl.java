package im.zego.zegoexpress.internal;

import android.app.Application;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import im.zego.internal.screencapture.IZegoScreenCaptureErrorCallback;
import im.zego.zegoexpress.ZegoAIVoiceChanger;
import im.zego.zegoexpress.ZegoAudioEffectPlayer;
import im.zego.zegoexpress.ZegoAudioVADClient;
import im.zego.zegoexpress.ZegoCopyrightedMusic;
import im.zego.zegoexpress.ZegoExpressEngine;
import im.zego.zegoexpress.ZegoExpressErrorCode;
import im.zego.zegoexpress.ZegoMediaDataPublisher;
import im.zego.zegoexpress.ZegoMediaPlayer;
import im.zego.zegoexpress.ZegoRangeAudio;
import im.zego.zegoexpress.ZegoRangeScene;
import im.zego.zegoexpress.ZegoRealTimeSequentialDataManager;
import im.zego.zegoexpress.ZegoSdkInfo;
import im.zego.zegoexpress.callback.IZegoApiCalledEventHandler;
import im.zego.zegoexpress.callback.IZegoAudioDataHandler;
import im.zego.zegoexpress.callback.IZegoAudioMixingHandler;
import im.zego.zegoexpress.callback.IZegoCustomAudioProcessHandler;
import im.zego.zegoexpress.callback.IZegoCustomVideoCaptureHandler;
import im.zego.zegoexpress.callback.IZegoCustomVideoProcessHandler;
import im.zego.zegoexpress.callback.IZegoCustomVideoRenderHandler;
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
import im.zego.zegoexpress.constants.ZegoAECMode;
import im.zego.zegoexpress.constants.ZegoANSMode;
import im.zego.zegoexpress.constants.ZegoAlphaLayoutType;
import im.zego.zegoexpress.constants.ZegoAudioCaptureStereoMode;
import im.zego.zegoexpress.constants.ZegoAudioDeviceMode;
import im.zego.zegoexpress.constants.ZegoAudioDeviceType;
import im.zego.zegoexpress.constants.ZegoAudioRoute;
import im.zego.zegoexpress.constants.ZegoAudioSourceType;
import im.zego.zegoexpress.constants.ZegoAudioVADStableStateMonitorType;
import im.zego.zegoexpress.constants.ZegoCameraExposureMode;
import im.zego.zegoexpress.constants.ZegoCameraFocusMode;
import im.zego.zegoexpress.constants.ZegoCapturePipelineScaleMode;
import im.zego.zegoexpress.constants.ZegoDataRecordType;
import im.zego.zegoexpress.constants.ZegoElectronicEffectsMode;
import im.zego.zegoexpress.constants.ZegoFeatureType;
import im.zego.zegoexpress.constants.ZegoGeoFenceType;
import im.zego.zegoexpress.constants.ZegoLowlightEnhancementMode;
import im.zego.zegoexpress.constants.ZegoObjectSegmentationType;
import im.zego.zegoexpress.constants.ZegoOrientation;
import im.zego.zegoexpress.constants.ZegoOrientationMode;
import im.zego.zegoexpress.constants.ZegoProcessedDataUsageType;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.constants.ZegoRemoteDeviceState;
import im.zego.zegoexpress.constants.ZegoResourceType;
import im.zego.zegoexpress.constants.ZegoReverbPreset;
import im.zego.zegoexpress.constants.ZegoRoomMode;
import im.zego.zegoexpress.constants.ZegoRoomStreamListType;
import im.zego.zegoexpress.constants.ZegoScenario;
import im.zego.zegoexpress.constants.ZegoScreenCaptureExceptionType;
import im.zego.zegoexpress.constants.ZegoStreamAlignmentMode;
import im.zego.zegoexpress.constants.ZegoStreamResourceMode;
import im.zego.zegoexpress.constants.ZegoStreamResourceSwitchMode;
import im.zego.zegoexpress.constants.ZegoStreamResourceType;
import im.zego.zegoexpress.constants.ZegoTrafficControlFocusOnMode;
import im.zego.zegoexpress.constants.ZegoTrafficControlMinVideoBitrateMode;
import im.zego.zegoexpress.constants.ZegoVideoCodecBackend;
import im.zego.zegoexpress.constants.ZegoVideoCodecID;
import im.zego.zegoexpress.constants.ZegoVideoFlipMode;
import im.zego.zegoexpress.constants.ZegoVideoMirrorMode;
import im.zego.zegoexpress.constants.ZegoVideoSourceType;
import im.zego.zegoexpress.constants.ZegoVideoStreamType;
import im.zego.zegoexpress.constants.ZegoViewMode;
import im.zego.zegoexpress.constants.ZegoVoiceChangerPreset;
import im.zego.zegoexpress.constants.ZegoVolumeType;
import im.zego.zegoexpress.entity.ZegoAudioConfig;
import im.zego.zegoexpress.entity.ZegoAudioFrameParam;
import im.zego.zegoexpress.entity.ZegoAudioSourceMixConfig;
import im.zego.zegoexpress.entity.ZegoAutoMixerTask;
import im.zego.zegoexpress.entity.ZegoBeautifyOption;
import im.zego.zegoexpress.entity.ZegoCDNConfig;
import im.zego.zegoexpress.entity.ZegoCanvas;
import im.zego.zegoexpress.entity.ZegoColorEnhancementParams;
import im.zego.zegoexpress.entity.ZegoCrossAppInfo;
import im.zego.zegoexpress.entity.ZegoCustomAudioConfig;
import im.zego.zegoexpress.entity.ZegoCustomAudioProcessConfig;
import im.zego.zegoexpress.entity.ZegoCustomPlayerResourceConfig;
import im.zego.zegoexpress.entity.ZegoCustomVideoCaptureConfig;
import im.zego.zegoexpress.entity.ZegoCustomVideoProcessConfig;
import im.zego.zegoexpress.entity.ZegoCustomVideoRenderConfig;
import im.zego.zegoexpress.entity.ZegoDataRecordConfig;
import im.zego.zegoexpress.entity.ZegoDumpDataConfig;
import im.zego.zegoexpress.entity.ZegoEffectsBeautyParam;
import im.zego.zegoexpress.entity.ZegoEngineConfig;
import im.zego.zegoexpress.entity.ZegoEngineProfile;
import im.zego.zegoexpress.entity.ZegoLogConfig;
import im.zego.zegoexpress.entity.ZegoMediaDataPublisherConfig;
import im.zego.zegoexpress.entity.ZegoMixerOutput;
import im.zego.zegoexpress.entity.ZegoMixerOutputVideoConfig;
import im.zego.zegoexpress.entity.ZegoMixerTask;
import im.zego.zegoexpress.entity.ZegoNetworkProbeConfig;
import im.zego.zegoexpress.entity.ZegoNetworkSpeedTestConfig;
import im.zego.zegoexpress.entity.ZegoNetworkTimeInfo;
import im.zego.zegoexpress.entity.ZegoObjectSegmentationConfig;
import im.zego.zegoexpress.entity.ZegoPlayerConfig;
import im.zego.zegoexpress.entity.ZegoProxyInfo;
import im.zego.zegoexpress.entity.ZegoPublishDualStreamConfig;
import im.zego.zegoexpress.entity.ZegoPublisherConfig;
import im.zego.zegoexpress.entity.ZegoReverbAdvancedParam;
import im.zego.zegoexpress.entity.ZegoReverbEchoParam;
import im.zego.zegoexpress.entity.ZegoRoiRect;
import im.zego.zegoexpress.entity.ZegoRoomConfig;
import im.zego.zegoexpress.entity.ZegoRoomSendTransparentMessage;
import im.zego.zegoexpress.entity.ZegoRoomStreamList;
import im.zego.zegoexpress.entity.ZegoSEIConfig;
import im.zego.zegoexpress.entity.ZegoScenePlayerConfig;
import im.zego.zegoexpress.entity.ZegoScenePublisherConfig;
import im.zego.zegoexpress.entity.ZegoScreenCaptureConfig;
import im.zego.zegoexpress.entity.ZegoSoundLevelConfig;
import im.zego.zegoexpress.entity.ZegoUser;
import im.zego.zegoexpress.entity.ZegoVideoConfig;
import im.zego.zegoexpress.entity.ZegoVideoDenoiseParams;
import im.zego.zegoexpress.entity.ZegoVideoEncodedFrameParam;
import im.zego.zegoexpress.entity.ZegoVideoFrameParam;
import im.zego.zegoexpress.entity.ZegoVoiceChangerParam;
import im.zego.zegoexpress.entity.ZegoWatermark;
import im.zego.zegoexpress.utils.ZegoLibraryLoadUtil;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoExpressEngineInternalImpl extends ZegoExpressEngine implements InvocationHandler {
    public static IZegoApiCalledEventHandler apiCalledEventHandler;
    private static volatile ZegoExpressEngine engine;
    public static IZegoEventHandler eventHandler;
    private static volatile boolean hasSoLoaded;
    public static IZegoAudioDataHandler iZegoAudioDataHandler;
    public static IZegoAudioMixingHandler iZegoAudioMixingHandler;
    public static IZegoCustomAudioProcessHandler iZegoCustomAudioProcessHandler;
    public static IZegoDataRecordEventHandler iZegoDataRecordEventHandler;
    public static IZegoDestroyCompletionCallback iZegoDestroyCompletionCallback;
    private static Context mContext;
    public static Object mCustomVideoCaptureHandler;
    public static Object mCustomVideoProcessHandler;
    public static Object mCustomVideoRenderHandler;
    private static ZegoEngineConfig mEngineConfig;
    public static Handler mUIHandler;
    public static HashMap<Integer, IZegoRoomSetRoomExtraInfoCallback> sRoomSetExtraInfoHandler = new HashMap<>();
    public static HashMap<Integer, IZegoRoomLoginCallback> sRoomLoginResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoRoomLogoutCallback> sRoomLogoutResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoPublisherUpdateCdnUrlCallback> sPublisherUpdateCDNURLHandler = new HashMap<>();
    public static HashMap<Integer, IZegoPublisherSetStreamExtraInfoCallback> sPublisherUpdateStreamExtraInfoHandler = new HashMap<>();
    public static HashMap<Integer, IZegoIMSendBarrageMessageCallback> sIMSendBarrageMessageHandler = new HashMap<>();
    public static HashMap<Integer, IZegoMixerStartCallback> sMixerStartResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoMixerStopCallback> sMixerStopResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoIMSendBroadcastMessageCallback> sIMSendBroadcastMessageHandler = new HashMap<>();
    public static HashMap<Integer, IZegoIMSendCustomCommandCallback> sIMSendCustomCommandHandler = new HashMap<>();
    public static HashMap<Integer, IZegoRoomSendTransparentMessageCallback> sIMSendTransparentMessageHandler = new HashMap<>();
    public static HashMap<Integer, IZegoPublisherTakeSnapshotCallback> sPublisherTakeSnapshotResultHandler = new HashMap<>();
    public static HashMap<String, IZegoPlayerTakeSnapshotCallback> sPlayerTakeSnapshotResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoTestNetworkConnectivityCallback> sTestNetworkConnectivityHandler = new HashMap<>();
    public static HashMap<Integer, IZegoNetworkProbeResultCallback> sNetworkProbeResultHandler = new HashMap<>();
    public static HashMap<Integer, IZegoUploadLogResultCallback> sUploadLogResultHandler = new HashMap<>();

    static {
        try {
            System.loadLibrary("ZegoExpressEngine");
            hasSoLoaded = true;
        } catch (UnsatisfiedLinkError e) {
            Log.e("ZEGO", "load ZegoExpressSDK native library failed", e);
            hasSoLoaded = false;
        }
    }

    private void HandleStartScreenCaptureResult() {
        logNotice("start screen capture OK.", "screencapture");
        Handler handler = mUIHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineInternalImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                    if (iZegoEventHandler != null) {
                        iZegoEventHandler.onScreenCaptureStart();
                    }
                }
            });
        }
    }

    public static ZegoExpressEngine createEngine(ZegoEngineProfile profile, IZegoEventHandler handler) {
        return ZegoExpressEngine.createEngine(profile.appID, profile.appSign, false, profile.scenario, profile.application, handler);
    }

    public static void destroyEngine(final IZegoDestroyCompletionCallback callback) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            try {
                if (engine != null) {
                    iZegoDestroyCompletionCallback = callback;
                    ((ZegoExpressEngineInternalImpl) engine).release();
                    ZegoExpressEngineJniAPI.engineUninitAsyncJni();
                } else {
                    IZegoDestroyCompletionCallback iZegoDestroyCompletionCallback2 = iZegoDestroyCompletionCallback;
                    if (iZegoDestroyCompletionCallback2 != null) {
                        iZegoDestroyCompletionCallback2.onDestroyCompletion();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void ensureSoLoaded(Context appContext, String customizeSoPath, boolean enableExtractLibFromAPK) {
        if (!hasSoLoaded && !TextUtils.isEmpty(customizeSoPath)) {
            hasSoLoaded = ZegoLibraryLoadUtil.loadSpecialLibrary(customizeSoPath, appContext);
        }
        if (hasSoLoaded) {
            return;
        }
        hasSoLoaded = ZegoLibraryLoadUtil.loadSoFile("libZegoExpressEngine.so", appContext, enableExtractLibFromAPK);
    }

    public static ZegoExpressEngine getEngine() {
        return engine;
    }

    public static String getVersion() {
        return ZegoExpressEngineJniAPI.getVersionJni();
    }

    public static boolean isFeatureSupported(ZegoFeatureType featureType) {
        return ZegoExpressEngineJniAPI.isFeatureSupportedJni(featureType.value());
    }

    private static void logNotice(String log, String module) {
        ZegoExpressEngineJniAPI.logNoticeJni(log, module);
    }

    private void release() {
        eventHandler = null;
        HashMap<Integer, IZegoRoomSetRoomExtraInfoCallback> map = sRoomSetExtraInfoHandler;
        if (map != null) {
            map.clear();
        }
        HashMap<Integer, IZegoRoomLoginCallback> map2 = sRoomLoginResultHandler;
        if (map2 != null) {
            map2.clear();
        }
        HashMap<Integer, IZegoRoomLogoutCallback> map3 = sRoomLogoutResultHandler;
        if (map3 != null) {
            map3.clear();
        }
        HashMap<Integer, IZegoPublisherUpdateCdnUrlCallback> map4 = sPublisherUpdateCDNURLHandler;
        if (map4 != null) {
            map4.clear();
        }
        HashMap<Integer, IZegoPublisherSetStreamExtraInfoCallback> map5 = sPublisherUpdateStreamExtraInfoHandler;
        if (map5 != null) {
            map5.clear();
        }
        HashMap<Integer, IZegoMixerStartCallback> map6 = sMixerStartResultHandler;
        if (map6 != null) {
            map6.clear();
        }
        HashMap<Integer, IZegoMixerStopCallback> map7 = sMixerStopResultHandler;
        if (map7 != null) {
            map7.clear();
        }
        HashMap<Integer, IZegoIMSendBroadcastMessageCallback> map8 = sIMSendBroadcastMessageHandler;
        if (map8 != null) {
            map8.clear();
        }
        HashMap<Integer, IZegoIMSendCustomCommandCallback> map9 = sIMSendCustomCommandHandler;
        if (map9 != null) {
            map9.clear();
        }
        HashMap<Integer, IZegoRoomSendTransparentMessageCallback> map10 = sIMSendTransparentMessageHandler;
        if (map10 != null) {
            map10.clear();
        }
        HashMap<Integer, IZegoIMSendBarrageMessageCallback> map11 = sIMSendBarrageMessageHandler;
        if (map11 != null) {
            map11.clear();
        }
        HashMap<Integer, IZegoPublisherTakeSnapshotCallback> map12 = sPublisherTakeSnapshotResultHandler;
        if (map12 != null) {
            map12.clear();
        }
        HashMap<String, IZegoPlayerTakeSnapshotCallback> map13 = sPlayerTakeSnapshotResultHandler;
        if (map13 != null) {
            map13.clear();
        }
        HashMap<Integer, IZegoTestNetworkConnectivityCallback> map14 = sTestNetworkConnectivityHandler;
        if (map14 != null) {
            map14.clear();
        }
        HashMap<Integer, IZegoNetworkProbeResultCallback> map15 = sNetworkProbeResultHandler;
        if (map15 != null) {
            map15.clear();
        }
        HashMap<Integer, IZegoUploadLogResultCallback> map16 = sUploadLogResultHandler;
        if (map16 != null) {
            map16.clear();
        }
        iZegoAudioMixingHandler = null;
        iZegoAudioDataHandler = null;
        mCustomVideoRenderHandler = null;
        mCustomVideoCaptureHandler = null;
        mCustomVideoProcessHandler = null;
        iZegoDataRecordEventHandler = null;
        iZegoCustomAudioProcessHandler = null;
        engine = null;
        mUIHandler = null;
        ZegoMediaPlayerInternalImpl.destroyAllMediaPlayer();
        ZegoRangeSceneInternalImpl.destroyAllRangeSceneInstance();
        ZegoAudioEffectPlayerInternalImpl.destroyAllAudioEffectPlayer();
        ZegoAIVoiceChangerInternalImpl.destroyAllAIVoiceChangerInstance();
    }

    public static void setApiCalledCallback(IZegoApiCalledEventHandler callback) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            apiCalledEventHandler = callback;
        }
    }

    public static void setCloudProxyConfig(ArrayList<ZegoProxyInfo> proxyList, String token, boolean enable) {
        if (proxyList == null) {
            proxyList = new ArrayList<>();
        }
        ZegoExpressEngineJniAPI.setCloudProxyConfigToJni((ZegoProxyInfo[]) proxyList.toArray(new ZegoProxyInfo[proxyList.size()]), token, enable);
    }

    public static void setEngineConfig(ZegoEngineConfig engineConfig) {
        setEngineConfig(engineConfig, null);
    }

    public static void setGeoFence(ZegoGeoFenceType type, List<Integer> areaList) {
        int[] iArr;
        if (areaList != null) {
            iArr = new int[areaList.size()];
            for (int i = 0; i < areaList.size(); i++) {
                iArr[i] = areaList.get(i).intValue();
            }
        } else {
            iArr = null;
        }
        ZegoExpressEngineJniAPI.setGeoFenceJni(type.value(), iArr);
    }

    public static void setLicense(String license) {
        ZegoExpressEngineJniAPI.setLicenseToJni(license);
    }

    public static void setLocalProxyConfig(ArrayList<ZegoProxyInfo> proxyList, boolean enable) {
        if (proxyList == null) {
            proxyList = new ArrayList<>();
        }
        ZegoExpressEngineJniAPI.setLocalProxyConfigToJni((ZegoProxyInfo[]) proxyList.toArray(new ZegoProxyInfo[proxyList.size()]), enable);
    }

    public static void setLogConfig(ZegoLogConfig config) {
        if (config == null) {
            config = new ZegoLogConfig();
        }
        ZegoExpressEngineJniAPI.setLogConfigToJni(config.logPath, config.logSize, config.logCount);
    }

    private static void setPlatformLanguage(int platform) {
        ZegoExpressEngineJniAPI.setPlatformLanguageJni(platform);
    }

    public static void setRoomMode(ZegoRoomMode mode) {
        ZegoExpressEngineJniAPI.setRoomModeJni(mode.value());
    }

    public static void showToastMsg(final String msg, final Context context) {
        if (context != null) {
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    Toast.makeText(context, msg, 1).show();
                } else {
                    mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineInternalImpl.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Toast.makeText(context, msg, 1).show();
                        }
                    });
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void submitLog() {
        ZegoExpressEngineJniAPI.uploadLogJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void addPublishCdnUrl(String streamID, String targetURL, IZegoPublisherUpdateCdnUrlCallback handler) {
        addPublishCdnUrl(streamID, targetURL, 0, handler);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public String callExperimentalAPI(String params) {
        return ZegoExpressEngineJniAPI.callExperimentalAPIJni(params);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAIVoiceChanger createAIVoiceChanger() {
        return ZegoAIVoiceChangerInternalImpl.createAIVoiceChanger();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAudioEffectPlayer createAudioEffectPlayer() {
        return ZegoAudioEffectPlayerInternalImpl.createAudioEffectPlayer();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAudioVADClient createAudioVADClient() {
        return ZegoAudioVADClientInternalImpl.createAudioVADClient();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoCopyrightedMusic createCopyrightedMusic() {
        return ZegoCopyrightedMusicInternalImpl.createCopyrightedMusic();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoMediaDataPublisher createMediaDataPublisher(ZegoMediaDataPublisherConfig config) {
        return ZegoMediaDataInternalImpl.createMediaDataPublisher(config.mode.value(), config.channel);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoMediaPlayer createMediaPlayer() {
        return ZegoMediaPlayerInternalImpl.createMediaPlayer();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoRangeAudio createRangeAudio() {
        return ZegoRangeAudioInternalImpl.createRangeAudio();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoRangeScene createRangeScene() {
        return ZegoRangeSceneInternalImpl.createRangeScene();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoRealTimeSequentialDataManager createRealTimeSequentialDataManager(String roomID) {
        return ZegoRealTimeSequentialDataManagerInternalImpl.createRealTimeSequentialDataManager(roomID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyAIVoiceChanger(ZegoAIVoiceChanger aiVoiceChanger) {
        ZegoAIVoiceChangerInternalImpl.destroyAIVoiceChanger(aiVoiceChanger);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyAudioEffectPlayer(ZegoAudioEffectPlayer audioEffectPlayer) {
        ZegoAudioEffectPlayerInternalImpl.destroyAudioEffectPlayer(audioEffectPlayer);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyAudioVADClient(ZegoAudioVADClient client) {
        ZegoAudioVADClientInternalImpl.destroyAudioVADClient(client);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyCopyrightedMusic(ZegoCopyrightedMusic copyrightedMusic) {
        ZegoCopyrightedMusicInternalImpl.destroyCopyrightedMusic(copyrightedMusic);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyMediaDataPublisher(ZegoMediaDataPublisher mediaDataPublisher) {
        ZegoMediaDataInternalImpl.destroyMediaDataPublisher(mediaDataPublisher);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyMediaPlayer(ZegoMediaPlayer mediaPlayer) {
        ZegoMediaPlayerInternalImpl.destroyMediaPlayer(mediaPlayer);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyRangeAudio(ZegoRangeAudio rangeAudio) {
        ZegoRangeAudioInternalImpl.destroyRangeAudio(rangeAudio);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyRangeScene(ZegoRangeScene rangeScene) {
        ZegoRangeSceneInternalImpl.destroyRangeSceneInstance(rangeScene);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void destroyRealTimeSequentialDataManager(ZegoRealTimeSequentialDataManager manager) {
        ZegoRealTimeSequentialDataManagerInternalImpl.destroyRealTimeSequentialDataManager(manager);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAEC(boolean enable) {
        ZegoExpressEngineJniAPI.enableAECJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAGC(boolean enable) {
        ZegoExpressEngineJniAPI.enableAGCJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableANS(boolean enable) {
        ZegoExpressEngineJniAPI.enableANSJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAlignedAudioAuxData(boolean enable, ZegoAudioFrameParam param) {
        ZegoExpressEngineJniAPI.enableAlignedAudioAuxData(enable, param.sampleRate.value(), param.channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAlphaChannelVideoEncoder(boolean enable, ZegoAlphaLayoutType alphaLayout, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableAlphaChannelVideoEncoderJni(enable, alphaLayout.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAudioCaptureDevice(boolean enable) {
        ZegoExpressEngineJniAPI.enableAudioCaptureDeviceJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableAudioMixing(boolean enable) {
        ZegoExpressEngineJniAPI.enableAudioMixingJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableBeautify(int featureBitmask) {
        enableBeautify(featureBitmask, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableBeforeAudioPrepAudioData(boolean enable, ZegoAudioFrameParam param) {
        ZegoExpressEngineJniAPI.enableBeforeAudioPrepAudioData(enable, param.sampleRate.value(), param.channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCamera(boolean enable, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableCameraJni(enable, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCameraAdaptiveFPS(boolean enable, int minFPS, int maxFPS, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableCameraAdaptiveFPSJni(enable, minFPS, maxFPS, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCapturedVideoCustomVideoRender(boolean enable, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableCapturedVideoCustomVideoRenderJni(enable, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCheckPoc(boolean enable) {
        ZegoExpressEngineJniAPI.enableCheckPocJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableColorEnhancement(boolean enable, ZegoColorEnhancementParams params, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableColorEnhancementJni(enable, params, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioCaptureProcessing(boolean enable, ZegoCustomAudioProcessConfig config) {
        int i;
        int iValue;
        int iValue2;
        if (config != null) {
            i = config.samples;
            iValue2 = config.channel.value();
            iValue = config.sampleRate.value();
        } else {
            i = 0;
            iValue = 0;
            iValue2 = 0;
        }
        ZegoExpressEngineJniAPI.enableCustomAudioCaptureProcessingJni(enable, i, iValue2, iValue);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioCaptureProcessingAfterHeadphoneMonitor(boolean enable, ZegoCustomAudioProcessConfig config) {
        int i;
        int iValue;
        int iValue2;
        if (config != null) {
            i = config.samples;
            iValue2 = config.channel.value();
            iValue = config.sampleRate.value();
        } else {
            i = 0;
            iValue = 0;
            iValue2 = 0;
        }
        ZegoExpressEngineJniAPI.enableCustomAudioCaptureProcessingAfterHeadphoneMonitorJni(enable, i, iValue2, iValue);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioIO(boolean enable, ZegoCustomAudioConfig config) {
        enableCustomAudioIO(enable, config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioPlaybackProcessing(boolean enable, ZegoCustomAudioProcessConfig config) {
        int i;
        int iValue;
        int iValue2;
        if (config != null) {
            i = config.samples;
            iValue2 = config.channel.value();
            iValue = config.sampleRate.value();
        } else {
            i = 0;
            iValue = 0;
            iValue2 = 0;
        }
        ZegoExpressEngineJniAPI.enableCustomAudioPlaybackProcessingJni(enable, i, iValue2, iValue);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioRemoteProcessing(boolean enable, ZegoCustomAudioProcessConfig config) {
        int i;
        int iValue;
        int iValue2;
        if (config != null) {
            i = config.samples;
            iValue2 = config.channel.value();
            iValue = config.sampleRate.value();
        } else {
            i = 0;
            iValue = 0;
            iValue2 = 0;
        }
        ZegoExpressEngineJniAPI.enableCustomAudioRemoteProcessingJni(enable, i, iValue2, iValue);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomVideoCapture(boolean enable, ZegoCustomVideoCaptureConfig config, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableCustomVideoCaptureJni(enable, config, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomVideoProcessing(boolean enable, ZegoCustomVideoProcessConfig config) {
        enableCustomVideoProcessing(enable, config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomVideoRender(boolean enable, ZegoCustomVideoRenderConfig config) {
        ZegoExpressEngineJniAPI.enableCustomVideoRenderJni(enable, config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableDebugAssistant(boolean enable) {
        ZegoExpressEngineJniAPI.enableDebugAssistant(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableEffectsBeauty(boolean enable) {
        ZegoExpressEngineJniAPI.enableEffectsBeautyJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableH265EncodeFallback(boolean enable) {
        ZegoExpressEngineJniAPI.enableH265EncodeFallbackJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableHardwareDecoder(boolean enable) {
        ZegoExpressEngineJniAPI.enableHardwareDecoderJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableHardwareEncoder(boolean enable) {
        ZegoExpressEngineJniAPI.enableHardwareEncoderJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableHeadphoneAEC(boolean enable) {
        ZegoExpressEngineJniAPI.enableHeadphoneAECJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableHeadphoneMonitor(boolean enable) {
        ZegoExpressEngineJniAPI.enableHeadphoneMonitorJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableMixEnginePlayout(boolean enable) {
        ZegoExpressEngineJniAPI.enableMixEnginePlayoutJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enablePlayStreamVirtualStereo(boolean enable, int angle, String streamID) {
        ZegoExpressEngineJniAPI.enablePlayStreamVirtualStereoJni(enable, angle, streamID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enablePublishDirectToCDN(boolean enable, ZegoCDNConfig zegoCDNConfig, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enablePublishDirectToCDNJni(enable, zegoCDNConfig, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableRemoteVideoCustomVideoRender(boolean enable, String streamID) {
        ZegoExpressEngineJniAPI.enableRemoteVideoCustomVideoRenderJni(enable, streamID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableSpeechEnhance(boolean enable, int level) {
        ZegoExpressEngineJniAPI.enableSpeechEnhanceJni(enable, level);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableTrafficControl(boolean enable, int property) {
        enableTrafficControl(enable, property, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableTransientANS(boolean enable) {
        ZegoExpressEngineJniAPI.enableTransientANSJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableVideoObjectSegmentation(boolean enable, ZegoObjectSegmentationType type, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableVideoObjectSegmentationJni(enable, type.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableVideoSuperResolution(String streamID, boolean enable) {
        ZegoExpressEngineJniAPI.enableVideoSuperResolutionJni(streamID, enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableVirtualStereo(boolean enable, int angle) {
        ZegoExpressEngineJniAPI.enableVirtualStereoJni(enable, angle);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void fetchCustomAudioRenderPCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param) {
        if (param == null) {
            param = new ZegoAudioFrameParam();
        }
        ZegoExpressEngineJniAPI.fetchCustomAudioRenderPCMDataJni(data, dataLength, param.sampleRate.value(), param.channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAudioConfig getAudioConfig() {
        return getAudioConfig(ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAudioRoute getAudioRouteType() {
        return ZegoAudioRoute.getZegoAudioRoute(ZegoExpressEngineJniAPI.getAudioRouteTypeJni());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public float getCameraMaxZoomFactor() {
        return getCameraMaxZoomFactor(ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public SurfaceTexture getCustomVideoCaptureSurfaceTexture() {
        return ZegoExpressEngineJniAPI.getCustomVideoCaptureSurfaceTextureJni(ZegoPublishChannel.MAIN.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public SurfaceTexture getCustomVideoProcessOutputSurfaceTexture(int width, int height) {
        return getCustomVideoProcessOutputSurfaceTexture(width, height, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoNetworkTimeInfo getNetworkTimeInfo() {
        return ZegoExpressEngineJniAPI.getNetworkTimeInfo();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoRoomStreamList getRoomStreamList(String roomID, ZegoRoomStreamListType streamListType) {
        return ZegoExpressEngineJniAPI.getRoomStreamListJni(roomID, streamListType.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoVideoConfig getVideoConfig(ZegoPublishChannel main) {
        return ZegoExpressEngineJniAPI.getVideoConfigJni(main.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void initVideoSuperResolution() {
        ZegoExpressEngineJniAPI.initVideoSuperResolutionJni();
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        final ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType;
        String name = method.getName();
        if (name == "OK_START_SCREEN_CAPTURE") {
            HandleStartScreenCaptureResult();
            return null;
        }
        name.hashCode();
        switch (name) {
            case "ERROR_VIDEO_EXTERNAL_FACTORY":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.SOURCE_NOT_SPECIFIED;
                break;
            case "ERROR_MEDIA_PROJECTION_PERMISSION_DENIED":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.MEDIA_PROJECTION_PERMISSION_DENIED;
                break;
            case "ERROR_CAPTURE_START_REPEATED":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.ALREADY_STARTED;
                break;
            case "ERROR_AUDIO_CREATED_READ_BUFFER":
            case "ERROR_AUDIO_RECORD_BUILD":
            case "ERROR_AUDIO_RECORD_PERMISSION_DENIED":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.AUDIO_CREATE_FAILED;
                break;
            case "ERROR_VIDEO_SYSTEM_NOT_SUPPORTED":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.VIDEO_NOT_SUPPORTED;
                break;
            case "ERROR_AUDIO_SYSTEM_NOT_SUPPORTED":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.AUDIO_NOT_SUPPORTED;
                break;
            case "ERROR_FOREGROUND_SERVICE":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.FOREGROUND_SERVICE_FAILED;
                break;
            case "ERROR_SYSTEM_EXCEPTION":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.SYSTEM_ERROR;
                break;
            case "ERROR_NOT_START_CAPTURE":
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.NOT_START_CAPTURE;
                break;
            default:
                zegoScreenCaptureExceptionType = ZegoScreenCaptureExceptionType.UNKNOWN;
                break;
        }
        logNotice(String.format("onScreenCaptureExceptionOccurred. type: %s", zegoScreenCaptureExceptionType), "screencapture");
        Handler handler = mUIHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoExpressEngineInternalImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    IZegoEventHandler iZegoEventHandler = ZegoExpressEngineInternalImpl.eventHandler;
                    if (iZegoEventHandler != null) {
                        iZegoEventHandler.onScreenCaptureExceptionOccurred(zegoScreenCaptureExceptionType);
                    }
                }
            });
        }
        return null;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isAIVoiceChangerSupported() {
        return ZegoAIVoiceChangerInternalImpl.isAIVoiceChangerSupported();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isCameraFocusSupported(ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.isCameraFocusSupportedJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isMicrophoneMuted() {
        return ZegoExpressEngineJniAPI.isMicrophoneMutedJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isSpeakerMuted() {
        return ZegoExpressEngineJniAPI.isSpeakerMutedJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isVideoDecoderSupported(ZegoVideoCodecID codecID) {
        return ZegoExpressEngineJniAPI.isVideoDecoderSupportedJni(codecID.value(), ZegoVideoCodecBackend.ANY.value()) != 0;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public boolean isVideoEncoderSupported(ZegoVideoCodecID codecID) {
        return ZegoExpressEngineJniAPI.isVideoEncoderSupportedJni(codecID.value(), ZegoVideoCodecBackend.ANY.value()) != 0;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void loginRoom(String roomID, ZegoUser user) {
        loginRoom(roomID, user, null, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void logoutRoom() {
        ZegoExpressEngineJniAPI.logoutAllRoomWithCallbackJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteAllPlayAudioStreams(boolean mute) {
        ZegoExpressEngineJniAPI.muteAllPlayAudioStreamsJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteAllPlayStreamAudio(boolean mute) {
        ZegoExpressEngineJniAPI.muteAllPlayStreamAudioJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteAllPlayStreamVideo(boolean mute) {
        ZegoExpressEngineJniAPI.muteAllPlayStreamVideoJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteAllPlayVideoStreams(boolean mute) {
        ZegoExpressEngineJniAPI.muteAllPlayVideoStreamsJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteLocalAudioMixing(boolean mute) {
        ZegoExpressEngineJniAPI.muteLocalAudioMixingJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteMicrophone(boolean mute) {
        ZegoExpressEngineJniAPI.muteMicrophoneJni(mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePlayStreamAudio(String streamID, boolean mute) {
        ZegoExpressEngineJniAPI.mutePlayStreamAudioJni(streamID, mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePlayStreamVideo(String streamID, boolean mute) {
        ZegoExpressEngineJniAPI.mutePlayStreamVideoJni(streamID, mute);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePublishStreamAudio(boolean mute) {
        mutePublishStreamAudio(mute, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePublishStreamVideo(boolean mute) {
        mutePublishStreamVideo(mute, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void muteSpeaker(boolean enable) {
        ZegoExpressEngineJniAPI.muteSpeakerJni(enable);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void removeDumpData() {
        ZegoExpressEngineJniAPI.removeDumpDataJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void removePublishCdnUrl(String streamID, String targetURL, IZegoPublisherUpdateCdnUrlCallback handler) {
        int iRemovePublishCdnUrlJni = ZegoExpressEngineJniAPI.removePublishCdnUrlJni(streamID, targetURL);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sPublisherUpdateCDNURLHandler.put(Integer.valueOf(iRemovePublishCdnUrlJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void renewToken(String roomID, String token) {
        ZegoExpressEngineJniAPI.renewTokenJni(roomID, token);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void resetCustomVideoCaptureTextureContext(ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.resetCustomVideoCaptureTextureContextJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendAudioSideInfo(byte[] data, double timeStampMs, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendAudioSideInfoJni(data, timeStampMs, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendBarrageMessage(String roomID, String message, IZegoIMSendBarrageMessageCallback handler) {
        int iSendBarrageMessageJni = ZegoExpressEngineJniAPI.sendBarrageMessageJni(roomID, message);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sIMSendBarrageMessageHandler.put(Integer.valueOf(iSendBarrageMessageJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendBroadcastMessage(String roomID, String message, IZegoIMSendBroadcastMessageCallback callback) {
        int iSendBroadcastMessageJni = ZegoExpressEngineJniAPI.sendBroadcastMessageJni(roomID, message);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sIMSendBroadcastMessageHandler.put(Integer.valueOf(iSendBroadcastMessageJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomAudioCaptureAACData(ByteBuffer data, int dataLength, int configLength, long referenceTimeMillisecond, int samples, ZegoAudioFrameParam param, ZegoPublishChannel channel) {
        ZegoAudioFrameParam zegoAudioFrameParam = param == null ? new ZegoAudioFrameParam() : param;
        ZegoExpressEngineJniAPI.sendCustomAudioCaptureAACDataJni(data, dataLength, configLength, referenceTimeMillisecond, samples, zegoAudioFrameParam.sampleRate.value(), zegoAudioFrameParam.channel.value(), channel == null ? ZegoPublishChannel.MAIN.value() : channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomAudioCapturePCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, ZegoPublishChannel channel) {
        if (param == null) {
            param = new ZegoAudioFrameParam();
        }
        int iValue = param.sampleRate.value();
        int iValue2 = param.channel.value();
        if (channel == null) {
            channel = ZegoPublishChannel.MAIN;
        }
        ZegoExpressEngineJniAPI.sendCustomAudioCapturePCMDataJni(data, dataLength, iValue, iValue2, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomCommand(String roomID, String command, ArrayList<ZegoUser> toUserList, IZegoIMSendCustomCommandCallback callback) {
        if (toUserList == null) {
            toUserList = new ArrayList<>();
        }
        int iSendCustomerMessageJni = ZegoExpressEngineJniAPI.sendCustomerMessageJni(command, (ZegoUser[]) toUserList.toArray(new ZegoUser[toUserList.size()]), roomID);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sIMSendCustomCommandHandler.put(Integer.valueOf(iSendCustomerMessageJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureEncodedData(ByteBuffer data, int dataLength, ZegoVideoEncodedFrameParam params, long referenceTimeMillisecond, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendCustomVideoCaptureEncodedDataJni(data, dataLength, params.format.value(), params.isKeyFrame, params.width, params.height, params.SEIData, params.SEIDataLength, params.rotation, referenceTimeMillisecond, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureRawData(ByteBuffer data, int dataLength, ZegoVideoFrameParam params, long referenceTimeMillisecond) {
        sendCustomVideoCaptureRawData(data, dataLength, params, referenceTimeMillisecond, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureTextureData(int textureID, int width, int height, double referenceTimeMillisecond) {
        sendCustomVideoCaptureTextureData(textureID, width, height, referenceTimeMillisecond, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond) {
        sendCustomVideoProcessedTextureData(textureID, width, height, referenceTimeMillisecond, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendSEI(byte[] data) {
        sendSEI(data, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendSEISyncWithCustomVideo(byte[] data, long timeStampNs, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendSEISyncWithCustomVideoJni(data, timeStampNs, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendTransparentMessage(String roomID, ZegoRoomSendTransparentMessage message, IZegoRoomSendTransparentMessageCallback callback) {
        if (message == null) {
            return;
        }
        if (message.recvUserList == null) {
            message.recvUserList = new ArrayList<>();
        }
        int iSendTransparentMessageJni = ZegoExpressEngineJniAPI.sendTransparentMessageJni(roomID, message.sendMode.value(), message.sendType.value(), (ZegoUser[]) message.recvUserList.toArray(new ZegoUser[message.recvUserList.size()]), message.content, message.timeOut);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sIMSendTransparentMessageHandler.put(Integer.valueOf(iSendTransparentMessageJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAECMode(ZegoAECMode mode) {
        ZegoExpressEngineJniAPI.setAECModeJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setANSMode(ZegoANSMode mode) {
        ZegoExpressEngineJniAPI.setANSModeJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAllPlayStreamVolume(int volume) {
        ZegoExpressEngineJniAPI.setAllPlayStreamVolume(volume);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAppOrientation(ZegoOrientation orientation) {
        setAppOrientation(orientation, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAppOrientationMode(ZegoOrientationMode mode) {
        ZegoExpressEngineJniAPI.setAppOrientationModeJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioCaptureStereoMode(ZegoAudioCaptureStereoMode mode) {
        ZegoExpressEngineJniAPI.setAudioCaptureStereoModeJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioConfig(ZegoAudioConfig config) {
        setAudioConfig(config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioDataHandler(IZegoAudioDataHandler handler) {
        iZegoAudioDataHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioDeviceMode(ZegoAudioDeviceMode deviceMode) {
        ZegoExpressEngineJniAPI.setAudioDeviceModeJni(deviceMode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioEqualizerGain(int bandIndex, float bandGain) {
        ZegoExpressEngineJniAPI.setAudioEqualizerGainJni(bandIndex, bandGain);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioMixingHandler(IZegoAudioMixingHandler handler) {
        iZegoAudioMixingHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioMixingVolume(int volume, ZegoVolumeType type) {
        ZegoExpressEngineJniAPI.setAudioMixingVolumeJniWithType(volume, type.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioRouteToSpeaker(boolean defaultToSpeaker) {
        ZegoExpressEngineJniAPI.setAudioRouteToSpeakerJni(defaultToSpeaker);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setAudioSource(ZegoAudioSourceType source) {
        return setAudioSource(source, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setBeautifyOption(ZegoBeautifyOption option) {
        setBeautifyOption(option, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraExposureCompensation(float value) {
        setCameraExposureCompensation(value, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraExposureMode(ZegoCameraExposureMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraExposureModeJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraExposurePointInPreview(float x, float y, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraExposurePointInPreviewJni(x, y, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraFocusMode(ZegoCameraFocusMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraFocusModeJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraFocusPointInPreview(float x, float y, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraFocusPointInPreviewJni(x, y, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraStabilizationMode(int mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraStabilizationModeJni(mode, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraZoomFactor(float factor) {
        setCameraZoomFactor(factor, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCapturePipelineScaleMode(ZegoCapturePipelineScaleMode mode) {
        ZegoExpressEngineJniAPI.setCapturePipelineScaleModeJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCaptureVolume(int volume) {
        ZegoExpressEngineJniAPI.setCaptureVolumeJni(volume);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomAudioProcessHandler(IZegoCustomAudioProcessHandler handler) {
        iZegoCustomAudioProcessHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureDeviceState(boolean isEnable, ZegoRemoteDeviceState state, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCustomVideoCaptureDeviceStateJni(isEnable, state.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureFillMode(ZegoViewMode mode) {
        setCustomVideoCaptureFillMode(mode, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureFlipMode(ZegoVideoFlipMode mode) {
        setCustomVideoCaptureFlipMode(mode, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureHandler(IZegoCustomVideoCaptureHandler handler) {
        mCustomVideoCaptureHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureRegionOfInterest(ArrayList<ZegoRoiRect> rectList, ZegoPublishChannel channel) {
        if (rectList == null) {
            rectList = new ArrayList<>();
        }
        ZegoExpressEngineJniAPI.setCustomVideoCaptureRegionOfInterestJni((ZegoRoiRect[]) rectList.toArray(new ZegoRoiRect[rectList.size()]), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureRotation(int rotation, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCustomVideoCaptureRotationJni(rotation, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureTransformMatrix(float[] matrix, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCustomVideoCaptureTransformMatrixJni(matrix, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoProcessHandler(IZegoCustomVideoProcessHandler handler) {
        mCustomVideoProcessHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoRenderHandler(IZegoCustomVideoRenderHandler handler) {
        mCustomVideoRenderHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setDataRecordEventHandler(IZegoDataRecordEventHandler handler) {
        iZegoDataRecordEventHandler = handler;
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setDummyCaptureImagePath(String filePath, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setDummyCaptureImagePathJni(filePath, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setEffectsBeautyParam(ZegoEffectsBeautyParam param) {
        ZegoExpressEngineJniAPI.setEffectsBeautyParamJni(param);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setElectronicEffects(boolean enable, ZegoElectronicEffectsMode mode, int tonal) {
        ZegoExpressEngineJniAPI.setElectronicEffectsJni(enable, mode.value(), tonal);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setEventHandler(IZegoEventHandler handler) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            try {
                if (engine != null) {
                    if (eventHandler == null || handler == null) {
                        eventHandler = handler;
                    } else {
                        ZegoExpressEngineJniAPI.handleApiCalledResult("setEventHandler", ZegoExpressErrorCode.CommonEventHandlerExists);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setHeadphoneMonitorVolume(int volume) {
        ZegoExpressEngineJniAPI.setHeadphoneMonitorVolumeJni(volume);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setLowlightEnhancement(ZegoLowlightEnhancementMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setLowlightEnhancementJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setMinVideoBitrateForTrafficControl(int bitrate, ZegoTrafficControlMinVideoBitrateMode mode) {
        setMinVideoBitrateForTrafficControl(bitrate, mode, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setMinVideoFpsForTrafficControl(int fps, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setMinVideoFpsForTrafficControlJni(fps, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setMinVideoResolutionForTrafficControl(int width, int height, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setMinVideoResolutionForTrafficControlJni(width, height, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamBufferIntervalRange(String streamID, int minBufferInterval, int maxBufferInterval) {
        ZegoExpressEngineJniAPI.setPlayStreamBufferIntervalRangeJni(streamID, minBufferInterval, maxBufferInterval);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamCrossAppInfo(String streamID, ZegoCrossAppInfo info) {
        ZegoExpressEngineJniAPI.setPlayStreamCrossAppInfoJni(streamID, info.appID, info.token);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamDecryptionKey(String streamID, String key) {
        ZegoExpressEngineJniAPI.setPlayStreamDecryptionKeyJni(streamID, key);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamFocusOn(String streamID) {
        ZegoExpressEngineJniAPI.setPlayStreamFocusOnJni(streamID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamVideoType(String streamID, ZegoVideoStreamType streamType) {
        ZegoExpressEngineJniAPI.setPlayStreamVideoTypeJni(streamID, streamType.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayStreamsAlignmentProperty(ZegoStreamAlignmentMode mode) {
        ZegoExpressEngineJniAPI.setPlayStreamsAlignmentPropertyJni(mode.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPlayVolume(String streamID, int volume) {
        ZegoExpressEngineJniAPI.setPlayVolumeJni(streamID, volume);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPublishDualStreamConfig(ArrayList<ZegoPublishDualStreamConfig> configList, ZegoPublishChannel channel) {
        if (configList == null) {
            configList = new ArrayList<>();
        }
        ZegoExpressEngineJniAPI.setPublishDualStreamConfigJni((ZegoPublishDualStreamConfig[]) configList.toArray(new ZegoPublishDualStreamConfig[configList.size()]), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPublishStreamEncryptionKey(String key) {
        setPublishStreamEncryptionKey(key, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPublishWatermark(ZegoWatermark watermark, boolean isPreviewVisible) {
        setPublishWatermark(watermark, isPreviewVisible, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setReverbAdvancedParam(ZegoReverbAdvancedParam param) {
        if (param != null) {
            ZegoExpressEngineJniAPI.setReverbAdvancedParam(param.roomSize, param.reverberance, param.damping, param.wetOnly, param.wetGain, param.dryGain, param.toneLow, param.toneHigh, param.preDelay, param.stereoWidth);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setReverbEchoParam(ZegoReverbEchoParam param) {
        if (param != null) {
            ZegoExpressEngineJniAPI.setReverbEchoParamJni(param);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setReverbPreset(ZegoReverbPreset preset) {
        ZegoExpressEngineJniAPI.setReverbPresetJni(preset.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setRoomExtraInfo(String roomID, String key, String value, IZegoRoomSetRoomExtraInfoCallback callback) {
        int roomExtraInfoJni = ZegoExpressEngineJniAPI.setRoomExtraInfoJni(roomID, key, value);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sRoomSetExtraInfoHandler.put(Integer.valueOf(roomExtraInfoJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setRoomScenario(ZegoScenario scenario) {
        ZegoExpressEngineJniAPI.setRoomScenario(scenario.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setSEIConfig(ZegoSEIConfig config) {
        ZegoExpressEngineJniAPI.setSEIConfigJni(config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setStreamAlignmentProperty(int alignment, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setStreamAlignmentPropertyJni(alignment, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setStreamExtraInfo(String extraInfo, IZegoPublisherSetStreamExtraInfoCallback callback) {
        setStreamExtraInfo(extraInfo, ZegoPublishChannel.MAIN, callback);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setTrafficControlFocusOn(ZegoTrafficControlFocusOnMode mode) {
        setTrafficControlFocusOn(mode, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVideoConfig(ZegoVideoConfig config) {
        setVideoConfig(config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVideoDenoiseParams(ZegoVideoDenoiseParams params, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setVideoDenoiseParams(params, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVideoMirrorMode(ZegoVideoMirrorMode mirrorMode) {
        setVideoMirrorMode(mirrorMode, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setVideoSource(ZegoVideoSourceType source) {
        return setVideoSource(source, 0);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVoiceChangerParam(ZegoVoiceChangerParam param) {
        if (param != null) {
            ZegoExpressEngineJniAPI.setVoiceChangerParamJni(param.pitch);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVoiceChangerPreset(ZegoVoiceChangerPreset preset) {
        ZegoExpressEngineJniAPI.setVoiceChangerPresetJni(preset.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAudioDataObserver(int observerBitMask, ZegoAudioFrameParam param) {
        if (param == null) {
            param = new ZegoAudioFrameParam();
        }
        ZegoExpressEngineJniAPI.startAudioDataObserver(observerBitMask, param.sampleRate.value(), param.channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAudioSpectrumMonitor() {
        startAudioSpectrumMonitor(100);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type) {
        ZegoExpressEngineJniAPI.startAudioVADStableStateMonitorJni(type.value(), 3000);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAutoMixerTask(ZegoAutoMixerTask task, IZegoMixerStartCallback handler) {
        int iStartOrStopAutoMixerJni = ZegoExpressEngineJniAPI.startOrStopAutoMixerJni(task, true);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sMixerStartResultHandler.put(Integer.valueOf(iStartOrStopAutoMixerJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startDumpData(ZegoDumpDataConfig config) {
        ZegoExpressEngineJniAPI.startDumpDataJni(config.dataType.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startEffectsEnv() {
        ZegoExpressEngineJniAPI.startEffectsEnvJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startMixerTask(ZegoMixerTask task, IZegoMixerStartCallback handler) {
        for (int i = 0; i < task.outputList.size(); i++) {
            ZegoMixerOutput zegoMixerOutput = new ZegoMixerOutput(task.outputList.get(i).target);
            int i2 = task.outputList.get(i).videoConfig.bitrate;
            ZegoMixerOutputVideoConfig zegoMixerOutputVideoConfig = zegoMixerOutput.videoConfig;
            if (i2 == zegoMixerOutputVideoConfig.bitrate) {
                zegoMixerOutputVideoConfig.bitrate = task.videoConfig.bitrate;
                zegoMixerOutputVideoConfig.videoCodecID = task.outputList.get(i).videoConfig.videoCodecID;
                zegoMixerOutput.videoConfig.encodeProfile = task.outputList.get(i).videoConfig.encodeProfile;
                zegoMixerOutput.videoConfig.encodeLatency = task.outputList.get(i).videoConfig.encodeLatency;
                zegoMixerOutput.videoConfig.enableLowBitrateHD = task.outputList.get(i).videoConfig.enableLowBitrateHD;
                task.outputList.set(i, zegoMixerOutput);
            }
        }
        int iStartMixerJni = ZegoExpressEngineJniAPI.startMixerJni(task);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sMixerStartResultHandler.put(Integer.valueOf(iStartMixerJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startNetworkProbe(ZegoNetworkProbeConfig config, IZegoNetworkProbeResultCallback callback) {
        int iStartNetworkProbeJni = ZegoExpressEngineJniAPI.startNetworkProbeJni(config);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sNetworkProbeResultHandler.put(Integer.valueOf(iStartNetworkProbeJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startNetworkSpeedTest(ZegoNetworkSpeedTestConfig config) {
        startNetworkSpeedTest(config, 3000);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPerformanceMonitor(int millisecond) {
        ZegoExpressEngineJniAPI.startPerformanceMonitorJni(millisecond);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStream(String streamID, ZegoCanvas canvas) {
        startPlayingStream(streamID, canvas, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStreamInScene(String streamID, ZegoCanvas canvas, ZegoScenePlayerConfig config) {
        ZegoCDNConfig zegoCDNConfig;
        ZegoStreamResourceMode zegoStreamResourceMode;
        ZegoStreamResourceMode zegoStreamResourceMode2 = ZegoStreamResourceMode.DEFAULT;
        if (config != null && (zegoStreamResourceMode = config.resourceMode) != null) {
            zegoStreamResourceMode2 = zegoStreamResourceMode;
        }
        if (config == null || (zegoCDNConfig = config.cdnConfig) == null) {
            zegoCDNConfig = null;
        }
        ZegoCDNConfig zegoCDNConfig2 = zegoCDNConfig;
        if (canvas == null) {
            ZegoExpressEngineJniAPI.startPlayingStreamInSceneJni(streamID, null, 0, 0, false, config != null ? config.rangeSceneHandle : -1, zegoStreamResourceMode2.value(), zegoCDNConfig2);
            return;
        }
        Object obj = canvas.view;
        ZegoViewMode zegoViewMode = canvas.viewMode;
        if (zegoViewMode == null) {
            zegoViewMode = ZegoViewMode.ASPECT_FIT;
        }
        ZegoExpressEngineJniAPI.startPlayingStreamInSceneJni(streamID, obj, zegoViewMode.value(), canvas.backgroundColor, canvas.alphaBlend, config != null ? config.rangeSceneHandle : -1, zegoStreamResourceMode2.value(), zegoCDNConfig2);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPreview(ZegoCanvas canvas, ZegoPublishChannel channel) {
        if (canvas == null) {
            ZegoExpressEngineJniAPI.startPreviewJni(null, ZegoViewMode.ASPECT_FILL.value(), 0, channel.value(), false);
            return;
        }
        ZegoViewMode zegoViewMode = canvas.viewMode;
        if (zegoViewMode == null) {
            ZegoExpressEngineJniAPI.startPreviewJni(canvas.view, ZegoViewMode.ASPECT_FILL.value(), canvas.backgroundColor, channel.value(), canvas.alphaBlend);
        } else {
            ZegoExpressEngineJniAPI.startPreviewJni(canvas.view, zegoViewMode.value(), canvas.backgroundColor, channel.value(), canvas.alphaBlend);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPublishingStream(String streamID) {
        startPublishingStream(streamID, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPublishingStreamInScene(String streamID, ZegoPublishChannel channel, ZegoScenePublisherConfig config) {
        ZegoExpressEngineJniAPI.startPublishingStreamInScene(streamID, channel.value(), config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startRecordingCapturedData(ZegoDataRecordConfig config, ZegoPublishChannel channel) {
        if (config == null) {
            config = new ZegoDataRecordConfig();
        }
        if (config.recordType == null) {
            config.recordType = ZegoDataRecordType.DEFAULT;
        }
        String str = config.filePath;
        int iValue = config.recordType.value();
        if (channel == null) {
            channel = ZegoPublishChannel.MAIN;
        }
        ZegoExpressEngineJniAPI.startRecordingCapturedDataJni(str, iValue, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startScreenCapture() {
        startScreenCapture(new ZegoScreenCaptureConfig());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startSoundLevelMonitor(int timeInMS) {
        ZegoExpressEngineJniAPI.startSoundLevelMonitorJni(timeInMS, false);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopAudioDataObserver() {
        ZegoExpressEngineJniAPI.stopAudioDataObserver();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopAudioSpectrumMonitor() {
        ZegoExpressEngineJniAPI.stopFrequencySpectrumMonitorJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type) {
        ZegoExpressEngineJniAPI.stopAudioVADStableStateMonitorJni(type.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopAutoMixerTask(ZegoAutoMixerTask task, IZegoMixerStopCallback handler) {
        int iStartOrStopAutoMixerJni = ZegoExpressEngineJniAPI.startOrStopAutoMixerJni(task, false);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sMixerStopResultHandler.put(Integer.valueOf(iStartOrStopAutoMixerJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopDumpData() {
        ZegoExpressEngineJniAPI.stopDumpDataJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopEffectsEnv() {
        ZegoExpressEngineJniAPI.stopEffectsEnvJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopMixerTask(ZegoMixerTask task, IZegoMixerStopCallback handler) {
        int iStopMixerJni = ZegoExpressEngineJniAPI.stopMixerJni(task);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sMixerStopResultHandler.put(Integer.valueOf(iStopMixerJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopNetworkProbe() {
        ZegoExpressEngineJniAPI.stopNetworkProbeJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopNetworkSpeedTest() {
        ZegoExpressEngineJniAPI.stopNetworkSpeedTest();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPerformanceMonitor() {
        ZegoExpressEngineJniAPI.stopPerformanceMonitorJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPlayingStream(String streamID) {
        ZegoExpressEngineJniAPI.stopPlayingStreamJni(streamID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPreview() {
        stopPreview(ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPublishingStream() {
        stopPublishingStream(ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopRecordingCapturedData(ZegoPublishChannel channel) {
        if (channel == null) {
            channel = ZegoPublishChannel.MAIN;
        }
        ZegoExpressEngineJniAPI.stopRecordingCapturedDataJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopScreenCapture() {
        logNotice("stopScreenCapture", "screencapture");
        try {
            Class.forName("im.zego.internal.screencapture.ZegoScreenCaptureManager").getMethod("stopScreenCapture", null).invoke(null, null);
            ZegoExpressEngineJniAPI.handleApiCalledResult("stopScreenCapture", 0);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            ZegoExpressEngineJniAPI.handleApiCalledResult("stopScreenCapture", ZegoExpressErrorCode.ScreenCaptureSdkNoModule);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopSoundLevelMonitor() {
        ZegoExpressEngineJniAPI.stopSoundLevelMonitorJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void switchPlayingStream(String fromStreamID, String toStreamID, ZegoPlayerConfig config) {
        ZegoCDNConfig zegoCDNConfig;
        ZegoResourceType zegoResourceType;
        ZegoResourceType zegoResourceType2;
        ZegoResourceType zegoResourceType3;
        ZegoCustomPlayerResourceConfig zegoCustomPlayerResourceConfig;
        ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode;
        ZegoVideoCodecID zegoVideoCodecID;
        ZegoStreamResourceMode zegoStreamResourceMode;
        if (config == null || (zegoCDNConfig = config.cdnConfig) == null) {
            zegoCDNConfig = null;
        }
        ZegoCDNConfig zegoCDNConfig2 = zegoCDNConfig;
        ZegoStreamResourceMode zegoStreamResourceMode2 = ZegoStreamResourceMode.DEFAULT;
        if (config != null && (zegoStreamResourceMode = config.resourceMode) != null) {
            zegoStreamResourceMode2 = zegoStreamResourceMode;
        }
        ZegoVideoCodecID zegoVideoCodecID2 = ZegoVideoCodecID.UNKNOWN;
        if (config != null && (zegoVideoCodecID = config.videoCodecID) != null) {
            zegoVideoCodecID2 = zegoVideoCodecID;
        }
        ZegoResourceType zegoResourceType4 = ZegoResourceType.RTC;
        if (config == null || (zegoResourceType = config.sourceResourceType) == null) {
            zegoResourceType = zegoResourceType4;
        }
        int i = config != null ? config.codecTemplateID : 0;
        ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode2 = ZegoStreamResourceSwitchMode.DEFAULT;
        if (config != null && (zegoStreamResourceSwitchMode = config.resourceSwitchMode) != null) {
            zegoStreamResourceSwitchMode2 = zegoStreamResourceSwitchMode;
        }
        if (config == null || (zegoCustomPlayerResourceConfig = config.customResourceConfig) == null) {
            zegoResourceType2 = zegoResourceType4;
            zegoResourceType3 = zegoResourceType2;
        } else {
            zegoResourceType4 = zegoCustomPlayerResourceConfig.beforePublish;
            zegoResourceType3 = zegoCustomPlayerResourceConfig.publishing;
            zegoResourceType2 = zegoCustomPlayerResourceConfig.afterPublish;
        }
        ZegoExpressEngineJniAPI.switchPlayingStreamJni(fromStreamID, toStreamID, zegoCDNConfig2, zegoStreamResourceMode2.value(), config != null ? config.roomID : "", zegoVideoCodecID2.value(), zegoResourceType.value(), i, zegoStreamResourceSwitchMode2.value(), zegoResourceType4.value(), zegoResourceType3.value(), zegoResourceType2.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void switchRoom(String fromRoomID, String toRoomID) {
        switchRoom(fromRoomID, toRoomID, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void takePlayStreamSnapshot(String streamID, IZegoPlayerTakeSnapshotCallback callback) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sPlayerTakeSnapshotResultHandler.put(streamID, callback);
        }
        ZegoExpressEngineJniAPI.takePlayStreamSnapshotJni(streamID);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void takePublishStreamSnapshot(IZegoPublisherTakeSnapshotCallback callback) {
        takePublishStreamSnapshot(callback, ZegoPublishChannel.MAIN);
    }

    public void testNetworkConnectivity(IZegoTestNetworkConnectivityCallback callback) {
        int iTestNetworkConnectivityJni = ZegoExpressEngineJniAPI.testNetworkConnectivityJni();
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sTestNetworkConnectivityHandler.put(Integer.valueOf(iTestNetworkConnectivityJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void uninitVideoSuperResolution() {
        ZegoExpressEngineJniAPI.uninitVideoSuperResolutionJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int updatePlayingCanvas(String streamID, ZegoCanvas canvas) {
        if (canvas == null) {
            return ZegoExpressEngineJniAPI.updatePlayingCanvas(streamID, null, ZegoViewMode.ASPECT_FILL.value(), 0);
        }
        ZegoViewMode zegoViewMode = canvas.viewMode;
        return zegoViewMode == null ? ZegoExpressEngineJniAPI.updatePlayingCanvas(streamID, canvas.view, ZegoViewMode.ASPECT_FILL.value(), canvas.backgroundColor) : ZegoExpressEngineJniAPI.updatePlayingCanvas(streamID, canvas.view, zegoViewMode.value(), canvas.backgroundColor);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void updateScreenCaptureConfig(ZegoScreenCaptureConfig config) {
        Boolean boolValueOf = Boolean.valueOf(config.captureVideo);
        Boolean boolValueOf2 = Boolean.valueOf(config.captureAudio);
        ZegoAudioFrameParam zegoAudioFrameParam = config.audioParam;
        logNotice(String.format("updateScreenCaptureConfig. captureVideo:%s, captureAudio:%s, sample_rate:%s, channels:%s", boolValueOf, boolValueOf2, zegoAudioFrameParam.sampleRate, zegoAudioFrameParam.channel), "screencapture");
        try {
            Class<?> cls = Class.forName("im.zego.internal.screencapture.ZegoScreenCaptureManager");
            cls.getMethod("setEventHandler", IZegoScreenCaptureErrorCallback.class).invoke(null, Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{IZegoScreenCaptureErrorCallback.class}, this));
            cls.getMethod("updateScreenCaptureConfig", Boolean.class, Boolean.class, Integer.class, Integer.class).invoke(null, Boolean.valueOf(config.captureVideo), Boolean.valueOf(config.captureAudio), Integer.valueOf(config.audioParam.sampleRate.value()), Integer.valueOf(config.audioParam.channel.value()));
            ZegoExpressEngineJniAPI.handleApiCalledResult("updateScreenCaptureConfig", 0);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            ZegoExpressEngineJniAPI.handleApiCalledResult("updateScreenCaptureConfig", ZegoExpressErrorCode.ScreenCaptureSdkNoModule);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void uploadDumpData() {
        ZegoExpressEngineJniAPI.uploadDumpDataJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void uploadLog() {
        ZegoExpressEngineJniAPI.uploadLogJni();
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void useAudioDevice(String deviceID, ZegoAudioDeviceType deviceType) {
        ZegoExpressEngineJniAPI.useAudioDeviceJni(deviceID, deviceType.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void useFrontCamera(boolean enable) {
        useFrontCamera(enable, ZegoPublishChannel.MAIN);
    }

    public static ZegoExpressEngine createEngine(long appID, String appSign, boolean isTestEnvironment, ZegoScenario scenario, Application application, IZegoEventHandler handler) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            try {
                if (engine != null) {
                    return engine;
                }
                if (!ZegoSdkInfo.VERSION.equals(getVersion())) {
                    throw new RuntimeException("[ZEGO] The version of SDK jar and native shared library (.so) does not match!");
                }
                if (application == null) {
                    throw new RuntimeException("[ZEGO] Android application context not set!");
                }
                if (ZegoExpressEngineJniAPI.engineInitJni(appID, appSign, isTestEnvironment, scenario.value(), application) != 0) {
                    return null;
                }
                mUIHandler = new Handler(Looper.getMainLooper());
                engine = new ZegoExpressEngineInternalImpl();
                mContext = application;
                if (handler != null) {
                    engine.setEventHandler(handler);
                }
                return engine;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setEngineConfig(ZegoEngineConfig engineConfig, Application application) {
        if (engineConfig != null) {
            mEngineConfig = engineConfig;
        } else {
            mEngineConfig = new ZegoEngineConfig();
        }
        StringBuilder sb = new StringBuilder();
        HashMap<String, String> map = mEngineConfig.advancedConfig;
        if (map != null) {
            for (String str : map.keySet()) {
                sb.append(str);
                sb.append("=");
                sb.append(mEngineConfig.advancedConfig.get(str));
                sb.append(";");
            }
        }
        if (!TextUtils.isEmpty(mEngineConfig.soFullPath)) {
            ZegoEngineConfig zegoEngineConfig = mEngineConfig;
            ensureSoLoaded(application, zegoEngineConfig.soFullPath, zegoEngineConfig.enableExtractLibFromAPK);
        }
        ZegoEngineConfig zegoEngineConfig2 = mEngineConfig;
        ZegoLogConfig zegoLogConfig = zegoEngineConfig2.logConfig;
        ZegoExpressEngineJniAPI.setEngineInitConfigToJni(zegoEngineConfig2, zegoLogConfig.logPath, zegoLogConfig.logSize, zegoLogConfig.logCount, sb.toString());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void addPublishCdnUrl(String streamID, String targetURL, int timeout, IZegoPublisherUpdateCdnUrlCallback handler) {
        int iAddPublishCdnUrlJni = ZegoExpressEngineJniAPI.addPublishCdnUrlJni(streamID, targetURL, timeout);
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sPublisherUpdateCDNURLHandler.put(Integer.valueOf(iAddPublishCdnUrlJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableBeautify(int feature, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableBeautifyJni(feature, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCamera(boolean enable) {
        enableCamera(enable, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomAudioIO(boolean enable, ZegoCustomAudioConfig config, ZegoPublishChannel channel) {
        if (config == null) {
            config = new ZegoCustomAudioConfig();
        }
        int iValue = config.sourceType.value();
        if (channel == null) {
            channel = ZegoPublishChannel.MAIN;
        }
        ZegoExpressEngineJniAPI.enableCustomAudioIOJni(enable, iValue, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomVideoCapture(boolean enable, ZegoCustomVideoCaptureConfig config) {
        enableCustomVideoCapture(enable, config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableCustomVideoProcessing(boolean enable, ZegoCustomVideoProcessConfig config, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableCustomVideoProcessingJni(enable, config, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enablePublishDirectToCDN(boolean enable, ZegoCDNConfig config) {
        enablePublishDirectToCDN(enable, config, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableTrafficControl(boolean enable, int property, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableTrafficControlJni(enable, property, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoAudioConfig getAudioConfig(ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.getAudioConfigJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public float getCameraMaxZoomFactor(ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.getCameraMaxZoomFactorJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public SurfaceTexture getCustomVideoProcessOutputSurfaceTexture(int width, int height, ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.getCustomVideoProcessOutputSurfaceTextureJni(width, height, ZegoPublishChannel.MAIN.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public ZegoVideoConfig getVideoConfig() {
        return getVideoConfig(ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void loginRoom(String roomID, ZegoUser user, ZegoRoomConfig config, IZegoRoomLoginCallback callback) {
        if (roomID == null) {
            roomID = "";
        }
        int iLoginRoomWithCallbackJni = ZegoExpressEngineJniAPI.loginRoomWithCallbackJni(user, roomID, config);
        if (callback != null) {
            synchronized (ZegoExpressEngineInternalImpl.class) {
                sRoomLoginResultHandler.put(Integer.valueOf(iLoginRoomWithCallbackJni), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void logoutRoom(String roomID) {
        logoutRoom(roomID, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePublishStreamAudio(boolean mute, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.mutePublishStreamAudioJni(mute, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void mutePublishStreamVideo(boolean mute, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.mutePublishStreamVideoJni(mute, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureRawData(ByteBuffer data, int dataLength, ZegoVideoFrameParam params, long referenceTimeMillisecond, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendCustomVideoCaptureRawDataJni(data, dataLength, params.format.value(), params.strides, params.width, params.height, referenceTimeMillisecond, channel.value(), params.rotation);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureTextureData(int textureID, int width, int height, double referenceTimeMillisecond, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendCustomVideoCaptureTextureDataJni(textureID, width, height, referenceTimeMillisecond, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, ZegoPublishChannel channel) {
        sendCustomVideoProcessedTextureData(textureID, width, height, referenceTimeMillisecond, ZegoProcessedDataUsageType.BOTH, channel);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendSEI(byte[] data, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendSEIJni(data, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAppOrientation(ZegoOrientation orientation, ZegoPublishChannel channel) {
        if (orientation == null) {
            ZegoExpressEngineJniAPI.setAppOrientationJni(ZegoOrientation.ORIENTATION_0.value(), channel.value());
        } else {
            ZegoExpressEngineJniAPI.setAppOrientationJni(orientation.value(), channel.value());
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioConfig(ZegoAudioConfig config, ZegoPublishChannel publishChannel) {
        if (config != null) {
            ZegoExpressEngineJniAPI.setAudioConfigJni(config.bitrate, config.channel.value(), config.codecID.value(), publishChannel.value());
        } else {
            ZegoExpressEngineJniAPI.setAudioConfigJni(-1, -1, -1, -1);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setAudioMixingVolume(int volume) {
        ZegoExpressEngineJniAPI.setAudioMixingVolumeJni(volume);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setAudioSource(ZegoAudioSourceType source, ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.setAudioSourceJni(source.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setBeautifyOption(ZegoBeautifyOption option, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setBeautifyOptionJni(option, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraExposureCompensation(float value, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraExposureCompensationJni(value, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCameraZoomFactor(float factor, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCameraZoomFactorJni(factor, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureFillMode(ZegoViewMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCustomVideoCaptureFillModeJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setCustomVideoCaptureFlipMode(ZegoVideoFlipMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setCustomVideoCaptureFlipModeJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setMinVideoBitrateForTrafficControl(int bitrate, ZegoTrafficControlMinVideoBitrateMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setMinVideoBitrateForTrafficControlJni(bitrate, mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPublishStreamEncryptionKey(String key, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setPublishStreamEncryptionKeyJni(key, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setPublishWatermark(ZegoWatermark watermark, boolean isPreviewVisible, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setPublishWatermarkJni(watermark, isPreviewVisible, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setStreamExtraInfo(String extraInfo, ZegoPublishChannel channel, IZegoPublisherSetStreamExtraInfoCallback handler) {
        int streamExtraInfoJni = ZegoExpressEngineJniAPI.setStreamExtraInfoJni(extraInfo, channel.value());
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sPublisherUpdateStreamExtraInfoHandler.put(Integer.valueOf(streamExtraInfoJni), handler);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setTrafficControlFocusOn(ZegoTrafficControlFocusOnMode mode, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.setTrafficControlFocusOnJni(mode.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVideoConfig(ZegoVideoConfig videoConfig, ZegoPublishChannel channel) {
        ZegoVideoCodecID zegoVideoCodecID;
        ZegoVideoCodecID zegoVideoCodecID2 = ZegoVideoCodecID.DEFAULT;
        if (videoConfig != null && (zegoVideoCodecID = videoConfig.codecID) != null) {
            zegoVideoCodecID2 = zegoVideoCodecID;
        }
        ZegoExpressEngineJniAPI.setVideoConfigJni(videoConfig, channel.value(), zegoVideoCodecID2.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void setVideoMirrorMode(ZegoVideoMirrorMode mirrorMode, ZegoPublishChannel channel) {
        if (mirrorMode == null) {
            ZegoExpressEngineJniAPI.ZegoVideoMirrorModeJni(ZegoVideoMirrorMode.ONLY_PREVIEW_MIRROR.value(), channel.value());
        } else {
            ZegoExpressEngineJniAPI.ZegoVideoMirrorModeJni(mirrorMode.value(), channel.value());
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setVideoSource(ZegoVideoSourceType source, int instanceID) {
        return setVideoSource(source, instanceID, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAudioSpectrumMonitor(int timeInMS) {
        ZegoExpressEngineJniAPI.startFrequencySpectrumMonitorJni(timeInMS);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type, int millisecond) {
        ZegoExpressEngineJniAPI.startAudioVADStableStateMonitorJni(type.value(), millisecond);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startNetworkSpeedTest(ZegoNetworkSpeedTestConfig config, int interval) {
        ZegoExpressEngineJniAPI.startNetworkSpeedTest(config, interval);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStream(String streamID, ZegoCanvas canvas, ZegoPlayerConfig config) {
        ZegoResourceType zegoResourceType;
        int[] iArr;
        int i;
        ZegoResourceType zegoResourceType2;
        ZegoResourceType zegoResourceType3;
        ZegoCustomPlayerResourceConfig zegoCustomPlayerResourceConfig;
        ZegoStreamResourceType zegoStreamResourceType;
        ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode;
        ZegoVideoCodecID zegoVideoCodecID;
        ZegoStreamResourceMode zegoStreamResourceMode;
        ZegoCDNConfig zegoCDNConfig;
        ZegoCDNConfig zegoCDNConfig2 = (config == null || (zegoCDNConfig = config.cdnConfig) == null) ? null : zegoCDNConfig;
        ZegoStreamResourceMode zegoStreamResourceMode2 = ZegoStreamResourceMode.DEFAULT;
        if (config != null && (zegoStreamResourceMode = config.resourceMode) != null) {
            zegoStreamResourceMode2 = zegoStreamResourceMode;
        }
        ZegoVideoCodecID zegoVideoCodecID2 = ZegoVideoCodecID.UNKNOWN;
        if (config != null && (zegoVideoCodecID = config.videoCodecID) != null) {
            zegoVideoCodecID2 = zegoVideoCodecID;
        }
        ZegoResourceType zegoResourceType4 = ZegoResourceType.RTC;
        if (config == null || (zegoResourceType = config.sourceResourceType) == null) {
            zegoResourceType = zegoResourceType4;
        }
        int i2 = config != null ? config.codecTemplateID : 0;
        ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode2 = ZegoStreamResourceSwitchMode.DEFAULT;
        if (config != null && (zegoStreamResourceSwitchMode = config.resourceSwitchMode) != null) {
            zegoStreamResourceSwitchMode2 = zegoStreamResourceSwitchMode;
        }
        ZegoStreamResourceType zegoStreamResourceType2 = ZegoStreamResourceType.DEFAULT;
        if (config != null && (zegoStreamResourceType = config.resourceWhenStopPublish) != null) {
            zegoStreamResourceType2 = zegoStreamResourceType;
        }
        if (config != null) {
            i = config.adaptiveSwitch;
            iArr = config.adaptiveTemplateIDList;
        } else {
            iArr = null;
            i = 0;
        }
        if (config == null || (zegoCustomPlayerResourceConfig = config.customResourceConfig) == null) {
            zegoResourceType2 = zegoResourceType4;
            zegoResourceType3 = zegoResourceType2;
        } else {
            zegoResourceType4 = zegoCustomPlayerResourceConfig.beforePublish;
            zegoResourceType3 = zegoCustomPlayerResourceConfig.publishing;
            zegoResourceType2 = zegoCustomPlayerResourceConfig.afterPublish;
        }
        if (canvas == null) {
            ZegoExpressEngineJniAPI.startPlayingStreamJni(streamID, null, 0, 0, zegoCDNConfig2, zegoStreamResourceMode2.value(), config != null ? config.roomID : "", zegoVideoCodecID2.value(), zegoResourceType.value(), i2, false, zegoStreamResourceSwitchMode2.value(), zegoStreamResourceType2.value(), i, iArr, zegoResourceType4.value(), zegoResourceType3.value(), zegoResourceType2.value());
            return;
        }
        Object obj = canvas.view;
        ZegoViewMode zegoViewMode = canvas.viewMode;
        if (zegoViewMode == null) {
            zegoViewMode = ZegoViewMode.ASPECT_FIT;
        }
        ZegoExpressEngineJniAPI.startPlayingStreamJni(streamID, obj, zegoViewMode.value(), canvas.backgroundColor, zegoCDNConfig2, zegoStreamResourceMode2.value(), config != null ? config.roomID : "", zegoVideoCodecID2.value(), zegoResourceType.value(), i2, canvas.alphaBlend, zegoStreamResourceSwitchMode2.value(), zegoStreamResourceType2.value(), i, iArr, zegoResourceType4.value(), zegoResourceType3.value(), zegoResourceType2.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPublishingStream(String streamID, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.startPublishingStreamJni(streamID, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startScreenCapture(ZegoScreenCaptureConfig config) {
        Boolean boolValueOf = Boolean.valueOf(config.captureVideo);
        Boolean boolValueOf2 = Boolean.valueOf(config.captureAudio);
        ZegoAudioFrameParam zegoAudioFrameParam = config.audioParam;
        logNotice(String.format("startScreenCapture. captureVideo:%s, captureAudio:%s, sample_rate:%s, channels:%s", boolValueOf, boolValueOf2, zegoAudioFrameParam.sampleRate, zegoAudioFrameParam.channel), "screencapture");
        try {
            Class<?> cls = Class.forName("im.zego.internal.screencapture.ZegoScreenCaptureManager");
            cls.getMethod("setEventHandler", IZegoScreenCaptureErrorCallback.class).invoke(null, Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{IZegoScreenCaptureErrorCallback.class}, this));
            cls.getMethod("startScreenCapture", Context.class, Boolean.class, Boolean.class, Integer.class, Integer.class).invoke(null, mContext, Boolean.valueOf(config.captureVideo), Boolean.valueOf(config.captureAudio), Integer.valueOf(config.audioParam.sampleRate.value()), Integer.valueOf(config.audioParam.channel.value()));
            ZegoExpressEngineJniAPI.handleApiCalledResult("startScreenCapture", 0);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            ZegoExpressEngineJniAPI.handleApiCalledResult("startScreenCapture", ZegoExpressErrorCode.ScreenCaptureSdkNoModule);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startSoundLevelMonitor() {
        ZegoExpressEngineJniAPI.startSoundLevelMonitorJni(100, false);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPreview(ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.stopPreviewJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void stopPublishingStream(ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.stopPublishingStreamJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void switchRoom(String fromRoomID, String toRoomID, ZegoRoomConfig config) {
        ZegoExpressEngineJniAPI.switchRoomJni(fromRoomID, toRoomID, config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void takePublishStreamSnapshot(IZegoPublisherTakeSnapshotCallback callback, ZegoPublishChannel channel) {
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sPublisherTakeSnapshotResultHandler.put(Integer.valueOf(channel.value()), callback);
        }
        ZegoExpressEngineJniAPI.takePublishStreamSnapshotJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void uploadLog(IZegoUploadLogResultCallback callback) {
        int iUploadLogJni = ZegoExpressEngineJniAPI.uploadLogJni();
        synchronized (ZegoExpressEngineInternalImpl.class) {
            sUploadLogResultHandler.put(Integer.valueOf(iUploadLogJni), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void useFrontCamera(boolean enable, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.useFrontCameraJni(enable, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int isVideoDecoderSupported(ZegoVideoCodecID codecID, ZegoVideoCodecBackend codecBackend) {
        return ZegoExpressEngineJniAPI.isVideoDecoderSupportedJni(codecID.value(), codecBackend.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int isVideoEncoderSupported(ZegoVideoCodecID codecID, ZegoVideoCodecBackend codecBackend) {
        return ZegoExpressEngineJniAPI.isVideoEncoderSupportedJni(codecID.value(), codecBackend.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void logoutRoom(IZegoRoomLogoutCallback callback) {
        int iLogoutAllRoomWithCallbackJni = ZegoExpressEngineJniAPI.logoutAllRoomWithCallbackJni();
        if (callback != null) {
            synchronized (ZegoExpressEngineInternalImpl.class) {
                sRoomLogoutResultHandler.put(Integer.valueOf(iLogoutAllRoomWithCallbackJni), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, ZegoProcessedDataUsageType usage, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.sendCustomVideoProcessedTextureDataJni(textureID, width, height, referenceTimeMillisecond, usage.value(), channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setAudioSource(ZegoAudioSourceType source, ZegoAudioSourceMixConfig config) {
        return ZegoExpressEngineJniAPI.setAudioSourceWithConfigJni(source.value(), config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setVideoSource(ZegoVideoSourceType source, ZegoPublishChannel channel) {
        return setVideoSource(source, 0, channel);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPublishingStream(String streamID, ZegoPublisherConfig config, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.startPublishingStreamWithConfigJni(streamID, channel.value(), config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startSoundLevelMonitor(ZegoSoundLevelConfig config) {
        ZegoExpressEngineJniAPI.startSoundLevelMonitorJni(config.millisecond, config.enableVAD);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void enableVideoObjectSegmentation(boolean enable, ZegoObjectSegmentationConfig config, ZegoPublishChannel channel) {
        ZegoExpressEngineJniAPI.enableVideoObjectSegmentationWithConfigJni(enable, config, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public SurfaceTexture getCustomVideoCaptureSurfaceTexture(ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.getCustomVideoCaptureSurfaceTextureJni(channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public int setVideoSource(ZegoVideoSourceType source, int instanceID, ZegoPublishChannel channel) {
        return ZegoExpressEngineJniAPI.setVideoSourceJni(source.value(), instanceID, channel.value());
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomVideoCaptureEncodedData(ByteBuffer data, int dataLength, ZegoVideoEncodedFrameParam params, long referenceTimeMillisecond) {
        sendCustomVideoCaptureEncodedData(data, dataLength, params, referenceTimeMillisecond, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void sendCustomAudioCapturePCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param) {
        sendCustomAudioCapturePCMData(data, dataLength, param, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void loginRoom(String roomID, ZegoUser user, ZegoRoomConfig config) {
        loginRoom(roomID, user, config, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void logoutRoom(String roomID, IZegoRoomLogoutCallback callback) {
        int iLogoutRoomWithCallbackJni = ZegoExpressEngineJniAPI.logoutRoomWithCallbackJni(roomID);
        if (callback != null) {
            synchronized (ZegoExpressEngineInternalImpl.class) {
                sRoomLogoutResultHandler.put(Integer.valueOf(iLogoutRoomWithCallbackJni), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStreamInScene(String streamID, ZegoScenePlayerConfig config) {
        startPlayingStreamInScene(streamID, null, config);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPreview() {
        startPreview(null, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPreview(ZegoCanvas canvas) {
        startPreview(canvas, ZegoPublishChannel.MAIN);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStream(String streamID) {
        startPlayingStream(streamID, null, null);
    }

    @Override // im.zego.zegoexpress.ZegoExpressEngine
    public void startPlayingStream(String streamID, ZegoPlayerConfig config) {
        startPlayingStream(streamID, null, config);
    }
}
