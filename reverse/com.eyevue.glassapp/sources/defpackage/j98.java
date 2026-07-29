package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@z78
public final class j98 {

    @dza
    public final Map<String, a88> a = new LinkedHashMap();

    @o1d
    public j98() {
    }

    @dza
    @o1d
    public final i98 build() {
        return new i98(this.a);
    }

    @k1b
    public final a88 put(@dza String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(a88Var, "element");
        return this.a.put(str, a88Var);
    }
}
