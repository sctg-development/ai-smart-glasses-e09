package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface ww4 extends nca {
    boolean containsMetadata(String str);

    String getDomain();

    ui1 getDomainBytes();

    @Deprecated
    Map<String, String> getMetadata();

    int getMetadataCount();

    Map<String, String> getMetadataMap();

    String getMetadataOrDefault(String str, String str2);

    String getMetadataOrThrow(String str);

    String getReason();

    ui1 getReasonBytes();
}
