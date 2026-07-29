package com.zego.zegoavkit2;

import com.zego.zegoavkit2.videocapture.ZegoTrafficControlCallback;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoExternalVideoCapture {
    public static native boolean setTrafficControlCallback(ZegoTrafficControlCallback callback, int channelIndex);

    public static native boolean setVideoCaptureFactory(ZegoVideoCaptureFactory factory, int channelIndex);
}
