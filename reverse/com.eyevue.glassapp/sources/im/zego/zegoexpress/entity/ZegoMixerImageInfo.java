package im.zego.zegoexpress.entity;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMixerImageInfo {
    public int displayMode;
    public String url;

    public ZegoMixerImageInfo(String url) {
        this(url, 0);
    }

    public ZegoMixerImageInfo(String url, int displayMode) {
        this.url = url;
        this.displayMode = displayMode;
    }
}
