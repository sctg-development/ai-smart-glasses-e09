package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface enf extends oca {
    boolean containsFields(String key);

    @Deprecated
    Map<String, eah> getFields();

    int getFieldsCount();

    Map<String, eah> getFieldsMap();

    eah getFieldsOrDefault(String key, eah defaultValue);

    eah getFieldsOrThrow(String key);
}
