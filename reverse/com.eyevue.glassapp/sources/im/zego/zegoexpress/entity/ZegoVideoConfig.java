package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoVideoCodecID;
import im.zego.zegoexpress.constants.ZegoVideoConfigPreset;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoVideoConfig {
    public int bitrate;
    public int captureHeight;
    public int captureWidth;
    public ZegoVideoCodecID codecID;
    public int encodeHeight;
    public int encodeWidth;
    public int fps;
    public int keyFrameInterval;

    /* JADX INFO: renamed from: im.zego.zegoexpress.entity.ZegoVideoConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset;

        static {
            int[] iArr = new int[ZegoVideoConfigPreset.values().length];
            $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset = iArr;
            try {
                iArr[ZegoVideoConfigPreset.PRESET_180P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[ZegoVideoConfigPreset.PRESET_270P.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[ZegoVideoConfigPreset.PRESET_360P.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[ZegoVideoConfigPreset.PRESET_540P.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[ZegoVideoConfigPreset.PRESET_720P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[ZegoVideoConfigPreset.PRESET_1080P.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ZegoVideoConfig(ZegoVideoConfigPreset preset) {
        this.codecID = ZegoVideoCodecID.DEFAULT;
        this.keyFrameInterval = 2;
        switch (AnonymousClass1.$SwitchMap$im$zego$zegoexpress$constants$ZegoVideoConfigPreset[preset.ordinal()]) {
            case 1:
                this.captureWidth = 180;
                this.captureHeight = 320;
                this.encodeWidth = 180;
                this.encodeHeight = 320;
                this.bitrate = 300;
                this.fps = 15;
                break;
            case 2:
                this.captureWidth = 270;
                this.captureHeight = 480;
                this.encodeWidth = 270;
                this.encodeHeight = 480;
                this.bitrate = 400;
                this.fps = 15;
                break;
            case 3:
                this.captureWidth = 360;
                this.captureHeight = 640;
                this.encodeWidth = 360;
                this.encodeHeight = 640;
                this.bitrate = 600;
                this.fps = 15;
                break;
            case 4:
                this.captureWidth = 540;
                this.captureHeight = 960;
                this.encodeWidth = 540;
                this.encodeHeight = 960;
                this.bitrate = 1200;
                this.fps = 15;
                break;
            case 5:
                this.captureWidth = 720;
                this.captureHeight = 1280;
                this.encodeWidth = 720;
                this.encodeHeight = 1280;
                this.bitrate = 1500;
                this.fps = 15;
                break;
            case 6:
                this.captureWidth = 1080;
                this.captureHeight = 1920;
                this.encodeWidth = 1080;
                this.encodeHeight = 1920;
                this.bitrate = 3000;
                this.fps = 15;
                break;
        }
    }

    public void setCaptureResolution(int width, int height) {
        this.captureWidth = width;
        this.captureHeight = height;
    }

    public void setCodecID(ZegoVideoCodecID codecID) {
        this.codecID = codecID;
    }

    public void setEncodeResolution(int width, int height) {
        this.encodeWidth = width;
        this.encodeHeight = height;
    }

    public void setVideoBitrate(int bitrate) {
        this.bitrate = bitrate;
    }

    public void setVideoFPS(int fps) {
        this.fps = fps;
    }

    public ZegoVideoConfig() {
        this(ZegoVideoConfigPreset.PRESET_360P);
    }
}
