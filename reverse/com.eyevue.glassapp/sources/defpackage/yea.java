package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface yea extends nca {
    boolean containsMetricCosts(String str);

    @Deprecated
    Map<String, Long> getMetricCosts();

    int getMetricCostsCount();

    Map<String, Long> getMetricCostsMap();

    long getMetricCostsOrDefault(String str, long j);

    long getMetricCostsOrThrow(String str);

    String getSelector();

    ui1 getSelectorBytes();
}
