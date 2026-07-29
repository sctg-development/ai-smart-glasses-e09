package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoExpressErrorCode;
import im.zego.zegoexpress.ZegoRangeAudio;
import im.zego.zegoexpress.callback.IZegoRangeAudioEventHandler;
import im.zego.zegoexpress.constants.ZegoRangeAudioListenMode;
import im.zego.zegoexpress.constants.ZegoRangeAudioMode;
import im.zego.zegoexpress.constants.ZegoRangeAudioSpeakMode;
import im.zego.zegoexpress.entity.ZegoReceiveRangeParam;
import im.zego.zegoexpress.entity.ZegoVocalRangeParam;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeAudioInternalImpl extends ZegoRangeAudio {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoRangeAudio, IdxAndHandler> rangeAudioToIdxAndEventhandler = new ConcurrentHashMap<>();

    public static class IdxAndHandler {
        IZegoRangeAudioEventHandler eventHandler;
        int kRangeAudioIdx;

        public IdxAndHandler(int idx) {
            this.kRangeAudioIdx = idx;
        }
    }

    public static ZegoRangeAudio createRangeAudio() {
        int iCreateRangeAudioJni = ZegoRangeAudioJniAPI.createRangeAudioJni();
        if (iCreateRangeAudioJni < 0) {
            return null;
        }
        ZegoRangeAudioInternalImpl zegoRangeAudioInternalImpl = new ZegoRangeAudioInternalImpl();
        rangeAudioToIdxAndEventhandler.put(zegoRangeAudioInternalImpl, new IdxAndHandler(iCreateRangeAudioJni));
        return zegoRangeAudioInternalImpl;
    }

    public static void destroyRangeAudio(ZegoRangeAudio rangeAudio) {
        Iterator<Map.Entry<ZegoRangeAudio, IdxAndHandler>> it = rangeAudioToIdxAndEventhandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoRangeAudio, IdxAndHandler> next = it.next();
            if (next.getKey() == rangeAudio) {
                next.getValue().eventHandler = null;
                ZegoRangeAudioJniAPI.destroyRangeAudioJni(next.getValue().kRangeAudioIdx);
                it.remove();
                return;
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void enableMicrophone(boolean enable) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.enableMicrophoneJni(enable, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void enableSpatializer(boolean enable) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.enableSpatializerJni(enable, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void enableSpeaker(boolean enable) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.enableSpeakerJni(enable, idxAndHandler.kRangeAudioIdx);
        }
    }

    public int getIndex() {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return idxAndHandler.kRangeAudioIdx;
        }
        return -1;
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void muteUser(String userID, boolean mute) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.muteUserJni(userID, mute, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setAudioReceiveRange(float range) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setAudioReceiveRangeJni(range, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setEventHandler(IZegoRangeAudioEventHandler handler) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setPositionUpdateFrequency(int frequency) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setPositionUpdateFrequencyJni(frequency, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setRangeAudioCustomMode(ZegoRangeAudioSpeakMode speakMode, ZegoRangeAudioListenMode listenMode) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setRangeAudioCustomModeJni(speakMode.value(), listenMode.value(), idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setRangeAudioMode(ZegoRangeAudioMode mode) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setRangeAudioModeJni(mode.value(), idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setRangeAudioVolume(int volume) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setRangeAudioVolumeJni(volume, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setStreamVocalRange(String streamID, float vocalRange) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setStreamVocalRangeJni(streamID, vocalRange, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void setTeamID(String teamID) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.setTeamIDJni(teamID, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void updateAudioSource(String userID, float[] position) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.updateAudioSourceJni(userID, position, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void updateSelfPosition(float[] position, float[] axisForward, float[] axisRight, float[] axisUp) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.updateSelfPositionJni(position, axisForward, axisRight, axisUp, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public void updateStreamPosition(String streamID, float[] position) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoRangeAudioJniAPI.updateStreamPositionJni(streamID, position, idxAndHandler.kRangeAudioIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public int setAudioReceiveRange(ZegoReceiveRangeParam param) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        return idxAndHandler != null ? ZegoRangeAudioJniAPI.setAudioReceiveRangeJni(param, idxAndHandler.kRangeAudioIdx) : ZegoExpressErrorCode.CommonInnerNullptr;
    }

    @Override // im.zego.zegoexpress.ZegoRangeAudio
    public int setStreamVocalRange(String streamID, ZegoVocalRangeParam param) {
        IdxAndHandler idxAndHandler = rangeAudioToIdxAndEventhandler.get(this);
        return idxAndHandler != null ? ZegoRangeAudioJniAPI.setStreamVocalRangeJni(streamID, param, idxAndHandler.kRangeAudioIdx) : ZegoExpressErrorCode.CommonInnerNullptr;
    }
}
