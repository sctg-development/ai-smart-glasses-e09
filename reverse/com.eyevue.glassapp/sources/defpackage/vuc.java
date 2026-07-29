package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface vuc {

    public static final class a {
        @dza
        public static Map<String, uuc> generateProcessDataMap(@dza vuc vucVar) {
            return vucVar.updateProcessDataMap(pg9.emptyMap());
        }
    }

    @dza
    Map<String, uuc> generateProcessDataMap();

    int getMyPid();

    @dza
    String getMyProcessName();

    @dza
    String getMyUuid();

    boolean isColdStart(@dza Map<String, uuc> map);

    boolean isMyProcessStale(@dza Map<String, uuc> map);

    void onSessionGenerated();

    @dza
    Map<String, uuc> updateProcessDataMap(@k1b Map<String, uuc> map);
}
