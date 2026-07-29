package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface gg9 extends nca {
    boolean containsFields(String str);

    @Deprecated
    Map<String, fah> getFields();

    int getFieldsCount();

    Map<String, fah> getFieldsMap();

    fah getFieldsOrDefault(String str, fah fahVar);

    fah getFieldsOrThrow(String str);
}
