package defpackage;

import java.util.SortedMap;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface z8f<K, V> extends cf9<K, V> {
    @Override // defpackage.cf9
    SortedMap<K, cf9.a<V>> entriesDiffering();

    @Override // defpackage.cf9
    SortedMap<K, V> entriesInCommon();

    @Override // defpackage.cf9
    SortedMap<K, V> entriesOnlyOnLeft();

    @Override // defpackage.cf9
    SortedMap<K, V> entriesOnlyOnRight();
}
