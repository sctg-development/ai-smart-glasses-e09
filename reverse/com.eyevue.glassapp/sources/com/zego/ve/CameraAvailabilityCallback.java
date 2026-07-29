package com.zego.ve;

import android.hardware.camera2.CameraManager;
import defpackage.pxf;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
@pxf(21)
public class CameraAvailabilityCallback extends CameraManager.AvailabilityCallback {
    private String mBackCameraId;
    private String mFrontCameraId;
    private Listener mListener;
    private final AtomicLong mThis;

    public interface Listener {
        void onCameraAvailable(long j, String str);

        void onCameraUnavailable(long j, String str);
    }

    public CameraAvailabilityCallback(long j, int i, int i2, Listener listener) {
        AtomicLong atomicLong = new AtomicLong();
        this.mThis = atomicLong;
        this.mFrontCameraId = null;
        this.mBackCameraId = null;
        atomicLong.set(j);
        this.mListener = listener;
        this.mFrontCameraId = String.valueOf(i);
        this.mBackCameraId = String.valueOf(i2);
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraAvailable(String str) {
        long j = this.mThis.get();
        if (j != 0) {
            if (str.equals(this.mFrontCameraId) || str.equals(this.mBackCameraId)) {
                this.mListener.onCameraAvailable(j, str);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public void onCameraUnavailable(String str) {
        long j = this.mThis.get();
        if (j != 0) {
            if (str.equals(this.mFrontCameraId) || str.equals(this.mBackCameraId)) {
                this.mListener.onCameraUnavailable(j, str);
            }
        }
    }

    public void uninit() {
        this.mThis.set(0L);
    }
}
