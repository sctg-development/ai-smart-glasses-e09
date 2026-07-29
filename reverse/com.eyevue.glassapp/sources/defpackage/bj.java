package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface bj extends nca {
    boolean containsAggregateFields(String str);

    @Deprecated
    Map<String, fah> getAggregateFields();

    int getAggregateFieldsCount();

    Map<String, fah> getAggregateFieldsMap();

    fah getAggregateFieldsOrDefault(String str, fah fahVar);

    fah getAggregateFieldsOrThrow(String str);
}
