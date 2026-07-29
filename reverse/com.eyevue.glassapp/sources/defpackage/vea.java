package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface vea extends nca {
    boolean containsLabels(String str);

    @Deprecated
    Map<String, String> getLabels();

    int getLabelsCount();

    Map<String, String> getLabelsMap();

    String getLabelsOrDefault(String str, String str2);

    String getLabelsOrThrow(String str);

    String getType();

    ui1 getTypeBytes();
}
