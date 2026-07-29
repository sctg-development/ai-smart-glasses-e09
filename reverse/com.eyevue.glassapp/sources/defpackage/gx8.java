package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface gx8 extends nca {
    boolean containsLabels(String str);

    nxf getAddTarget();

    String getDatabase();

    ui1 getDatabaseBytes();

    @Deprecated
    Map<String, String> getLabels();

    int getLabelsCount();

    Map<String, String> getLabelsMap();

    String getLabelsOrDefault(String str, String str2);

    String getLabelsOrThrow(String str);

    int getRemoveTarget();

    fx8.d getTargetChangeCase();

    boolean hasAddTarget();

    boolean hasRemoveTarget();
}
