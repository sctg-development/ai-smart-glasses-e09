package defpackage;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class je {
    @dza
    public static final <T> Set<T> immutableCopyOfSet(@dza Set<? extends T> set) {
        t08.checkNotNullParameter(set, "set");
        Set<T> setUnmodifiableSet = Collections.unmodifiableSet(d92.toSet(set));
        t08.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
        return setUnmodifiableSet;
    }

    @dza
    public static final <K, V> Map<K, V> immutableMap(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "map");
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(map);
        t08.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    @dza
    public static final g13 ioDispatcher() {
        return g84.getIO();
    }
}
