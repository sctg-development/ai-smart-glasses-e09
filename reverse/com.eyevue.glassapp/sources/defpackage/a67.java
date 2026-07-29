package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface a67 {

    @Deprecated
    public static final a67 a = new a();
    public static final a67 b = new im8.a().build();

    public class a implements a67 {
        @Override // defpackage.a67
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> getHeaders();
}
