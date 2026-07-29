package im.zego.internal.screencapture;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.zego.zegoavkit2.ZegoExternalVideoCapture;
import com.zego.zegoavkit2.screencapture.ZegoScreenCaptureFactory;
import defpackage.pxf;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoScreenCaptureManager {
    private static final ZegoScreenCaptureManager instance = new ZegoScreenCaptureManager();
    private static long mThis;
    private ZegoAudioCapture audioCapture;
    private boolean captureAudio;
    private boolean captureVideo;
    private int channels;
    private ServiceConnection connection;
    private Context context;
    private IZegoScreenCaptureErrorCallback eventHandler;
    private ZegoScreenCaptureFactory factory;
    private MediaProjection mediaProjection;
    private Intent mediaProjectionIntent;
    private int mediaProjectionResultCode;
    private MediaProjectionManager projectionManager;
    private int publishChannel = -1;
    private int sampleRate;
    private ZegoScreenCapture screenCapture;
    private boolean sourceAudio;

    @pxf(21)
    public static class ZegoScreenCaptureAssistantActivity extends Activity {
        private final int REQUEST_CODE = 1001;

        @Override // android.app.Activity
        public void onActivityResult(int requestCode, int resultCode, Intent intent) {
            super.onActivityResult(requestCode, resultCode, intent);
            if (requestCode == 1001 && resultCode == -1) {
                ZegoScreenCaptureManager.instance.bindForegroundService(resultCode, intent);
                if (ZegoScreenCaptureManager.instance.eventHandler != null) {
                    ZegoScreenCaptureManager.instance.eventHandler.OK_START_SCREEN_CAPTURE();
                }
                ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(ZegoScreenCaptureManager.mThis, 0);
            } else {
                if (ZegoScreenCaptureManager.instance.eventHandler != null) {
                    ZegoScreenCaptureManager.instance.eventHandler.ERROR_MEDIA_PROJECTION_PERMISSION_DENIED();
                }
                ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(ZegoScreenCaptureManager.mThis, 4);
            }
            finish();
        }

        @Override // android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            requestWindowFeature(1);
            startActivityForResult(ZegoScreenCaptureManager.instance.projectionManager.createScreenCaptureIntent(), 1001);
        }
    }

    public static native void OnScreenCaptureExceptionOccurredNative(long pThis, int exception);

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(21)
    public void bindForegroundService(int resultCode, Intent intent) {
        saveMediaProjectionIntent(resultCode, intent);
        this.connection = new ServiceConnection() { // from class: im.zego.internal.screencapture.ZegoScreenCaptureManager.1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName name, IBinder service) {
                if (!((ZegoScreenCaptureService.ZegoScreenCaptureLocalBinder) service).getService().occurSecurityException()) {
                    ZegoScreenCaptureManager.instance.getMediaProjection();
                    return;
                }
                if (ZegoScreenCaptureManager.instance.eventHandler != null) {
                    ZegoScreenCaptureManager.instance.eventHandler.ERROR_MEDIA_PROJECTION_PERMISSION_DENIED();
                }
                ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(ZegoScreenCaptureManager.mThis, 4);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName name) {
                if (ZegoScreenCaptureManager.this.eventHandler != null) {
                    ZegoScreenCaptureManager.this.eventHandler.ERROR_FOREGROUND_SERVICE();
                    if (ZegoScreenCaptureManager.this.mediaProjection != null) {
                        ZegoScreenCaptureManager.this.mediaProjection.stop();
                        ZegoScreenCaptureManager.this.mediaProjection = null;
                    }
                }
                ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(ZegoScreenCaptureManager.mThis, 7);
            }
        };
        this.context.bindService(new Intent(this.context, (Class<?>) ZegoScreenCaptureService.class), this.connection, 1);
    }

    public static void destroyScreenCapture() {
        ZegoScreenCaptureManager zegoScreenCaptureManager = instance;
        ZegoExternalVideoCapture.setVideoCaptureFactory(null, zegoScreenCaptureManager.publishChannel);
        zegoScreenCaptureManager.sourceAudio = false;
        zegoScreenCaptureManager.stopCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(21)
    public void getMediaProjection() {
        MediaProjection mediaProjection = this.projectionManager.getMediaProjection(this.mediaProjectionResultCode, this.mediaProjectionIntent);
        mediaProjection.registerCallback(new MediaProjection.Callback() { // from class: im.zego.internal.screencapture.ZegoScreenCaptureManager.2
            @Override // android.media.projection.MediaProjection.Callback
            public void onStop() {
                ZegoScreenCaptureManager.instance.stopCapture();
            }
        }, null);
        setMediaProjection(mediaProjection);
    }

    @pxf(21)
    private void saveMediaProjectionIntent(int resultCode, Intent intent) {
        this.mediaProjectionIntent = intent;
        this.mediaProjectionResultCode = resultCode;
    }

    public static void setAudioCaptureFactory(Context context, int channel, boolean sourceAudio) {
        if (context == null) {
            return;
        }
        ZegoScreenCaptureManager zegoScreenCaptureManager = instance;
        if (zegoScreenCaptureManager.mediaProjection != null && zegoScreenCaptureManager.publishChannel != channel) {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback = zegoScreenCaptureManager.eventHandler;
            if (iZegoScreenCaptureErrorCallback != null) {
                iZegoScreenCaptureErrorCallback.ERROR_CAPTURE_START_REPEATED();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 6);
            return;
        }
        zegoScreenCaptureManager.context = context;
        zegoScreenCaptureManager.publishChannel = channel;
        zegoScreenCaptureManager.sourceAudio = sourceAudio;
        if (zegoScreenCaptureManager.audioCapture != null) {
            zegoScreenCaptureManager.updateMediaConfig();
        }
    }

    public static void setEventHandler(IZegoScreenCaptureErrorCallback handler) {
        instance.eventHandler = handler;
    }

    @pxf(21)
    private void setMediaProjection(MediaProjection projection) {
        this.mediaProjection = projection;
        if (this.screenCapture == null) {
            ZegoScreenCapture zegoScreenCapture = new ZegoScreenCapture(this.context, this.factory, projection, this.publishChannel, this.eventHandler);
            this.screenCapture = zegoScreenCapture;
            zegoScreenCapture.setThis(mThis);
        }
        if (this.audioCapture == null) {
            ZegoAudioCapture zegoAudioCapture = new ZegoAudioCapture(this.context, this.channels, this.sampleRate, projection, this.publishChannel, this.eventHandler);
            this.audioCapture = zegoAudioCapture;
            zegoAudioCapture.setThis(mThis);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.audioCapture.updateAudioConfig(this.captureAudio && this.sourceAudio, this.sampleRate, this.channels);
        } else {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback = this.eventHandler;
            if (iZegoScreenCaptureErrorCallback != null) {
                iZegoScreenCaptureErrorCallback.ERROR_AUDIO_SYSTEM_NOT_SUPPORTED();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 2);
        }
        this.screenCapture.updateVideoConfig(this.captureVideo);
    }

    public static void setVideoCaptureFactory(Context context, int channel) {
        if (context == null) {
            return;
        }
        ZegoScreenCaptureManager zegoScreenCaptureManager = instance;
        if (zegoScreenCaptureManager.mediaProjection != null && zegoScreenCaptureManager.publishChannel != channel) {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback = zegoScreenCaptureManager.eventHandler;
            if (iZegoScreenCaptureErrorCallback != null) {
                iZegoScreenCaptureErrorCallback.ERROR_CAPTURE_START_REPEATED();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 6);
            return;
        }
        int i = zegoScreenCaptureManager.publishChannel;
        if (i != channel && zegoScreenCaptureManager.factory != null) {
            ZegoExternalVideoCapture.setVideoCaptureFactory(null, i);
        }
        if (zegoScreenCaptureManager.factory == null) {
            zegoScreenCaptureManager.factory = new ZegoScreenCaptureFactory(context);
        }
        ZegoExternalVideoCapture.setVideoCaptureFactory(zegoScreenCaptureManager.factory, channel);
        zegoScreenCaptureManager.context = context;
        zegoScreenCaptureManager.publishChannel = channel;
        ZegoScreenCapture zegoScreenCapture = zegoScreenCaptureManager.screenCapture;
        if (zegoScreenCapture != null) {
            zegoScreenCapture.stopCapture();
            zegoScreenCaptureManager.updateMediaConfig();
        }
    }

    @pxf(21)
    private void startCapture() {
        if (this.projectionManager == null) {
            this.projectionManager = (MediaProjectionManager) this.context.getSystemService("media_projection");
        }
        Intent intent = new Intent(this.context, (Class<?>) ZegoScreenCaptureAssistantActivity.class);
        intent.addFlags(268435456);
        this.context.startActivity(intent);
    }

    public static void startScreenCapture(Context context, Boolean captureVideo, Boolean captureAudio, Integer sampleRate, Integer channels) {
        ZegoScreenCaptureManager zegoScreenCaptureManager = instance;
        if (zegoScreenCaptureManager.mediaProjection != null) {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback = zegoScreenCaptureManager.eventHandler;
            if (iZegoScreenCaptureErrorCallback != null) {
                iZegoScreenCaptureErrorCallback.ERROR_CAPTURE_START_REPEATED();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 6);
            return;
        }
        zegoScreenCaptureManager.context = context.getApplicationContext();
        zegoScreenCaptureManager.captureVideo = captureVideo.booleanValue();
        zegoScreenCaptureManager.captureAudio = captureAudio.booleanValue();
        zegoScreenCaptureManager.sampleRate = sampleRate.intValue();
        zegoScreenCaptureManager.channels = channels.intValue();
        zegoScreenCaptureManager.startCapture();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(21)
    public void stopCapture() {
        ServiceConnection serviceConnection = this.connection;
        if (serviceConnection != null) {
            this.context.unbindService(serviceConnection);
            this.connection = null;
        }
        ZegoScreenCapture zegoScreenCapture = this.screenCapture;
        if (zegoScreenCapture != null) {
            zegoScreenCapture.stopCapture();
            this.screenCapture = null;
        }
        ZegoAudioCapture zegoAudioCapture = this.audioCapture;
        if (zegoAudioCapture != null) {
            zegoAudioCapture.stopCapture();
            this.audioCapture = null;
        }
        MediaProjection mediaProjection = this.mediaProjection;
        if (mediaProjection != null) {
            mediaProjection.stop();
            this.mediaProjection = null;
        }
    }

    public static void stopScreenCapture() {
        instance.stopCapture();
    }

    private void updateMediaConfig() {
        ZegoScreenCapture zegoScreenCapture;
        if (this.audioCapture == null || (zegoScreenCapture = this.screenCapture) == null) {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback = this.eventHandler;
            if (iZegoScreenCaptureErrorCallback != null) {
                iZegoScreenCaptureErrorCallback.ERROR_NOT_START_CAPTURE();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 5);
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && !zegoScreenCapture.IsCapturing() && this.captureVideo) {
            stopCapture();
            startCapture();
            return;
        }
        if (i >= 29) {
            this.audioCapture.updateAudioConfig(this.captureAudio && this.sourceAudio, this.sampleRate, this.channels);
        } else {
            IZegoScreenCaptureErrorCallback iZegoScreenCaptureErrorCallback2 = this.eventHandler;
            if (iZegoScreenCaptureErrorCallback2 != null) {
                iZegoScreenCaptureErrorCallback2.ERROR_AUDIO_SYSTEM_NOT_SUPPORTED();
            }
            OnScreenCaptureExceptionOccurredNative(mThis, 2);
        }
        this.screenCapture.updateVideoConfig(this.captureVideo);
    }

    public static void updateScreenCaptureConfig(Boolean captureVideo, Boolean captureAudio, Integer sampleRate, Integer channels) {
        ZegoScreenCaptureManager zegoScreenCaptureManager = instance;
        zegoScreenCaptureManager.captureVideo = captureVideo.booleanValue();
        zegoScreenCaptureManager.captureAudio = captureAudio.booleanValue();
        zegoScreenCaptureManager.sampleRate = sampleRate.intValue();
        zegoScreenCaptureManager.channels = channels.intValue();
        zegoScreenCaptureManager.updateMediaConfig();
    }

    public void setThis(long pThis) {
        mThis = pThis;
    }
}
