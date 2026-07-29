package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class qe5<K, V> extends g2e<K, V> {
    public final HashMap<K, g2e.c<K, V>> e = new HashMap<>();

    @Override // defpackage.g2e
    @l1b
    public g2e.c<K, V> a(K k) {
        return this.e.get(k);
    }

    @l1b
    public Map.Entry<K, V> ceil(K k) {
        if (contains(k)) {
            return this.e.get(k).d;
        }
        return null;
    }

    public boolean contains(K k) {
        return this.e.containsKey(k);
    }

    @Override // defpackage.g2e
    public V putIfAbsent(@kya K k, @kya V v) {
        g2e.c<K, V> cVarA = a(k);
        if (cVarA != null) {
            return cVarA.b;
        }
        this.e.put(k, b(k, v));
        return null;
    }

    @Override // defpackage.g2e
    public V remove(@kya K k) {
        V v = (V) super.remove(k);
        this.e.remove(k);
        return v;
    }
}
