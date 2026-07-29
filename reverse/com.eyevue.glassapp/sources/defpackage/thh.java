package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class thh {

    @dza
    public final Map<String, jhh> a = new LinkedHashMap();

    public final void clear() {
        Iterator<jhh> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().clear$lifecycle_viewmodel_release();
        }
        this.a.clear();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @k1b
    public final jhh get(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        return this.a.get(str);
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public final Set<String> keys() {
        return new HashSet(this.a.keySet());
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void put(@dza String str, @dza jhh jhhVar) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(jhhVar, "viewModel");
        jhh jhhVarPut = this.a.put(str, jhhVar);
        if (jhhVarPut != null) {
            jhhVarPut.clear$lifecycle_viewmodel_release();
        }
    }
}
