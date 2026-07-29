package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoItemParam;
import im.zego.zegoexpress.entity.ZegoPosition;
import im.zego.zegoexpress.entity.ZegoSeq;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneItemJniAPI {
    public static native int bindItem(int rangeSceneHandle, ZegoSeq seq, long itemID);

    public static native int createItem(int rangeSceneHandle, ZegoSeq seq, ZegoItemParam param);

    public static native int destroyItem(int rangeSceneHandle, ZegoSeq seq, long itemID);

    public static native int unbindItem(int rangeSceneHandle, ZegoSeq seq, long itemID);

    public static native int updateItemCommand(int rangeSceneHandle, ZegoSeq seq, long itemID, ZegoPosition position, int channel, byte[] command);

    public static native int updateItemStatus(int rangeSceneHandle, ZegoSeq seq, long itemID, ZegoPosition position, int channel, byte[] status);
}
