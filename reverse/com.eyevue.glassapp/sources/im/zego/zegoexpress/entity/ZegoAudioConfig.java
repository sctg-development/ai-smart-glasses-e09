package im.zego.zegoexpress.entity;

import defpackage.u0d;
import im.zego.zegoexpress.constants.ZegoAudioChannel;
import im.zego.zegoexpress.constants.ZegoAudioCodecID;
import im.zego.zegoexpress.constants.ZegoAudioConfigPreset;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioConfig {
    public int bitrate;
    public ZegoAudioChannel channel;
    public ZegoAudioCodecID codecID;

    /* JADX INFO: renamed from: im.zego.zegoexpress.entity.ZegoAudioConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset;

        static {
            int[] iArr = new int[ZegoAudioConfigPreset.values().length];
            $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset = iArr;
            try {
                iArr[ZegoAudioConfigPreset.BASIC_QUALITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset[ZegoAudioConfigPreset.STANDARD_QUALITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset[ZegoAudioConfigPreset.STANDARD_QUALITY_STEREO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset[ZegoAudioConfigPreset.HIGH_QUALITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset[ZegoAudioConfigPreset.HIGH_QUALITY_STEREO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ZegoAudioConfig() {
        this(ZegoAudioConfigPreset.STANDARD_QUALITY);
    }

    public ZegoAudioConfig(ZegoAudioConfigPreset presetType) {
        this.codecID = ZegoAudioCodecID.DEFAULT;
        int i = AnonymousClass1.$SwitchMap$im$zego$zegoexpress$constants$ZegoAudioConfigPreset[presetType.ordinal()];
        if (i == 1) {
            this.bitrate = 16;
            this.channel = ZegoAudioChannel.MONO;
            return;
        }
        if (i == 2) {
            this.bitrate = 48;
            this.channel = ZegoAudioChannel.MONO;
            return;
        }
        if (i == 3) {
            this.bitrate = 56;
            this.channel = ZegoAudioChannel.STEREO;
        } else if (i == 4) {
            this.bitrate = 128;
            this.channel = ZegoAudioChannel.MONO;
        } else {
            if (i != 5) {
                return;
            }
            this.bitrate = u0d.x;
            this.channel = ZegoAudioChannel.STEREO;
        }
    }
}
