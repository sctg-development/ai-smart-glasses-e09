package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class su8<K, V> extends xf9<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    @dza
    public final hhe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su8(@dza tc8<K> tc8Var, @dza tc8<V> tc8Var2) {
        super(tc8Var, tc8Var2, null);
        t08.checkNotNullParameter(tc8Var, "kSerializer");
        t08.checkNotNullParameter(tc8Var2, "vSerializer");
        this.c = new ru8(tc8Var.getDescriptor(), tc8Var2.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap<K, V> builder() {
        return new LinkedHashMap<>();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int builderSize(@dza LinkedHashMap<K, V> linkedHashMap) {
        t08.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void checkCapacity(@dza LinkedHashMap<K, V> linkedHashMap, int i) {
        t08.checkNotNullParameter(linkedHashMap, "<this>");
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Iterator<Map.Entry<K, V>> collectionIterator(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.size();
    }

    @Override // defpackage.xf9, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.c;
    }

    @Override // defpackage.xf9
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void insertKeyValuePair(@dza LinkedHashMap<K, V> linkedHashMap, int i, K k, V v) {
        t08.checkNotNullParameter(linkedHashMap, "<this>");
        linkedHashMap.put(k, v);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap<K, V> toBuilder(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        LinkedHashMap<K, V> linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap<>(map) : linkedHashMap;
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Map<K, V> toResult(@dza LinkedHashMap<K, V> linkedHashMap) {
        t08.checkNotNullParameter(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
