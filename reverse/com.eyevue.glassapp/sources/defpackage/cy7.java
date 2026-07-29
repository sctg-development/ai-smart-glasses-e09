package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class cy7 extends e27 {
    public final List<rke> a;
    public final Map<String, oke<?, ?>> b;

    public static final class b {
        public final HashMap<String, rke> a = new LinkedHashMap();

        public b a(rke rkeVar) {
            this.a.put(rkeVar.getServiceDescriptor().getName(), rkeVar);
            return this;
        }

        public cy7 b() {
            HashMap map = new HashMap();
            Iterator<rke> it = this.a.values().iterator();
            while (it.hasNext()) {
                for (oke<?, ?> okeVar : it.next().getMethods()) {
                    map.put(okeVar.getMethodDescriptor().getFullMethodName(), okeVar);
                }
            }
            return new cy7(Collections.unmodifiableList(new ArrayList(this.a.values())), Collections.unmodifiableMap(map));
        }
    }

    @Override // defpackage.e27
    public List<rke> getServices() {
        return this.a;
    }

    @Override // defpackage.e27
    @i1b
    public oke<?, ?> lookupMethod(String str, @i1b String str2) {
        return this.b.get(str);
    }

    private cy7(List<rke> list, Map<String, oke<?, ?>> map) {
        this.a = list;
        this.b = map;
    }
}
