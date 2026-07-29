package com.eyevue.common.bean.adconfig;

/* JADX INFO: loaded from: classes4.dex */
public class AdConfigInfoBean {
    private String description;
    private int id;
    private String imageUrl;
    private int interstitialId;
    private String redirectPath;

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public int getInterstitialId() {
        return this.interstitialId;
    }

    public String getRedirectPath() {
        return this.redirectPath;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setInterstitialId(int interstitialId) {
        this.interstitialId = interstitialId;
    }

    public void setRedirectPath(String redirectPath) {
        this.redirectPath = redirectPath;
    }
}
