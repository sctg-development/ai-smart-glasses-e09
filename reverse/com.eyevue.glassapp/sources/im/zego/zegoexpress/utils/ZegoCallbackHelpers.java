package im.zego.zegoexpress.utils;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import im.zego.zegoexpress.ZegoMediaPlayer;
import im.zego.zegoexpress.callback.IZegoCustomVideoCaptureHandler;
import im.zego.zegoexpress.callback.IZegoCustomVideoProcessHandler;
import im.zego.zegoexpress.callback.IZegoCustomVideoRenderHandler;
import im.zego.zegoexpress.callback.IZegoEventHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerTakeSnapshotCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerVideoHandler;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.constants.ZegoRemoteDeviceState;
import im.zego.zegoexpress.constants.ZegoVideoCodecID;
import im.zego.zegoexpress.constants.ZegoVideoFlipMode;
import im.zego.zegoexpress.entity.ZegoTrafficControlInfo;
import im.zego.zegoexpress.entity.ZegoVideoEncodedFrameParam;
import im.zego.zegoexpress.entity.ZegoVideoFrameParam;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCallbackHelpers {
    private static final String TAG = "ZegoCallbackHelpers";
    static ZegoTrafficControlInfo trafficControlInfo = new ZegoTrafficControlInfo();
    static Method zegoMediaPlayerVideoHandlerOnVideoFrameMethod = null;
    static Method zegoMediaPlayerVideoHandlerOnVideoFrameWithExtraInfoMethod = null;
    static Method CustomVideoCaptureOnStartMethod = null;
    static Method CustomVideoCaptureOnStopMethod = null;
    static Method CustomVideoProcessOnStartMethod = null;
    static Method CustomVideoProcessOnStopMethod = null;
    static Method CustomVideoRenderOnCapturedVideoFrameRawDataMethod = null;
    static Method CustomVideoRenderOnCustomVideoRenderRemoteFrameDataMethod = null;
    static Method CustomVideoRenderOnRemoteVideoFrameEncodedDataMethod = null;
    static Method OnPlayerVideoSizeChangedMethod = null;
    static Method OnPublishVideoSizeChangedMethod = null;
    static Method OnPublishVideoEncoderChangedMethod = null;
    static Method OnPlayerRenderVideoFirstFrameMethod = null;
    static Method OnPlayerRenderCameraVideoFirstFrameMethod = null;
    static Method OnPlayerRecvVideoFirstFrameMethod = null;
    static Method OnPlayerSyncRecvVideoFirstFrameMethod = null;
    static Method OnPlayerLowFpsWarningMethod = null;
    static Method OnRemoteCameraStateUpdateMethod = null;
    static Method CustomVideoCapturOnEncodedDataTrafficControl = null;
    static Method OnPublisherCapturedVideoFirstFrameMethod = null;
    static Method OnPublisherSendVideoFirstFrameMethod = null;
    static Method OnPublisherRenderVideoFirstFrameMethod = null;
    static Method OnCapturedUnprocessedRawDataMethod = null;
    static Method OnCapturedUnprocessedTextureDataMethod = null;
    static Method GetCustomVideoProcessInputSurfaceTexture = null;
    static Method CallMediaPlayerSnapshotMethod = null;

    static {
        initVideoFrameMethod();
        initCaptureVideoFrameRawDataMethod();
        initCustomVideoRenderRemoteFrameDataMethod();
        initCustomVideoRenderOnRemoteVideoFrameEncodedDataMethod();
        initOnCapturedUnprocessedRawDataMethod();
        initOnCapturedUnprocessedTextureDataMethod();
        initOnGetSurfaceTextureMethod();
        initMediaPlayerSnapshotMethod();
    }

    public static void callCustomVideoCaptureOnEncodedDataTrafficControlMethod(Object thiz, int width, int height, int fps, int bitrate, ZegoPublishChannel channel) {
        try {
            if (CustomVideoCapturOnEncodedDataTrafficControl == null) {
                CustomVideoCapturOnEncodedDataTrafficControl = IZegoCustomVideoCaptureHandler.class.getDeclaredMethod("onEncodedDataTrafficControl", ZegoTrafficControlInfo.class, ZegoPublishChannel.class);
            }
            ZegoTrafficControlInfo zegoTrafficControlInfo = trafficControlInfo;
            zegoTrafficControlInfo.bitrate = bitrate;
            zegoTrafficControlInfo.fps = fps;
            zegoTrafficControlInfo.height = height;
            zegoTrafficControlInfo.width = width;
            CustomVideoCapturOnEncodedDataTrafficControl.invoke(thiz, zegoTrafficControlInfo, channel);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoCaptureOnStartMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (CustomVideoCaptureOnStartMethod == null) {
                CustomVideoCaptureOnStartMethod = IZegoCustomVideoCaptureHandler.class.getDeclaredMethod("onStart", ZegoPublishChannel.class);
            }
            CustomVideoCaptureOnStartMethod.invoke(thiz, channel);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoCaptureOnStopMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (CustomVideoCaptureOnStopMethod == null) {
                CustomVideoCaptureOnStopMethod = IZegoCustomVideoCaptureHandler.class.getDeclaredMethod("onStop", ZegoPublishChannel.class);
            }
            CustomVideoCaptureOnStopMethod.invoke(thiz, channel);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoProcessOnStartMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (CustomVideoProcessOnStartMethod == null) {
                CustomVideoProcessOnStartMethod = IZegoCustomVideoProcessHandler.class.getDeclaredMethod("onStart", ZegoPublishChannel.class);
            }
            CustomVideoProcessOnStartMethod.invoke(thiz, channel);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoProcessOnStopMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (CustomVideoProcessOnStopMethod == null) {
                CustomVideoProcessOnStopMethod = IZegoCustomVideoProcessHandler.class.getDeclaredMethod("onStop", ZegoPublishChannel.class);
            }
            CustomVideoProcessOnStopMethod.invoke(thiz, channel);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoRenderOnCapturedVideoFrameRawDataMethod(Object thiz, ByteBuffer[] data, int[] dataLength, ZegoVideoFrameParam param, ZegoVideoFlipMode flipMode, ZegoPublishChannel channel) {
        try {
            Method method = CustomVideoRenderOnCapturedVideoFrameRawDataMethod;
            if (method == null) {
                return;
            }
            method.invoke(thiz, data, dataLength, param, flipMode, channel);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoRenderOnCustomVideoRenderRemoteFrameDataMethod(Object thiz, ByteBuffer[] data, int[] dataLength, ZegoVideoFrameParam param, String streamID) {
        try {
            Method method = CustomVideoRenderOnCustomVideoRenderRemoteFrameDataMethod;
            if (method == null) {
                return;
            }
            method.invoke(thiz, data, dataLength, param, streamID);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void callCustomVideoRenderOnRemoteVideoFrameEncodedDataMethod(Object thiz, ByteBuffer buffers, int dataLen, ZegoVideoEncodedFrameParam param, long referenceTimeMillisecond, String streamID) {
        try {
            Method method = CustomVideoRenderOnRemoteVideoFrameEncodedDataMethod;
            if (method == null) {
                return;
            }
            method.invoke(thiz, buffers, Integer.valueOf(dataLen), param, Long.valueOf(referenceTimeMillisecond), streamID);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void callMediaPlayerSnapshotMethod(Object takeSnapshotHandler, int errorCode, Bitmap image) {
        try {
            Method method = CallMediaPlayerSnapshotMethod;
            if (method == null) {
                return;
            }
            method.invoke(takeSnapshotHandler, Integer.valueOf(errorCode), image);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void callMediaVideoFrameMethod(Object thiz, ZegoMediaPlayer mediaPlayer, ByteBuffer[] data, int[] dataLength, ZegoVideoFrameParam param, JSONObject extraInfo) {
        try {
            Method method = zegoMediaPlayerVideoHandlerOnVideoFrameMethod;
            if (method != null) {
                method.invoke(thiz, mediaPlayer, data, dataLength, param);
            }
            Method method2 = zegoMediaPlayerVideoHandlerOnVideoFrameWithExtraInfoMethod;
            if (method2 != null) {
                method2.invoke(thiz, mediaPlayer, data, dataLength, param, extraInfo);
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerLowFpsWarningMethod(Object thiz, ZegoVideoCodecID codecID, String streamID) {
        try {
            if (OnPlayerLowFpsWarningMethod == null) {
                OnPlayerLowFpsWarningMethod = IZegoEventHandler.class.getDeclaredMethod("onPlayerLowFpsWarning", ZegoVideoCodecID.class, String.class);
            }
            OnPlayerLowFpsWarningMethod.invoke(thiz, codecID, streamID);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerRecvVideoFirstFrameMethod(Object thiz, String streamID) {
        try {
            if (OnPlayerRecvVideoFirstFrameMethod == null) {
                OnPlayerRecvVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPlayerRecvVideoFirstFrame", String.class);
            }
            OnPlayerRecvVideoFirstFrameMethod.invoke(thiz, streamID);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerRenderCameraVideoFirstFrameMethod(Object thiz, String streamID) {
        try {
            if (OnPlayerRenderCameraVideoFirstFrameMethod == null) {
                OnPlayerRenderCameraVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPlayerRenderCameraVideoFirstFrame", String.class);
            }
            OnPlayerRenderCameraVideoFirstFrameMethod.invoke(thiz, streamID);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerRenderVideoFirstFrameMethod(Object thiz, String streamID) {
        try {
            if (OnPlayerRenderVideoFirstFrameMethod == null) {
                OnPlayerRenderVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPlayerRenderVideoFirstFrame", String.class);
            }
            OnPlayerRenderVideoFirstFrameMethod.invoke(thiz, streamID);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerSyncRecvVideoFirstFrameMethod(Object thiz, String streamID) {
        try {
            if (OnPlayerSyncRecvVideoFirstFrameMethod == null) {
                OnPlayerSyncRecvVideoFirstFrameMethod = thiz.getClass().getDeclaredMethod("onPlayerSyncRecvVideoFirstFrame", String.class);
            }
            OnPlayerSyncRecvVideoFirstFrameMethod.invoke(thiz, streamID);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPlayerVideoSizeChangedMethod(Object thiz, String streamID, int width, int height) {
        try {
            if (OnPlayerVideoSizeChangedMethod == null) {
                Class cls = Integer.TYPE;
                OnPlayerVideoSizeChangedMethod = IZegoEventHandler.class.getDeclaredMethod("onPlayerVideoSizeChanged", String.class, cls, cls);
            }
            OnPlayerVideoSizeChangedMethod.invoke(thiz, streamID, Integer.valueOf(width), Integer.valueOf(height));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPublisherCapturedVideoFirstFrameMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (OnPublisherCapturedVideoFirstFrameMethod == null) {
                OnPublisherCapturedVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPublisherCapturedVideoFirstFrame", ZegoPublishChannel.class);
            }
            OnPublisherCapturedVideoFirstFrameMethod.invoke(thiz, channel);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPublisherRenderVideoFirstFrameMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (OnPublisherRenderVideoFirstFrameMethod == null) {
                OnPublisherRenderVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPublisherRenderVideoFirstFrame", ZegoPublishChannel.class);
            }
            OnPublisherRenderVideoFirstFrameMethod.invoke(thiz, channel);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPublisherSendVideoFirstFrameMethod(Object thiz, ZegoPublishChannel channel) {
        try {
            if (OnPublisherSendVideoFirstFrameMethod == null) {
                OnPublisherSendVideoFirstFrameMethod = IZegoEventHandler.class.getDeclaredMethod("onPublisherSendVideoFirstFrame", ZegoPublishChannel.class);
            }
            OnPublisherSendVideoFirstFrameMethod.invoke(thiz, channel);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPublisherVideoEncoderChangedMethod(Object thiz, ZegoVideoCodecID fromCodecID, ZegoVideoCodecID toCodecID, ZegoPublishChannel channel) {
        try {
            if (OnPublishVideoEncoderChangedMethod == null) {
                OnPublishVideoEncoderChangedMethod = IZegoEventHandler.class.getDeclaredMethod("onPublisherVideoEncoderChanged", ZegoVideoCodecID.class, ZegoVideoCodecID.class, ZegoPublishChannel.class);
            }
            OnPublishVideoEncoderChangedMethod.invoke(thiz, fromCodecID, toCodecID, channel);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnPublisherVideoSizeChangedMethod(Object thiz, int width, int height, ZegoPublishChannel channel) {
        try {
            if (OnPublishVideoSizeChangedMethod == null) {
                Class cls = Integer.TYPE;
                OnPublishVideoSizeChangedMethod = IZegoEventHandler.class.getDeclaredMethod("onPublisherVideoSizeChanged", cls, cls, ZegoPublishChannel.class);
            }
            OnPublishVideoSizeChangedMethod.invoke(thiz, Integer.valueOf(width), Integer.valueOf(height), channel);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static void callOnRemoteCameraStateUpdateMethod(Object thiz, String streamID, ZegoRemoteDeviceState state) {
        try {
            if (OnRemoteCameraStateUpdateMethod == null) {
                OnRemoteCameraStateUpdateMethod = IZegoEventHandler.class.getDeclaredMethod("onRemoteCameraStateUpdate", String.class, ZegoRemoteDeviceState.class);
            }
            OnRemoteCameraStateUpdateMethod.invoke(thiz, streamID, state);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    public static SurfaceTexture getCustomVideoProcessInputSurfaceTexture(Object thiz, int width, int height, ZegoPublishChannel value) {
        try {
            Method method = GetCustomVideoProcessInputSurfaceTexture;
            if (method == null) {
                return null;
            }
            return (SurfaceTexture) method.invoke(thiz, Integer.valueOf(width), Integer.valueOf(height), value);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void initCaptureVideoFrameRawDataMethod() {
        try {
            CustomVideoRenderOnCapturedVideoFrameRawDataMethod = IZegoCustomVideoRenderHandler.class.getDeclaredMethod("onCapturedVideoFrameRawData", ByteBuffer[].class, int[].class, ZegoVideoFrameParam.class, ZegoVideoFlipMode.class, ZegoPublishChannel.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initCustomVideoRenderOnRemoteVideoFrameEncodedDataMethod() {
        try {
            CustomVideoRenderOnRemoteVideoFrameEncodedDataMethod = IZegoCustomVideoRenderHandler.class.getDeclaredMethod("onRemoteVideoFrameEncodedData", ByteBuffer.class, Integer.TYPE, ZegoVideoEncodedFrameParam.class, Long.TYPE, String.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initCustomVideoRenderRemoteFrameDataMethod() {
        try {
            CustomVideoRenderOnCustomVideoRenderRemoteFrameDataMethod = IZegoCustomVideoRenderHandler.class.getDeclaredMethod("onRemoteVideoFrameRawData", ByteBuffer[].class, int[].class, ZegoVideoFrameParam.class, String.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initMediaPlayerSnapshotMethod() {
        try {
            CallMediaPlayerSnapshotMethod = IZegoMediaPlayerTakeSnapshotCallback.class.getDeclaredMethod("onPlayerTakeSnapshotResult", Integer.TYPE, Bitmap.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initOnCapturedUnprocessedRawDataMethod() {
        try {
            OnCapturedUnprocessedRawDataMethod = IZegoCustomVideoProcessHandler.class.getDeclaredMethod("onCapturedUnprocessedRawData", ByteBuffer.class, int[].class, ZegoVideoFrameParam.class, Long.TYPE, ZegoPublishChannel.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initOnCapturedUnprocessedTextureDataMethod() {
        try {
            Class cls = Integer.TYPE;
            OnCapturedUnprocessedTextureDataMethod = IZegoCustomVideoProcessHandler.class.getDeclaredMethod("onCapturedUnprocessedTextureData", cls, cls, cls, Long.TYPE, ZegoPublishChannel.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initOnGetSurfaceTextureMethod() {
        try {
            Class cls = Integer.TYPE;
            GetCustomVideoProcessInputSurfaceTexture = IZegoCustomVideoProcessHandler.class.getDeclaredMethod("getCustomVideoProcessInputSurfaceTexture", cls, cls, ZegoPublishChannel.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    private static void initVideoFrameMethod() {
        try {
            zegoMediaPlayerVideoHandlerOnVideoFrameMethod = IZegoMediaPlayerVideoHandler.class.getDeclaredMethod("onVideoFrame", ZegoMediaPlayer.class, ByteBuffer[].class, int[].class, ZegoVideoFrameParam.class);
            zegoMediaPlayerVideoHandlerOnVideoFrameWithExtraInfoMethod = IZegoMediaPlayerVideoHandler.class.getDeclaredMethod("onVideoFrame", ZegoMediaPlayer.class, ByteBuffer[].class, int[].class, ZegoVideoFrameParam.class, JSONObject.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public static void onCapturedUnprocessedRawData(Object thiz, ByteBuffer data, int[] dataLength, ZegoVideoFrameParam param, long referenceTimeMillisecond, ZegoPublishChannel channel) {
        try {
            Method method = OnCapturedUnprocessedRawDataMethod;
            if (method == null) {
                return;
            }
            method.invoke(thiz, data, dataLength, param, Long.valueOf(referenceTimeMillisecond), channel);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public static void onCapturedUnprocessedTextureData(Object thiz, int textureID, int width, int height, long referenceTimeMillisecond, ZegoPublishChannel channel) {
        try {
            Method method = OnCapturedUnprocessedTextureDataMethod;
            if (method == null) {
                return;
            }
            method.invoke(thiz, Integer.valueOf(textureID), Integer.valueOf(width), Integer.valueOf(height), Long.valueOf(referenceTimeMillisecond), channel);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
