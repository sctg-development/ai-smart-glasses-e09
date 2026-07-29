package im.zego.zegoexpress.entity;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoEngineConfig {
    public HashMap<String, String> advancedConfig = new HashMap<>();

    @Deprecated
    public ZegoLogConfig logConfig = new ZegoLogConfig();
    public String soFullPath = "";
    public boolean enableExtractLibFromAPK = true;
}
