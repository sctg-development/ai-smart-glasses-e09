package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface zk {
    void onError(String str, int i, int i2, String str2, Object obj);

    void onEvent(String str, int i, int i2, List<yk> list, Object obj);

    void onResult(String str, int i, List<yk> list, Object obj);
}
