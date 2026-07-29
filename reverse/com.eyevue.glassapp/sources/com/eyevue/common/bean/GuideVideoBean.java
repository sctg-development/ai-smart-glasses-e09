package com.eyevue.common.bean;

import com.google.gson.annotations.SerializedName;
import com.watchfun.voicenotes.CommonWebViewActivity;

/* JADX INFO: loaded from: classes4.dex */
public class GuideVideoBean {

    @SerializedName("id")
    private int id;

    @SerializedName("remark")
    private String remark;

    @SerializedName("sortNum")
    private int sortNum;

    @SerializedName("tips")
    private String tips;

    @SerializedName(CommonWebViewActivity.N)
    private String title;

    @SerializedName("videoUrl")
    private String videoUrl;

    public int getId() {
        return this.id;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getSortNum() {
        return this.sortNum;
    }

    public String getTile() {
        return this.title;
    }

    public String getTips() {
        return this.tips;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setSortNum(int sortNum) {
        this.sortNum = sortNum;
    }

    public void setTile(String tile) {
        this.title = tile;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
}
