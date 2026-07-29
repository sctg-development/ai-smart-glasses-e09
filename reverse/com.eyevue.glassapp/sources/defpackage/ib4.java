package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface ib4 extends nca {
    boolean containsFields(String str);

    scg getCreateTime();

    @Deprecated
    Map<String, fah> getFields();

    int getFieldsCount();

    Map<String, fah> getFieldsMap();

    fah getFieldsOrDefault(String str, fah fahVar);

    fah getFieldsOrThrow(String str);

    String getName();

    ui1 getNameBytes();

    scg getUpdateTime();

    boolean hasCreateTime();

    boolean hasUpdateTime();
}
