package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoResourceType;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCustomPlayerResourceConfig {
    public ZegoResourceType afterPublish;
    public ZegoResourceType beforePublish;
    public ZegoResourceType publishing;

    public ZegoCustomPlayerResourceConfig() {
        ZegoResourceType zegoResourceType = ZegoResourceType.RTC;
        this.beforePublish = zegoResourceType;
        this.publishing = zegoResourceType;
        this.afterPublish = zegoResourceType;
    }
}
