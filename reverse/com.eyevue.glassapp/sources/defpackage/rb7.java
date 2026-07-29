package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class rb7 {
    public kb7 buildHttpGetRequest(String str) {
        return buildHttpGetRequest(str, Collections.emptyMap());
    }

    public kb7 buildHttpGetRequest(String str, Map<String, String> map) {
        return new kb7(str, map);
    }
}
