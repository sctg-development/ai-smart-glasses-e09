package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoAudioVADClient;
import im.zego.zegoexpress.constants.ZegoAudioVADType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioVADClientInternalImpl extends ZegoAudioVADClient {
    private long mNativeClient = 0;

    public static ZegoAudioVADClient createAudioVADClient() {
        long jCreateZegoAudioVADClientJni = ZegoAudioVADClientJniAPI.createZegoAudioVADClientJni();
        if (jCreateZegoAudioVADClientJni == 0) {
            return null;
        }
        ZegoAudioVADClientInternalImpl zegoAudioVADClientInternalImpl = new ZegoAudioVADClientInternalImpl();
        zegoAudioVADClientInternalImpl.mNativeClient = jCreateZegoAudioVADClientJni;
        return zegoAudioVADClientInternalImpl;
    }

    public static void destroyAudioVADClient(ZegoAudioVADClient client) {
        if (client != null) {
            ZegoAudioVADClientJniAPI.destroyAudioVADClientJni(((ZegoAudioVADClientInternalImpl) client).mNativeClient);
        }
    }

    @Override // im.zego.zegoexpress.ZegoAudioVADClient
    public boolean reset() {
        long j = this.mNativeClient;
        return j != 0 && ZegoAudioVADClientJniAPI.resetJni(j) == 0;
    }

    @Override // im.zego.zegoexpress.ZegoAudioVADClient
    public ZegoAudioVADType update(ByteBuffer data, int dataLength, int sampleRate, int channels) {
        long j = this.mNativeClient;
        return j != 0 ? ZegoAudioVADType.getZegoAudioVADType(ZegoAudioVADClientJniAPI.updateJni(j, data, dataLength, sampleRate, channels)) : ZegoAudioVADType.NOISE;
    }
}
