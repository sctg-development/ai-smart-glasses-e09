package cn.watchfun.videostabilizer;

/* JADX INFO: loaded from: classes3.dex */
public class VideoInfo {
    public boolean valid = false;
    public int width = 0;
    public int height = 0;
    public float fps = 0.0f;
    public int bitrate = 0;
    public long durationMs = 0;
    public boolean hasAudio = false;

    public String toString() {
        return String.format("%dx%d, %.2f fps, %d kbps, %d ms, 音频: %s", Integer.valueOf(this.width), Integer.valueOf(this.height), Float.valueOf(this.fps), Integer.valueOf(this.bitrate), Long.valueOf(this.durationMs), this.hasAudio ? "有" : "无");
    }
}
