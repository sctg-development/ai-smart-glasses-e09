package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoRangeAudio;
import im.zego.zegoexpress.callback.IZegoRangeAudioEventHandler;
import im.zego.zegoexpress.constants.ZegoRangeAudioMicrophoneState;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeAudioJniCallback {
    public static void onRangeAudioMicrophoneStateUpdate(int state, final int error_code, int instance_index) {
        final ZegoRangeAudioMicrophoneState zegoRangeAudioMicrophoneState = ZegoRangeAudioMicrophoneState.values()[state];
        for (final Map.Entry<ZegoRangeAudio, ZegoRangeAudioInternalImpl.IdxAndHandler> entry : ZegoRangeAudioInternalImpl.rangeAudioToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kRangeAudioIdx == instance_index) {
                final IZegoRangeAudioEventHandler iZegoRangeAudioEventHandler = entry.getValue().eventHandler;
                if (iZegoRangeAudioEventHandler == null) {
                    return;
                } else {
                    ZegoRangeAudioInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoRangeAudioJniCallback.1
                        @Override // java.lang.Runnable
                        public void run() {
                            iZegoRangeAudioEventHandler.onRangeAudioMicrophoneStateUpdate((ZegoRangeAudio) entry.getKey(), zegoRangeAudioMicrophoneState, error_code);
                        }
                    });
                }
            }
        }
    }
}
