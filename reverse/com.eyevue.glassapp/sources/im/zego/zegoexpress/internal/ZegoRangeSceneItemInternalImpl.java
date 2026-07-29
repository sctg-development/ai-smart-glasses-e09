package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoExpressErrorCode;
import im.zego.zegoexpress.ZegoRangeScene;
import im.zego.zegoexpress.ZegoRangeSceneItem;
import im.zego.zegoexpress.callback.IZegoRangeSceneBindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneCreateItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneDestroyItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneItemEventHandler;
import im.zego.zegoexpress.callback.IZegoRangeSceneUnbindItemCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemCommandCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneUpdateItemStatusCallback;
import im.zego.zegoexpress.entity.ZegoItemParam;
import im.zego.zegoexpress.entity.ZegoPosition;
import im.zego.zegoexpress.entity.ZegoSeq;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneItemInternalImpl extends ZegoRangeSceneItem {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    private int rangeSceneHandle;

    public ZegoRangeSceneItemInternalImpl(int rangeSceneHandle) {
        this.rangeSceneHandle = rangeSceneHandle;
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void bindItem(final long itemID, final IZegoRangeSceneBindItemCallback callback) {
        ZegoSeq zegoSeq = new ZegoSeq();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        final int iBindItem = value != null ? ZegoRangeSceneItemJniAPI.bindItem(this.rangeSceneHandle, zegoSeq, itemID) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iBindItem == 0) {
                value.bindItemCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.3
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneBindItemCallback iZegoRangeSceneBindItemCallback = callback;
                        if (iZegoRangeSceneBindItemCallback == null || iZegoRangeSceneBindItemCallback == null) {
                            return;
                        }
                        iZegoRangeSceneBindItemCallback.onBindItemCallback(iBindItem, itemID);
                    }
                });
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void createItem(final ZegoItemParam param, final IZegoRangeSceneCreateItemCallback callback) {
        ZegoSeq zegoSeq = new ZegoSeq();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        final int iCreateItem = value != null ? ZegoRangeSceneItemJniAPI.createItem(this.rangeSceneHandle, zegoSeq, param) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iCreateItem == 0) {
                value.createItemCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneCreateItemCallback iZegoRangeSceneCreateItemCallback = callback;
                        if (iZegoRangeSceneCreateItemCallback == null || iZegoRangeSceneCreateItemCallback == null) {
                            return;
                        }
                        iZegoRangeSceneCreateItemCallback.onCreateItemCallback(iCreateItem, param.itemID);
                    }
                });
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void destroyItem(final long itemID, final IZegoRangeSceneDestroyItemCallback callback) {
        ZegoSeq zegoSeq = new ZegoSeq();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        final int iDestroyItem = value != null ? ZegoRangeSceneItemJniAPI.destroyItem(this.rangeSceneHandle, zegoSeq, itemID) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iDestroyItem == 0) {
                value.destroyItemCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.2
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneDestroyItemCallback iZegoRangeSceneDestroyItemCallback = callback;
                        if (iZegoRangeSceneDestroyItemCallback == null || iZegoRangeSceneDestroyItemCallback == null) {
                            return;
                        }
                        iZegoRangeSceneDestroyItemCallback.onDestroyItemCallback(iDestroyItem, itemID);
                    }
                });
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public boolean setEventHandler(IZegoRangeSceneItemEventHandler handler) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                entry.getValue().rangeSceneItemEventHandler = handler;
                return true;
            }
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void unbindItem(final long itemID, final IZegoRangeSceneUnbindItemCallback callback) {
        ZegoSeq zegoSeq = new ZegoSeq();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        final int iUnbindItem = value != null ? ZegoRangeSceneItemJniAPI.unbindItem(this.rangeSceneHandle, zegoSeq, itemID) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iUnbindItem == 0) {
                value.unbindItemCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.4
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneUnbindItemCallback iZegoRangeSceneUnbindItemCallback = callback;
                        if (iZegoRangeSceneUnbindItemCallback == null || iZegoRangeSceneUnbindItemCallback == null) {
                            return;
                        }
                        iZegoRangeSceneUnbindItemCallback.onUnbindItemCallback(iUnbindItem, itemID);
                    }
                });
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void updateItemCommand(final long itemID, ZegoPosition position, int channel, byte[] command, final IZegoRangeSceneUpdateItemCommandCallback callback) {
        ZegoRangeSceneInternalImpl.HandleAndHandler handleAndHandler;
        Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> next;
        ZegoSeq zegoSeq = new ZegoSeq();
        Iterator<Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler>> it = ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet().iterator();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        loop0: while (true) {
            handleAndHandler = value;
            do {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    next = it.next();
                }
            } while (next.getValue().rangeSceneHandle != this.rangeSceneHandle);
            value = next.getValue();
        }
        final int iUpdateItemCommand = handleAndHandler != null ? ZegoRangeSceneItemJniAPI.updateItemCommand(this.rangeSceneHandle, zegoSeq, itemID, position, channel, command) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iUpdateItemCommand == 0) {
                handleAndHandler.updateItemCommandCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.6
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneUpdateItemCommandCallback iZegoRangeSceneUpdateItemCommandCallback = callback;
                        if (iZegoRangeSceneUpdateItemCommandCallback == null || iZegoRangeSceneUpdateItemCommandCallback == null) {
                            return;
                        }
                        iZegoRangeSceneUpdateItemCommandCallback.onUpdateItemCommandCallback(iUpdateItemCommand, itemID);
                    }
                });
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneItem
    public void updateItemStatus(final long itemID, ZegoPosition position, int channel, byte[] status, final IZegoRangeSceneUpdateItemStatusCallback callback) {
        ZegoRangeSceneInternalImpl.HandleAndHandler handleAndHandler;
        Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> next;
        ZegoSeq zegoSeq = new ZegoSeq();
        Iterator<Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler>> it = ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet().iterator();
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        loop0: while (true) {
            handleAndHandler = value;
            do {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    next = it.next();
                }
            } while (next.getValue().rangeSceneHandle != this.rangeSceneHandle);
            value = next.getValue();
        }
        final int iUpdateItemStatus = handleAndHandler != null ? ZegoRangeSceneItemJniAPI.updateItemStatus(this.rangeSceneHandle, zegoSeq, itemID, position, channel, status) : ZegoExpressErrorCode.RangeSceneNoInstance;
        if (callback != null) {
            if (iUpdateItemStatus == 0) {
                handleAndHandler.updateItemStatusCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
            } else {
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeSceneItemInternalImpl.5
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoRangeSceneUpdateItemStatusCallback iZegoRangeSceneUpdateItemStatusCallback = callback;
                        if (iZegoRangeSceneUpdateItemStatusCallback == null || iZegoRangeSceneUpdateItemStatusCallback == null) {
                            return;
                        }
                        iZegoRangeSceneUpdateItemStatusCallback.onUpdateItemStatusCallback(iUpdateItemStatus, itemID);
                    }
                });
            }
        }
    }
}
