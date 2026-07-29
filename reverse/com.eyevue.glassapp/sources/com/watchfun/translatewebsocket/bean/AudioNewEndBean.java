package com.watchfun.translatewebsocket.bean;

/* JADX INFO: loaded from: classes6.dex */
public class AudioNewEndBean {
    private String audioFormat;
    private int messageId;
    private int outputSampleRate;
    private String startTimeId;
    private String type;

    public String getAudioFormat() {
        return this.audioFormat;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public int getOutputSampleRate() {
        return this.outputSampleRate;
    }

    public String getStartTimeId() {
        return this.startTimeId;
    }

    public String getType() {
        return this.type;
    }

    public void setAudioFormat(String str) {
        this.audioFormat = str;
    }

    public void setMessageId(int i) {
        this.messageId = i;
    }

    public void setOutputSampleRate(int i) {
        this.outputSampleRate = i;
    }

    public void setStartTimeId(String str) {
        this.startTimeId = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
