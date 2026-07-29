package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "CollectionsJDK8Kt")
public final class q82 {
    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.2")
    private static final <K, V> V getOrDefault(Map<? extends K, ? extends V> map, K k, V v) {
        t08.checkNotNullParameter(map, "<this>");
        return map.getOrDefault(k, v);
    }

    @bq7
    @nxe(version = "1.2")
    private static final <K, V> boolean remove(Map<? extends K, ? extends V> map, K k, V v) {
        t08.checkNotNullParameter(map, "<this>");
        return kug.asMutableMap(map).remove(k, v);
    }
}
