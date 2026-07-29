package defpackage;

import java.util.Collection;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class w4<K, V> extends y4<K, V> {
    public w4(SortedMap<K, Collection<V>> map) {
        super(map);
    }

    @Override // defpackage.u2
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public SortedMap<K, Collection<V>> o() {
        return (SortedMap) super.o();
    }

    @Override // defpackage.u2, defpackage.f3
    public Set<K> c() {
        return s();
    }

    @Override // defpackage.y4, defpackage.s4, defpackage.f3, defpackage.ena
    public SortedMap<K, Collection<V>> asMap() {
        return (SortedMap) super.asMap();
    }

    @Override // defpackage.f3, defpackage.ena
    public SortedSet<K> keySet() {
        return (SortedSet) super.keySet();
    }
}
