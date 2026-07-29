package im.zego.zegoexpress.callback;

import im.zego.zegoexpress.ZegoMediaPlayer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public interface IZegoMediaPlayerBlockDataHandler {
    void onBlockBegin(ZegoMediaPlayer mediaPlayer, String path);

    int onBlockData(ZegoMediaPlayer mediaPlayer, ByteBuffer buffer);
}
