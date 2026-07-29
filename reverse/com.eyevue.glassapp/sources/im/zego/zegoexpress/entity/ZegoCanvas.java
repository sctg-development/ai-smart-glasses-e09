package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoViewMode;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCanvas {
    public Object view;
    public ZegoViewMode viewMode = ZegoViewMode.ASPECT_FIT;
    public int backgroundColor = 0;
    public boolean alphaBlend = false;

    public ZegoCanvas(Object view) {
        this.view = view;
    }
}
