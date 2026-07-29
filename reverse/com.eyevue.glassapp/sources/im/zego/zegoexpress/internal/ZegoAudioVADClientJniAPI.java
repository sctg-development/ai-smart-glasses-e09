package im.zego.zegoexpress.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioVADClientJniAPI {
    public static native long createZegoAudioVADClientJni();

    public static native int destroyAudioVADClientJni(long client);

    public static native int resetJni(long client);

    public static native int updateJni(long client, ByteBuffer buf, int bufLen, int sampleRate, int channels);
}
