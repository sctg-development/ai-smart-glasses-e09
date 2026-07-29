package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d78 {
    public final Map<md8, au4<?>> a = new HashMap();
    public final Map<md8, au4<?>> b = new HashMap();

    private Map<md8, au4<?>> getJobMap(boolean z) {
        return z ? this.b : this.a;
    }

    public au4<?> a(md8 md8Var, boolean z) {
        return getJobMap(z).get(md8Var);
    }

    @mkh
    public Map<md8, au4<?>> b() {
        return Collections.unmodifiableMap(this.a);
    }

    public void c(md8 md8Var, au4<?> au4Var) {
        getJobMap(au4Var.k()).put(md8Var, au4Var);
    }

    public void d(md8 md8Var, au4<?> au4Var) {
        Map<md8, au4<?>> jobMap = getJobMap(au4Var.k());
        if (au4Var.equals(jobMap.get(md8Var))) {
            jobMap.remove(md8Var);
        }
    }
}
