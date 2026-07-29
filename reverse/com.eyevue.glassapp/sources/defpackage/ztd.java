package defpackage;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface ztd<R, C, V> extends lvf<R, C, V> {
    @Override // defpackage.lvf
    SortedSet<R> rowKeySet();

    @Override // defpackage.lvf
    SortedMap<R, Map<C, V>> rowMap();
}
