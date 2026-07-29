package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoCopyrightedMusicBillingMode;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicVendorID;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCopyrightedMusicRequestConfig {
    public String masterID;
    public String roomID;
    public String songID;
    public ZegoCopyrightedMusicBillingMode mode = ZegoCopyrightedMusicBillingMode.getZegoCopyrightedMusicBillingMode(0);
    public ZegoCopyrightedMusicVendorID vendorID = ZegoCopyrightedMusicVendorID.getZegoCopyrightedMusicVendorID(0);
    public int sceneID = 0;
}
