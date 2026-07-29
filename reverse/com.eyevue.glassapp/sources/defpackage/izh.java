package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface izh extends nca {
    boolean containsLabels(String str);

    String getDatabase();

    ui1 getDatabaseBytes();

    @Deprecated
    Map<String, String> getLabels();

    int getLabelsCount();

    Map<String, String> getLabelsMap();

    String getLabelsOrDefault(String str, String str2);

    String getLabelsOrThrow(String str);

    String getStreamId();

    ui1 getStreamIdBytes();

    ui1 getStreamToken();

    zyh getWrites(int i);

    int getWritesCount();

    List<zyh> getWritesList();
}
