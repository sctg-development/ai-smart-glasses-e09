package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface c6d extends nca {
    boolean containsValues(String str);

    long getDefaultLimit();

    String getDescription();

    ui1 getDescriptionBytes();

    String getDisplayName();

    ui1 getDisplayNameBytes();

    String getDuration();

    ui1 getDurationBytes();

    long getFreeTier();

    long getMaxLimit();

    String getMetric();

    ui1 getMetricBytes();

    String getName();

    ui1 getNameBytes();

    String getUnit();

    ui1 getUnitBytes();

    @Deprecated
    Map<String, Long> getValues();

    int getValuesCount();

    Map<String, Long> getValuesMap();

    long getValuesOrDefault(String str, long j);

    long getValuesOrThrow(String str);
}
