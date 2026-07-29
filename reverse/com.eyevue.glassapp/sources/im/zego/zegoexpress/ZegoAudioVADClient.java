package im.zego.zegoexpress;

import im.zego.zegoexpress.constants.ZegoAudioVADType;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoAudioVADClient {
    public abstract boolean reset();

    public abstract ZegoAudioVADType update(ByteBuffer data, int dataLength, int sampleRate, int channels);
}
