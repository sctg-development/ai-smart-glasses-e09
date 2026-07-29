package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface tle extends nca {
    g00 getApis(int i);

    int getApisCount();

    List<g00> getApisList();

    kg0 getAuthentication();

    vl0 getBackend();

    tz0 getBilling();

    sxg getConfigVersion();

    bx2 getContext();

    jz2 getControl();

    hc4 getDocumentation();

    ut4 getEndpoints(int i);

    int getEndpointsCount();

    List<ut4> getEndpointsList();

    kv4 getEnums(int i);

    int getEnumsCount();

    List<kv4> getEnumsList();

    ba7 getHttp();

    String getId();

    ui1 getIdBytes();

    k69 getLogging();

    s49 getLogs(int i);

    int getLogsCount();

    List<s49> getLogsList();

    tea getMetrics(int i);

    int getMetricsCount();

    List<tea> getMetricsList();

    sha getMonitoredResources(int i);

    int getMonitoredResourcesCount();

    List<sha> getMonitoredResourcesList();

    yha getMonitoring();

    String getName();

    ui1 getNameBytes();

    String getProducerProjectId();

    ui1 getProducerProjectIdBytes();

    x5d getQuota();

    r9f getSourceInfo();

    xuf getSystemParameters();

    String getTitle();

    ui1 getTitleBytes();

    bug getTypes(int i);

    int getTypesCount();

    List<bug> getTypesList();

    s6h getUsage();

    boolean hasAuthentication();

    boolean hasBackend();

    boolean hasBilling();

    boolean hasConfigVersion();

    boolean hasContext();

    boolean hasControl();

    boolean hasDocumentation();

    boolean hasHttp();

    boolean hasLogging();

    boolean hasMonitoring();

    boolean hasQuota();

    boolean hasSourceInfo();

    boolean hasSystemParameters();

    boolean hasUsage();
}
