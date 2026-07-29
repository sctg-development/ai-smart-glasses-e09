package com.zego.zegoavkit2.videocapture;

/* JADX INFO: loaded from: classes6.dex */
public class TrafficControlQuality {
    private int videoBitrate;
    private int videoFrameRate;
    private int videoHeight;
    private int videoWidth;

    public TrafficControlQuality(int bitrate, int frameRate, int width, int height) {
        this.videoBitrate = bitrate;
        this.videoFrameRate = frameRate;
        this.videoWidth = width;
        this.videoHeight = height;
    }

    public int getVideoBitrate() {
        return this.videoBitrate;
    }

    public int getVideoFrameRate() {
        return this.videoFrameRate;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }
}
