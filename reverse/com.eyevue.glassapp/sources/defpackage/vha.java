package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface vha extends nca {
    boolean containsUserLabels(String str);

    cnf getSystemLabels();

    @Deprecated
    Map<String, String> getUserLabels();

    int getUserLabelsCount();

    Map<String, String> getUserLabelsMap();

    String getUserLabelsOrDefault(String str, String str2);

    String getUserLabelsOrThrow(String str);

    boolean hasSystemLabels();
}
