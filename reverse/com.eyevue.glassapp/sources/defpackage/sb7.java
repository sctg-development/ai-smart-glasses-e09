package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface sb7 extends nca {
    long getCacheFillBytes();

    boolean getCacheHit();

    boolean getCacheLookup();

    boolean getCacheValidatedWithOriginServer();

    cl4 getLatency();

    String getProtocol();

    ui1 getProtocolBytes();

    String getReferer();

    ui1 getRefererBytes();

    String getRemoteIp();

    ui1 getRemoteIpBytes();

    String getRequestMethod();

    ui1 getRequestMethodBytes();

    long getRequestSize();

    String getRequestUrl();

    ui1 getRequestUrlBytes();

    long getResponseSize();

    String getServerIp();

    ui1 getServerIpBytes();

    int getStatus();

    String getUserAgent();

    ui1 getUserAgentBytes();

    boolean hasLatency();
}
