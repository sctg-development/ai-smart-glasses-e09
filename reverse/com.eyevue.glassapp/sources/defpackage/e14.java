package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@a22
public class e14 implements Map<String, d14> {
    public final HashMap<String, g14> a;
    public final g14.a b;

    public class a implements g14.a {
        @Override // g14.a
        public g14 provide(d14 d14Var) {
            return new g14(d14Var);
        }
    }

    @jp7
    public e14() {
        this(new a());
    }

    private void evictEmptyReferences() {
        Iterator<Map.Entry<String, g14>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().isEmpty()) {
                it.remove();
            }
        }
    }

    @Override // java.util.Map
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.a.containsKey(obj) && get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator<g14> it = this.a.values().iterator();
        while (it.hasNext()) {
            if (it.next().a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    @kya
    public Set<Map.Entry<String, d14>> entrySet() {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, g14> entry : this.a.entrySet()) {
            g14 value = entry.getValue();
            if (!value.isEmpty()) {
                hashSet.add(new qk1(entry.getKey(), this.b.provide(value.get())));
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        evictEmptyReferences();
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    @kya
    public Set<String> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public void putAll(@kya Map<? extends String, ? extends d14> map) {
        for (Map.Entry<? extends String, ? extends d14> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public int size() {
        evictEmptyReferences();
        return this.a.size();
    }

    @Override // java.util.Map
    @kya
    public Collection<d14> values() {
        ArrayList arrayList = new ArrayList();
        for (g14 g14Var : this.a.values()) {
            if (!g14Var.isEmpty()) {
                arrayList.add(g14Var.get());
            }
        }
        return arrayList;
    }

    public e14(g14.a aVar) {
        this.a = new HashMap<>();
        this.b = aVar;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    @l1b
    public d14 get(Object obj) {
        g14 g14Var = this.a.get(obj);
        if (g14Var != null) {
            return g14Var.get();
        }
        return null;
    }

    @Override // java.util.Map
    public d14 put(String str, d14 d14Var) {
        this.a.put(str, this.b.provide(d14Var));
        evictEmptyReferences();
        return d14Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public d14 remove(Object obj) {
        g14 g14VarRemove = this.a.remove(obj);
        evictEmptyReferences();
        if (g14VarRemove != null) {
            return g14VarRemove.get();
        }
        return null;
    }
}
