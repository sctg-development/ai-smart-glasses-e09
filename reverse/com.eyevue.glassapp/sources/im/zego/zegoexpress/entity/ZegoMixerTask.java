package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoMixImageCheckMode;
import im.zego.zegoexpress.constants.ZegoStreamAlignmentMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMixerTask {
    public boolean soundLevel;
    private ZegoStreamAlignmentMode streamAlignmentMode;
    private String taskID;
    public ZegoWatermark watermark;
    public ZegoMixerWhiteboard whiteboard;
    public ArrayList<ZegoMixerInput> inputList = new ArrayList<>();
    public ArrayList<ZegoMixerOutput> outputList = new ArrayList<>();
    public ZegoMixerAudioConfig audioConfig = new ZegoMixerAudioConfig();
    public ZegoMixerVideoConfig videoConfig = new ZegoMixerVideoConfig();
    public int backgroundColor = 0;
    public String backgroundImageURL = "";
    public ByteBuffer userData = null;
    public int userDataLength = 0;
    public HashMap<String, String> advancedConfig = new HashMap<>();
    public int minPlayStreamBufferLength = -1;
    public ZegoMixImageCheckMode mixImageCheckMode = ZegoMixImageCheckMode.NORMAL;

    public ZegoMixerTask(String taskID) {
        this.taskID = taskID;
    }

    public void enableSoundLevel(boolean enable) {
        this.soundLevel = enable;
    }

    public String getTaskID() {
        return this.taskID;
    }

    public void setAdvancedConfig(HashMap<String, String> advancedConfig) {
        this.advancedConfig = advancedConfig;
    }

    public void setAudioConfig(ZegoMixerAudioConfig config) {
        this.audioConfig = config;
    }

    public void setBackgroundColor(int backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public void setBackgroundImageURL(String backgroundImageURL) {
        this.backgroundImageURL = backgroundImageURL;
    }

    public void setInputList(ArrayList<ZegoMixerInput> inputList) {
        this.inputList = inputList;
    }

    public void setMinPlayStreamBufferLength(int minPlayStreamBufferLength) {
        this.minPlayStreamBufferLength = minPlayStreamBufferLength;
    }

    public void setMixImageCheckMode(ZegoMixImageCheckMode mixImageCheckMode) {
        this.mixImageCheckMode = mixImageCheckMode;
    }

    public void setOutputList(ArrayList<ZegoMixerOutput> outputList) {
        this.outputList = outputList;
    }

    public void setStreamAlignmentMode(ZegoStreamAlignmentMode mode) {
        this.streamAlignmentMode = mode;
    }

    public void setUserData(ByteBuffer data, int length) {
        this.userData = data;
        this.userDataLength = length;
    }

    public void setVideoConfig(ZegoMixerVideoConfig config) {
        this.videoConfig = config;
    }

    public void setWatermark(ZegoWatermark watermark) {
        this.watermark = watermark;
    }

    public void setWhiteboard(ZegoMixerWhiteboard whiteboard) {
        this.whiteboard = whiteboard;
    }
}
