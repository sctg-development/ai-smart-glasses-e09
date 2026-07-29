package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface cg0 extends nca {
    mg0 getAuthenticationInfo();

    vg0 getAuthorizationInfo(int i);

    int getAuthorizationInfoCount();

    List<vg0> getAuthorizationInfoList();

    String getMethodName();

    ui1 getMethodNameBytes();

    long getNumResponseItems();

    cnf getRequest();

    dmd getRequestMetadata();

    String getResourceName();

    ui1 getResourceNameBytes();

    cnf getResponse();

    vz getServiceData();

    String getServiceName();

    ui1 getServiceNameBytes();

    ehf getStatus();

    boolean hasAuthenticationInfo();

    boolean hasRequest();

    boolean hasRequestMetadata();

    boolean hasResponse();

    boolean hasServiceData();

    boolean hasStatus();
}
