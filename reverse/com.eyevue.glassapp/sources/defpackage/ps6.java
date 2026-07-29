package defpackage;

import java.util.Map;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public class ps6 extends jjb {
    public ps6(String str, Object obj, Map<String, String> map, Map<String, String> map2, int i) {
        super(str, obj, map, map2, i);
    }

    @Override // defpackage.jjb
    public Request b(RequestBody requestBody) {
        return this.f.get().build();
    }

    @Override // defpackage.jjb
    public RequestBody c() {
        return null;
    }
}
