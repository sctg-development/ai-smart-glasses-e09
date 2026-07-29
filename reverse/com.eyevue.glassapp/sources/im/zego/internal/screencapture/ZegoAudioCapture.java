package im.zego.internal.screencapture;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioPlaybackCaptureConfiguration;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import defpackage.lf0;
import defpackage.mf0;
import defpackage.pxf;
import defpackage.y6c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioCapture {
    private static long mThis;
    private AudioRecord audioRecord;
    private AudioRecordThread audioThread;
    private ByteBuffer byteBuffer;
    private final IZegoScreenCaptureErrorCallback callback;
    private boolean capturing;
    private int channels;
    private final Context context;
    private final MediaProjection mediaProjection;
    private final int publishChannel;
    private int sampleRate;

    public class AudioRecordThread extends Thread {
        private volatile boolean keepAlive;

        public AudioRecordThread(String name) {
            super(name);
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int i;
            synchronized (ZegoAudioCapture.this) {
                try {
                    if (ZegoAudioCapture.this.audioRecord == null || ZegoAudioCapture.this.audioRecord.getRecordingState() == 3) {
                        while (this.keepAlive) {
                            synchronized (ZegoAudioCapture.this) {
                                try {
                                    if (ZegoAudioCapture.this.audioRecord == null) {
                                        return;
                                    } else {
                                        i = ZegoAudioCapture.this.audioRecord.read(ZegoAudioCapture.this.byteBuffer, ZegoAudioCapture.this.byteBuffer.capacity());
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (this.keepAlive && i > 0) {
                                ZegoAudioCapture.onRecordAudioFrame(ZegoAudioCapture.this.publishChannel, ZegoAudioCapture.this.byteBuffer, i, ZegoAudioCapture.this.sampleRate, ZegoAudioCapture.this.channels);
                            } else if (i == -3) {
                                this.keepAlive = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void stopThread() {
            this.keepAlive = false;
        }
    }

    public ZegoAudioCapture(Context context, int channels, int sampleRate, MediaProjection mediaProjection, int publishChannel, IZegoScreenCaptureErrorCallback callback) {
        this.context = context;
        this.mediaProjection = mediaProjection;
        this.channels = channels;
        this.sampleRate = sampleRate;
        this.publishChannel = publishChannel;
        this.callback = callback;
    }

    public static native int initCapture(int publish_channel_index);

    public static native int onRecordAudioFrame(int publish_channel_index, ByteBuffer buffer, int bufLen, int sampleRate, int channels);

    private synchronized void releaseAudio() {
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            audioRecord.stop();
            this.audioRecord.release();
            this.audioRecord = null;
        }
    }

    public static native int startCapture(int publish_channel_index);

    public static native int stopCapture(int publish_channel_index);

    @pxf(29)
    public boolean initCapture() {
        if (this.context.checkSelfPermission(y6c.G) != 0) {
            this.callback.ERROR_AUDIO_RECORD_PERMISSION_DENIED();
            ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 3);
            return false;
        }
        if (this.audioRecord != null) {
            this.callback.ERROR_CAPTURE_START_REPEATED();
            ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 6);
            return false;
        }
        if (this.channels == 0) {
            this.channels = 2;
        }
        if (this.sampleRate == 0) {
            this.sampleRate = 16000;
        }
        int i = this.channels == 2 ? 12 : 16;
        int minBufferSize = AudioRecord.getMinBufferSize(this.sampleRate, i, 2);
        if (minBufferSize < 0) {
            this.callback.ERROR_SYSTEM_EXCEPTION();
            ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 9);
            return false;
        }
        int i2 = minBufferSize * 2;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
        this.byteBuffer = byteBufferAllocateDirect;
        if (!byteBufferAllocateDirect.hasArray()) {
            this.callback.ERROR_AUDIO_CREATED_READ_BUFFER();
            ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 3);
            return false;
        }
        mf0.a();
        AudioPlaybackCaptureConfiguration audioPlaybackCaptureConfigurationBuild = lf0.a(this.mediaProjection).addMatchingUsage(1).addMatchingUsage(14).addMatchingUsage(0).build();
        AudioFormat.Builder builder = new AudioFormat.Builder();
        builder.setEncoding(2);
        builder.setSampleRate(this.sampleRate);
        builder.setChannelMask(i);
        AudioFormat audioFormatBuild = builder.build();
        AudioRecord.Builder builder2 = new AudioRecord.Builder();
        builder2.setAudioFormat(audioFormatBuild);
        builder2.setAudioPlaybackCaptureConfig(audioPlaybackCaptureConfigurationBuild);
        builder2.setBufferSizeInBytes(i2);
        AudioRecord audioRecordBuild = builder2.build();
        this.audioRecord = audioRecordBuild;
        if (audioRecordBuild != null && audioRecordBuild.getState() == 1) {
            return true;
        }
        this.callback.ERROR_AUDIO_RECORD_BUILD();
        ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 3);
        releaseAudio();
        return false;
    }

    public void setThis(long pThis) {
        mThis = pThis;
    }

    @pxf(29)
    public boolean startCapture() {
        if (!initCapture()) {
            return false;
        }
        try {
            this.audioRecord.startRecording();
            if (this.audioRecord.getRecordingState() != 3) {
                this.callback.ERROR_AUDIO_RECORD_BUILD();
                ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 3);
                return false;
            }
            initCapture(this.publishChannel);
            startCapture(this.publishChannel);
            AudioRecordThread audioRecordThread = new AudioRecordThread("ZegoAudioRecordThread");
            this.audioThread = audioRecordThread;
            audioRecordThread.start();
            this.capturing = true;
            return true;
        } catch (IllegalStateException unused) {
            this.callback.ERROR_AUDIO_RECORD_BUILD();
            ZegoScreenCaptureManager.OnScreenCaptureExceptionOccurredNative(mThis, 3);
            return false;
        }
    }

    public void stopCapture() {
        this.capturing = false;
        stopCapture(this.publishChannel);
        AudioRecordThread audioRecordThread = this.audioThread;
        if (audioRecordThread != null) {
            audioRecordThread.stopThread();
            this.audioThread = null;
        }
        releaseAudio();
    }

    @pxf(29)
    public void updateAudioConfig(boolean captureAudio, int sampleRate, int channels) {
        if (captureAudio && !this.capturing) {
            startCapture();
            return;
        }
        if (!captureAudio && this.capturing) {
            stopCapture();
            return;
        }
        if (captureAudio) {
            if (sampleRate == this.sampleRate && channels == this.channels) {
                return;
            }
            stopCapture();
            this.sampleRate = sampleRate;
            this.channels = channels;
            startCapture();
        }
    }
}
