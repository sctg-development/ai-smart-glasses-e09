package com.zego.zegoavkit2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoVideoCaptureFactory {
    public abstract ZegoVideoCaptureDevice create(String device_id);

    public abstract void destroy(ZegoVideoCaptureDevice vc);
}
