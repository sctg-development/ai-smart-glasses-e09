package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoRangeSceneBindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneCreateItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneDestroyItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneItemEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneUnbindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemCommandCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemStatusCallback;
import im.zego.zegoexpress.entity.ZegoItemParam;
import im.zego.zegoexpress.entity.ZegoPosition;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoRangeSceneItem {
    public abstract void bindItem(long itemID, IZegoRangeSceneBindItemCallback callback);

    public abstract void createItem(ZegoItemParam param, IZegoRangeSceneCreateItemCallback callback);

    public abstract void destroyItem(long itemID, IZegoRangeSceneDestroyItemCallback callback);

    public abstract boolean setEventHandler(IZegoRangeSceneItemEventHandler handler);

    public abstract void unbindItem(long itemID, IZegoRangeSceneUnbindItemCallback callback);

    public abstract void updateItemCommand(long itemID, ZegoPosition position, int channel, byte[] command, IZegoRangeSceneUpdateItemCommandCallback callback);

    public abstract void updateItemStatus(long itemID, ZegoPosition position, int channel, byte[] status, IZegoRangeSceneUpdateItemStatusCallback callback);
}
