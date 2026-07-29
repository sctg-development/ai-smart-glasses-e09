package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoAIVoiceChanger;
import im.zego.zegoexpress.callback.IZegoAIVoiceChangerEventHandler;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAIVoiceChangerInternalImpl extends ZegoAIVoiceChanger {
    private int index;
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoAIVoiceChanger, IndexAndHandler> aiVoiceChangerToIndexAndHandler = new ConcurrentHashMap<>();

    public static class IndexAndHandler {
        IZegoAIVoiceChangerEventHandler eventHandler;
        int index;

        public IndexAndHandler(int index) {
            this.index = index;
        }
    }

    public ZegoAIVoiceChangerInternalImpl(int index) {
        this.index = index;
    }

    public static ZegoAIVoiceChanger createAIVoiceChanger() {
        int iCreateAIVoiceChangerJni = ZegoAIVoiceChangerJniAPI.createAIVoiceChangerJni();
        if (iCreateAIVoiceChangerJni < 0) {
            return null;
        }
        ZegoAIVoiceChangerInternalImpl zegoAIVoiceChangerInternalImpl = new ZegoAIVoiceChangerInternalImpl(iCreateAIVoiceChangerJni);
        aiVoiceChangerToIndexAndHandler.put(zegoAIVoiceChangerInternalImpl, new IndexAndHandler(iCreateAIVoiceChangerJni));
        return zegoAIVoiceChangerInternalImpl;
    }

    public static void destroyAIVoiceChanger(ZegoAIVoiceChanger aiVoiceChanger) {
        Iterator<Map.Entry<ZegoAIVoiceChanger, IndexAndHandler>> it = aiVoiceChangerToIndexAndHandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoAIVoiceChanger, IndexAndHandler> next = it.next();
            if (next.getKey() == aiVoiceChanger) {
                next.getValue().eventHandler = null;
                ZegoAIVoiceChangerJniAPI.destroyAIVoiceChangerJni(next.getValue().index);
                it.remove();
                return;
            }
        }
    }

    public static void destroyAllAIVoiceChangerInstance() {
        Iterator<Map.Entry<ZegoAIVoiceChanger, IndexAndHandler>> it = aiVoiceChangerToIndexAndHandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoAIVoiceChanger, IndexAndHandler> next = it.next();
            next.getValue().eventHandler = null;
            ZegoAIVoiceChangerJniAPI.destroyAIVoiceChangerJni(next.getValue().index);
            it.remove();
        }
    }

    public static boolean isAIVoiceChangerSupported() {
        return ZegoAIVoiceChangerJniAPI.isAIVoiceChangerSupportedJni();
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public int getIndex() {
        return this.index;
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public void getSpeakerList() {
        ZegoAIVoiceChangerJniAPI.getSpeakerListJni(this.index);
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public void initEngine() {
        ZegoAIVoiceChangerJniAPI.initEngineJni(this.index);
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public void setEventHandler(IZegoAIVoiceChangerEventHandler handler) {
        IndexAndHandler indexAndHandler = aiVoiceChangerToIndexAndHandler.get(this);
        if (indexAndHandler != null) {
            indexAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public void setSpeaker(int speakerID) {
        ZegoAIVoiceChangerJniAPI.setSpeakerJni(this.index, speakerID);
    }

    @Override // im.zego.zegoexpress.ZegoAIVoiceChanger
    public void update() {
        ZegoAIVoiceChangerJniAPI.updateJni(this.index);
    }
}
