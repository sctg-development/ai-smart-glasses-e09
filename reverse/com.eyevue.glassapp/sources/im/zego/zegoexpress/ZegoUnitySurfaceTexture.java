package im.zego.zegoexpress;

import android.graphics.SurfaceTexture;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoUnitySurfaceTexture {
    private static final String TAG = "ZegoUnitySurfaceTexture";
    private ConcurrentHashMap<Integer, ZegoUnityTexturePack> textureMap = new ConcurrentHashMap<>();
    private int esVersion = -1;

    public int createOneSurface(int seq) {
        if (this.esVersion == -1) {
            return -1;
        }
        if (this.textureMap.containsKey(Integer.valueOf(seq))) {
            return 0;
        }
        ZegoUnityTextureOES zegoUnityTextureOES = new ZegoUnityTextureOES(null, 0, 0, this.esVersion);
        ZegoUnityTexturePack zegoUnityTexturePack = new ZegoUnityTexturePack(zegoUnityTextureOES, new SurfaceTexture(zegoUnityTextureOES.getTextureID()));
        String.format("createOneSurface, seq:%d, thread:%s", Integer.valueOf(seq), Thread.currentThread().getName());
        this.textureMap.put(Integer.valueOf(seq), zegoUnityTexturePack);
        return 0;
    }

    public ZegoUnityTexturePack eraseTexturePack(int seq) {
        ZegoUnityTexturePack zegoUnityTexturePackRemove = this.textureMap.remove(Integer.valueOf(seq));
        String.format("eraseTexturePack, seq:%d, id:%s, thread:%s", Integer.valueOf(seq), zegoUnityTexturePackRemove.surfaceTexture.toString(), Thread.currentThread().getName());
        return zegoUnityTexturePackRemove;
    }

    public SurfaceTexture getSurfaceTexture(int seq) {
        ZegoUnityTexturePack zegoUnityTexturePack = this.textureMap.get(Integer.valueOf(seq));
        SurfaceTexture surfaceTexture = zegoUnityTexturePack != null ? zegoUnityTexturePack.surfaceTexture : null;
        String.format("getSurfaceTexture, seq:%d, id:%s, thread:%s", Integer.valueOf(seq), surfaceTexture == null ? "" : surfaceTexture.toString(), Thread.currentThread().getName());
        return surfaceTexture;
    }

    public void init(int ver) {
        this.esVersion = ver;
    }

    public void releaseSurfaceTextureFromSeq(int seq) {
        eraseTexturePack(seq).releaseAllTexture();
    }

    public void uninit() {
        this.textureMap.clear();
    }
}
