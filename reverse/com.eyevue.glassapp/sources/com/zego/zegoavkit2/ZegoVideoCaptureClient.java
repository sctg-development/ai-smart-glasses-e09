package com.zego.zegoavkit2;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoVideoCaptureClient implements ZegoVideoCaptureDevice.Client {
    private long pthis = 0;

    private static native void destroy(long pthis);

    private static native SurfaceTexture get_surface_texture(long pthis);

    private static native int on_byte_array_frame_captured(long pthis, byte[] data, int size, int width, int height, int[] strides, int rotation, int pixel_format, long reference_time, int reference_time_scale);

    private static native int on_byte_buffer_frame_captured(long pthis, ByteBuffer data, int size, int width, int height, int[] strides, int rotation, int pixel_format, long reference_time, int reference_time_scale);

    private static native int on_encoded_frame_captured(long pthis, ByteBuffer data, int size, int width, int height, int codec_type, int rotation, boolean is_key_frame, double reference_time_ms);

    private static native int on_take_snapshot(long pthis, Bitmap image);

    private static native int on_texture_captured(long pthis, int texture_id, int width, int height, double reference_time_ms);

    private static native void reset_texture_context(long pthis);

    private int setThis(long pthis) {
        this.pthis = pthis;
        return 0;
    }

    private static native void set_fill_mode(long pthis, int mode);

    private static native void set_flip_mode(long pthis, int mode);

    private static native void set_rotation(long pthis, int rotation);

    private static native void set_status_reason(long pthis, boolean is_closed, int reason);

    private static native void set_texture_resolution(long pthis, int width, int height);

    private static native void set_transform_matrix(long pthis, float[] matrix);

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void destroy() {
        destroy(this.pthis);
        this.pthis = 0L;
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public SurfaceTexture getSurfaceTexture() {
        long j = this.pthis;
        if (j != 0) {
            return get_surface_texture(j);
        }
        return null;
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void onByteBufferFrameCaptured(byte[] data, int size, ZegoVideoCaptureDevice.VideoCaptureFormat frame_format, long reference_time, int reference_time_scale) {
        long j = this.pthis;
        if (j != 0) {
            on_byte_array_frame_captured(j, data, size, frame_format.width, frame_format.height, frame_format.strides, frame_format.rotation, frame_format.pixel_format, reference_time, reference_time_scale);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void onEncodedFrameCaptured(ByteBuffer data, int size, ZegoVideoCaptureDevice.VideoCodecConfig config, boolean is_key_frame, double reference_time_ms) {
        long j = this.pthis;
        if (j != 0) {
            on_encoded_frame_captured(j, data, size, config.width, config.height, config.codec_type, config.rotation, is_key_frame, reference_time_ms);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void onTakeSnapshot(Bitmap image) {
        long j = this.pthis;
        if (j != 0) {
            on_take_snapshot(j, image);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void onTextureCaptured(int texture_id, int width, int height, double reference_time_ms) {
        long j = this.pthis;
        if (j != 0) {
            on_texture_captured(j, texture_id, width, height, reference_time_ms);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void resetTextureContext() {
        long j = this.pthis;
        if (j != 0) {
            reset_texture_context(j);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setFillMode(int mode) {
        long j = this.pthis;
        if (j != 0) {
            set_fill_mode(j, mode);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setFlipMode(int mode) {
        long j = this.pthis;
        if (j != 0) {
            set_flip_mode(j, mode);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setRotation(int rotation) {
        long j = this.pthis;
        if (j != 0) {
            set_rotation(j, rotation);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setStatusReason(boolean is_closed, int reason) {
        long j = this.pthis;
        if (j != 0) {
            set_status_reason(j, is_closed, reason);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setTextureResolution(int width, int height) {
        long j = this.pthis;
        if (j != 0) {
            set_texture_resolution(j, width, height);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void setTransformMatrix(float[] matrix) {
        long j = this.pthis;
        if (j != 0) {
            set_transform_matrix(j, matrix);
        }
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureDevice.Client
    public void onByteBufferFrameCaptured(ByteBuffer data, int size, ZegoVideoCaptureDevice.VideoCaptureFormat frame_format, long reference_time, int reference_time_scale) {
        long j = this.pthis;
        if (j != 0) {
            on_byte_buffer_frame_captured(j, data, size, frame_format.width, frame_format.height, frame_format.strides, frame_format.rotation, frame_format.pixel_format, reference_time, reference_time_scale);
        }
    }
}
