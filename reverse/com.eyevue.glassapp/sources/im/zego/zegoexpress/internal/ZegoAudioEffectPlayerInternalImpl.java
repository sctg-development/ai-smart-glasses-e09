package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoAudioEffectPlayer;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerEventHandler;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerLoadResourceCallback;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerSeekToCallback;
import im.zego.zegoexpress.entity.ZegoAudioEffectPlayConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioEffectPlayerInternalImpl extends ZegoAudioEffectPlayer {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoAudioEffectPlayer, IdxAndHandler> audioEffectPlayerToIdxAndEventhandler = new ConcurrentHashMap<>();

    public static class IdxAndHandler {
        IZegoAudioEffectPlayerEventHandler eventHandler;
        int kAudioEffectPlayerIdx;
        ConcurrentHashMap<Integer, IZegoAudioEffectPlayerLoadResourceCallback> loadResourceCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoAudioEffectPlayerSeekToCallback> seekToTimeCallbackHashMap;

        public IdxAndHandler(int idx) {
            this.kAudioEffectPlayerIdx = idx;
        }
    }

    public static ZegoAudioEffectPlayer createAudioEffectPlayer() {
        int iCreateZegoAudioEffectPlayerJni = ZegoAudioEffectPlayerJniAPI.createZegoAudioEffectPlayerJni();
        if (iCreateZegoAudioEffectPlayerJni < 0) {
            return null;
        }
        ZegoAudioEffectPlayerInternalImpl zegoAudioEffectPlayerInternalImpl = new ZegoAudioEffectPlayerInternalImpl();
        IdxAndHandler idxAndHandler = new IdxAndHandler(iCreateZegoAudioEffectPlayerJni);
        idxAndHandler.seekToTimeCallbackHashMap = new ConcurrentHashMap<>();
        idxAndHandler.loadResourceCallbackHashMap = new ConcurrentHashMap<>();
        audioEffectPlayerToIdxAndEventhandler.put(zegoAudioEffectPlayerInternalImpl, idxAndHandler);
        return zegoAudioEffectPlayerInternalImpl;
    }

    public static void destroyAllAudioEffectPlayer() {
        Iterator<Map.Entry<ZegoAudioEffectPlayer, IdxAndHandler>> it = audioEffectPlayerToIdxAndEventhandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoAudioEffectPlayer, IdxAndHandler> next = it.next();
            if (next.getKey() != null) {
                next.getValue().eventHandler = null;
                next.getValue().loadResourceCallbackHashMap = null;
                Iterator<Map.Entry<Integer, IZegoAudioEffectPlayerSeekToCallback>> it2 = next.getValue().seekToTimeCallbackHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                    it2.remove();
                }
                next.getValue().seekToTimeCallbackHashMap = null;
                ZegoAudioEffectPlayerJniAPI.destroyAudioEffectPlayerJni(next.getValue().kAudioEffectPlayerIdx);
                it.remove();
            }
        }
    }

    public static void destroyAudioEffectPlayer(ZegoAudioEffectPlayer audioEffectPlayer) {
        Iterator<Map.Entry<ZegoAudioEffectPlayer, IdxAndHandler>> it = audioEffectPlayerToIdxAndEventhandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoAudioEffectPlayer, IdxAndHandler> next = it.next();
            if (next.getKey() == audioEffectPlayer) {
                next.getValue().eventHandler = null;
                next.getValue().loadResourceCallbackHashMap = null;
                Iterator<Map.Entry<Integer, IZegoAudioEffectPlayerSeekToCallback>> it2 = next.getValue().seekToTimeCallbackHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                    it2.remove();
                }
                next.getValue().seekToTimeCallbackHashMap = null;
                ZegoAudioEffectPlayerJniAPI.destroyAudioEffectPlayerJni(next.getValue().kAudioEffectPlayerIdx);
                it.remove();
                return;
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public long getCurrentProgress(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoAudioEffectPlayerJniAPI.getCurrentProgress(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
        return -1L;
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public int getIndex() {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return idxAndHandler.kAudioEffectPlayerIdx;
        }
        return -1;
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public long getTotalDuration(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoAudioEffectPlayerJniAPI.getTotalDuration(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
        return -1L;
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void loadResource(int audioEffectID, String path, IZegoAudioEffectPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iLoadResourceJni = ZegoAudioEffectPlayerJniAPI.loadResourceJni(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx, path);
            synchronized (ZegoAudioEffectPlayerInternalImpl.class) {
                idxAndHandler.loadResourceCallbackHashMap.put(Integer.valueOf(iLoadResourceJni), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void pause(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.pause(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void pauseAll() {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.pauseAll(idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void resume(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.resume(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void resumeAll() {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.resumeAll(idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void seekTo(int audioEffectID, long millisecond, IZegoAudioEffectPlayerSeekToCallback callback) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iSeekToJni = ZegoAudioEffectPlayerJniAPI.seekToJni(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx, millisecond);
            synchronized (ZegoAudioEffectPlayerInternalImpl.class) {
                idxAndHandler.seekToTimeCallbackHashMap.put(Integer.valueOf(iSeekToJni), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setEventHandler(IZegoAudioEffectPlayerEventHandler handler) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setPlaySpeed(int audioEffectID, float speed) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setPlaySpeed(audioEffectID, speed, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setPlayVolume(int audioEffectID, int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setPlayVolume(audioEffectID, volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setPlayVolumeAll(int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setPlayVolumeAll(volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setPublishVolume(int audioEffectID, int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setPublishVolume(audioEffectID, volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setPublishVolumeAll(int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setPublishVolumeAll(volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setVolume(int audioEffectID, int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setVolume(audioEffectID, volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void setVolumeAll(int volume) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.setVolumeAll(volume, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void start(int audioEffectID, String path, ZegoAudioEffectPlayConfig config) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.start(audioEffectID, path, config, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void stop(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.stop(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void stopAll() {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.stopAll(idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void unloadResource(int audioEffectID) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.unloadResource(audioEffectID, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioEffectPlayer
    public void updatePosition(int audioEffectID, float[] position) {
        IdxAndHandler idxAndHandler = audioEffectPlayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoAudioEffectPlayerJniAPI.updatePosition(audioEffectID, position, idxAndHandler.kAudioEffectPlayerIdx);
        }
    }
}
