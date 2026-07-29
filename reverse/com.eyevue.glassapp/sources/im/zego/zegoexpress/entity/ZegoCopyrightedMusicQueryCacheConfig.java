package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoCopyrightedMusicResourceQualityType;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicResourceType;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicVendorID;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCopyrightedMusicQueryCacheConfig {
    public String songID;
    public ZegoCopyrightedMusicResourceType resourceType = ZegoCopyrightedMusicResourceType.getZegoCopyrightedMusicResourceType(0);
    public ZegoCopyrightedMusicResourceQualityType resourceQualityType = ZegoCopyrightedMusicResourceQualityType.getZegoCopyrightedMusicResourceQualityType(0);
    public ZegoCopyrightedMusicVendorID vendorID = ZegoCopyrightedMusicVendorID.getZegoCopyrightedMusicVendorID(0);
}
