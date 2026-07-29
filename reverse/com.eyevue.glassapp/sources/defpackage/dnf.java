package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface dnf extends nca {
    boolean containsFields(String key);

    @Deprecated
    Map<String, gah> getFields();

    int getFieldsCount();

    Map<String, gah> getFieldsMap();

    gah getFieldsOrDefault(String key, gah defaultValue);

    gah getFieldsOrThrow(String key);
}
