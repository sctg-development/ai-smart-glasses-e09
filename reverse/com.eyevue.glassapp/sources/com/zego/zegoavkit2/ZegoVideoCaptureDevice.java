package com.zego.zegoavkit2;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoVideoCaptureDevice {
    public static final int PIXEL_BUFFER_TYPE_CV_PIXEL_BUFFER = 2;
    public static final int PIXEL_BUFFER_TYPE_ENCODED_FRAME = 16;
    public static final int PIXEL_BUFFER_TYPE_GL_TEXTURE_2D = 8;
    public static final int PIXEL_BUFFER_TYPE_GL_TEXTURE_EXTERNAL_OES = 64;
    public static final int PIXEL_BUFFER_TYPE_MEM = 1;
    public static final int PIXEL_BUFFER_TYPE_SURFACE_TEXTURE = 4;
    public static final int PIXEL_BUFFER_TYPE_UNKNOWN = 0;
    public static final int PIXEL_FORMAT_BGRA32 = 4;
    public static final int PIXEL_FORMAT_I420 = 1;
    public static final int PIXEL_FORMAT_NV12 = 2;
    public static final int PIXEL_FORMAT_NV21 = 3;
    public static final int PIXEL_FORMAT_RGBA32 = 5;
    public static final int PIXEL_FORMAT_UNKNOWN = 0;

    public interface Client {
        void destroy();

        SurfaceTexture getSurfaceTexture();

        void onByteBufferFrameCaptured(ByteBuffer data, int size, VideoCaptureFormat frame_format, long reference_time, int reference_time_scale);

        void onByteBufferFrameCaptured(byte[] data, int size, VideoCaptureFormat frame_format, long reference_time, int reference_time_scale);

        void onEncodedFrameCaptured(ByteBuffer data, int size, VideoCodecConfig config, boolean is_key_frame, double reference_time_scale);

        void onTakeSnapshot(Bitmap image);

        void onTextureCaptured(int texture_id, int width, int height, double reference_time_ms);

        void resetTextureContext();

        void setFillMode(int mode);

        void setFlipMode(int mode);

        void setRotation(int rotation);

        void setStatusReason(boolean is_closed, int reason);

        void setTextureResolution(int width, int height);

        void setTransformMatrix(float[] matrix);
    }

    public static class VideoCaptureFormat {
        public int[] strides = {0, 0, 0, 0};
        public int width = 0;
        public int height = 0;
        public int rotation = 0;
        public int pixel_format = 0;
    }

    public static class VideoCodecConfig {
        public int width = 0;
        public int height = 0;
        public int codec_type = 0;
        public int rotation = 0;
    }

    public static class ZegoVideoCodecType {
        public static final int ZegoVideoCodecTypeAVCANNEXB = 1;
        public static final int ZegoVideoCodecTypeAVCAVCC = 0;
        public static final int ZegoVideoCodecTypeHEVCANNEXB = 4;
        public static final int ZegoVideoCodecTypeHEVCAVCC = 3;
        public static final int ZegoVideoCodecTypeVP8 = 2;
    }

    public static class ZegoVideoFlipMode {
        public static final int Horizontal = 1;
        public static final int None = 0;
        public static final int Vertical = 2;
    }

    public abstract void allocateAndStart(Client client);

    public abstract int enableTorch(boolean bEnable);

    public abstract int setCaptureRotation(int nRotation);

    public abstract int setFrameRate(int framerate);

    public abstract int setFrontCam(int bFront);

    public abstract int setPowerlineFreq(int nFreq);

    public abstract int setResolution(int width, int height);

    public abstract int setView(View view);

    public abstract int setViewMode(int nMode);

    public abstract int setViewRotation(int nRotation);

    public abstract int startCapture();

    public abstract int startPreview();

    public abstract void stopAndDeAllocate();

    public abstract int stopCapture();

    public abstract int stopPreview();

    public abstract int supportBufferType();

    public abstract int takeSnapshot();
}
