package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoRealTimeSequentialDataManager;
import im.zego.zegoexpress.callback.IZegoRealTimeSequentialDataEventHandler;
import im.zego.zegoexpress.callback.IZegoRealTimeSequentialDataSentCallback;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoRealTimeSequentialDataManagerInternalImpl extends ZegoRealTimeSequentialDataManager {
    public static Handler uiHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoRealTimeSequentialDataManager, IdxAndHandler> idxAndEventHandler = new ConcurrentHashMap<>();

    public static class IdxAndHandler {
        ConcurrentHashMap<Integer, IZegoRealTimeSequentialDataSentCallback> dataSentCallbackHashMap;
        IZegoRealTimeSequentialDataEventHandler eventHandler;
        int managerIndex;

        public IdxAndHandler(int idx) {
            this.managerIndex = idx;
        }
    }

    public static ZegoRealTimeSequentialDataManager createRealTimeSequentialDataManager(String roomID) {
        int iCreateRealTimeSequentialDataManagerJni = createRealTimeSequentialDataManagerJni(roomID);
        if (iCreateRealTimeSequentialDataManagerJni < 0) {
            return null;
        }
        ZegoRealTimeSequentialDataManagerInternalImpl zegoRealTimeSequentialDataManagerInternalImpl = new ZegoRealTimeSequentialDataManagerInternalImpl();
        IdxAndHandler idxAndHandler = new IdxAndHandler(iCreateRealTimeSequentialDataManagerJni);
        idxAndHandler.dataSentCallbackHashMap = new ConcurrentHashMap<>();
        idxAndEventHandler.put(zegoRealTimeSequentialDataManagerInternalImpl, idxAndHandler);
        return zegoRealTimeSequentialDataManagerInternalImpl;
    }

    public static native int createRealTimeSequentialDataManagerJni(String roomID);

    public static void destroyRealTimeSequentialDataManager(ZegoRealTimeSequentialDataManager manager) {
        Iterator<Map.Entry<ZegoRealTimeSequentialDataManager, IdxAndHandler>> it = idxAndEventHandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoRealTimeSequentialDataManager, IdxAndHandler> next = it.next();
            if (next.getKey() == manager) {
                next.getValue().eventHandler = null;
                Iterator<Map.Entry<Integer, IZegoRealTimeSequentialDataSentCallback>> it2 = next.getValue().dataSentCallbackHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                    it2.remove();
                }
                next.getValue().dataSentCallbackHashMap = null;
                destroyRealTimeSequentialDataManagerJni(next.getValue().managerIndex);
                it.remove();
                return;
            }
        }
    }

    public static native int destroyRealTimeSequentialDataManagerJni(int index);

    public static void onRealTimeSequentialDataSent(int index, final int errorCode, int seq) {
        for (Map.Entry<ZegoRealTimeSequentialDataManager, IdxAndHandler> entry : idxAndEventHandler.entrySet()) {
            if (entry.getValue().managerIndex == index) {
                final IZegoRealTimeSequentialDataSentCallback iZegoRealTimeSequentialDataSentCallback = entry.getValue().dataSentCallbackHashMap.get(Integer.valueOf(seq));
                if (iZegoRealTimeSequentialDataSentCallback == null) {
                    return;
                } else {
                    uiHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRealTimeSequentialDataManagerInternalImpl.1
                        @Override // java.lang.Runnable
                        public void run() {
                            iZegoRealTimeSequentialDataSentCallback.onRealTimeSequentialDataSent(errorCode);
                        }
                    });
                }
            }
        }
    }

    public static void onReceiveRealTimeSequentialData(int index, final byte[] data, final String streamID) {
        for (Map.Entry<ZegoRealTimeSequentialDataManager, IdxAndHandler> entry : idxAndEventHandler.entrySet()) {
            if (entry.getValue().managerIndex == index) {
                ZegoRealTimeSequentialDataManager key = entry.getKey();
                IZegoRealTimeSequentialDataEventHandler iZegoRealTimeSequentialDataEventHandler = entry.getValue().eventHandler;
                if (iZegoRealTimeSequentialDataEventHandler == null) {
                    return;
                } else {
                    iZegoRealTimeSequentialDataEventHandler.onReceiveRealTimeSequentialData(key, data, streamID);
                }
            }
        }
    }

    public static native int sendRealTimeSequentialDataJni(int index, byte[] data, String streamID);

    public static native int startBroadcastingJni(int index, String streamID);

    public static native int startSubscribingJni(int index, String streamID);

    public static native int stopBroadcastingJni(int index, String streamID);

    public static native int stopSubscribingJni(int index, String streamID);

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public int getIndex() {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            return idxAndHandler.managerIndex;
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void sendRealTimeSequentialData(byte[] data, String streamID, IZegoRealTimeSequentialDataSentCallback callback) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.dataSentCallbackHashMap.put(Integer.valueOf(sendRealTimeSequentialDataJni(idxAndHandler.managerIndex, data, streamID)), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void setEventHandler(IZegoRealTimeSequentialDataEventHandler handler) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void startBroadcasting(String streamID) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            startBroadcastingJni(idxAndHandler.managerIndex, streamID);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void startSubscribing(String streamID) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            startSubscribingJni(idxAndHandler.managerIndex, streamID);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void stopBroadcasting(String streamID) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            stopBroadcastingJni(idxAndHandler.managerIndex, streamID);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRealTimeSequentialDataManager
    public void stopSubscribing(String streamID) {
        IdxAndHandler idxAndHandler = idxAndEventHandler.get(this);
        if (idxAndHandler != null) {
            stopSubscribingJni(idxAndHandler.managerIndex, streamID);
        }
    }
}
