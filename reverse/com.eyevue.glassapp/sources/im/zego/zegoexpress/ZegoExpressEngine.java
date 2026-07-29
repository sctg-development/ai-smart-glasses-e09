package im.zego.zegoexpress;

import android.app.Application;
import android.graphics.SurfaceTexture;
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
import im.zego.zegoexpress.constants.ZegoReverbPreset;
import im.zego.zegoexpress.constants.ZegoRoomMode;
import im.zego.zegoexpress.constants.ZegoRoomStreamListType;
import im.zego.zegoexpress.constants.ZegoScenario;
import im.zego.zegoexpress.constants.ZegoStreamAlignmentMode;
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
import im.zego.zegoexpress.internal.ZegoExpressEngineInternalImpl;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoExpressEngine {
    public static ZegoExpressEngine createEngine(ZegoEngineProfile profile, IZegoEventHandler eventHandler) {
        return ZegoExpressEngineInternalImpl.createEngine(profile, eventHandler);
    }

    public static void destroyEngine(IZegoDestroyCompletionCallback callback) {
        ZegoExpressEngineInternalImpl.destroyEngine(callback);
    }

    public static ZegoExpressEngine getEngine() {
        return ZegoExpressEngineInternalImpl.getEngine();
    }

    public static String getVersion() {
        return ZegoExpressEngineInternalImpl.getVersion();
    }

    public static boolean isFeatureSupported(ZegoFeatureType featureType) {
        return ZegoExpressEngineInternalImpl.isFeatureSupported(featureType);
    }

    public static void setApiCalledCallback(IZegoApiCalledEventHandler callback) {
        ZegoExpressEngineInternalImpl.setApiCalledCallback(callback);
    }

    public static void setCloudProxyConfig(ArrayList<ZegoProxyInfo> proxyList, String token, boolean enable) {
        ZegoExpressEngineInternalImpl.setCloudProxyConfig(proxyList, token, enable);
    }

    public static void setEngineConfig(ZegoEngineConfig config) {
        ZegoExpressEngineInternalImpl.setEngineConfig(config);
    }

    public static void setGeoFence(ZegoGeoFenceType type, List<Integer> areaList) {
        ZegoExpressEngineInternalImpl.setGeoFence(type, areaList);
    }

    public static void setLicense(String license) {
        ZegoExpressEngineInternalImpl.setLicense(license);
    }

    public static void setLocalProxyConfig(ArrayList<ZegoProxyInfo> proxyList, boolean enable) {
        ZegoExpressEngineInternalImpl.setLocalProxyConfig(proxyList, enable);
    }

    public static void setLogConfig(ZegoLogConfig config) {
        ZegoExpressEngineInternalImpl.setLogConfig(config);
    }

    public static void setRoomMode(ZegoRoomMode mode) {
        ZegoExpressEngineInternalImpl.setRoomMode(mode);
    }

    public static void submitLog() {
        ZegoExpressEngineInternalImpl.submitLog();
    }

    public abstract void addPublishCdnUrl(String streamID, String targetURL, int timeout, IZegoPublisherUpdateCdnUrlCallback callback);

    public abstract void addPublishCdnUrl(String streamID, String targetURL, IZegoPublisherUpdateCdnUrlCallback callback);

    public abstract String callExperimentalAPI(String params);

    public abstract ZegoAIVoiceChanger createAIVoiceChanger();

    public abstract ZegoAudioEffectPlayer createAudioEffectPlayer();

    public abstract ZegoAudioVADClient createAudioVADClient();

    public abstract ZegoCopyrightedMusic createCopyrightedMusic();

    public abstract ZegoMediaDataPublisher createMediaDataPublisher(ZegoMediaDataPublisherConfig config);

    public abstract ZegoMediaPlayer createMediaPlayer();

    public abstract ZegoRangeAudio createRangeAudio();

    public abstract ZegoRangeScene createRangeScene();

    public abstract ZegoRealTimeSequentialDataManager createRealTimeSequentialDataManager(String roomID);

    public abstract void destroyAIVoiceChanger(ZegoAIVoiceChanger aiVoiceChanger);

    public abstract void destroyAudioEffectPlayer(ZegoAudioEffectPlayer audioEffectPlayer);

    public abstract void destroyAudioVADClient(ZegoAudioVADClient client);

    public abstract void destroyCopyrightedMusic(ZegoCopyrightedMusic copyrightedMusic);

    public abstract void destroyMediaDataPublisher(ZegoMediaDataPublisher mediaDataPublisher);

    public abstract void destroyMediaPlayer(ZegoMediaPlayer mediaPlayer);

    public abstract void destroyRangeAudio(ZegoRangeAudio rangeAudio);

    public abstract void destroyRangeScene(ZegoRangeScene rangeScene);

    public abstract void destroyRealTimeSequentialDataManager(ZegoRealTimeSequentialDataManager manager);

    public abstract void enableAEC(boolean enable);

    public abstract void enableAGC(boolean enable);

    public abstract void enableANS(boolean enable);

    public abstract void enableAlignedAudioAuxData(boolean enable, ZegoAudioFrameParam param);

    public abstract void enableAlphaChannelVideoEncoder(boolean enable, ZegoAlphaLayoutType alphaLayout, ZegoPublishChannel channel);

    public abstract void enableAudioCaptureDevice(boolean enable);

    public abstract void enableAudioMixing(boolean enable);

    @Deprecated
    public abstract void enableBeautify(int featureBitmask);

    @Deprecated
    public abstract void enableBeautify(int featureBitmask, ZegoPublishChannel channel);

    public abstract void enableBeforeAudioPrepAudioData(boolean enable, ZegoAudioFrameParam param);

    public abstract void enableCamera(boolean enable);

    public abstract void enableCamera(boolean enable, ZegoPublishChannel channel);

    public abstract void enableCameraAdaptiveFPS(boolean enable, int minFPS, int maxFPS, ZegoPublishChannel channel);

    public abstract void enableCapturedVideoCustomVideoRender(boolean enable, ZegoPublishChannel channel);

    public abstract void enableCheckPoc(boolean enable);

    public abstract void enableColorEnhancement(boolean enable, ZegoColorEnhancementParams params, ZegoPublishChannel channel);

    public abstract void enableCustomAudioCaptureProcessing(boolean enable, ZegoCustomAudioProcessConfig config);

    public abstract void enableCustomAudioCaptureProcessingAfterHeadphoneMonitor(boolean enable, ZegoCustomAudioProcessConfig config);

    public abstract void enableCustomAudioIO(boolean enable, ZegoCustomAudioConfig config);

    public abstract void enableCustomAudioIO(boolean enable, ZegoCustomAudioConfig config, ZegoPublishChannel channel);

    public abstract void enableCustomAudioPlaybackProcessing(boolean enable, ZegoCustomAudioProcessConfig config);

    public abstract void enableCustomAudioRemoteProcessing(boolean enable, ZegoCustomAudioProcessConfig config);

    public abstract void enableCustomVideoCapture(boolean enable, ZegoCustomVideoCaptureConfig config);

    public abstract void enableCustomVideoCapture(boolean enable, ZegoCustomVideoCaptureConfig config, ZegoPublishChannel channel);

    public abstract void enableCustomVideoProcessing(boolean enable, ZegoCustomVideoProcessConfig config);

    public abstract void enableCustomVideoProcessing(boolean enable, ZegoCustomVideoProcessConfig config, ZegoPublishChannel channel);

    public abstract void enableCustomVideoRender(boolean enable, ZegoCustomVideoRenderConfig config);

    public abstract void enableDebugAssistant(boolean enable);

    public abstract void enableEffectsBeauty(boolean enable);

    public abstract void enableH265EncodeFallback(boolean enable);

    public abstract void enableHardwareDecoder(boolean enable);

    public abstract void enableHardwareEncoder(boolean enable);

    public abstract void enableHeadphoneAEC(boolean enable);

    public abstract void enableHeadphoneMonitor(boolean enable);

    public abstract void enableMixEnginePlayout(boolean enable);

    public abstract void enablePlayStreamVirtualStereo(boolean enable, int angle, String streamID);

    public abstract void enablePublishDirectToCDN(boolean enable, ZegoCDNConfig config);

    public abstract void enablePublishDirectToCDN(boolean enable, ZegoCDNConfig config, ZegoPublishChannel channel);

    public abstract void enableRemoteVideoCustomVideoRender(boolean enable, String streamID);

    public abstract void enableSpeechEnhance(boolean enable, int level);

    public abstract void enableTrafficControl(boolean enable, int property);

    public abstract void enableTrafficControl(boolean enable, int property, ZegoPublishChannel channel);

    public abstract void enableTransientANS(boolean enable);

    public abstract void enableVideoObjectSegmentation(boolean enable, ZegoObjectSegmentationType type, ZegoPublishChannel channel);

    public abstract void enableVideoObjectSegmentation(boolean enable, ZegoObjectSegmentationConfig config, ZegoPublishChannel channel);

    public abstract void enableVideoSuperResolution(String streamID, boolean enable);

    public abstract void enableVirtualStereo(boolean enable, int angle);

    public abstract void fetchCustomAudioRenderPCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param);

    public abstract ZegoAudioConfig getAudioConfig();

    public abstract ZegoAudioConfig getAudioConfig(ZegoPublishChannel channel);

    public abstract ZegoAudioRoute getAudioRouteType();

    public abstract float getCameraMaxZoomFactor();

    public abstract float getCameraMaxZoomFactor(ZegoPublishChannel channel);

    public abstract SurfaceTexture getCustomVideoCaptureSurfaceTexture();

    public abstract SurfaceTexture getCustomVideoCaptureSurfaceTexture(ZegoPublishChannel channel);

    public abstract SurfaceTexture getCustomVideoProcessOutputSurfaceTexture(int width, int height);

    public abstract SurfaceTexture getCustomVideoProcessOutputSurfaceTexture(int width, int height, ZegoPublishChannel channel);

    public abstract ZegoNetworkTimeInfo getNetworkTimeInfo();

    public abstract ZegoRoomStreamList getRoomStreamList(String roomID, ZegoRoomStreamListType streamListType);

    public abstract ZegoVideoConfig getVideoConfig();

    public abstract ZegoVideoConfig getVideoConfig(ZegoPublishChannel channel);

    public abstract void initVideoSuperResolution();

    public abstract boolean isAIVoiceChangerSupported();

    public abstract boolean isCameraFocusSupported(ZegoPublishChannel channel);

    public abstract boolean isMicrophoneMuted();

    public abstract boolean isSpeakerMuted();

    public abstract int isVideoDecoderSupported(ZegoVideoCodecID codecID, ZegoVideoCodecBackend codecBackend);

    public abstract boolean isVideoDecoderSupported(ZegoVideoCodecID codecID);

    public abstract int isVideoEncoderSupported(ZegoVideoCodecID codecID, ZegoVideoCodecBackend codecBackend);

    public abstract boolean isVideoEncoderSupported(ZegoVideoCodecID codecID);

    public abstract void loginRoom(String roomID, ZegoUser user);

    public abstract void loginRoom(String roomID, ZegoUser user, ZegoRoomConfig config);

    public abstract void loginRoom(String roomID, ZegoUser user, ZegoRoomConfig config, IZegoRoomLoginCallback callback);

    public abstract void logoutRoom();

    public abstract void logoutRoom(IZegoRoomLogoutCallback callback);

    public abstract void logoutRoom(String roomID);

    public abstract void logoutRoom(String roomID, IZegoRoomLogoutCallback callback);

    public abstract void muteAllPlayAudioStreams(boolean mute);

    public abstract void muteAllPlayStreamAudio(boolean mute);

    public abstract void muteAllPlayStreamVideo(boolean mute);

    public abstract void muteAllPlayVideoStreams(boolean mute);

    public abstract void muteLocalAudioMixing(boolean mute);

    public abstract void muteMicrophone(boolean mute);

    public abstract void mutePlayStreamAudio(String streamID, boolean mute);

    public abstract void mutePlayStreamVideo(String streamID, boolean mute);

    public abstract void mutePublishStreamAudio(boolean mute);

    public abstract void mutePublishStreamAudio(boolean mute, ZegoPublishChannel channel);

    public abstract void mutePublishStreamVideo(boolean mute);

    public abstract void mutePublishStreamVideo(boolean mute, ZegoPublishChannel channel);

    public abstract void muteSpeaker(boolean mute);

    public abstract void removeDumpData();

    public abstract void removePublishCdnUrl(String streamID, String targetURL, IZegoPublisherUpdateCdnUrlCallback callback);

    public abstract void renewToken(String roomID, String token);

    public abstract void resetCustomVideoCaptureTextureContext(ZegoPublishChannel channel);

    public abstract void sendAudioSideInfo(byte[] data, double timeStampMs, ZegoPublishChannel channel);

    public abstract void sendBarrageMessage(String roomID, String message, IZegoIMSendBarrageMessageCallback callback);

    public abstract void sendBroadcastMessage(String roomID, String message, IZegoIMSendBroadcastMessageCallback callback);

    public abstract void sendCustomAudioCaptureAACData(ByteBuffer data, int dataLength, int configLength, long referenceTimeMillisecond, int samples, ZegoAudioFrameParam param, ZegoPublishChannel channel);

    public abstract void sendCustomAudioCapturePCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param);

    public abstract void sendCustomAudioCapturePCMData(ByteBuffer data, int dataLength, ZegoAudioFrameParam param, ZegoPublishChannel channel);

    public abstract void sendCustomCommand(String roomID, String command, ArrayList<ZegoUser> toUserList, IZegoIMSendCustomCommandCallback callback);

    public abstract void sendCustomVideoCaptureEncodedData(ByteBuffer data, int dataLength, ZegoVideoEncodedFrameParam params, long referenceTimeMillisecond);

    public abstract void sendCustomVideoCaptureEncodedData(ByteBuffer data, int dataLength, ZegoVideoEncodedFrameParam params, long referenceTimeMillisecond, ZegoPublishChannel channel);

    public abstract void sendCustomVideoCaptureRawData(ByteBuffer data, int dataLength, ZegoVideoFrameParam params, long referenceTimeMillisecond);

    public abstract void sendCustomVideoCaptureRawData(ByteBuffer data, int dataLength, ZegoVideoFrameParam params, long referenceTimeMillisecond, ZegoPublishChannel channel);

    public abstract void sendCustomVideoCaptureTextureData(int textureID, int width, int height, double referenceTimeMillisecond);

    public abstract void sendCustomVideoCaptureTextureData(int textureID, int width, int height, double referenceTimeMillisecond, ZegoPublishChannel channel);

    public abstract void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond);

    public abstract void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, ZegoProcessedDataUsageType usage, ZegoPublishChannel channel);

    public abstract void sendCustomVideoProcessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, ZegoPublishChannel channel);

    public abstract void sendSEI(byte[] data);

    public abstract void sendSEI(byte[] data, ZegoPublishChannel channel);

    public abstract void sendSEISyncWithCustomVideo(byte[] data, long timeStampNs, ZegoPublishChannel channel);

    public abstract void sendTransparentMessage(String roomID, ZegoRoomSendTransparentMessage message, IZegoRoomSendTransparentMessageCallback callback);

    public abstract void setAECMode(ZegoAECMode mode);

    public abstract void setANSMode(ZegoANSMode mode);

    public abstract void setAllPlayStreamVolume(int volume);

    public abstract void setAppOrientation(ZegoOrientation orientation);

    public abstract void setAppOrientation(ZegoOrientation orientation, ZegoPublishChannel channel);

    public abstract void setAppOrientationMode(ZegoOrientationMode mode);

    public abstract void setAudioCaptureStereoMode(ZegoAudioCaptureStereoMode mode);

    public abstract void setAudioConfig(ZegoAudioConfig config);

    public abstract void setAudioConfig(ZegoAudioConfig config, ZegoPublishChannel channel);

    public abstract void setAudioDataHandler(IZegoAudioDataHandler handler);

    public abstract void setAudioDeviceMode(ZegoAudioDeviceMode deviceMode);

    public abstract void setAudioEqualizerGain(int bandIndex, float bandGain);

    public abstract void setAudioMixingHandler(IZegoAudioMixingHandler handler);

    public abstract void setAudioMixingVolume(int volume);

    public abstract void setAudioMixingVolume(int volume, ZegoVolumeType type);

    public abstract void setAudioRouteToSpeaker(boolean defaultToSpeaker);

    public abstract int setAudioSource(ZegoAudioSourceType source);

    public abstract int setAudioSource(ZegoAudioSourceType source, ZegoPublishChannel channel);

    public abstract int setAudioSource(ZegoAudioSourceType source, ZegoAudioSourceMixConfig config);

    @Deprecated
    public abstract void setBeautifyOption(ZegoBeautifyOption option);

    @Deprecated
    public abstract void setBeautifyOption(ZegoBeautifyOption option, ZegoPublishChannel channel);

    public abstract void setCameraExposureCompensation(float value);

    public abstract void setCameraExposureCompensation(float value, ZegoPublishChannel channel);

    public abstract void setCameraExposureMode(ZegoCameraExposureMode mode, ZegoPublishChannel channel);

    public abstract void setCameraExposurePointInPreview(float x, float y, ZegoPublishChannel channel);

    public abstract void setCameraFocusMode(ZegoCameraFocusMode mode, ZegoPublishChannel channel);

    public abstract void setCameraFocusPointInPreview(float x, float y, ZegoPublishChannel channel);

    public abstract void setCameraStabilizationMode(int mode, ZegoPublishChannel channel);

    public abstract void setCameraZoomFactor(float factor);

    public abstract void setCameraZoomFactor(float factor, ZegoPublishChannel channel);

    public abstract void setCapturePipelineScaleMode(ZegoCapturePipelineScaleMode mode);

    public abstract void setCaptureVolume(int volume);

    public abstract void setCustomAudioProcessHandler(IZegoCustomAudioProcessHandler handler);

    public abstract void setCustomVideoCaptureDeviceState(boolean isEnable, ZegoRemoteDeviceState state, ZegoPublishChannel channel);

    public abstract void setCustomVideoCaptureFillMode(ZegoViewMode mode);

    public abstract void setCustomVideoCaptureFillMode(ZegoViewMode mode, ZegoPublishChannel channel);

    public abstract void setCustomVideoCaptureFlipMode(ZegoVideoFlipMode mode);

    public abstract void setCustomVideoCaptureFlipMode(ZegoVideoFlipMode mode, ZegoPublishChannel channel);

    public abstract void setCustomVideoCaptureHandler(IZegoCustomVideoCaptureHandler handler);

    public abstract void setCustomVideoCaptureRegionOfInterest(ArrayList<ZegoRoiRect> rectList, ZegoPublishChannel channel);

    public abstract void setCustomVideoCaptureRotation(int rotation, ZegoPublishChannel channel);

    public abstract void setCustomVideoCaptureTransformMatrix(float[] matrix, ZegoPublishChannel channel);

    public abstract void setCustomVideoProcessHandler(IZegoCustomVideoProcessHandler handler);

    public abstract void setCustomVideoRenderHandler(IZegoCustomVideoRenderHandler handler);

    public abstract void setDataRecordEventHandler(IZegoDataRecordEventHandler eventHandler);

    public abstract void setDummyCaptureImagePath(String filePath, ZegoPublishChannel channel);

    public abstract void setEffectsBeautyParam(ZegoEffectsBeautyParam param);

    public abstract void setElectronicEffects(boolean enable, ZegoElectronicEffectsMode mode, int tonal);

    public abstract void setEventHandler(IZegoEventHandler eventHandler);

    public abstract void setHeadphoneMonitorVolume(int volume);

    public abstract void setLowlightEnhancement(ZegoLowlightEnhancementMode mode, ZegoPublishChannel channel);

    public abstract void setMinVideoBitrateForTrafficControl(int bitrate, ZegoTrafficControlMinVideoBitrateMode mode);

    public abstract void setMinVideoBitrateForTrafficControl(int bitrate, ZegoTrafficControlMinVideoBitrateMode mode, ZegoPublishChannel channel);

    public abstract void setMinVideoFpsForTrafficControl(int fps, ZegoPublishChannel channel);

    public abstract void setMinVideoResolutionForTrafficControl(int width, int height, ZegoPublishChannel channel);

    public abstract void setPlayStreamBufferIntervalRange(String streamID, int minBufferInterval, int maxBufferInterval);

    public abstract void setPlayStreamCrossAppInfo(String streamID, ZegoCrossAppInfo info);

    public abstract void setPlayStreamDecryptionKey(String streamID, String key);

    public abstract void setPlayStreamFocusOn(String streamID);

    public abstract void setPlayStreamVideoType(String streamID, ZegoVideoStreamType streamType);

    public abstract void setPlayStreamsAlignmentProperty(ZegoStreamAlignmentMode mode);

    public abstract void setPlayVolume(String streamID, int volume);

    public abstract void setPublishDualStreamConfig(ArrayList<ZegoPublishDualStreamConfig> configList, ZegoPublishChannel channel);

    public abstract void setPublishStreamEncryptionKey(String key);

    public abstract void setPublishStreamEncryptionKey(String key, ZegoPublishChannel channel);

    public abstract void setPublishWatermark(ZegoWatermark watermark, boolean isPreviewVisible);

    public abstract void setPublishWatermark(ZegoWatermark watermark, boolean isPreviewVisible, ZegoPublishChannel channel);

    public abstract void setReverbAdvancedParam(ZegoReverbAdvancedParam param);

    public abstract void setReverbEchoParam(ZegoReverbEchoParam param);

    public abstract void setReverbPreset(ZegoReverbPreset preset);

    public abstract void setRoomExtraInfo(String roomID, String key, String value, IZegoRoomSetRoomExtraInfoCallback callback);

    public abstract void setRoomScenario(ZegoScenario scenario);

    public abstract void setSEIConfig(ZegoSEIConfig config);

    public abstract void setStreamAlignmentProperty(int alignment, ZegoPublishChannel channel);

    public abstract void setStreamExtraInfo(String extraInfo, IZegoPublisherSetStreamExtraInfoCallback callback);

    public abstract void setStreamExtraInfo(String extraInfo, ZegoPublishChannel channel, IZegoPublisherSetStreamExtraInfoCallback callback);

    public abstract void setTrafficControlFocusOn(ZegoTrafficControlFocusOnMode mode);

    public abstract void setTrafficControlFocusOn(ZegoTrafficControlFocusOnMode mode, ZegoPublishChannel channel);

    public abstract void setVideoConfig(ZegoVideoConfig config);

    public abstract void setVideoConfig(ZegoVideoConfig config, ZegoPublishChannel channel);

    public abstract void setVideoDenoiseParams(ZegoVideoDenoiseParams params, ZegoPublishChannel channel);

    public abstract void setVideoMirrorMode(ZegoVideoMirrorMode mirrorMode);

    public abstract void setVideoMirrorMode(ZegoVideoMirrorMode mirrorMode, ZegoPublishChannel channel);

    public abstract int setVideoSource(ZegoVideoSourceType source);

    public abstract int setVideoSource(ZegoVideoSourceType source, int instanceID);

    public abstract int setVideoSource(ZegoVideoSourceType source, int instanceID, ZegoPublishChannel channel);

    public abstract int setVideoSource(ZegoVideoSourceType source, ZegoPublishChannel channel);

    public abstract void setVoiceChangerParam(ZegoVoiceChangerParam param);

    public abstract void setVoiceChangerPreset(ZegoVoiceChangerPreset preset);

    public abstract void startAudioDataObserver(int observerBitMask, ZegoAudioFrameParam param);

    public abstract void startAudioSpectrumMonitor();

    public abstract void startAudioSpectrumMonitor(int millisecond);

    public abstract void startAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type);

    public abstract void startAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type, int millisecond);

    public abstract void startAutoMixerTask(ZegoAutoMixerTask task, IZegoMixerStartCallback callback);

    public abstract void startDumpData(ZegoDumpDataConfig config);

    public abstract void startEffectsEnv();

    public abstract void startMixerTask(ZegoMixerTask task, IZegoMixerStartCallback callback);

    public abstract void startNetworkProbe(ZegoNetworkProbeConfig config, IZegoNetworkProbeResultCallback callback);

    public abstract void startNetworkSpeedTest(ZegoNetworkSpeedTestConfig config);

    public abstract void startNetworkSpeedTest(ZegoNetworkSpeedTestConfig config, int interval);

    public abstract void startPerformanceMonitor(int millisecond);

    public abstract void startPlayingStream(String streamID);

    public abstract void startPlayingStream(String streamID, ZegoCanvas canvas);

    public abstract void startPlayingStream(String streamID, ZegoCanvas canvas, ZegoPlayerConfig config);

    public abstract void startPlayingStream(String streamID, ZegoPlayerConfig config);

    public abstract void startPlayingStreamInScene(String streamID, ZegoCanvas canvas, ZegoScenePlayerConfig config);

    public abstract void startPlayingStreamInScene(String streamID, ZegoScenePlayerConfig config);

    public abstract void startPreview();

    public abstract void startPreview(ZegoCanvas canvas);

    public abstract void startPreview(ZegoCanvas canvas, ZegoPublishChannel channel);

    public abstract void startPublishingStream(String streamID);

    public abstract void startPublishingStream(String streamID, ZegoPublishChannel channel);

    public abstract void startPublishingStream(String streamID, ZegoPublisherConfig config, ZegoPublishChannel channel);

    public abstract void startPublishingStreamInScene(String streamID, ZegoPublishChannel channel, ZegoScenePublisherConfig config);

    public abstract void startRecordingCapturedData(ZegoDataRecordConfig config, ZegoPublishChannel channel);

    public abstract void startScreenCapture();

    public abstract void startScreenCapture(ZegoScreenCaptureConfig config);

    public abstract void startSoundLevelMonitor();

    public abstract void startSoundLevelMonitor(int millisecond);

    public abstract void startSoundLevelMonitor(ZegoSoundLevelConfig config);

    public abstract void stopAudioDataObserver();

    public abstract void stopAudioSpectrumMonitor();

    public abstract void stopAudioVADStableStateMonitor(ZegoAudioVADStableStateMonitorType type);

    public abstract void stopAutoMixerTask(ZegoAutoMixerTask task, IZegoMixerStopCallback callback);

    public abstract void stopDumpData();

    public abstract void stopEffectsEnv();

    public abstract void stopMixerTask(ZegoMixerTask task, IZegoMixerStopCallback callback);

    public abstract void stopNetworkProbe();

    public abstract void stopNetworkSpeedTest();

    public abstract void stopPerformanceMonitor();

    public abstract void stopPlayingStream(String streamID);

    public abstract void stopPreview();

    public abstract void stopPreview(ZegoPublishChannel channel);

    public abstract void stopPublishingStream();

    public abstract void stopPublishingStream(ZegoPublishChannel channel);

    public abstract void stopRecordingCapturedData(ZegoPublishChannel channel);

    public abstract void stopScreenCapture();

    public abstract void stopSoundLevelMonitor();

    public abstract void switchPlayingStream(String fromStreamID, String toStreamID, ZegoPlayerConfig config);

    public abstract void switchRoom(String fromRoomID, String toRoomID);

    public abstract void switchRoom(String fromRoomID, String toRoomID, ZegoRoomConfig config);

    public abstract void takePlayStreamSnapshot(String streamID, IZegoPlayerTakeSnapshotCallback callback);

    public abstract void takePublishStreamSnapshot(IZegoPublisherTakeSnapshotCallback callback);

    public abstract void takePublishStreamSnapshot(IZegoPublisherTakeSnapshotCallback callback, ZegoPublishChannel channel);

    public abstract void uninitVideoSuperResolution();

    public abstract int updatePlayingCanvas(String streamID, ZegoCanvas canvas);

    public abstract void updateScreenCaptureConfig(ZegoScreenCaptureConfig config);

    public abstract void uploadDumpData();

    public abstract void uploadLog();

    public abstract void uploadLog(IZegoUploadLogResultCallback callback);

    public abstract void useAudioDevice(String deviceID, ZegoAudioDeviceType deviceType);

    public abstract void useFrontCamera(boolean enable);

    public abstract void useFrontCamera(boolean enable, ZegoPublishChannel channel);

    @Deprecated
    public static ZegoExpressEngine createEngine(long appID, String appSign, boolean isTestEnv, ZegoScenario scenario, Application application, IZegoEventHandler eventHandler) {
        return ZegoExpressEngineInternalImpl.createEngine(appID, appSign, isTestEnv, scenario, application, eventHandler);
    }

    public static void setEngineConfig(ZegoEngineConfig config, Application application) {
        ZegoExpressEngineInternalImpl.setEngineConfig(config, application);
    }
}
