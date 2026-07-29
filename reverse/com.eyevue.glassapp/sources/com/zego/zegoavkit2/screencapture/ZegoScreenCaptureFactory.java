package com.zego.zegoavkit2.screencapture;

import android.content.Context;
import android.media.projection.MediaProjection;
import com.zego.zegoavkit2.ZegoVideoCaptureDevice;
import com.zego.zegoavkit2.ZegoVideoCaptureFactory;
import defpackage.pxf;

/* JADX INFO: loaded from: classes6.dex */
@pxf(21)
public class ZegoScreenCaptureFactory extends ZegoVideoCaptureFactory {
    public static final int SCREEN_CAPTURE_SIZE_DEFAULT = 0;
    private Context mContext;
    private volatile ZegoScreenCaptureDevice mDevice = null;
    private volatile MediaProjection mMediaProjection = null;
    private volatile int mCaptureWidth = 0;
    private volatile int mCaptureHeight = 0;

    public ZegoScreenCaptureFactory(Context context) {
        this.mContext = context;
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureFactory
    public ZegoVideoCaptureDevice create(String device_id) {
        if (this.mDevice == null) {
            this.mDevice = new ZegoScreenCaptureDevice(this.mContext, this.mMediaProjection, this.mCaptureWidth, this.mCaptureHeight);
        }
        return this.mDevice;
    }

    @Override // com.zego.zegoavkit2.ZegoVideoCaptureFactory
    public void destroy(ZegoVideoCaptureDevice vc) {
        if (vc == this.mDevice) {
            if (this.mMediaProjection != null) {
                this.mMediaProjection.stop();
                this.mMediaProjection = null;
            }
            this.mDevice = null;
        }
    }

    public void setCaptureResolution(int captureWidth, int captureHeight) {
        if (!(captureWidth == 0 && captureHeight == 0) && captureWidth <= 0 && captureHeight <= 0) {
            return;
        }
        this.mCaptureWidth = captureWidth;
        this.mCaptureHeight = captureHeight;
        ZegoScreenCaptureDevice zegoScreenCaptureDevice = this.mDevice;
        if (zegoScreenCaptureDevice != null) {
            zegoScreenCaptureDevice.setCaptureResolution(captureWidth, captureHeight);
        }
    }

    public void setMediaProjection(MediaProjection mediaProjection) {
        this.mMediaProjection = mediaProjection;
        ZegoScreenCaptureDevice zegoScreenCaptureDevice = this.mDevice;
        if (zegoScreenCaptureDevice != null) {
            zegoScreenCaptureDevice.setMediaProjection(mediaProjection);
        }
    }
}
