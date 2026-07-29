package im.zego.zegoexpress.entity;

import android.graphics.Rect;
import im.zego.zegoexpress.constants.ZegoMixRenderMode;
import im.zego.zegoexpress.constants.ZegoMixerInputContentType;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMixerInput {
    public HashMap<String, String> advancedConfig;
    public int audioDirection;
    public ZegoMixerInputContentType contentType;
    public int cornerRadius;
    public ZegoMixerImageInfo imageInfo;
    public boolean isAudioFocus;
    public ZegoLabelInfo label;
    public Rect layout;
    public ZegoMixRenderMode renderMode;
    public int soundLevelID;
    public String streamID;
    public int volume;

    public ZegoMixerInput(String streamID, ZegoMixerInputContentType contentType, Rect layout) {
        this.streamID = streamID;
        this.contentType = contentType;
        this.layout = layout;
        this.soundLevelID = 0;
        this.volume = 100;
        this.isAudioFocus = false;
        this.audioDirection = -1;
        this.label = new ZegoLabelInfo("");
        this.renderMode = ZegoMixRenderMode.FILL;
        this.imageInfo = new ZegoMixerImageInfo("");
        this.cornerRadius = 0;
        this.advancedConfig = new HashMap<>();
    }

    public ZegoMixerInput(String streamID, ZegoMixerInputContentType contentType, Rect layout, int soundLevelID) {
        this.streamID = streamID;
        this.contentType = contentType;
        this.layout = layout;
        this.soundLevelID = soundLevelID;
        this.volume = 100;
        this.isAudioFocus = false;
        this.audioDirection = -1;
        this.label = new ZegoLabelInfo("");
        this.renderMode = ZegoMixRenderMode.FILL;
        this.imageInfo = new ZegoMixerImageInfo("");
        this.cornerRadius = 0;
        this.advancedConfig = new HashMap<>();
    }

    public ZegoMixerInput(String streamID, ZegoMixerInputContentType contentType, Rect layout, int soundLevelID, boolean isAudioFocus, int audioDirection) {
        this.streamID = streamID;
        this.contentType = contentType;
        this.layout = layout;
        this.soundLevelID = soundLevelID;
        this.volume = 100;
        this.isAudioFocus = isAudioFocus;
        this.audioDirection = audioDirection;
        this.label = new ZegoLabelInfo("");
        this.renderMode = ZegoMixRenderMode.FILL;
        this.imageInfo = new ZegoMixerImageInfo("");
        this.cornerRadius = 0;
        this.advancedConfig = new HashMap<>();
    }
}
