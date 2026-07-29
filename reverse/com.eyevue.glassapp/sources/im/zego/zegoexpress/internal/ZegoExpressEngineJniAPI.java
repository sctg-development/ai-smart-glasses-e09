package im.zego.zegoexpress.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import im.zego.zegoexpress.entity.ZegoAudioConfig;
import im.zego.zegoexpress.entity.ZegoAudioSourceMixConfig;
import im.zego.zegoexpress.entity.ZegoAutoMixerTask;
import im.zego.zegoexpress.entity.ZegoBeautifyOption;
import im.zego.zegoexpress.entity.ZegoCDNConfig;
import im.zego.zegoexpress.entity.ZegoColorEnhancementParams;
import im.zego.zegoexpress.entity.ZegoCustomVideoCaptureConfig;
import im.zego.zegoexpress.entity.ZegoCustomVideoProcessConfig;
import im.zego.zegoexpress.entity.ZegoCustomVideoRenderConfig;
import im.zego.zegoexpress.entity.ZegoEffectsBeautyParam;
import im.zego.zegoexpress.entity.ZegoEngineConfig;
import im.zego.zegoexpress.entity.ZegoMixerTask;
import im.zego.zegoexpress.entity.ZegoNetworkProbeConfig;
import im.zego.zegoexpress.entity.ZegoNetworkSpeedTestConfig;
import im.zego.zegoexpress.entity.ZegoNetworkTimeInfo;
import im.zego.zegoexpress.entity.ZegoObjectSegmentationConfig;
import im.zego.zegoexpress.entity.ZegoProxyInfo;
import im.zego.zegoexpress.entity.ZegoPublishDualStreamConfig;
import im.zego.zegoexpress.entity.ZegoPublisherConfig;
import im.zego.zegoexpress.entity.ZegoReverbEchoParam;
import im.zego.zegoexpress.entity.ZegoRoiRect;
import im.zego.zegoexpress.entity.ZegoRoomConfig;
import im.zego.zegoexpress.entity.ZegoRoomStreamList;
import im.zego.zegoexpress.entity.ZegoSEIConfig;
import im.zego.zegoexpress.entity.ZegoScenePublisherConfig;
import im.zego.zegoexpress.entity.ZegoUser;
import im.zego.zegoexpress.entity.ZegoVideoConfig;
import im.zego.zegoexpress.entity.ZegoVideoDenoiseParams;
import im.zego.zegoexpress.entity.ZegoWatermark;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ZegoExpressEngineJniAPI {
    public static native int ZegoVideoMirrorModeJni(int viewMode, int channel);

    public static native int addPublishCdnUrlJni(String streamID, String targetURL, int timeout);

    public static native String callExperimentalAPIJni(String params);

    public static native int enableAECJni(boolean enable);

    public static native int enableAGCJni(boolean enable);

    public static native int enableANSJni(boolean enable);

    public static native int enableAlignedAudioAuxData(boolean enable, int sampleRate, int channel);

    public static native int enableAlphaChannelVideoEncoderJni(boolean enable, int alphaLayout, int channel);

    public static native int enableAudioCaptureDeviceJni(boolean enable);

    public static native int enableAudioMixingJni(boolean enable);

    public static native int enableBeautifyJni(int feature, int channel);

    public static native int enableBeforeAudioPrepAudioData(boolean enable, int sampleRate, int channel);

    public static native int enableCameraAdaptiveFPSJni(boolean enable, int minFPS, int maxFPS, int channel);

    public static native int enableCameraJni(boolean enable, int channel);

    public static native int enableCapturedVideoCustomVideoRenderJni(boolean enable, int channel);

    public static native int enableCheckPocJni(boolean enable);

    public static native void enableColorEnhancementJni(boolean enable, ZegoColorEnhancementParams params, int channel);

    public static native int enableCustomAudioCaptureProcessingAfterHeadphoneMonitorJni(boolean enable, int samples, int channel, int sampleRate);

    public static native int enableCustomAudioCaptureProcessingJni(boolean enable, int samples, int channel, int sampleRate);

    public static native int enableCustomAudioIOJni(boolean enable, int sourceType, int channel);

    public static native int enableCustomAudioPlaybackProcessingJni(boolean enable, int samples, int channel, int sampleRate);

    public static native int enableCustomAudioRemoteProcessingJni(boolean enable, int samples, int channel, int sampleRate);

    public static native int enableCustomVideoCaptureJni(boolean enable, ZegoCustomVideoCaptureConfig config, int channel);

    public static native int enableCustomVideoProcessingJni(boolean enable, ZegoCustomVideoProcessConfig config, int channel);

    public static native int enableCustomVideoRenderJni(boolean enable, ZegoCustomVideoRenderConfig config);

    public static native void enableDebugAssistant(boolean enable);

    public static native int enableEffectsBeautyJni(boolean enable);

    public static native int enableH265EncodeFallbackJni(boolean enable);

    public static native int enableHardwareDecoderJni(boolean enable);

    public static native int enableHardwareEncoderJni(boolean enable);

    public static native int enableHeadphoneAECJni(boolean enable);

    public static native int enableHeadphoneMonitorJni(boolean enable);

    public static native int enableMixEnginePlayoutJni(boolean enable);

    public static native int enablePlayStreamVirtualStereoJni(boolean enable, int angle, String streamID);

    public static native int enablePublishDirectToCDNJni(boolean enable, ZegoCDNConfig zegoCDNConfig, int value);

    public static native int enableRemoteVideoCustomVideoRenderJni(boolean enable, String streamID);

    public static native int enableSpeechEnhanceJni(boolean enable, int level);

    public static native int enableTrafficControlJni(boolean enable, int controlTypeBitMask, int channel);

    public static native int enableTransientANSJni(boolean enable);

    public static native int enableVideoObjectSegmentationJni(boolean enable, int type, int channel);

    public static native int enableVideoObjectSegmentationWithConfigJni(boolean enable, ZegoObjectSegmentationConfig config, int channel);

    public static native int enableVideoSuperResolutionJni(String streamID, boolean enable);

    public static native int enableVirtualStereoJni(boolean enable, int angle);

    public static native int engineInitJni(long appID, String appSign, boolean isTestEnvironment, int scenario, Context context);

    public static native int engineUninitAsyncJni();

    public static native int fetchCustomAudioRenderPCMDataJni(ByteBuffer data, int dataLength, int sampleRate, int audioChannel);

    public static native ZegoAudioConfig getAudioConfigJni(int channel);

    public static native int getAudioRouteTypeJni();

    public static native float getCameraMaxZoomFactorJni(int channel);

    public static native SurfaceTexture getCustomVideoCaptureSurfaceTextureJni(int channel);

    public static native SurfaceTexture getCustomVideoProcessOutputSurfaceTextureJni(int width, int height, int channel);

    public static native int getIncreaseSeq();

    public static native ZegoNetworkTimeInfo getNetworkTimeInfo();

    public static native ZegoRoomStreamList getRoomStreamListJni(String roomID, int type);

    public static native String getVersionJni();

    public static native ZegoVideoConfig getVideoConfigJni(int value);

    public static native void handleApiCalledResult(String func, int errorCode);

    public static native int initVideoSuperResolutionJni();

    public static native boolean isCameraFocusSupportedJni(int channel);

    public static native boolean isFeatureSupportedJni(int featureType);

    public static native boolean isMicrophoneMutedJni();

    public static native boolean isSpeakerMutedJni();

    public static native int isVideoDecoderSupportedJni(int codecID, int codecBackend);

    public static native int isVideoEncoderSupportedJni(int codeID, int codecBackend);

    public static native void logNoticeJni(String log, String module);

    public static native int loginRoomWithCallbackJni(ZegoUser user, String roomID, ZegoRoomConfig config);

    public static native int logoutAllRoomWithCallbackJni();

    public static native int logoutRoomWithCallbackJni(String roomID);

    public static native int muteAllPlayAudioStreamsJni(boolean mute);

    public static native int muteAllPlayStreamAudioJni(boolean mute);

    public static native int muteAllPlayStreamVideoJni(boolean mute);

    public static native int muteAllPlayVideoStreamsJni(boolean mute);

    public static native int muteLocalAudioMixingJni(boolean mute);

    public static native int muteMicrophoneJni(boolean mute);

    public static native int mutePlayStreamAudioJni(String streamID, boolean mute);

    public static native int mutePlayStreamVideoJni(String streamID, boolean mute);

    public static native int mutePublishStreamAudioJni(boolean mute, int channel);

    public static native int mutePublishStreamVideoJni(boolean mute, int channel);

    public static native int muteSpeakerJni(boolean mute);

    public static native int removeDumpDataJni();

    public static native int removePublishCdnUrlJni(String streamID, String targetURL);

    public static native int renewTokenJni(String roomID, String token);

    public static native int resetCustomVideoCaptureTextureContextJni(int channel);

    public static native int sendAudioSideInfoJni(byte[] data, double timeStampMs, int channel);

    public static native int sendBarrageMessageJni(String roomID, String message);

    public static native int sendBroadcastMessageJni(String roomID, String message);

    public static native int sendCustomAudioCaptureAACDataJni(ByteBuffer data, int dataLength, int configLength, long referenceTimeMillisecond, int samples, int sampleRate, int audioChannel, int publishChannel);

    public static native int sendCustomAudioCapturePCMDataJni(ByteBuffer data, int dataLength, int sampleRate, int audioChannel, int channel);

    public static native int sendCustomVideoCaptureEncodedDataJni(ByteBuffer data, int dataLength, int value, boolean isKeyFrame, int width, int height, ByteBuffer seiData, int seiDataLength, int rotation, long referenceTimeMillisecond, int value1);

    public static native int sendCustomVideoCaptureRawDataJni(ByteBuffer data, int dataLength, int format, int[] strides, int width, int height, long referenceTimeMillisecond, int channel, int rotation);

    public static native int sendCustomVideoCaptureTextureDataJni(int textureID, int width, int height, double referenceTimeMillisecond, int channel);

    public static native int sendCustomVideoProcessedTextureDataJni(int textureID, int width, int height, long referenceTimeMillisecond, int usage, int channel);

    public static native int sendCustomerMessageJni(String command, ZegoUser[] toUserList, String roomID);

    public static native int sendSEIJni(byte[] data, int channel);

    public static native int sendSEISyncWithCustomVideoJni(byte[] data, long timeStampNs, int channel);

    public static native int sendTransparentMessageJni(String roomID, int sendMode, int sendType, ZegoUser[] toUserList, byte[] content, int timeout);

    public static native int setAECModeJni(int mode);

    public static native int setANSModeJni(int value);

    public static native int setAllPlayStreamVolume(int volume);

    public static native int setAppOrientationJni(int orientation, int channel);

    public static native int setAppOrientationModeJni(int mode);

    public static native int setAudioCaptureStereoModeJni(int value);

    public static native int setAudioConfigJni(int bitrate, int channel, int codecID, int publish_channel);

    public static native int setAudioDeviceModeJni(int mode);

    public static native int setAudioEqualizerGainJni(int bandIndex, float bandGai);

    public static native int setAudioMixingVolumeJni(int volume);

    public static native int setAudioMixingVolumeJniWithType(int volume, int type);

    public static native int setAudioRouteToSpeakerJni(boolean enable);

    public static native int setAudioSourceJni(int source, int channel);

    public static native int setAudioSourceWithConfigJni(int source, ZegoAudioSourceMixConfig config);

    public static native int setBeautifyOptionJni(ZegoBeautifyOption option, int channel);

    public static native int setCameraExposureCompensationJni(float value, int channel);

    public static native int setCameraExposureModeJni(int mode, int channel);

    public static native int setCameraExposurePointInPreviewJni(float x, float y, int channel);

    public static native int setCameraFocusModeJni(int mode, int channel);

    public static native int setCameraFocusPointInPreviewJni(float x, float y, int channel);

    public static native int setCameraStabilizationModeJni(int mode, int channel);

    public static native int setCameraZoomFactorJni(float zoomFactor, int channel);

    public static native int setCapturePipelineScaleModeJni(int zegoCapturePipelineScaleMode);

    public static native int setCaptureVolumeJni(int volume);

    public static native void setCloudProxyConfigToJni(ZegoProxyInfo[] proxys, String token, boolean enable);

    public static native int setCustomVideoCaptureDeviceStateJni(boolean isEnable, int state, int channel);

    public static native int setCustomVideoCaptureFillModeJni(int value, int channel);

    public static native int setCustomVideoCaptureFlipModeJni(int value, int channel);

    public static native int setCustomVideoCaptureRegionOfInterestJni(ZegoRoiRect[] rects, int channel);

    public static native int setCustomVideoCaptureRotationJni(int rotation, int channel);

    public static native int setCustomVideoCaptureTransformMatrixJni(float[] matrix, int channel);

    public static native void setDummyCaptureImagePathJni(String filePath, int channel);

    public static native int setEffectsBeautyParamJni(ZegoEffectsBeautyParam param);

    public static native int setElectronicEffectsJni(boolean enable, int mode, int tonal);

    public static native void setEngineInitConfigToJni(ZegoEngineConfig engineConfig, String logPath, long logSize, int logCount, String advanceConfig);

    public static native int setGeoFenceJni(int type, int[] area_list);

    public static native int setHeadphoneMonitorVolumeJni(int volume);

    public static native void setLicenseToJni(String license);

    public static native void setLocalProxyConfigToJni(ZegoProxyInfo[] proxys, boolean enable);

    public static native void setLogConfigToJni(String logPath, long logSize, int logCount);

    public static native int setLowlightEnhancementJni(int mode, int channel);

    public static native int setMinVideoBitrateForTrafficControlJni(int bitrate, int value, int channel);

    public static native int setMinVideoFpsForTrafficControlJni(int fps, int channel);

    public static native int setMinVideoResolutionForTrafficControlJni(int width, int height, int channel);

    public static native void setPlatformLanguageJni(int platform);

    public static native int setPlayStreamBufferIntervalRangeJni(String streamID, int minBufferInterval, int maxBufferInterval);

    public static native int setPlayStreamCrossAppInfoJni(String streamID, long appID, String token);

    public static native int setPlayStreamDecryptionKeyJni(String streamID, String key);

    public static native int setPlayStreamFocusOnJni(String streamID);

    public static native int setPlayStreamVideoTypeJni(String streamID, int type);

    public static native int setPlayStreamsAlignmentPropertyJni(int mode);

    public static native int setPlayVolumeJni(String streamID, int volume);

    public static native int setPublishDualStreamConfigJni(ZegoPublishDualStreamConfig[] configList, int channel);

    public static native int setPublishStreamEncryptionKeyJni(String key, int channel);

    public static native int setPublishWatermarkJni(ZegoWatermark watermark, boolean isPreviewVisible, int channel);

    public static native int setReverbAdvancedParam(float roomSize, float reverberance, float damping, boolean wetOnly, float wetGain, float dryGain, float toneLow, float toneHigh, float preDelay, float stereoWidth);

    public static native int setReverbEchoParamJni(ZegoReverbEchoParam param);

    public static native int setReverbPresetJni(int preset);

    public static native int setRoomExtraInfoJni(String roomID, String key, String value);

    public static native int setRoomModeJni(int mode);

    public static native void setRoomScenario(int scenario);

    public static native int setSEIConfigJni(ZegoSEIConfig config);

    public static native int setStreamAlignmentPropertyJni(int alignment, int channel);

    public static native int setStreamExtraInfoJni(String extraInfo, int channel);

    public static native int setTrafficControlFocusOnJni(int foucusOn, int channel);

    public static native int setVideoConfigJni(ZegoVideoConfig videoConfig, int channel, int codeid);

    public static native int setVideoDenoiseParams(ZegoVideoDenoiseParams params, int channel);

    public static native int setVideoSourceJni(int source, int instanceID, int channel);

    public static native int setVoiceChangerParamJni(float param);

    public static native int setVoiceChangerPresetJni(int preset);

    public static native int startAudioDataObserver(int callbackBitMask, int sampleRate, int channel);

    public static native int startAudioVADStableStateMonitorJni(int type, int millisecond);

    public static native int startDumpDataJni(int dataType);

    public static native int startEffectsEnvJni();

    public static native int startFrequencySpectrumMonitorJni(int timeInMS);

    public static native int startMixerJni(ZegoMixerTask task);

    public static native int startNetworkProbeJni(ZegoNetworkProbeConfig config);

    public static native int startNetworkSpeedTest(ZegoNetworkSpeedTestConfig config, int interval);

    public static native int startOrStopAutoMixerJni(ZegoAutoMixerTask task, boolean start);

    public static native int startPerformanceMonitorJni(int millisecond);

    public static native int startPlayingStreamInSceneJni(String streamID, Object view, int viewMode, int bacgroundColor, boolean alphaBlend, int rangeSceneHandle, int resourceMode, ZegoCDNConfig zegoCDNConfig);

    public static native int startPlayingStreamJni(String streamID, Object view, int viewMode, int bacgroundColor, ZegoCDNConfig zegoCDNConfig, int resourceMode, String roomID, int videoCodecID, int sourceResourceType, int codecTemplateID, boolean alphaBlend, int resourceSwitchMode, int resourceWhenStopPublish, int adaptiveSwitch, int[] adaptiveTemplateIDList, int beforePublish, int publishing, int afterPublish);

    public static native int startPreviewJni(Object view, int viewMode, int backgroundColor, int channel, boolean alphaBlend);

    public static native int startPublishingStreamInScene(String streamID, int channel, ZegoScenePublisherConfig config);

    public static native int startPublishingStreamJni(String streamID, int channel);

    public static native int startPublishingStreamWithConfigJni(String streamID, int channel, ZegoPublisherConfig config);

    public static native int startRecordingCapturedDataJni(String filePath, int recordType, int channel);

    public static native int startSoundLevelMonitorJni(int timeInMS, boolean enableVAD);

    public static native int stopAudioDataObserver();

    public static native int stopAudioVADStableStateMonitorJni(int type);

    public static native int stopDumpDataJni();

    public static native int stopEffectsEnvJni();

    public static native int stopFrequencySpectrumMonitorJni();

    public static native int stopMixerJni(ZegoMixerTask task);

    public static native int stopNetworkProbeJni();

    public static native int stopNetworkSpeedTest();

    public static native int stopPerformanceMonitorJni();

    public static native int stopPlayingStreamJni(String streamID);

    public static native int stopPreviewJni(int channel);

    public static native int stopPublishingStreamJni(int channel);

    public static native int stopRecordingCapturedDataJni(int channel);

    public static native int stopSoundLevelMonitorJni();

    public static native int switchPlayingStreamJni(String fromStreamID, String toStreamID, ZegoCDNConfig zegoCDNConfig, int resourceMode, String roomID, int videoCodecID, int sourceResourceType, int codecTemplateID, int resourceSwitchMode, int beforePublish, int publishing, int afterPublish);

    public static native int switchRoomJni(String fromRoomID, String toRoomID, ZegoRoomConfig config);

    public static native int takePlayStreamSnapshotJni(String streamID);

    public static native int takePublishStreamSnapshotJni(int channel);

    public static native int testNetworkConnectivityJni();

    public static native int uninitVideoSuperResolutionJni();

    public static native int updatePlayingCanvas(String streamID, Object view, int viewMode, int backgroundColor);

    public static native int uploadDumpDataJni();

    public static native int uploadLogJni();

    public static native int useAudioDeviceJni(String deviceID, int deviceType);

    public static native int useFrontCameraJni(boolean enable, int channel);
}
